package com.wangzan101.mika.plugin

import java.io.File
import java.io.IOException
import java.util.UUID
import java.util.zip.ZipFile
import okhttp3.OkHttpClient
import okhttp3.Request

/**
 * Pull a plugin straight from GitHub, the same way skills already work.
 *
 * Accepted sources (one field, no menus):
 *
 *     owner/repo                     → latest commit of the default branch
 *     owner/repo@v1.2.0              → a tag or branch
 *     https://github.com/owner/repo
 *     .../tree/<ref>/<subdir>        → a plugin that lives in a subfolder
 *     .../releases/download/...zip   → a release asset
 *     any https://…/file.zip         → any zip with manifest.json at the root
 *
 * A repository may hold one plugin or many. If `manifest.json` sits at the root
 * it is a single plugin; otherwise every immediate subfolder that has a
 * `manifest.json` is offered separately (a "plugin collection").
 *
 * Everything is validated by [PluginInstaller] afterwards: size caps, zip-slip
 * protection, manifest schema, permissions, script paths. This class only fetches.
 */
class PluginFetch(
    private val http: OkHttpClient,
    private val cacheDir: File,
) {

    /** One installable unit found inside a source. */
    data class Candidate(
        /** folder inside the downloaded tree; "" means the repository root */
        val path: String,
        /** id from the manifest, used for display before install */
        val manifest: PluginManifest,
        val zip: File,
    )

    sealed interface Result {
        data class Ok(val candidates: List<Candidate>) : Result
        data class Failed(val message: String) : Result
    }

    /**
     * Download and stage every plugin found at [source].
     * Blocking network + disk work: call from an IO dispatcher.
     */
    fun fetch(source: String): Result = runCatching {
        val trimmed = source.trim()
        require(trimmed.isNotEmpty()) { "nothing to fetch" }

        val gitHub = GitRef.parse(trimmed)
        val (zipBytes, label) = if (gitHub != null) {
            downloadGitHub(gitHub) to describe(gitHub)
        } else {
            require(trimmed.startsWith("https://") || trimmed.startsWith("http://")) {
                "expected owner/repo or an https link"
            }
            download(trimmed, MAX_DOWNLOAD) to trimmed
        }

        val work = File(cacheDir, "plugin-fetch/${UUID.randomUUID()}").apply { mkdirs() }
        val archive = File(work, "download.zip").apply { writeBytes(zipBytes) }

        val unpacked = try {
            Unpack.zip(archive, File(work, "tree"), MAX_UNPACKED, MAX_ENTRIES)
        } catch (e: Exception) {
            archive.delete()
            throw IOException("$label is not a readable zip archive", e)
        }

        val root = Unpack.stripSingleRoot(unpacked) ?: unpacked
        val found = findPlugins(root, gitHub?.subPath.orEmpty())
        if (found.isEmpty()) {
            archive.delete()
            throw IOException("no manifest.json in $label")
        }

        found.map { dir ->
            val manifestText = File(dir, MANIFEST).readText()
            val manifest = PluginManifest.parse(manifestText)
            val problems = manifest.validate()
            if (problems.isNotEmpty()) {
                throw IOException("${dir.name}: ${problems.joinToString("; ")}")
            }
            val zip = File(work, "${manifest.id}-${manifest.version}.zip")
            Unpack.zip(dir, zip)
            Candidate(relativePath(root, dir), manifest, zip)
        }
    }.fold(
        onSuccess = { Result.Ok(it) },
        onFailure = { Result.Failed(it.message ?: "could not fetch plugin") },
    )

    // ──────────────────────────────────────────────────────────────

    private fun findPlugins(root: File, subPath: String): List<File> {
        val dir = if (subPath.isBlank()) root else File(root, subPath)
        if (!dir.isDirectory) throw IOException("$subPath does not exist in the repository")

        if (File(dir, MANIFEST).isFile) return listOf(dir)

        return dir.listFiles()
            .orEmpty()
            .filter { it.isDirectory && File(it, MANIFEST).isFile }
            .sortedBy { it.name }
    }

    private fun relativePath(root: File, dir: File): String =
        dir.relativeTo(root).invariantSeparatorsPath.let { if (it == ".") "" else it }

    private fun downloadGitHub(ref: GitRef): ByteArray {
        val branch = ref.ref ?: defaultBranch(ref.owner, ref.repo)
        val commit = commitOf(ref.owner, ref.repo, branch) ?: branch
        return download("https://codeload.github.com/${ref.owner}/${ref.repo}/zip/$commit", MAX_DOWNLOAD)
    }

    private fun defaultBranch(owner: String, repo: String): String {
        val body = get("https://api.github.com/repos/$owner/$repo", "application/vnd.github+json", 256 * 1024)
        return BRANCH.find(body.decodeToString())?.groupValues?.get(1) ?: "main"
    }

    private fun commitOf(owner: String, repo: String, ref: String): String? = runCatching {
        val body = get("https://api.github.com/repos/$owner/$repo/commits/$ref", "application/vnd.github.sha", 4096)
        body.decodeToString().trim().takeIf { SHA.matches(it) }
    }.getOrNull()

    private fun download(url: String, limit: Long): ByteArray =
        get(url, "application/octet-stream", limit)

    private fun get(url: String, accept: String?, limit: Long): ByteArray {
        val req = Request.Builder()
            .url(url)
            .header("User-Agent", "ORVEX")
            .apply { if (accept != null) header("Accept", accept) }
            .build()
        return http.newCall(req).execute().use { response ->
            if (!response.isSuccessful) throw IOException("HTTP ${response.code} from $url")
            val body = response.body ?: throw IOException("empty response from $url")
            val source = body.source()
            if (source.request(limit + 1)) throw IOException("response larger than ${limit / (1L shl 20)} MB")
            source.readByteArray()
        }
    }

    private fun describe(ref: GitRef): String =
        buildString {
            append(ref.owner).append('/').append(ref.repo)
            ref.ref?.let { append('@').append(it) }
            if (ref.subPath.isNotBlank()) append('/').append(ref.subPath)
        }

    // ──────────────────────────────────────────────────────────────

    /** `owner/repo`, `owner/repo@tag`, a github.com URL, and an optional subfolder. */
    data class GitRef(val owner: String, val repo: String, val ref: String?, val subPath: String) {
        companion object {
            private val OWNER_REPO = Regex("([A-Za-z0-9][A-Za-z0-9-]{0,38})/([A-Za-z0-9_.-]{1,100}?)(?:\\.git)?(?:@(\\S+))?")

            fun parse(source: String): GitRef? {
                val s = source.trim().removeSuffix("/")

                // bare owner/repo or owner/repo@tag
                if (!s.contains("://")) {
                    OWNER_REPO.matchEntire(s)?.let {
                        return GitRef(it.groupValues[1], it.groupValues[2], it.groupValues[3].ifEmpty { null }, "")
                    }
                }

                val host = s.removePrefix("https://").removePrefix("http://").removePrefix("www.")
                if (!host.startsWith("github.com/")) return null
                val parts = host.substringBefore('?').substringBefore('#').split('/')
                if (parts.size < 3) return null

                val owner = parts[1]
                val repo = parts[2].removeSuffix(".git")

                return when (parts.getOrNull(3)) {
                    "tree", "blob" -> {
                        val ref = parts.getOrNull(4)
                        val sub = parts.drop(5).joinToString("/")
                        GitRef(owner, repo, ref, sub)
                    }
                    // a release asset is a plain file download
                    "releases" -> null
                    else -> GitRef(owner, repo, null, "")
                }
            }
        }
    }

    private companion object {
        const val MANIFEST = "manifest.json"
        const val MAX_DOWNLOAD = 32L shl 20          // 32 MB compressed
        const val MAX_UNPACKED = 128L shl 20         // 128 MB after unzip
        const val MAX_ENTRIES = 5_000
        val SHA = Regex("[0-9a-f]{40}")
        val BRANCH = Regex("\"default_branch\"\\s*:\\s*\"([^\"]+)\"")
    }
}

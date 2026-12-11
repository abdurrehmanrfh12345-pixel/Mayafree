package com.wangzan101.mika.plugin

import java.io.File
import java.io.IOException
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

/**
 * Zip handling for plugin fetch. Deliberately small and paranoid:
 *
 *  - never writes outside the target directory (zip slip)
 *  - rejects backslashes, absolute paths and `..`
 *  - caps total unpacked size and entry count
 *  - strips the single wrapper folder GitHub adds to its archives
 *
 * The finished plugin goes through [PluginInstaller] afterwards, which repeats
 * every one of these checks. Two locks on the same door is correct here: the
 * second lock is the one that is actually tested in CI.
 */
internal object Unpack {

    private const val MANIFEST = "manifest.json"
    private const val MAX_PATH_SEGMENTS = 32
    private val FORBIDDEN_SEGMENTS = setOf(".", "..", "", ".git")

    /** Extract [zip] into [target]. Returns the directory the caller should treat as the tree root. */
    fun zip(zip: File, target: File, maxBytes: Long = 128L shl 20, maxEntries: Int = 5_000): File {
        require(target.mkdirs() || target.isDirectory) { "cannot create ${target.absolutePath}" }
        val root = target.canonicalFile

        var total = 0L
        var count = 0

        ZipFile(zip).use { archive ->
            for (entry in archive.entries()) {
                if (entry.isDirectory) continue
                if (++count > maxEntries) throw IOException("archive has more than $maxEntries files")

                val safe = safePath(entry) ?: throw IOException("unsafe entry: ${entry.name}")
                val out = File(root, safe).canonicalFile
                if (!out.startsWith(root)) throw IOException("entry escapes the target: ${entry.name}")

                out.parentFile?.mkdirs()

                archive.getInputStream(entry).use { input ->
                    out.outputStream().use { output ->
                        val buffer = ByteArray(64 * 1024)
                        while (true) {
                            val read = input.read(buffer)
                            if (read < 0) break
                            total += read
                            if (total > maxBytes) {
                                out.delete()
                                throw IOException("archive is larger than ${maxBytes / (1L shl 20)} MB unpacked")
                            }
                            output.write(buffer, 0, read)
                        }
                    }
                }
                // keep the executable bit for shell scripts; Android's unzip often drops it
                if (entry.name.endsWith(".sh")) out.setExecutable(true, false)
            }
        }

        return root
    }

    /** Zip a single plugin folder with `manifest.json` at the archive root. */
    fun zip(dir: File, zip: File) {
        zip.parentFile?.mkdirs()
        val root = dir.canonicalFile

        val files = root.walkTopDown()
            .onEnter { it.name != ".git" && it.name != "__pycache__" }
            .filter { it.isFile }
            .sortedBy { it.relativeTo(root).invariantSeparatorsPath }
            .toList()

        ZipOutputStream(zip.outputStream().buffered()).use { out ->
            for (file in files) {
                val name = file.relativeTo(root).invariantSeparatorsPath
                val entry = ZipEntry(name)
                if (file.canExecute()) {
                    entry.setUnixMode(0b111_101_101) // 0755, honoured by PluginInstaller
                }
                out.putNextEntry(entry)
                file.inputStream().use { input -> input.copyTo(out, 64 * 1024) }
                out.closeEntry()
            }
        }
    }

    /**
     * GitHub archives wrap everything in `<repo>-<ref>/`. Peeling that off keeps
     * manifest paths predictable.
     */
    fun stripSingleRoot(dir: File): File? {
        val children = dir.listFiles().orEmpty()
        if (children.size != 1) return null
        val only = children.first()
        return if (only.isDirectory && !File(only, MANIFEST).isFile) only else null
    }

    private fun safePath(entry: ZipEntry): String? {
        val raw = entry.name
        if (raw.contains('\\') || raw.contains('\u0000')) return null
        if (raw.startsWith("/") || raw.startsWith(":")) return null

        val segments = raw.split('/')
        if (segments.size > MAX_PATH_SEGMENTS) return null
        if (segments.any { it in FORBIDDEN_SEGMENTS && it != segments.lastOrNull() }) return null
        if (segments.lastOrNull()?.let { it == "" || it == "." || it == ".." } == true) return null

        return segments.joinToString("/")
    }
}

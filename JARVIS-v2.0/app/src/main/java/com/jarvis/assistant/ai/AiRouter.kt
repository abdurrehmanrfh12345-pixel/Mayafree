package com.jarvis.assistant.ai

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class AiException(message: String) : Exception(message)

data class AiMsg(val role: String, val content: String) // role: user | assistant

data class AiResult(val text: String, val providerName: String, val model: String)

/** Multi-provider chat with automatic failover (429 / 5xx / timeout / bad key -> next provider). */
object AiRouter {

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private val JSON = "application/json; charset=utf-8".toMediaType()

    suspend fun chat(
        context: Context,
        messages: List<AiMsg>,
        system: String? = null
    ): AiResult = withContext(Dispatchers.IO) {
        val store = ProviderKeyStore(context)
        val usable = store.usable()
        if (usable.isEmpty()) {
            throw AiException("Koi AI provider key set nahi hai. Settings > AI Providers me key daalo.")
        }
        val primary = store.primaryId
        val ordered = usable.sortedBy { if (it.id == primary) 0 else 1 }
        val errors = mutableListOf<String>()
        for (p in ordered) {
            try {
                return@withContext callOnce(p, store.getKey(p.id), store.getModel(p.id), messages, system)
            } catch (e: Exception) {
                errors += "${p.name}: ${e.message}"
            }
        }
        throw AiException("Sab providers fail:\n" + errors.joinToString("\n"))
    }

    /** Ek hi provider ko test karo (failover ke bina). */
    suspend fun test(context: Context, id: String): Result<AiResult> = withContext(Dispatchers.IO) {
        val store = ProviderKeyStore(context)
        val p = AiProviders.byId(id) ?: return@withContext Result.failure(AiException("Unknown provider"))
        val key = store.getKey(id)
        if (key.isEmpty()) return@withContext Result.failure(AiException("Key khali hai"))
        try {
            Result.success(
                callOnce(p, key, store.getModel(id),
                    listOf(AiMsg("user", "Reply with exactly: OK")), null)
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /** Provider ke available model ids (GET /models). */
    suspend fun fetchModels(context: Context, id: String): Result<List<String>> = withContext(Dispatchers.IO) {
        val p = AiProviders.byId(id) ?: return@withContext Result.failure(AiException("Unknown provider"))
        val key = ProviderKeyStore(context).getKey(id)
        if (key.isEmpty()) return@withContext Result.failure(AiException("Pehle key daalo"))
        try {
            val rb = Request.Builder().url(p.baseUrl.trimEnd('/') + "/models").get()
            applyAuth(rb, p, key)
            client.newCall(rb.build()).execute().use { r ->
                val body = r.body?.string().orEmpty()
                if (!r.isSuccessful) throw AiException("HTTP ${r.code}: ${body.take(160)}")
                val data = JSONObject(body).optJSONArray("data") ?: JSONArray()
                val ids = (0 until data.length()).mapNotNull { data.optJSONObject(it)?.optString("id") }
                    .filter { it.isNotBlank() }.sorted()
                Result.success(ids)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun applyAuth(rb: Request.Builder, p: AiProvider, key: String) {
        if (p.style == ApiStyle.ANTHROPIC) {
            rb.header("x-api-key", key).header("anthropic-version", "2023-06-01")
        } else {
            rb.header("Authorization", "Bearer $key")
            if (p.id == "openrouter") {
                rb.header("HTTP-Referer", "https://github.com/ajwad-developer/jarvis")
                rb.header("X-Title", "JARVIS")
            }
        }
    }

    private fun callOnce(
        p: AiProvider, key: String, model: String,
        messages: List<AiMsg>, system: String?
    ): AiResult {
        val body = JSONObject()
        val url: String
        if (p.style == ApiStyle.ANTHROPIC) {
            url = p.baseUrl.trimEnd('/') + "/messages"
            body.put("model", model)
            body.put("max_tokens", 1024)
            if (!system.isNullOrBlank()) body.put("system", system)
            body.put("messages", JSONArray().apply {
                messages.forEach { put(JSONObject().put("role", it.role).put("content", it.content)) }
            })
        } else {
            url = p.baseUrl.trimEnd('/') + "/chat/completions"
            body.put("model", model)
            body.put("temperature", 0.7)
            body.put("messages", JSONArray().apply {
                if (!system.isNullOrBlank()) put(JSONObject().put("role", "system").put("content", system))
                messages.forEach { put(JSONObject().put("role", it.role).put("content", it.content)) }
            })
        }
        val rb = Request.Builder().url(url).post(body.toString().toRequestBody(JSON))
        applyAuth(rb, p, key)
        client.newCall(rb.build()).execute().use { r ->
            val raw = r.body?.string().orEmpty()
            if (!r.isSuccessful) {
                val hint = when (r.code) {
                    401, 403 -> "key galat/permission nahi"
                    404 -> "model ya URL galat"
                    429 -> "rate limit"
                    else -> "error"
                }
                throw AiException("HTTP ${r.code} ($hint) ${raw.take(140)}")
            }
            val j = JSONObject(raw)
            val text = if (p.style == ApiStyle.ANTHROPIC) {
                val arr = j.optJSONArray("content") ?: JSONArray()
                (0 until arr.length()).joinToString("") { arr.optJSONObject(it)?.optString("text").orEmpty() }
            } else {
                j.optJSONArray("choices")?.optJSONObject(0)
                    ?.optJSONObject("message")?.optString("content").orEmpty()
            }
            if (text.isBlank()) throw AiException("Khali reply")
            return AiResult(text.trim(), p.name, model)
        }
    }
}

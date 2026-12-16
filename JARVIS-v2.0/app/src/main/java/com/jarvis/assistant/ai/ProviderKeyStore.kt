package com.jarvis.assistant.ai

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.jarvis.assistant.JarvisApp

/** Per-provider key/model/enabled, encrypted. Gemini key AppPreferences se bhi uthti hai. */
class ProviderKeyStore(context: Context) {

    private val prefs: SharedPreferences? = try {
        val mk = MasterKey.Builder(context.applicationContext)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build()
        EncryptedSharedPreferences.create(
            context.applicationContext, "jarvis_ai_providers", mk,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    } catch (e: Exception) {
        Log.e("ProviderKeyStore", "Encrypted storage unavailable: ${e.message}")
        null
    }

    // Fallback: sirf memory (plain disk pe key kabhi nahi likhte)
    private val memory = HashMap<String, String>()

    private fun get(k: String): String =
        (prefs?.getString(k, null) ?: memory[k] ?: "")

    private fun put(k: String, v: String) {
        if (prefs != null) prefs.edit().putString(k, v).apply() else memory[k] = v
    }

    fun getKey(id: String): String {
        // Gemini key ka ek hi source: AppPreferences (Live voice wali key). Do jagah alag key nahi.
        if (id == "gemini") {
            val shared = try { JarvisApp.instance.preferences.apiKey } catch (_: Exception) { "" }
            if (shared.isNotBlank()) return shared
        }
        return get("key_$id").trim()
    }

    fun setKey(id: String, key: String) {
        val clean = key.trim().removePrefix("Bearer ").trim()
        if (id == "gemini") {
            try { JarvisApp.instance.preferences.apiKey = clean } catch (_: Exception) { put("key_$id", clean) }
        } else {
            put("key_$id", clean)
        }
    }

    fun getModel(id: String): String =
        get("model_$id").ifBlank { AiProviders.byId(id)?.defaultModel ?: "" }

    fun setModel(id: String, model: String) = put("model_$id", model.trim())

    fun isEnabled(id: String): Boolean = get("on_$id") != "0"

    fun setEnabled(id: String, on: Boolean) = put("on_$id", if (on) "1" else "0")

    var primaryId: String
        get() = get("primary").ifBlank { "" }
        set(v) = put("primary", v)

    fun usable(): List<AiProvider> =
        AiProviders.all.filter { isEnabled(it.id) && getKey(it.id).isNotEmpty() }
}

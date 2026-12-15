package com.jarvis.assistant.ai

import android.util.Log
import com.jarvis.assistant.JarvisApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/** Typed chat ka brain jab Gemini Live session ready nahi (ya Gemini limit khatam). */
object TextBrain {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private const val SYSTEM =
        "You are JARVIS, a concise, loyal personal AI assistant. Reply in the user's language " +
        "(Hinglish if they write Hinglish). Keep answers short and actionable."

    fun ask(text: String) {
        val app = JarvisApp.instance
        scope.launch {
            // Gson purani saved history me fields null chhod sakta hai -> null-safe padho
            val history = app.chatRepository.turns.value.takeLast(8).flatMap {
                @Suppress("USELESS_CAST")
                listOf(
                    AiMsg("user", (it.userTranscript as String?).orEmpty()),
                    AiMsg("assistant", (it.jarvisResponse as String?).orEmpty())
                )
            }.filter { it.content.isNotBlank() && !it.content.startsWith("(Audio") }
            try {
                val r = AiRouter.chat(app, history + AiMsg("user", text), SYSTEM)
                app.chatRepository.addTurn(text, r.text)
            } catch (e: Exception) {
                Log.w("TextBrain", "failed: ${e.message}")
                app.chatRepository.addTurn(text, "⚠ ${e.message}")
            }
        }
    }
}

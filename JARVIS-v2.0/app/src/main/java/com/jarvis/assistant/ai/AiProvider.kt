package com.jarvis.assistant.ai

enum class ApiStyle { OPENAI, ANTHROPIC }

data class AiProvider(
    val id: String,
    val name: String,
    val baseUrl: String,
    val style: ApiStyle,
    val defaultModel: String,
    val keyUrl: String,
    val isFree: Boolean,
    val note: String
)

/** 11 providers. Model names editable in app (models badalte rehte hain). */
object AiProviders {
    val all: List<AiProvider> = listOf(
        AiProvider("openrouter", "OpenRouter", "https://openrouter.ai/api/v1", ApiStyle.OPENAI,
            "meta-llama/llama-3.3-70b-instruct:free", "https://openrouter.ai/keys", true,
            "Ek key, 25+ free (:free) models"),
        AiProvider("groq", "Groq", "https://api.groq.com/openai/v1", ApiStyle.OPENAI,
            "llama-3.3-70b-versatile", "https://console.groq.com/keys", true,
            "Bahut fast, free tier"),
        AiProvider("claude", "Claude (Anthropic)", "https://api.anthropic.com/v1", ApiStyle.ANTHROPIC,
            "claude-haiku-5-5", "https://console.anthropic.com/settings/keys", false,
            "Paid, best reasoning"),
        AiProvider("openai", "OpenAI", "https://api.openai.com/v1", ApiStyle.OPENAI,
            "gpt-4o-mini", "https://platform.openai.com/api-keys", false,
            "Paid"),
        AiProvider("deepseek", "DeepSeek", "https://api.deepseek.com/v1", ApiStyle.OPENAI,
            "deepseek-chat", "https://platform.deepseek.com/api_keys", false,
            "Bahut sasta, strong coding"),
        AiProvider("mistral", "Mistral", "https://api.mistral.ai/v1", ApiStyle.OPENAI,
            "mistral-small-latest", "https://console.mistral.ai/api-keys", true,
            "Free 'Experiment' plan (limits ke saath)"),
        AiProvider("gemini", "Google Gemini", "https://generativelanguage.googleapis.com/v1beta/openai", ApiStyle.OPENAI,
            "gemini-2.5-flash", "https://aistudio.google.com/apikey", true,
            "Free key, card nahi chahiye"),
        AiProvider("cerebras", "Cerebras", "https://api.cerebras.ai/v1", ApiStyle.OPENAI,
            "llama-3.3-70b", "https://cloud.cerebras.ai", true,
            "Free, bada daily cap, ultra fast"),
        AiProvider("nvidia", "NVIDIA NIM", "https://integrate.api.nvidia.com/v1", ApiStyle.OPENAI,
            "meta/llama-3.3-70b-instruct", "https://build.nvidia.com", true,
            "Free, 100+ models, phone verify"),
        AiProvider("github", "GitHub Models", "https://models.github.ai/inference", ApiStyle.OPENAI,
            "openai/gpt-4.1", "https://github.com/settings/personal-access-tokens", true,
            "Free, koi bhi GitHub token (models permission)"),
        AiProvider("sambanova", "SambaNova", "https://api.sambanova.ai/v1", ApiStyle.OPENAI,
            "Meta-Llama-3.3-70B-Instruct", "https://cloud.sambanova.ai/apis", true,
            "Free credit/tier, fast big models")
    )

    fun byId(id: String): AiProvider? = all.firstOrNull { it.id == id }
}

# JARVIS v2.0.0 (base: Playlist Part 7 v1.8.8)

NEW
- 11 AI providers: OpenRouter, Groq, Claude, OpenAI, DeepSeek, Mistral + Gemini, Cerebras, NVIDIA NIM, GitHub Models, SambaNova
- Auto-failover (429/5xx/timeout/bad key), per-provider key+model, Models list, Test button
- Settings > "AI Providers" screen (encrypted keys)
- Typed chat: Gemini Live ready na ho to TextBrain (multi-provider) jawab deta hai
- docs/FREE_PROVIDERS_GUIDE.md, docs/IRIS_MX_PORT_MAP.md

FROM v1.8.8: encrypted Gemini key, allowBackup off, exported=false, release signing config.

NOT YET: IRIS-MX features ka native port (Phase 2-7 in docs/IRIS_MX_PORT_MAP.md).
NOTE: Android SDK yaha nahi tha - build test nahi hua. Android Studio me Sync + Build karke check karo.

# AI Providers Guide (JARVIS v2.0)

App me: Settings > AI Providers. Key paste karo > Models (list se model chuno) > Test > Save all.
Limits/models aksar badalte hain, isliye "Models" button se current list lo.

## 5 extra FREE providers

### 1. Google Gemini (free key, card nahi)
- Key: https://aistudio.google.com/apikey  (Google account se, 1 minute)
- Base URL (app me pehle se set): https://generativelanguage.googleapis.com/v1beta/openai
- Model: gemini-2.5-flash (fast, free tier)
- Limit: roughly ~1,500 requests/din (flash), per-minute cap bhi hai
- Tip: yahi key Live voice ke liye bhi chalti hai; yaha alag nahi daalni, existing key auto uthti hai.

### 2. Cerebras (ultra fast, bada daily cap)
- Key: https://cloud.cerebras.ai  (signup > API Keys)
- Base URL: https://api.cerebras.ai/v1
- Model: llama-3.3-70b (list se current model lo)
- Limit: roughly ~14,400 requests/din, per-minute cap kam
- Best for: fast typed chat, failover ka pehla/doosra number.

### 3. NVIDIA NIM (100+ models)
- Key: https://build.nvidia.com  (signup > phone verify > "Get API Key", nvapi-... )
- Base URL: https://integrate.api.nvidia.com/v1
- Model: meta/llama-3.3-70b-instruct (ya koi bhi free-tagged model)
- Limit: roughly 40 requests/minute (free credits/limits badal sakte hain)
- Best for: bade/alag models try karne ke liye.

### 4. GitHub Models (koi bhi GitHub token)
- Key: GitHub > Settings > Developer settings > Personal access tokens (fine-grained), "Models" permission (read)
  https://github.com/settings/personal-access-tokens
- Base URL: https://models.github.ai/inference
- Model: openai/gpt-4.1 (format: publisher/model)
- Limit: kam (roughly ~150 requests/din), small token limits
- Best for: backup, GPT-class model free me.

### 5. SambaNova (fast bade open models)
- Key: https://cloud.sambanova.ai/apis
- Base URL: https://api.sambanova.ai/v1
- Model: Meta-Llama-3.3-70B-Instruct
- Limit: free tier/credit (signup credit kuch mahine) - khatam hone par provider switch off kar do.
- Best for: speed + bade models.

## Baaki 6 (tumne bataye)
| Provider | Key | Note |
|---|---|---|
| OpenRouter | https://openrouter.ai/keys | ":free" models ~50/din (card ke bina), $10 daalne par ~1000/din |
| Groq | https://console.groq.com/keys | free tier, bahut fast, daily limit per model |
| Claude | https://console.anthropic.com/settings/keys | paid, best reasoning (default haiku-5-5; sonnet-5-5 bhi chalta) |
| OpenAI | https://platform.openai.com/api-keys | paid (gpt-4o-mini sasta) |
| DeepSeek | https://platform.deepseek.com/api_keys | bahut sasta, coding strong |
| Mistral | https://console.mistral.ai/api-keys | free "Experiment" plan, limits ke saath |

## Failover kaise chalta hai
1. Primary provider pehle (spinner se chuno), baaki list order me.
2. 429 (limit), 5xx, timeout ya galat key par apne aap agla provider.
3. Sab fail hon to error me har provider ka reason dikhta hai.

## Zaruri baatein
- Keys encrypted store hoti hain (phone ke bahar kabhi nahi jaati, sirf us provider ko).
- Free tiers me kabhi-kabhi data training opt-in hota hai: private/sensitive baatein free providers ko mat bhejo.
- Voice (Live) abhi bhi Gemini Live pe hai; baaki providers typed chat / text brain ke liye hain.

# JARVIS v2.0.1 - Deep Scan Bug Report

Method: poora source (79 Kotlin files) pattern-scan + manual review; naya `ai` package Kotlin compiler se
type-check kiya (stubs ke saath, 0 errors). Pura app Android SDK ke bina build nahi hua.

## FIXED
| # | Bug | Severity | File |
|---|-----|----------|------|
| 1 | Reconnect me fixed 500ms delay, backoff nahi -> quota/network fail par server ko hammer | High | GeminiLiveWebSocket |
| 2 | "401/403/400" message-substring par galat "Invalid API key" fatal error (IP/ms me match ho sakta tha) | High | GeminiLiveWebSocket |
| 3 | Quota close-reason me "API key" likha ho to key-invalid maan leta tha (quota check pehle nahi tha) | Medium | GeminiLiveWebSocket |
| 4 | Purane socket ke late callbacks naye session ko OFFLINE/reconnect kar sakte the (race) | High | GeminiLiveWebSocket |
| 5 | AudioRecord.startRecording fail par record+effects release nahi hote the (mic lock/leak) | High | AudioRecorder |
| 6 | Auto-recovery ke baad echo-cancel/noise/AGC wapas attach nahi hote the (echo/feedback) | Medium | AudioRecorder |
| 7 | read()==0 par busy-loop (CPU spin) | Low | AudioRecorder |
| 8 | Service destroy par screen capture/MediaProjection stop nahi hota tha (leak) | Medium | JarvisConversationService |
| 9 | WebView: file:// + universal-file-access on tha (JS bridge ke saath risky) -> WebViewAssetLoader | High | OrbHelper, HomeFragment |
| 10 | registerReceiver bina exported flag (Android 14 risk) | Medium | HeadsetAudioRouter |
| 11 | Gemini key do jagah (Providers vs ApiConnection) alag ho sakti thi -> ek source | Medium | ProviderKeyStore |
| 12 | Purani chat history me null fields -> TextBrain NPE ka risk | Medium | TextBrain |

## NOT FIXED (decision/test chahiye)
- Room `fallbackToDestructiveMigration()`: future schema change par saari memory delete ho jayegi. Migrations likhni hongi.
- Gemini API key abhi bhi WebSocket URL (?key=) me hai (Live API ki limit).
- isMinifyEnabled=false, release debug-key signing (keystore chahiye).
- `JarvisConversationService` 3,390 lines (refactor).
- Swallowed `catch (_)` (64 jagah): logging add karni chahiye.
- Encrypted storage fail hone par key plain prefs me fallback (rare Keystore corruption).

## TEST CHECKLIST (device par)
1. Settings > AI Providers: key daalo > Test.  2. Orb HUD + Home orb dikhta hai (WebView).
3. Voice start/stop 5 baar (mic release).  4. Airplane mode on/off (backoff).  5. Typed chat jab Live off ho.

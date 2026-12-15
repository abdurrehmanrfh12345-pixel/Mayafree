# IRIS-MX (Flutter) -> JARVIS (Kotlin) Port Map

Status "Hai" = Playlist Jarvis me pehle se. "Port" = IRIS-MX se laana hai.
Source reference: Jarvis-IRIS-MX-FIXED.zip (MainActivity.kt + lib/services).

## Phase 2: Phone controls (native Android)
| Feature | Jarvis | Android API |
|---|---|---|
| Incoming call announce + answer/reject | Port | TelecomManager, ContactsContract.PhoneLookup |
| Direct SMS send + missed-call follow-up | Port | SmsManager |
| Ringer/DND, hotspot shortcut | Port | AudioManager, NotificationManager |
| Calendar read/insert (48h) | Port | CalendarContract |
| Alarms/timers | Port | AlarmClock intents |
| Clipboard copilot (summarize/translate/fix) | Aadha (ClipboardManager hai) | AI text brain |
| Media keys | Check | AudioManager.dispatchMediaKeyEvent |

## Phase 3: Notifications
| Inline background reply + AI auto-responder | Port | NotificationListenerService + RemoteInput |
| OTP extractor | Port | Notification parsing |
| WhatsApp group/contact engine | Hai (WhatsAppAssistant) | upgrade only |

## Phase 4: Vision / documents
| Camera zero-tap capture | Port | CameraX |
| On-device OCR | Port | ML Kit Text Recognition |
| PDF analyzer | Port | PdfRenderer + OCR |
| Screen vision | Hai | ScreenCaptureManager |

## Phase 5: Security
| Biometric lock | Port | BiometricPrompt |
| Sentry anti-theft (motion + selfie) | Port | SensorManager + CameraX |
| Risky-action approval | Check | confirm dialog |

## Phase 6: System integration
| Quick Settings tile | Port | TileService |
| Default assistant / power button | Port | VoiceInteractionService / ACTION_ASSIST |
| Share-to-JARVIS | Port | ACTION_SEND intent filter |
| OTA updater (GitHub releases) | Port | DownloadManager + installer (permission dhyan se) |

## Phase 7: Productivity services (IRIS-MX lib/services)
todo, notes/knowledge, finance tracking, email triage, calendar reminders, routines/macros,
smart home, sports, commute/traffic, network audit, airspace/sound radar, polyglot translator,
backup/restore, system diagnostics, app usage, personas (5), Urdu/Hinglish voice.

## Rule
Har phase ke baad: build + test, phir agla. Naye permissions sirf jab feature ship ho (Play Store risk kam).

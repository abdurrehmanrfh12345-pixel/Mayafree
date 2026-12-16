# NAYRA AI on Android (installable PWA)

## What this package is

This is the NAYRA AI web application configured as an installable Progressive Web App (PWA). It is **not** a native Android Studio/Gradle project and does not contain an APK. There is no `android/` module or `AndroidManifest.xml` in this source package.

## Run and install on Android

1. Use Node.js 24.12 or newer on a persistent host/computer.
2. Copy `.env.example` to `.env` and add only the server credentials you actually use. Never upload `.env` to GitHub or include it in a ZIP shared publicly.
3. From the project root, run:
   ```sh
   npm ci
   npm run build
   npm run start
   ```
4. Serve the app over HTTPS from a persistent Node host, then open that HTTPS URL in Chrome on Android.
5. In Chrome, use **Install app** (or **Add to Home screen**) to pin NAYRA AI as a standalone app.

The current Express backend uses persistent local storage and WebSockets. A static Vercel deployment or serverless-only host is not a drop-in replacement. The AI chat and saved state need the Express server reachable; AI responses also need a configured provider key.

## What it can do

- Chat using the selected configured AI provider.
- Choose AYESHA AI V6, RASHEED AI, or ABUBEKER AI; rename their displayed names in settings.
- Converse in supported languages, including English, Urdu, Roman Urdu and Hinglish.
- Use browser speech recognition and speech output; Gemini Live voice requires its configured server credentials and browser/device support.
- Use the existing user-scoped memory, profile, reminders, tasks, missions, and cloud-sync features where configured.
- Use weather/search and supported device-bridge tools.

## Android limitations

- The package includes the web app and backend/bridge code, but **not a native companion APK**. Native Android-only controls require a compatible paired Android bridge client.
- AI generation, account sync, and server-side tools are not available fully offline. The PWA may cache its app shell, but that does not make the backend or AI provider work offline.
- YouTube search/play, WhatsApp messaging, and call actions are intentionally disabled.

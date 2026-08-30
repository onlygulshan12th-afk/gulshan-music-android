# GULSHAN MUSIC Android

Native Android shell for https://gulshan-music.vercel.app/ with a persistent foreground playback service.

## What it adds
- GULSHAN MUSIC website inside a full-screen Android WebView.
- Foreground service so the app process is much less likely to be killed in background.
- Service is configured with `stopWithTask=false` and `START_STICKY`.
- Notification action for Play/Pause and Stop (targets the website's HTML audio element).
- Keeps the WebView instance alive and detached when the activity is removed from recents, then re-attaches it when the app is reopened.
- Android 13+ notification permission support.

## Build an APK without Android Studio
1. Create a new GitHub repository.
2. Upload this project's files/folders (not the ZIP itself).
3. Open **Actions** > **Build GULSHAN MUSIC APK** > **Run workflow**.
4. When the run finishes, open the run and download the `GULSHAN-MUSIC-APK` artifact.
5. Extract the artifact ZIP to get `app-debug.apk`.

## Important Android limitation
This design is substantially more persistent than a browser/PWA. Android/OEM battery savers can still kill any app process in extreme power-saving modes or after Force Stop. For best reliability, allow unrestricted/background battery use for GULSHAN MUSIC in Android settings.

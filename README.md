# Thermo Bubble (Android)

A minimal native Android app that displays the battery temperature in a draggable floating bubble.

## Important limitation
This reads Android's battery temperature field (`ACTION_BATTERY_CHANGED` / `temperature`). It is **not** a CPU temperature or a precise measurement of the whole phone. Some devices may not provide a usable value; in that case the bubble shows `--°C`.

## Build an APK with GitHub Actions
1. Create a new GitHub repository.
2. Upload the contents of this folder to the repository root.
3. Open the repository's **Actions** tab.
4. Select **Build Android APK** and press **Run workflow** (or push to `main`).
5. When the run finishes, open it and download the `ThermoBubble-debug-apk` artifact.
6. Extract the downloaded ZIP to get `app-debug.apk`.

## Install and use
1. Install `app-debug.apk` on your Android phone.
2. Open **Thermo Bubble**.
3. Tap **Allow display over other apps**, then enable the permission in Android Settings.
4. Return to the app and tap **Start temperature bubble**.
5. Drag the bubble to move it. Use **Stop temperature bubble** in the app to close it.

The app uses a persistent notification while the overlay is running. The debug APK is unsigned for Play Store release, but can be installed manually after allowing your device to install apps from the source you used.

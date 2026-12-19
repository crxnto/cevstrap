# CEVSTRAP Android

A lightweight, native Android companion utility for low-end devices. CEVSTRAP is community-focused, free, and designed without a root requirement.

## Current milestone: 0.2.0

Implemented:
- Native Kotlin Android app
- Minimum Android 8.0 (API 26)
- Redesigned dark dashboard and adaptive launcher icon
- Bottom navigation: Home, Device, Graphics, Settings
- Device manufacturer/model and Android API
- Processor core count
- Display refresh-rate reading
- Total and available RAM
- Internal app-volume storage statistics
- No root requirement
- No third-party runtime dependencies

Not implemented yet:
- In-game FPS monitoring
- Graphics profiles
- Roblox configuration editing
- Game integration

These are intentionally labeled as unavailable or in development. The app does not inject into Roblox, bypass anti-cheat, patch game memory, or claim unsupported performance gains.

## Build requirements

- Android Studio with Android SDK Platform 35 installed
- JDK 17
- Android Gradle Plugin 8.7.3 / Gradle 8.9 compatible environment

Open this folder in Android Studio, allow Gradle sync, then select:
`Build > Build Bundle(s) / APK(s) > Build APK(s)`

The debug APK is normally generated at:
`app/build/outputs/apk/debug/app-debug.apk`

## Command-line build

From this project directory, with Gradle 8.9 installed and Android SDK configured:

```bash
gradle assembleDebug
```

## Notes

The refresh-rate value is the display's reported display mode, not an FPS measurement.
RAM availability changes while Android and other apps are running.
Storage figures refer to the app's internal storage volume.
The GitHub Actions workflow builds the debug APK; installation and device behavior must still be verified on a physical Android device.

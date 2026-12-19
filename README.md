# CEVSTRAP Android

A lightweight, native Android companion utility for low-end devices.

## Current milestone: 0.1.0

Implemented:
- Native Kotlin Android app
- Minimum Android 8.0 (API 26)
- Device manufacturer/model and Android API
- Processor core count
- Display refresh-rate reading
- Total and available RAM
- Internal app-volume storage statistics
- No root requirement
- No third-party runtime dependencies

Not implemented yet:
- FPS monitoring
- Graphics profiles
- Roblox configuration editing
- Game integration

These are intentionally not advertised as working in this preview.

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

The refresh-rate value is the display's reported mode, not an FPS measurement.
RAM availability changes while Android and apps are running.
Storage figures refer to the app's internal storage volume.
This starter project has not been built or device-tested in this environment.

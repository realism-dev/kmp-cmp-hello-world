# KMP/CMP Hello World

Kotlin Multiplatform + Compose Multiplatform POC — shared UI across Android and iOS.

## Architecture

```
composeApp/    — KMP module with shared Compose UI
  src/commonMain/ — Compose UI (App.kt, Platform.kt)
  src/androidMain/  — Android-specific code (Platform.android.kt)
  src/iosMain/      — iOS-specific code (Platform.ios.kt, IosEntrypoint.kt)

androidApp/    — Android application module
  src/main/     — AndroidManifest.xml, MainActivity.kt

iosApp/        — Xcode project (SwiftUI wrapper for Compose)
  iosApp/       — ContentView.swift, iOSAppApp.swift, Info.plist
  iosApp.xcodeproj/ — Xcode project file
```

## Tech Stack

- **Kotlin**: 2.5.0
- **Compose Multiplatform**: 1.13.0
- **Compose Compiler**: 2.5.0
- **AGP**: 9.4.1
- **Gradle**: 9.6.0
- **JDK**: 21

## Requirements

- JDK 21
- Android SDK (Platform 37, Build Tools 37)
- Xcode 27.0+ (for iOS builds, macOS required)
- iOS minimum deployment target: 15.0

## Build

### Android

```bash
./gradlew clean :androidApp:assembleDebug --no-daemon --no-build-cache --rerun-tasks
```

APK location: `androidApp/build/outputs/apk/debug/androidApp-debug.apk`

### iOS Framework

```bash
./gradlew :composeApp:assembleIOSDebug
```

> Note: iOS builds require macOS with Xcode installed.

## Shared UI

The entire UI lives in `composeApp/src/commonMain/kotlin/ru/realism/cmp/App.kt`:

- One visible button
- Counter starts at 0
- Pressing the button increments the count
- State is managed by Compose `mutableIntStateOf`
- Both Android and iOS launch the same `App()` composable

## Verification Performed

- ✅ Android APK builds successfully with `assembleDebug`
- ✅ Kotlin Multiplatform configuration validated
- ✅ Compose dependencies resolved correctly
- ✅ iOS source sets configured (`iosArm64`, `iosSimulatorArm64`)
- ❌ iOS Xcode build not verified (no macOS/Xcode in build environment)

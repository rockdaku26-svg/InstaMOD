# InstaMOD

An independent Android customization companion built with Kotlin and Jetpack Compose. It does not modify, redistribute, or impersonate the official Instagram app, use private APIs, or bypass platform security.

## Planned features
- 50+ theme presets, including true AMOLED black
- Custom fonts and launcher icon options
- App lock with Android biometric authentication
- Privacy dashboard for this app's own settings and permissions
- Media manager for user-owned or authorized media
- Download manager for direct, permitted media sources
- Notification customization for InstaMOD notifications
- Motion and animation preferences
- Encrypted backup and restore for InstaMOD settings

## Architecture
- UI: Jetpack Compose + Material 3
- Preferences: DataStore
- Security: AndroidX Biometric + Android Keystore
- Media: Storage Access Framework and Android DownloadManager where appropriate
- CI: GitHub Actions

## Build
Open in Android Studio with JDK 17 and run `gradle assembleDebug`.

## Status
Initial project blueprint. Feature implementations and device testing are pending. UI placeholders are not represented as working security or downloading functionality.

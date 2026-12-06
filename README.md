# InstaMOD

InstaMOD is an independent Android companion for people who use Instagram. It provides quick access to the official Instagram app and Android-side utilities where Android and the relevant apps provide supported interfaces.

## What it currently does
- Launches the official Instagram app if installed, or opens Instagram's website
- Offers an AMOLED-black appearance setting for the InstaMOD companion only
- Links to Instagram's Help Center
- Explains the boundaries of supported integration

## Important limitations
InstaMOD does not modify Instagram's APK, inject code into Instagram, access private Instagram APIs, or bypass platform security. It cannot independently change Instagram's internal fonts, themes, screens, or private settings. Use Instagram's own in-app settings for controls that belong to Instagram.

## Planned companion features
- Android share-sheet utilities for user-selected content
- Media organization for files the user owns or is authorized to use
- Local companion preferences and optional backup
- A clear privacy and permissions screen

Any future download or media feature will be limited to content and sources the user is authorized to access. Feature descriptions will only be marked complete after implementation and testing.

## Tech
- Kotlin
- Jetpack Compose
- Material 3
- Android Gradle Plugin
- GitHub Actions CI

## Build
Open the project in Android Studio with JDK 17 and run:

```bash
gradle assembleDebug
```

# AL-QURAN-BMK

**Project:** FISABILILLAH  
**Application:** 𝐀𝐋-𝐐𝐔𝐑𝐀𝐍 彡

A free Quran application project with a complete mobile experience and an Android Auto-compatible Quran audio media experience in the same APK.

## Official identity

- Theme: BLACK MATTE, RED MATTE, WHITE MATTE, GREEN MATTE.
- The owner's official logo and visual identity must not be changed without approval.
- No advertisements, ad tracking, subscription, or paid feature is part of the agreed product scope.

## Repository structure

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/bmk/fisabilillah/MainActivity.kt
│       └── res/values/
├── docs/
│   └── ARCHITECTURE.md
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Development baseline

- Android application module: `:app`
- Application ID: `com.bmk.fisabilillah`
- Minimum Android version: API 26 (Android 8.0)
- Compile/target SDK baseline: API 36
- Java/Kotlin JVM target: 17
- Android Gradle Plugin: 9.4.0
- Kotlin Android plugin: 2.4.10

Use a compatible Android Studio installation and JDK 17. The Android Gradle Plugin 9.4.0 release notes specify Gradle 9.6.0 and JDK 17 as its baseline requirements. See the [official AGP 9.4.0 release notes](https://developer.android.com/build/releases/agp-9-4-0-release-notes) and [AGP configuration guidance](https://developer.android.com/build/releases/about-agp).

## Current implementation status

The repository now contains an initial Android project scaffold and a launcher screen. This is not yet a verified build and is not an installable APK.

Not yet implemented:
- Quran text, Malay translation, transliteration, and tajwid content.
- Audio catalogue, qari recordings, and offline audio.
- Prayer times and Qibla.
- Android Auto media service.
- Official logo image asset integration.
- Gradle wrapper files and verified build pipeline.

Content will only be integrated after source provenance, licence/permission, attribution, and relevant Malaysian compliance requirements have been checked.

## Project documents

- [Architecture baseline](docs/ARCHITECTURE.md)

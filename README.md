# AL-QURAN-BMK

**Project:** FISABILILLAH  
**Application:** 𝐀𝐋-𝐐𝐔𝐑𝐀𝐍 彡

A free, mobile-only Android Quran application. The APK is designed to run on the phone itself; Android Auto, car display projection, head-unit connections, and vehicle media integration are outside this project's scope.

## Official identity

- Theme: BLACK MATTE, RED MATTE, WHITE MATTE, GREEN MATTE.
- The owner's official logo and visual identity must not be changed without approval.
- No advertisements, ad tracking, subscription, or paid feature is part of the agreed product scope.

## Product direction

The functional reference is **Al Quran Melayu** by PT Dalfindo Pustaka Digital, based on the user's supplied reference material. This is a feature and usability reference, not permission to copy its proprietary code, content, branding, or assets.

Planned mobile features include:
- 114 surahs and 30 juzuk.
- Arabic Quran text, Malay translation, and transliteration, subject to verified content rights.
- Tajwid colour guidance where a suitable licensed source is available.
- Search, bookmarks, and last-reading position.
- Murattal audio, qari selection, playback controls, and offline audio where distribution rights permit.
- Ayah pop-up/details, reading themes, font controls, and keep-screen-awake option.
- Prayer times and Qibla.
- Owner contact and voluntary contribution information; no payment checkout.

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

Use a compatible Android Studio installation and JDK 17. Verify plugin and Gradle compatibility in CI before treating the baseline as validated.

## Current implementation status

The repository contains an initial Android project scaffold and a launcher screen. This is not yet a verified build and is not an installable APK.

Not yet implemented:
- Quran text, Malay translation, transliteration, and tajwid content.
- Audio catalogue, qari recordings, playback, and offline audio.
- Prayer times and Qibla.
- Official logo image asset integration.
- Gradle wrapper files and verified build pipeline.

Content will only be integrated after source provenance, licence/permission, attribution, and relevant Malaysian compliance requirements have been checked.

## Project documents

- [Mobile-only architecture](docs/ARCHITECTURE.md)

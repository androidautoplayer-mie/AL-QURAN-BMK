# FISABILILLAH — Project Architecture Baseline

## Official identity

- Repository: `AL-QURAN-BMK`
- Project name: `FISABILILLAH`
- Application name: `𝐀𝐋-𝐐𝐔𝐑𝐀𝐍 彡`
- Official visual theme: BLACK MATTE, RED MATTE, WHITE MATTE, GREEN MATTE.
- The owner's supplied official logo is a protected project asset. Do not redraw, crop important elements, recolor, or replace it without the owner's approval.

## Product definition

Build one Android application package (APK) with two coordinated experiences:
1. A complete mobile Quran application.
2. An Android Auto-compatible media experience inside the same APK, focused on Quran audio playback and supported Android Auto media browsing and playback controls.

Android Auto is not screen mirroring. The mobile reading interface must not be represented as a freely projectable car-screen interface. Full reading, settings, prayer-time screens, Qibla, contact, and donation information remain in the mobile experience unless separately supported by an approved platform template.

## Initial mobile scope

- Quran structure: 114 surahs, 30 juz, ayah references, and page navigation.
- Arabic text with Malay translation and transliteration where properly licensed.
- Tajwid color presentation and explanations only when the source and usage rights are verified.
- Search across surah names, ayah references, and licensed translation text.
- Bookmarks and last-reading position.
- Murattal audio, qari selection, playback controls, and optional offline downloads where distribution rights permit.
- Prayer times and Qibla features, with clear location-permission handling and manual-location alternatives where practical.
- Reading display preferences such as font size and theme.
- Contact-owner information and voluntary contribution information; no payment checkout is part of the initial scope.

## Android Auto scope

Use the supported Android for Cars media-app model, based on AndroidX Media3 components such as MediaLibraryService and MediaLibrarySession, with a playback engine such as ExoPlayer where appropriate.

The car experience should provide permitted media browsing and playback: surah/audio catalogue, qari selection where supported, play/pause, next/previous, and track metadata. Do not promise arbitrary Quran page rendering on the vehicle display.

## Content, rights, and compliance gate

Do not bundle Quran text, Malay translation, tafsir, recitation audio, fonts, or artwork until the exact source, licence or written permission, attribution requirements, and applicable Malaysian requirements have been checked and recorded.

JAKIM, KDN, or any other authority must not be described as having approved or certified the app or its content unless documentary evidence for that exact approval is obtained. Treat official guidance as a compliance reference, not automatic approval.

Keep a source/provenance record for every bundled content asset.

## Privacy and permissions

Request only permissions justified by implemented features. Prefer scoped/platform APIs. Avoid advertising identifiers, ad SDKs, ad tracking, billing, broad storage access, and unrelated permissions. Location should be optional where possible, with a manual location alternative for prayer-time calculations. Use media playback foreground-service declarations only as required by the Android version and implemented playback behavior.

## Development sequence

1. Establish a clean Android project and confirm a reproducible baseline build.
2. Record the app identity, package structure, and supported Android versions.
3. Implement the mobile foundation and navigation.
4. Integrate licensed Quran text and translation after rights checks.
5. Add audio playback and offline handling after audio rights checks.
6. Add prayer-time and Qibla features with permission/privacy review.
7. Add Android Auto media integration in the same APK.
8. Test on Android versions and a real compatible head unit, in addition to emulator/Desktop Head Unit testing where suitable.
9. Verify release signing, privacy disclosures, and distribution requirements.

## Change-control rules

- Preserve the official project identity and logo.
- Do not overwrite or delete existing project files without inspecting them first and obtaining approval when the change is destructive.
- Distinguish planned, implemented, built, and tested features in all project notes.
- Do not claim a build or hardware test succeeded unless the result was actually observed.
- Keep secrets, signing keys, passwords, and private tokens out of the repository.

## Current status

This document records the agreed starting architecture only. It does not claim that an Android project, APK, content licence, Android Auto integration, or successful build already exists.

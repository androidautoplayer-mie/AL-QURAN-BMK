# FISABILILLAH — Mobile-Only Architecture

## Official identity

- Repository: `AL-QURAN-BMK`
- Project name: `FISABILILLAH`
- Application name: `𝐀𝐋-𝐐𝐔𝐑𝐀𝐍 彡`
- Official visual theme: BLACK MATTE, RED MATTE, WHITE MATTE, GREEN MATTE.
- The owner's supplied official logo is a protected project asset. Do not redraw, crop important elements, recolor, or replace it without the owner's approval.

## Product definition

Build one Android APK that operates as a standalone mobile Quran application on Android phones.

**Explicit exclusions:** Android Auto, Android for Cars, car display projection, head-unit connection, vehicle media browsing, and any requirement to connect the phone to a car player. Do not add Android Auto or car-specific services, dependencies, permissions, or UI.

The user's functional reference is **Al Quran Melayu** by PT Dalfindo Pustaka Digital, based on the user's supplied reference material. Use it as a guide to the requested feature set and usability only. Do not copy its proprietary source code, Quran content, translation, audio, branding, or artwork without the appropriate rights.

## Mobile feature scope

- Quran structure: 114 surahs, 30 juzuk, ayah references, and page navigation.
- Arabic text with Malay translation and transliteration where properly licensed.
- Tajwid colour presentation and explanations only when the source and usage rights are verified.
- Search across surah names, ayah references, and licensed translation text.
- Bookmarks and last-reading position.
- Murattal audio, qari selection, playback controls, and optional offline downloads where distribution rights permit.
- Ayah details/pop-up, reading themes, font-size controls, and keep-screen-awake option.
- Prayer times and Qibla, with clear location-permission handling and manual-location alternatives where practical.
- Contact-owner information and voluntary contribution information; no payment checkout is part of the initial scope.

## Content, rights, and compliance gate

Do not bundle Quran text, Malay translation, tafsir, recitation audio, fonts, or artwork until the exact source, licence or written permission, attribution requirements, and applicable Malaysian requirements have been checked and recorded.

JAKIM, KDN, or any other authority must not be described as having approved or certified the app or its content unless documentary evidence for that exact approval is obtained. Treat official guidance as a compliance reference, not automatic approval.

Keep a source/provenance record for every bundled content asset.

## Privacy and permissions

Request only permissions justified by implemented phone features. Location should be optional where possible, with a manual location alternative for prayer-time calculations. Avoid advertising identifiers, ad SDKs, ad tracking, billing, broad storage access, and unrelated permissions. Do not add car, Android Auto, or head-unit permissions/services.

## Development sequence

1. Establish a clean Android project and confirm a reproducible baseline build.
2. Record the app identity, package structure, and supported Android versions.
3. Implement the mobile foundation, navigation, and reading interface.
4. Integrate licensed Quran text and translation after rights checks.
5. Add audio playback and offline handling after audio rights checks.
6. Add prayer-time and Qibla features with permission/privacy review.
7. Integrate the official logo and approved visual assets.
8. Test on supported Android phone versions and verify release signing, privacy disclosures, and distribution requirements.

## Change-control rules

- Preserve the official project identity and logo.
- Do not overwrite or delete existing project files without inspecting them first and obtaining approval when the change is destructive.
- Distinguish planned, implemented, built, and tested features in all project notes.
- Do not claim a build or hardware test succeeded unless the result was actually observed.
- Keep secrets, signing keys, passwords, and private tokens out of the repository.

## Current status

This document records the agreed mobile-only product direction. It does not claim that the Quran content, audio, content licences, or a successful APK build already exists.

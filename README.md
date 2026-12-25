# NEON VOID

Dark glass companion app for POCO / Xiaomi HyperOS.

## Download

[![Download APK](https://img.shields.io/badge/Download-NEON--VOID.apk-2ea44f?style=for-the-badge&logo=android)](https://github.com/igorshchyrskyy-hue/neon-void/releases/download/nightly/NEON-VOID.apk)

Install the latest APK from the nightly release. Confirm the version in Settings → About.

## In-app themes (v0.4.0)
- Liquid Glass: charcoal glass surfaces with silver accents.
- Obsidian: deep black surfaces with teal accents.
- Classic Silver: graphite surfaces with bright silver accents.
- Theme choice applies across the app and is saved on the device between launches.

## Current scope
NEON VOID currently previews its own theme styles, clock/calendar layouts, and icon/folder concepts. It does not yet install themes, change icons, or modify the stock HyperOS launcher/system UI. Those require a separately implemented and device-tested HyperOS theme package or supported launcher integration.

## Build and verification
GitHub Actions runs version, UI, code/lint, APK build, packaged manifest verification, and release publishing jobs. APK version metadata is checked inside the built package before the release is updated.

## Installation note
If Android refuses to update an older CI debug APK, uninstall the old NEON VOID build before installing the new one. Debug APKs from different GitHub runners may be signed with different temporary debug keys.
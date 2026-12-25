# NEON VOID

Dark liquid-glass theme companion for POCO / Xiaomi HyperOS.

## Download

[![Download APK](https://img.shields.io/badge/Download-NEON--VOID.apk-2ea44f?style=for-the-badge&logo=android)](https://github.com/igorshchyrskyy-hue/neon-void/releases/download/nightly/NEON-VOID.apk)

The button above downloads the latest verified APK. The release is updated only after version, UI, unit-test, lint, compile, and packaged-version checks pass. Check the release title and version before installing.

## Prototype
- Neutral charcoal glass aesthetic with silver edges; no purple glow.
- Theme selection companion UI.
- Planned 4x4 classic clock and dark calendar widgets.
- Planned glass icon pack and folder-size variants.

## Build
GitHub Actions builds a debug APK on every push to `main` and can be started manually from Actions. Each successful build updates the `nightly` prerelease and stores a versioned workflow artifact for 30 days. The build verifies the version inside the APK itself, not only the Gradle source file.

## HyperOS compatibility note
A regular Android app cannot force the stock HyperOS Launcher to change the rendering of every native folder size. Folder glass styling depends on launcher/theme-engine support. This project can supply theme assets, icon resources, wallpapers, and widgets; deeper launcher changes may require a supported theme package or launcher integration.

## Installation
Download `NEON-VOID.apk` on your Android device, open it, and allow installation from this source if Android asks. This is currently a debug prototype, not yet a complete installable HyperOS theme.

## Version troubleshooting

The APK version is verified from the packaged Android manifest before publishing. If Android refuses to update an older CI debug build because its signing key differs, uninstall the previous NEON VOID build first, then install the newly downloaded APK. Always confirm the app's About screen shows the same version as the GitHub Release title.

# NEON VOID

Dark liquid-glass theme companion for POCO / Xiaomi HyperOS.

## Download

[![Download APK](https://img.shields.io/badge/Download-NEON--VOID.apk-2ea44f?style=for-the-badge&logo=android)](https://github.com/igorshchyrskyy-hue/neon-void/releases/download/nightly/NEON-VOID.apk)

The button above downloads the latest APK produced by GitHub Actions. If the first build has not finished yet, open [Actions](https://github.com/igorshchyrskyy-hue/neon-void/actions) and wait for the build to complete.

## Prototype
- Neutral charcoal glass aesthetic with silver edges; no purple glow.
- Theme selection companion UI.
- Planned 4x4 classic clock and dark calendar widgets.
- Planned glass icon pack and folder-size variants.

## Build
GitHub Actions builds a debug APK on every push to `main` and can be started manually from Actions. Each successful build updates the `nightly` prerelease and stores a workflow artifact for 30 days.

## HyperOS compatibility note
A regular Android app cannot force the stock HyperOS Launcher to change the rendering of every native folder size. Folder glass styling depends on launcher/theme-engine support. This project can supply theme assets, icon resources, wallpapers, and widgets; deeper launcher changes may require a supported theme package or launcher integration.

## Installation
Download `NEON-VOID.apk` on your Android device, open it, and allow installation from this source if Android asks. This is currently a debug prototype, not yet a complete installable HyperOS theme.

# NEON VOID

Dark liquid-glass theme companion for POCO / Xiaomi HyperOS.

## Prototype
- Neutral charcoal glass aesthetic with silver edges; no purple glow.
- Theme selection companion UI.
- Planned 4x4 classic clock and dark calendar widgets.
- Planned glass icon pack and folder-size variants.

## Build
A GitHub Actions workflow builds a debug APK on every push to main and can be started manually from Actions. Download the `neon-void-debug-apk` artifact from a successful run.

## HyperOS compatibility note
A regular Android app cannot force the stock HyperOS Launcher to change the rendering of every native folder size. Folder glass styling depends on launcher/theme-engine support. This project can supply theme assets, icon resources, wallpapers, and widgets; deeper launcher changes may require a supported theme package or launcher integration.

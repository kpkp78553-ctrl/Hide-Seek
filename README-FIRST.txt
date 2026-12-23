KP GROUP OF CODERS - HIDE & SEEK
First Android UI prototype

IMPORTANT:
This first version is a native Android app shell, not yet the complete online multiplayer game.
The create-room screen currently generates a demo code locally on one phone only.
Join-room, Firebase, live GPS, secure roles, map updates, notifications and automatic
10-metre elimination are NOT connected yet. They need to be implemented and tested
before using the app with real players.

BUILD ON YOUR WINDOWS 7 PC:
1. Extract this ZIP.
2. Create/sign in to a GitHub account in your browser.
3. Create a NEW PUBLIC or PRIVATE repository named HideAndSeek.
4. Upload the extracted project files and folders to the repository (keep folder structure).
5. Open the repository's Actions tab.
6. Enable GitHub Actions if asked.
7. Choose "Build Android APK" and click Run workflow, or push files to main.
8. Open the completed workflow run.
9. Download the "HideAndSeek-debug-apk" artifact.
10. Extract the downloaded artifact ZIP to get app-debug.apk.
11. Transfer the APK to your Android phone and install it. You may need to allow
    installation from that file manager/browser.

PROJECT TOOLCHAIN:
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- JDK 17
- Kotlin 2.0.21
- Compose
- compileSdk 35

Windows 7 is only used as a browser client. The GitHub-hosted runner performs compilation.
GitHub may change its service requirements; if Actions cannot be used from the old browser,
use the Android phone or another supported browser/device to manage the repository.

SAFETY:
Test only in a safe, permitted outdoor area with adult supervision. Do not play near roads,
railways, water, construction sites or other hazards. GPS is approximate and must not be
treated as a precise physical safety boundary.

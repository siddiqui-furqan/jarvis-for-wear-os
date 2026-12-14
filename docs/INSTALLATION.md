# Installation Guide — J.A.R.V.I.S. for Wear OS

This guide explains how to install **J.A.R.V.I.S.** (`com.jarvis.wear`) on a compatible Wear OS 3.0+ smartwatch, such as the **Samsung Galaxy Watch 4 (SM-R860)**.

> **Current Release Availability**: **No public GitHub Release or signed release APK has been published yet.** Until the first signed release is published on the [GitHub Releases](https://github.com/siddiqui-furqan/jarvis-for-wear-os/releases) page, you can install the app by building from source (Method B) or by downloading the CI debug APK artifact from a passing [GitHub Actions](https://github.com/siddiqui-furqan/jarvis-for-wear-os/actions) run (for testing only).

---

## Method A — Installing from a GitHub Release APK (For Watch Users)

Once a public release is published on [GitHub Releases](https://github.com/siddiqui-furqan/jarvis-for-wear-os/releases):

1. **Download the APK on your computer**:
   - Open the latest release on GitHub and download `jarvis-wearos-v<version>-release.apk` (and optionally its `.sha256` checksum file).
2. **Install Android Platform Tools (`adb`) on your computer**:
   - Download the official [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) ZIP for Windows, macOS, or Linux and extract it.
3. **Enable Wireless Debugging on your Galaxy Watch 4**:
   - On the watch, open **Settings → About watch → Software info**.
   - Tap **Software version** 7 times until *"Developer mode turned on"* appears.
   - Return to **Settings → Developer options**.
   - Enable **ADB debugging** and **Wireless debugging**.
   - Tap **Wireless debugging** (make sure the watch and your computer are on the **same Wi-Fi network**).
4. **Pair and connect your watch over Wi-Fi**:
   - On the watch, tap **Pair new device** to see the **Wi-Fi pairing code** and **IP address & port** (e.g., `192.168.1.42:37123`).
   - On your computer (inside the extracted `platform-tools` folder), run:
     ```powershell
     adb pair <WATCH_IP>:<PAIRING_PORT>
     # Enter the 6-digit pairing code shown on the watch
     ```
   - Next, check the main **IP address & port** on the Wireless debugging screen (the connection port is different from the pairing port) and run:
     ```powershell
     adb connect <WATCH_IP>:<CONNECTION_PORT>
     adb devices
     ```
   - Confirm your watch appears as `device` (not `unauthorized` or `offline`).
5. **Install the APK**:
   ```powershell
   adb install -r path\to\jarvis-wearos-v<version>-release.apk
   ```
6. **Verify & Launch**:
   - Open the app drawer on your watch and tap **J.A.R.V.I.S.**
   - Or launch it from `adb`:
     ```powershell
     adb shell monkey -p com.jarvis.wear -c android.intent.category.LAUNCHER 1
     ```
7. **Updating or Uninstalling**:
   - **Update**: Run `adb install -r <new-apk-path>` to preserve your encrypted settings and conversation history.
   - **Uninstall**: Long-press **J.A.R.V.I.S.** in the watch app drawer → **Uninstall**, or run:
     ```powershell
     adb uninstall com.jarvis.wear
     ```
   - *(Note: Debug builds use application ID `com.jarvis.wear.debug` and can coexist with release builds `com.jarvis.wear`.)*

---

## Method B — Building & Installing from Source (For Developers)

### Prerequisites
- **JDK 17** (Eclipse Temurin or JetBrains Runtime 17)
- **Android SDK** (`compileSdk = 35`, `targetSdk = 34`, `minSdk = 30`)
- **Android Studio** Ladybug (`2024.2.1`) or newer *(optional if building from CLI)*

### Windows PowerShell Commands

1. **Clone the repository**:
   ```powershell
   git clone https://github.com/siddiqui-furqan/jarvis-for-wear-os.git
   cd jarvis-for-wear-os\jarvis-wearos-android
   ```
2. **Run unit tests, lint, and build the debug APK**:
   ```powershell
   .\gradlew.bat clean testDebugUnitTest assembleDebug lintDebug
   ```
   The debug APK is written to:
   `jarvis-wearos-android\app\build\outputs\apk\debug\app-debug.apk`
3. **Connect your watch via Wireless ADB** (same pairing/connect steps as Method A, using `adb` from `%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe`).
4. **Install and launch the debug build**:
   ```powershell
   adb install -r app\build\outputs\apk\debug\app-debug.apk
   adb shell monkey -p com.jarvis.wear.debug -c android.intent.category.LAUNCHER 1
   ```

### macOS / Linux Commands
```bash
cd jarvis-for-wear-os/jarvis-wearos-android
chmod +x ./gradlew
./gradlew clean testDebugUnitTest assembleDebug lintDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

---

## Common Connection & Installation Errors

| Error | Cause | Fix |
| :--- | :--- | :--- |
| `adb: device unauthorized` | Watch has not trusted this computer | Check the watch screen and tap **Always allow from this computer**. |
| `failed to connect to <IP>:<PORT>` | Wrong port (pairing vs connection port) or different Wi-Fi | Use the **IP & port shown on the main Wireless debugging screen**, not the pairing dialog port. Ensure both devices are on the same Wi-Fi (disable VPNs). |
| `INSTALL_FAILED_UPDATE_INCOMPATIBLE` | Existing app signed with a different key (or debug vs release) | Uninstall the previous build (`adb uninstall com.jarvis.wear` or `com.jarvis.wear.debug`) before installing. |
| `SDK location not found` | `ANDROID_HOME` not set and no `local.properties` | Set `$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"` or create `jarvis-wearos-android/local.properties` with `sdk.dir=...`. |

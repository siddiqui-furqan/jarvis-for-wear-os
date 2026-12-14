<p align="center">
  <img src="./docs/assets/jarvis-wearos-banner.jpg" alt="J.A.R.V.I.S. for Wear OS Banner" width="100%" />
</p>

<p align="center">
  <img src="./docs/assets/jarvis-wearos-logo.jpg" alt="J.A.R.V.I.S. for Wear OS Logo" width="88" />
</p>

# J.A.R.V.I.S. for Wear OS

**A standalone AI personal assistant built natively for Wear OS smartwatches.**

[![Android Wear OS CI](https://github.com/siddiqui-furqan/jarvis-for-wear-os/actions/workflows/android-ci.yml/badge.svg)](https://github.com/siddiqui-furqan/jarvis-for-wear-os/actions/workflows/android-ci.yml)
[![Live Watch Simulator](https://img.shields.io/badge/Live%20Watch%20Simulator-Try%20in%20Browser-00E5FF?style=flat-square)](https://siddiqui-furqan.github.io/jarvis-for-wear-os/)
![Platform: Wear OS 3.0+](https://img.shields.io/badge/Wear%20OS-3.0%2B-00E5FF?style=flat-square)
![Target: Galaxy Watch 4](https://img.shields.io/badge/Tested%20On-Galaxy%20Watch%204%20(SM--R860)-05080D?style=flat-square)
![License: Apache-2.0](https://img.shields.io/badge/License-Apache--2.0-blue?style=flat-square)

---

## Live Watch Simulator

> **Try J.A.R.V.I.S. right in your browser — no watch or API key required:**  
> [**Launch the Interactive Galaxy Watch 4 Simulator**](https://siddiqui-furqan.github.io/jarvis-for-wear-os/)

Explore the circular Galaxy Watch 4 bezel, tap the animated **Arc Reactor** to cycle through listening, processing, and speaking states, switch between all four reactor designs, test rotary bezel scrolling, and browse the **Dialogue** and **System Matrix** screens. *(The web simulator runs locally in your browser with simulated AI responses and telemetry; it does not access native Wear OS sensors, Bluetooth, or external AI keys.)*

---

## Overview

**J.A.R.V.I.S. for Wear OS** brings a futuristic, voice-first AI assistant directly to your wrist—with no companion phone app required.

Designed for round Wear OS displays, it places an interactive, animated **Arc Reactor** at the center of the watch face. Tap the core to speak, watch it transition smoothly through listening, thinking, and speaking states, and read optional two-line response captions right on the Home screen—or switch to the full Dialogue view and 6-node System Matrix when you want deeper control.

---

## Key Features

- **In-Place Voice Interaction**  
  Tap the central Arc Reactor to ask a question or issue a command. The entire interaction—listening, processing, and spoken playback—happens directly on the Home screen with optional two-line captions. Tap again while speaking to mute immediately.

- **Animated Arc Reactor & Always-On Display**  
  Choose from four distinct reactor designs (**Mark I**, **Mark II**, **Mark III**, and **Mark L Nano**) with reactive visual states for idle, listening, processing, speaking, offline, and error conditions, plus a low-power wireframe Always-On Display (AOD) mode.

- **Bring Your Own AI Provider (BYOK)**  
  Connect directly from your watch using your own API key:
  - **Google Gemini** (with live model discovery and manual model selection)
  - **OpenAI** (including standard chat models and reasoning models)
  - **Custom OpenAI-Compatible Endpoints** (OpenRouter, Groq, DeepSeek, Mistral, Together, or self-hosted HTTPS gateways)

- **British Male Voice Tuning**  
  Automatically prioritizes British English (`en-GB`) male voices on Google Speech Services and Samsung TTS, with adjustable speech speed, pitch, and optional OpenAI Neural Cloud TTS (`onyx`).

- **On-Watch Device Controls**  
  Ask for your battery level, charging status, or device diagnostics; set timers and alarms; launch installed watch apps; toggle the high-luminance AMOLED Screen Torch; enable Do Not Disturb (with confirmation); or jump straight to Wi-Fi and Bluetooth settings.

- **Rotary Bezel & Persistent Memory**  
  Scroll smoothly through conversation history and settings using your watch's physical or touch rotating bezel with subtle haptic feedback, backed by local on-watch conversation memory and adaptive quick suggestions.

---

## Supported Hardware & Software

| Requirement | Details |
| :--- | :--- |
| **Tested Watch** | Samsung Galaxy Watch 4 (`SM-R860`, 40mm Bluetooth, `396 × 396 px`) |
| **Minimum OS** | Wear OS 3.0+ (Android 11 / API 30+) |
| **Target OS** | Wear OS 4 (Android 14 / API 34) |
| **Standalone Support** | Runs independently on the watch without a companion phone app |

The circular interface scales across round Wear OS displays from `320 × 320` to `480 × 480`. Physical hardware testing has been conducted on the Samsung Galaxy Watch 4 (`SM-R860`).

---

## Getting Started

### Installing on Your Watch
Step-by-step instructions for installing the app onto a Wear OS watch over Wireless ADB—including enabling Developer Options and pairing your watch—are available in the [**Installation Guide**](./docs/INSTALLATION.md).

### Configuring an AI Provider on the Watch
1. Tap the **Settings** (gear) icon in the bottom-right corner of the Home screen to open the **System Matrix**.
2. Select **`AI LINK`**.
3. Pick **`GEMINI`**, **`OPENAI`**, or **`CUSTOM`**.
4. *(Custom only)* Enter your `https://` Base URL.
5. Enter your API key and tap **`SAVE`**.
6. Choose a model (or tap **`↻ FETCH API`** / **`↻ REFRESH`** / **`↻ DISCOVER`**) and tap **`TEST`** to verify your connection.
7. Tap **`SAVE CONFIG`** at the bottom of the screen.

For voice, persona, and memory options, see the [**Configuration Guide**](./docs/CONFIGURATION.md).

---

## Permissions & Privacy

- **Microphone (`RECORD_AUDIO`)**: Used only when you tap to speak a voice command.
- **Network (`INTERNET`, `ACCESS_NETWORK_STATE`, `ACCESS_WIFI_STATE`)**: Used to send your prompts directly over HTTPS to your chosen AI provider and detect offline status.
- **Watch Controls (`SET_ALARM`, `ACCESS_NOTIFICATION_POLICY`, `VIBRATE`, `BLUETOOTH`, `BLUETOOTH_CONNECT`, `WAKE_LOCK`, `FLASHLIGHT`)**: Used for timers, alarms, Do Not Disturb confirmation, haptic feedback, and watch status queries.
- **Credential Storage**: API keys are stored locally using Android Keystore-backed `EncryptedSharedPreferences` and are excluded from cloud backups and device transfers.

Read [**SECURITY.md**](./SECURITY.md) for the complete security model and vulnerability reporting instructions.

---

## For Developers & Contributors

The native Wear OS Android project lives in [`jarvis-wearos-android/`](./jarvis-wearos-android/). An optional browser-based circular layout simulator is also included at the repository root (`src/`, `server.ts`) for rapid UI prototyping.

### Prerequisites
- **JDK 17**
- **Android SDK** (Platform 35, Build Tools)
- **Android Studio** Ladybug (`2024.2.1`) or newer *(recommended)*

### Build & Test
```powershell
git clone https://github.com/siddiqui-furqan/jarvis-for-wear-os.git
cd jarvis-for-wear-os\jarvis-wearos-android

# Run unit tests, Android Lint, and build the debug APK
.\gradlew.bat clean testDebugUnitTest assembleDebug lintDebug
```

- **Debug APK Output**: `jarvis-wearos-android/app/build/outputs/apk/debug/app-debug.apk`
- **Documentation**:
  - [**Installation Guide**](./docs/INSTALLATION.md)
  - [**Architecture Overview**](./docs/ARCHITECTURE.md)
  - [**Build Guide**](./docs/BUILDING.md)
  - [**Configuration Guide**](./docs/CONFIGURATION.md)
  - [**Release & Signing Guide**](./docs/RELEASE_GUIDE.md)
  - [**Troubleshooting**](./docs/TROUBLESHOOTING.md)

---

## Known Limitations

- **API Key & Connectivity**: AI responses require your own API key and an active Wi-Fi or Bluetooth-tethered internet connection on the watch.
- **Tap-to-Speak**: Always-on background hotword detection is intentionally omitted to preserve smartwatch battery life.
- **Local Conversation Storage**: Conversation history is stored in the app's private sandbox database (excluded from cloud backups, but not additionally encrypted with SQLCipher).
- **Hardware Coverage**: Physically verified on the Samsung Galaxy Watch 4 (`SM-R860`); other round Wear OS 3.0+ watches are supported by responsive layout scaling.

---

## Roadmap

- Wear OS **Tile** for one-swipe launch from the watch carousel
- Wear OS **Watch Face Complication** data source
- Optional **SQLCipher** encryption for local conversation history

---

## Contributing, License & Notices

- **Contributing**: Contributions are welcome. Please read [**CONTRIBUTING.md**](./CONTRIBUTING.md) and our [**Code of Conduct**](./CODE_OF_CONDUCT.md).
- **License**: Released under the [**Apache License, Version 2.0**](./LICENSE).
- **Third-Party Notices & Disclaimer**: *J.A.R.V.I.S. for Wear OS* is an independent open-source project and is not affiliated with, endorsed by, or sponsored by Marvel Characters, Inc., Marvel Studios, The Walt Disney Company, Samsung Electronics, Google LLC, or OpenAI. See [**THIRD_PARTY_NOTICES.md**](./THIRD_PARTY_NOTICES.md) for full dependency attributions and trademark notices.

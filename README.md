<p align="center">
  <img src="./docs/assets/jarvis-wearos-banner.jpg" alt="J.A.R.V.I.S. for Wear OS Banner" width="100%" />
</p>

<p align="center">
  <img src="./docs/assets/jarvis-wearos-logo.jpg" alt="J.A.R.V.I.S. for Wear OS Logo" width="88" />
</p>

# J.A.R.V.I.S. for Wear OS

**An independent, standalone native Kotlin & Jetpack Compose AI assistant built for Wear OS smartwatches.**

[![Android Wear OS CI](https://github.com/siddiqui-furqan/jarvis-for-wear-os/actions/workflows/android-ci.yml/badge.svg)](https://github.com/siddiqui-furqan/jarvis-for-wear-os/actions/workflows/android-ci.yml)
![Platform: Wear OS 3.0+](https://img.shields.io/badge/Wear%20OS-3.0%2B%20(minSdk%2030)-00E5FF?style=flat-square)
![Target: Galaxy Watch 4 SM-R860](https://img.shields.io/badge/Target-Galaxy%20Watch%204%20(SM--R860)-05080D?style=flat-square)
![License: Apache-2.0](https://img.shields.io/badge/License-Apache--2.0-blue?style=flat-square)
![Release Status: Source & CI Verified](https://img.shields.io/badge/Release-No%20Public%20APK%20Yet-orange?style=flat-square)

---

## 1. What Is J.A.R.V.I.S. for Wear OS?

**J.A.R.V.I.S. for Wear OS** (`com.jarvis.wear`) is a standalone smartwatch app written in **Kotlin** and **Jetpack Compose for Wear OS**. Designed around the **Samsung Galaxy Watch 4 (`SM-R860`, 40mm, `396 × 396 px`)**, it runs directly on your wrist without requiring a companion phone app.

Instead of pushing you into a chat list for every question, tapping the central **Arc Reactor** runs the full voice loop (`IDLE → LISTENING → PROCESSING → SPEAKING → IDLE`) right on the Home screen, with optional two-line response captions, British Male Text-to-Speech selection, rotary bezel scrolling, hardware-backed API key storage, and native watch controls.

> **Repo Contents**: The primary product is the native Wear OS app in [`jarvis-wearos-android/`](./jarvis-wearos-android/). The root [`src/`](./src/) and [`server.ts`](./server.ts) files are an optional browser-based layout simulator and verification suite for developers.

---

## 2. Screenshots (Genuine Watch Captures)

> **Pending Hardware Captures**: No Galaxy Watch 4 was connected via ADB during the V6 release-prep pass, so **real watch screenshots have not been captured yet**. No synthetic mockups or browser renders are used as watch screenshots.

Once captured from a physical watch via `adb exec-out screencap -p`, authentic screenshots will be added to [`screenshots/`](./screenshots/README.md):
- `01-home-idle.png` — Home Screen (`IDLE` Arc Reactor, telemetry bar, orbital dock)
- `02-home-speaking-caption.png` — Home Screen (`SPEAKING` with 2-line caption)
- `03-dialogue-stream.png` — Dialogue Screen (conversation log, replay, typed input)
- `04-system-matrix-hub.png` — 6-node Radial System Matrix (`AI LINK`, `REACTOR`, `VOICE`, `PERSONA`, `MEMORY`, `ABOUT`)
- `05-ai-link-config.png` — `AI LINK` provider & Keystore configuration
- `06-reactor-themes.png` — `REACTOR` theme selector
- `07-about-screen.png` — `ABOUT` build & attribution screen

---

## 3. Verified Native Features

- **In-Place Home-Screen Voice Loop (`HomeScreen.kt`, `JarvisViewModel.kt`)**:
  - Tap the Arc Reactor or bottom mic button to speak; stay on the Home screen through listening, AI processing, and spoken playback. Tap the reactor while speaking to stop playback.
  - Reserved `28dp` caption slot (`Home Screen Captions`, enabled by default) displays spoken replies without shifting the reactor.
- **4 Arc Reactor Designs & Always-On Display (`ArcReactorCanvas.kt`)**:
  - Themes: `Mark I (Classic)`, `Mark II (Triangular)`, `Mark III (Segmented)`, and `Mark LXXXV (Nanotech)`.
  - 6 operational states (`IDLE`, `LISTENING`, `PROCESSING`, `SPEAKING`, `DISCONNECTED`, `ERROR`) plus low-power wireframe **Ambient Mode (AOD)** via `AmbientLifecycleObserver`.
- **Bring-Your-Own-Key (BYOK) AI Providers (`AiProvider.kt`)**:
  - **Google Gemini**: Live model discovery (`GET /v1beta/models` via `x-goog-api-key` header) + manual Model ID entry (default `gemini-2.5-flash`).
  - **OpenAI**: Built-in list (`gpt-4o-mini`, `gpt-4o`, `gpt-4.1-mini`, `gpt-4.1`, `o3-mini`), live `/v1/models` refresh, and automatic `developer` role + `max_completion_tokens` routing for `o1`/`o3`/`o4`/`gpt-5`.
  - **Custom (OpenAI-Compatible)**: Any `https://` Base URL, Model ID, and API Key (OpenRouter, Groq, DeepSeek, Mistral, Together, or HTTPS self-hosted gateways).
- **Voice Input & British Male TTS (`SpeechRecognitionManager.kt`, `TextToSpeechManager.kt`)**:
  - Uses Android `SpeechRecognizer` with partial transcript streaming.
  - Scores `en-GB` male voices on Google Speech Services and Samsung TTS above female voices, applies automatic lower-resonance pitch tuning (`0.84x–0.90x`) if only neutral/female offline voices exist, and supports optional **OpenAI Neural Cloud TTS** (`onyx`).
- **On-Watch Device Controls (`DeviceControlManager.kt`)**:
  - Battery percentage/charging/temperature readout, device storage/status diagnostics, timers (`SET_TIMER`), alarms (`SET_ALARM`), high-luminance **AMOLED Screen Torch** overlay, **Do Not Disturb** toggle (with confirmation), installed app launching, and Bluetooth/Wi-Fi settings panel handoffs.
- **Dialogue Stream, Memory & Rotary Bezel (`DialogueScreen.kt`, `SystemMatrixScreen.kt`)**:
  - Persistent Room SQLite history (`ConversationDatabase`) with a 6-turn context window, silent typed-message composer, adaptive quick suggestions, rate-limited haptics, and custom `SOURCE_ROTARY_ENCODER` bezel scrolling.

---

## 4. Hardware & Software Compatibility

| Requirement | Details |
| :--- | :--- |
| **Tested Reference Device** | Samsung Galaxy Watch 4 (`SM-R860`), 40mm Bluetooth, `396 × 396 px` (`198 × 198 dp @ 2.0x`) |
| **Minimum Wear OS / Android** | Wear OS 3.0+ (Android 11, `minSdk = 30`) |
| **Target / Compile SDK** | `targetSdk = 34` • `compileSdk = 35` |
| **Responsive Display Support** | Scaled mathematically via `CircularResponsiveSpec` across `320×320` to `480×480` round screens *(physically tested on `SM-R860`; other watch sizes verified via unit tests and simulator only)* |
| **Standalone Mode** | `com.google.android.wearable.standalone = true` (no phone companion app required) |

---

## 5. Prerequisites

- **For Watch Users**: A Wear OS 3.0+ smartwatch on the same Wi-Fi network as a computer, an API key from [Google AI Studio](https://aistudio.google.com/) (Gemini), [OpenAI](https://platform.openai.com/), or an OpenAI-compatible provider, and Android Platform Tools (`adb`).
- **For Developers**: **JDK 17** (Temurin), **Android SDK** (Platform 35), and optionally **Android Studio Ladybug (2024.2.1)+** and **Node.js 20+** (only for the optional browser simulator).

---

## 6. Installation Guide (For Watch Users)

> **Current Availability**: No public GitHub Release APK has been published yet. Until a signed release is posted on [GitHub Releases](https://github.com/siddiqui-furqan/jarvis-for-wear-os/releases), you can install by building from source (Section 7) or downloading the CI debug artifact from [GitHub Actions](https://github.com/siddiqui-furqan/jarvis-for-wear-os/actions) for testing.

Full step-by-step instructions—including enabling **Developer options**, **Wireless debugging**, `adb pair`, `adb connect`, updating, and uninstalling—are in [**docs/INSTALLATION.md**](./docs/INSTALLATION.md).

---

## 7. Developer Setup & Build Instructions

```powershell
git clone https://github.com/siddiqui-furqan/jarvis-for-wear-os.git
cd jarvis-for-wear-os\jarvis-wearos-android

# Run unit tests, Android Lint, and build the debug APK
.\gradlew.bat clean testDebugUnitTest assembleDebug lintDebug
```

- **Debug APK Output**: `jarvis-wearos-android\app\build\outputs\apk\debug\app-debug.apk` (`com.jarvis.wear.debug`)
- **Install via ADB**:
  ```powershell
  adb install -r app\build\outputs\apk\debug\app-debug.apk
  ```
- **Optional Browser Simulator**:
  ```powershell
  cd ..
  npm install --legacy-peer-deps
  npx tsx --test src/services/ai/androidProjectVerification.test.ts src/services/ai/personality.test.ts src/utils/wearOsAudit.test.ts
  npm run lint && npm run build
  ```

For release signing (`keystore.properties` / `JARVIS_KEYSTORE_*` env vars) and publishing steps, see [**docs/RELEASE_GUIDE.md**](./docs/RELEASE_GUIDE.md).

---

## 8. AI Provider & API Key Configuration (On-Watch)

1. On the Home screen, tap the **Matrix** (gear) button in the bottom-right dock.
2. Tap **`AI LINK`**.
3. Choose **`GEMINI`**, **`OPENAI`**, or **`CUSTOM`**.
4. *(Custom only)* Enter your `https://` **Base URL** (e.g., `https://openrouter.ai/api/v1`).
5. Tap the **API Key** field and enter your key (or type it from your computer while focused: `adb shell input text "YOUR_KEY"`), then tap **`SAVE`**.
6. Select a model or enter a **Manual Model ID** (for Gemini, tap **`↻ FETCH API`** to load live models; for OpenAI, tap **`↻ REFRESH`**; for Custom, tap **`↻ DISCOVER`**).
7. Tap **`TEST`** to verify live connectivity, then tap **`SAVE CONFIG`** at the bottom.

See [**docs/CONFIGURATION.md**](./docs/CONFIGURATION.md) for all voice, persona, and memory settings.

---

## 9. Permissions & Privacy

| Permission | Why It Is Needed |
| :--- | :--- |
| `RECORD_AUDIO` | Captures voice commands when you tap the Arc Reactor or mic button. |
| `INTERNET`, `ACCESS_NETWORK_STATE`, `ACCESS_WIFI_STATE` | Sends prompts to your chosen AI provider and detects offline state. |
| `VIBRATE` | Subtle haptic feedback for taps and rotary bezel ticks. |
| `SET_ALARM` | Creates watch timers and alarms on voice command. |
| `ACCESS_NOTIFICATION_POLICY` | Toggles Do Not Disturb (only after explicit confirmation). |
| `BLUETOOTH`, `BLUETOOTH_CONNECT`, `WAKE_LOCK`, `FLASHLIGHT` | Device status telemetry and settings handoffs. |

- **Key Storage**: API keys are stored in `EncryptedSharedPreferences` (`AES256_SIV` / `AES256_GCM`) backed by Android Keystore. If Keystore initialization fails twice, keys are held only in volatile RAM (`ConcurrentHashMap`) and are never written in plaintext to disk.
- **Backups Disabled**: `android:allowBackup="false"`, `backup_rules.xml`, and `data_extraction_rules.xml` exclude shared preferences and databases from cloud backups and device transfers.
- See [**SECURITY.md**](./SECURITY.md) for full details and honest limitations.

---

## 10. Troubleshooting & FAQ

- **Voice recognition says permission denied**: Grant **Microphone** permission in **Watch Settings → Apps → Permissions → J.A.R.V.I.S.**
- **Watch speaks in a female voice**: Install **Speech Services by Google** UK English male voice data on the watch, or enable **Neural Cloud TTS (OpenAI)** in `System Matrix → VOICE`.
- **Typing an API key on a tiny screen is hard**: Focus the API key field on the watch and run `adb shell input text "YOUR_API_KEY"` over Wireless ADB.
- **More help**: See [**docs/TROUBLESHOOTING.md**](./docs/TROUBLESHOOTING.md).

**FAQ**
- *Does this need a companion phone app?* No. It runs standalone on Wear OS 3.0+.
- *Are my API keys sent anywhere other than my chosen AI provider?* No. Requests go directly over HTTPS from your watch to Google Gemini, OpenAI, or your configured Custom HTTPS endpoint.
- *Is there a prebuilt APK on GitHub Releases?* Not yet—see [**docs/INSTALLATION.md**](./docs/INSTALLATION.md) and [**docs/RELEASE_GUIDE.md**](./docs/RELEASE_GUIDE.md).

---

## 11. Current Limitations & Known Issues

- **No physical watch screenshots yet** in `screenshots/` (awaiting ADB capture from `SM-R860`).
- **Room SQLite history (`jarvis_wear_dialogue.db`) is unencrypted** inside the private app sandbox (protected by Android OS sandboxing and backup exclusions, not SQLCipher).
- **No signed public release APK yet**: `release` builds require a private keystore (`keystore.properties` or `JARVIS_KEYSTORE_*` env vars); without one, `assembleRelease` falls back to debug signing for local smoke builds only.
- **Non-`SM-R860` watch sizes** are verified via unit tests and the browser simulator, not physical hardware.

---

## 12. Roadmap (Planned — Not Yet Implemented)

- [ ] Capture and publish genuine Galaxy Watch 4 (`SM-R860`) hardware screenshots
- [ ] Publish first signed GitHub Release (`v6.0.0`) with SHA-256 checksums
- [ ] Optional Wear OS Tile (`TileService`) for one-swipe reactor launch
- [ ] Optional Watch Face Complication data source
- [ ] Optional SQLCipher encryption for local Room conversation history

---

## 13. Contributing, License & Disclaimers

- **Contributing**: See [**CONTRIBUTING.md**](./CONTRIBUTING.md) and [**CODE_OF_CONDUCT.md**](./CODE_OF_CONDUCT.md).
- **Security Reporting**: See [**SECURITY.md**](./SECURITY.md).
- **License**: [**Apache License, Version 2.0**](./LICENSE) — Created by **Furqan Siddiqui** ([`@siddiqui-furqan`](https://github.com/siddiqui-furqan)).
- **Non-Affiliation & Trademark Notice**: *J.A.R.V.I.S. for Wear OS* is an independent open-source project. It is not affiliated with, endorsed by, or sponsored by Marvel Characters, Inc., Marvel Studios, The Walt Disney Company, Samsung Electronics, Google LLC, or OpenAI. See [**THIRD_PARTY_NOTICES.md**](./THIRD_PARTY_NOTICES.md).

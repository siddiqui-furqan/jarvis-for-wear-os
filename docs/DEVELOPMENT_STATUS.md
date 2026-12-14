# Platform Scope & Feature Status

This document summarizes the Wear OS platform scope of **J.A.R.V.I.S. for Wear OS** (`V6`) and lists platform integrations that are intentionally omitted or planned for future versions.

---

## 1. Current Platform Scope

| Area | Scope & Verification |
| :--- | :--- |
| **Target Hardware** | Physically tested on **Samsung Galaxy Watch 4 (`SM-R860`, 40mm Bluetooth, `396 × 396 px`)**. |
| **Responsive Display Support** | `CircularResponsiveSpec` scales layouts across round Wear OS displays from `320×320` to `480×480`, verified via JUnit 4 unit tests and the browser layout simulator. |
| **Automated Verification** | Covered by JUnit 4 unit tests (`JarvisUnitTests.kt`), Android Lint (`lintDebug`), and debug APK assembly (`assembleDebug`) in GitHub Actions CI. |

---

## 2. Out-of-Scope & Planned Wear OS Features

The following Wear OS capabilities are **not** included in the current release:

1. **Always-Listening Hotword Detection ("Hey JARVIS")**  
   Voice interaction is initiated by tapping the central Arc Reactor or microphone button. Continuous background hotword listening is omitted to preserve smartwatch battery life.
2. **Watch Face & Complication Services**  
   J.A.R.V.I.S. runs as a standalone Wear OS app with `AmbientLifecycleObserver` support while foregrounded, rather than a system watch face or complication provider.
3. **Wear OS Tile (`TileService`)**  
   A quick-launch Wear OS Tile is planned for a future release.
4. **Companion Phone Sync**  
   Because the app is standalone (`com.google.android.wearable.standalone = true`), all settings and API keys are configured directly on the watch.
5. **Encrypted Local Conversation Database**  
   API keys are encrypted via Android Keystore (`EncryptedSharedPreferences`), while local Room conversation history relies on Android OS app sandboxing and backup exclusions rather than SQLCipher.

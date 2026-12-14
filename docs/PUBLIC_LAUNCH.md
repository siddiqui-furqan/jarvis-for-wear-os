# Public Launch & Community Kit — J.A.R.V.I.S. for Wear OS

This document contains ready-to-use descriptions, social announcements, screenshot captions, community submission targets, and trademark/branding guidance for launching **`jarvis-for-wear-os`** as an independent open-source project.

> **Do Not Auto-Publish**: Review and personalize these drafts before posting. Never imply official endorsement or affiliation with Marvel, Disney, Samsung, Google, or OpenAI.

---

## 1. Project Descriptions & Pitch

### Short Project Description (1-Liner)
An independent, standalone native Kotlin & Jetpack Compose AI assistant for Wear OS smartwatches, featuring an animated Arc Reactor interface, BYOK AI providers, and on-watch voice controls.

### GitHub Repository "About" / Social Preview Description (≤ 160 chars)
Standalone native Kotlin & Jetpack Compose AI assistant for Wear OS with an animated Arc Reactor HUD, BYOK Gemini/OpenAI/Custom support, and voice controls.

### Long Project Description
**J.A.R.V.I.S. for Wear OS** (`com.jarvis.wear`) is an independent, open-source, standalone Wear OS application written in Kotlin and Jetpack Compose for Wear OS. Engineered around the **Samsung Galaxy Watch 4 (SM-R860, 40mm, 396 × 396 px)** and mathematically scaled across round Wear OS displays (`320×320` to `480×480`), it puts an interactive, state-driven **Arc Reactor** at the center of the wrist.

Instead of forcing users into a chat thread for every query, the assistant runs its entire voice loop (`IDLE → LISTENING → PROCESSING → SPEAKING → IDLE`) directly on the Home screen with optional two-line response captions, British Male TTS voice selection, rotary bezel scrolling, hardware-backed Android Keystore API key storage (`EncryptedSharedPreferences`), and deterministic Wear OS device controls.

### 30-Second Elevator Pitch
"Most smartwatch AI apps are either companion-phone wrappers or cramped chat lists. **J.A.R.V.I.S. for Wear OS** is a standalone native Kotlin & Compose app built specifically for round Wear OS watches like the Galaxy Watch 4—with an animated Arc Reactor that handles the full voice loop on the Home screen, Bring-Your-Own-Key support for Gemini, OpenAI, and custom endpoints, and Android Keystore encryption for credentials."

---

## 2. Feature Highlights

- **In-Place Arc Reactor Voice Loop**: Tap the core to speak and stay on the Home screen from listening through spoken playback, with an optional 2-line caption slot.
- **4 Reactor Designs & AOD Mode**: Mark I, Mark II, Mark III, and Mark LXXXV (Nanotech) Canvas themes, 6 operational states, and low-power wireframe Always-On Display support.
- **Bring-Your-Own-Key (BYOK) AI**: Google Gemini (live Model Discovery API), OpenAI (including `o1`/`o3`/`o4` reasoning models), and any `https://` OpenAI-compatible endpoint (OpenRouter, Groq, DeepSeek, etc.).
- **Hardware-Backed Keystore Vault**: `EncryptedSharedPreferences` (`AES256_SIV` / `AES256_GCM`) with fail-closed volatile RAM fallback—never writes plaintext keys to flash.
- **British Male TTS Calibration**: Scores `en-GB` male voices on Google/Samsung TTS over default female voices, with optional OpenAI Neural Cloud TTS (`onyx`).
- **Native Watch Controls & Rotary Bezel**: Battery/diagnostics, timers, alarms, AMOLED Screen Torch, DND toggle with confirmation, app launching, and custom `SOURCE_ROTARY_ENCODER` bezel scrolling.

---

## 3. Social Media Launch Announcements

### X / Twitter Post
```text
I built J.A.R.V.I.S. for Wear OS — an independent, open-source standalone AI assistant in native Kotlin & Jetpack Compose for round smartwatches (tested on Galaxy Watch 4).

• Animated Arc Reactor HUD (4 themes + AOD)
• BYOK Gemini, OpenAI & OpenAI-compatible APIs
• Android Keystore encrypted keys
• Rotary bezel + on-watch device controls

Repo: https://github.com/siddiqui-furqan/jarvis-for-wear-os
#WearOS #AndroidDev #JetpackCompose #Kotlin #OpenSource
```

### LinkedIn Announcement
```text
Excited to share J.A.R.V.I.S. for Wear OS — an independent open-source project I built in native Kotlin and Jetpack Compose for Wear OS.

Designed around the 396×396 circular display of the Samsung Galaxy Watch 4 (SM-R860), the goal was to build a truly standalone smartwatch assistant rather than a phone-tethered wrapper:

• State-driven Arc Reactor Canvas HUD with 4 themes, 6 operational states, and low-power Always-On Display (AOD) support
• Bring-Your-Own-Key (BYOK) architecture supporting Google Gemini (with live Model Discovery), OpenAI (including reasoning models), and custom HTTPS OpenAI-compatible endpoints
• Hardware-backed credential storage via Android Keystore / EncryptedSharedPreferences with a fail-closed in-memory fallback
• Custom rotary bezel event dispatcher, British Male TTS voice scoring, Room SQLite conversation memory, and deterministic watch device controls

Source code, architecture docs, and build instructions are available on GitHub:
https://github.com/siddiqui-furqan/jarvis-for-wear-os

Feedback from fellow Android, Kotlin, and Wear OS developers is very welcome!

#AndroidDevelopment #WearOS #Kotlin #JetpackCompose #OpenSource #GalaxyWatch4
```

### Reddit Post (`r/WearOS`, `r/androiddev`, `r/GalaxyWatch`)
**Title**: `[Open Source] J.A.R.V.I.S. for Wear OS — Standalone Native Kotlin & Jetpack Compose AI Assistant (BYOK Gemini/OpenAI/Custom)`

**Body**:
```markdown
Hey everyone,

I've been working on **J.A.R.V.I.S. for Wear OS**, an independent open-source standalone smartwatch assistant written in **Kotlin** and **Jetpack Compose for Wear OS** (targeting `minSdk 30` / `targetSdk 34`, tested on a **Samsung Galaxy Watch 4 SM-R860 40mm**).

### What makes it different
- **Standalone & BYOK**: Runs directly on the watch without a companion phone app. Bring your own API key for **Google Gemini**, **OpenAI** (including `o1`/`o3`/`o4` reasoning models), or any **HTTPS OpenAI-compatible endpoint** (OpenRouter, Groq, DeepSeek, etc.).
- **On-Home Voice Loop**: Tapping the Arc Reactor runs `IDLE → LISTENING → PROCESSING → SPEAKING → IDLE` right on the Home screen with an optional 2-line caption slot—no jarring screen switches.
- **Circular-First UI**: Chord-based responsive sizing (`CircularResponsiveSpec`), custom rotary bezel scrolling (`SOURCE_ROTARY_ENCODER`) with rate-limited haptics, and a 6-node radial System Matrix.
- **Security**: Keys are stored in `EncryptedSharedPreferences` backed by Android Keystore (`AES256_GCM`), cleartext HTTP is disabled, and cloud backups exclude databases and shared preferences.
- **Voice & Watch Controls**: Prioritizes `en-GB` male voices on Google/Samsung TTS, plus timers, alarms, battery telemetry, AMOLED screen torch, DND toggle (with confirmation), and app launching.

**GitHub**: https://github.com/siddiqui-furqan/jarvis-for-wear-os  
**License**: Apache 2.0 (independent fan-inspired open-source project; not affiliated with Marvel/Disney, Samsung, Google, or OpenAI).

Would love feedback on the Kotlin/Compose architecture, Wear OS UX, or performance on other watches!
```

---

## 4. Suggested Hashtags
`#WearOS` `#AndroidDev` `#Kotlin` `#JetpackCompose` `#OpenSource` `#GalaxyWatch4` `#Smartwatch` `#AI` `#BYOK`

---

## 5. Screenshot Captions (for `screenshots/` once captured)
1. `01-home-idle.png` — *Primary Home Screen (`IDLE`): Animated Arc Reactor, top telemetry bar, and bottom orbital dock on the 396×396 Galaxy Watch 4 display.*
2. `02-home-speaking-caption.png` — *In-Place Voice Loop (`SPEAKING`): Spoken response displayed in the reserved 2-line caption slot without shifting the reactor.*
3. `03-dialogue-stream.png` — *Holographic Dialogue Stream: Persistent Room conversation history with rotary bezel scrolling, audio replay, and decoupled typed-input bar.*
4. `04-system-matrix-hub.png` — *6-Node Radial System Matrix: Polar navigation hub (`AI LINK`, `REACTOR`, `VOICE`, `PERSONA`, `MEMORY`, `ABOUT`) around the live core.*
5. `05-ai-link-config.png` — *AI Link Configuration: BYOK provider switching (Gemini, OpenAI, Custom), live model discovery, and Android Keystore vault status.*
6. `06-reactor-themes.png` — *Reactor Theme Selector: Mark I, Mark II, Mark III, and Mark LXXXV (Nanotech) Canvas designs.*
7. `07-about-screen.png` — *About & Build Telemetry: Version, target device profile (`SM-R860`), and independent open-source attribution.*

---

## 6. Recommended Submission Destinations
- **GitHub Topics**: `wear-os`, `kotlin`, `jetpack-compose`, `galaxy-watch-4`, `android`, `ai-assistant`, `smartwatch`, `byok`
- **Reddit**: `r/WearOS`, `r/GalaxyWatch`, `r/androiddev`, `r/Kotlin`, `r/opensource`
- **Android / Kotlin Newsletters**: *Android Weekly*, *Kotlin Weekly*
- **Community Showcases**: Hacker News (`Show HN`), Dev.to, Hashnode

---

## 7. Branding, Trademark & Distribution Risk Review

Before distributing compiled APKs or publishing to app stores (such as Google Play):

1. **Trademarked Names & Concepts**:
   - **J.A.R.V.I.S.**, **Arc Reactor**, and **Stark** are associated with Marvel Characters, Inc. / The Walt Disney Company.
   - **Galaxy Watch 4** is a trademark of Samsung Electronics.
   - **Wear OS** and **Gemini** are trademarks of Google LLC.
   - **OpenAI** is a trademark of OpenAI, Inc.
2. **Non-Commercial Open-Source vs. Store Distribution**:
   - Sharing source code as an independent, non-commercial educational/hobbyist open-source project with clear disclaimers (`THIRD_PARTY_NOTICES.md`) is common, **but** publishing a binary to Google Play or commercializing the project under the `J.A.R.V.I.S.` / `Arc Reactor` branding carries significant **trademark takedown and policy rejection risk**.
   - **Recommendation before Store/Commercial Release**: Rename the store-facing app title, launcher icon branding, and any `Stark`-themed strings to a neutral original name (e.g., *Orbital AI for Wear OS* or *Aegis Watch Assistant*), while keeping the technical architecture intact.

# Release & Distribution Guide — J.A.R.V.I.S. for Wear OS

This guide documents how **J.A.R.V.I.S. for Wear OS** (`com.jarvis.wear`) moves from local development builds to properly signed public releases.

---

## 1. Build Types & Artifact Comparison

| Artifact | Application ID | Signing | Minified (R8) | Intended Use |
| :--- | :--- | :--- | :--- | :--- |
| **Local Debug APK** (`app-debug.apk`) | `com.jarvis.wear.debug` | Android debug key | No (`isDebuggable = true`) | Local development, Android Studio debugging, ADB testing. |
| **CI Debug APK Artifact** (`jarvis-wearos-debug-apk`) | `com.jarvis.wear.debug` | Ephemeral runner debug key | No (`isDebuggable = true`) | Automated CI verification on pull requests and `main` commits. Not for end-user distribution. |
| **Signed Release APK** (`app-release.apk`) | `com.jarvis.wear` | Private release keystore | Yes (`isMinifyEnabled = true`, `isShrinkResources = true`) | Public GitHub Releases and sideloading. |
| **GitHub Release** | `com.jarvis.wear` | Private release keystore | Yes | Versioned public tag (`v6.0.0`) with release notes, APK, and SHA-256 checksum. |
| **Google Play (AAB)** | `com.jarvis.wear` | Play App Signing + upload key | Yes | Store distribution (requires trademark/branding review first—see [THIRD_PARTY_NOTICES.md](../THIRD_PARTY_NOTICES.md)). |

> **Important**: `jarvis-wearos-android/app/build.gradle.kts` **never** signs `release` builds with the debug key. Running `assembleRelease` or `bundleRelease` fails safely with a configuration error unless a private release keystore is configured via `keystore.properties` or `JARVIS_KEYSTORE_*` environment variables.

---

## 2. Versioning Policy

Configured in `jarvis-wearos-android/app/build.gradle.kts`:
- `versionCode`: Monotonically increasing integer (currently `6`). Android rejects upgrades with a lower or equal `versionCode`.
- `versionName`: Semantic version + target designation (currently `"6.0.0-SM-R860"`).

---

## 3. Private Release Signing Setup

Never commit keystores (`*.jks`, `*.keystore`), `keystore.properties`, or passwords to Git (all are excluded by `.gitignore`).

### Option A — Local `keystore.properties` (Untracked)
1. Generate a private upload/release keystore (keep this file backed up securely offline):
   ```powershell
   keytool -genkeypair -v -keystore jarvis-release.jks -alias jarvis-release -keyalg RSA -keysize 2048 -validity 10000
   ```
2. Create `jarvis-wearos-android/keystore.properties` (never commit this file):
   ```properties
   storeFile=C:/path/to/secure/jarvis-release.jks
   storePassword=YOUR_STORE_PASSWORD
   keyAlias=jarvis-release
   keyPassword=YOUR_KEY_PASSWORD
   ```

### Option B — Environment Variables (Recommended for CI)
`app/build.gradle.kts` automatically reads these environment variables when `keystore.properties` is absent:
- `JARVIS_KEYSTORE_PATH`
- `JARVIS_KEYSTORE_PASSWORD`
- `JARVIS_KEY_ALIAS`
- `JARVIS_KEY_PASSWORD`

---

## 4. Building & Verifying a Signed Release APK

1. **Run full checks and build release**:
   ```powershell
   cd jarvis-wearos-android
   .\gradlew.bat clean testDebugUnitTest lintDebug assembleRelease
   ```
   Output: `app\build\outputs\apk\release\app-release.apk`

2. **Verify the APK signature** (using `apksigner` from Android SDK `build-tools`):
   ```powershell
   & "$env:LOCALAPPDATA\Android\Sdk\build-tools\34.0.0\apksigner.bat" verify --verbose --print-certs app\build\outputs\apk\release\app-release.apk
   ```
   Confirm the certificate subject matches your private release keystore (and is **not** `CN=Android Debug`).

3. **Generate SHA-256 checksum**:
   ```powershell
   Get-FileHash app\build\outputs\apk\release\app-release.apk -Algorithm SHA256
   ```

4. **Test-install the signed release APK on a physical Galaxy Watch 4** before publishing.

---

## 5. GitHub Release Process (Manual Maintainer Step)

1. Rename the verified APK cleanly, e.g. `jarvis-wearos-v6.0.0-release.apk`, and save its `.sha256` checksum.
2. Tag the verified commit: `git tag -a v6.0.0 -m "J.A.R.V.I.S. for Wear OS v6.0.0"` and push the tag.
3. On GitHub → **Releases → Draft a new release**, attach `jarvis-wearos-v6.0.0-release.apk` and `jarvis-wearos-v6.0.0-release.apk.sha256`.

### Release Notes Template
```markdown
## J.A.R.V.I.S. for Wear OS v6.0.0

### Highlights
- ...

### Verification
- Tested on: Samsung Galaxy Watch 4 (SM-R860, Wear OS)
- Unit tests & Android Lint: Passed

### Installation
See [docs/INSTALLATION.md](https://github.com/siddiqui-furqan/jarvis-for-wear-os/blob/main/docs/INSTALLATION.md) for Wireless ADB installation steps.
SHA-256: `<paste-checksum-here>`
```

---

## 6. Rollback & Upgrade Considerations

- **Keystore Continuity**: Android requires all updates to `com.jarvis.wear` to be signed with the exact same keystore. Losing the keystore means users must uninstall (losing on-watch Room history and encrypted keys) before installing a newly signed build.
- **Database & Settings**: `ConversationDatabase` currently uses `fallbackToDestructiveMigration()` (version `1`). Any future schema bump (`version = 2`) should add an explicit Room `Migration` if preserving user history across updates is desired.
- **Rollback**: If a release introduces a regression, publish a new tag with a higher `versionCode` rather than re-using an old `versionCode`.

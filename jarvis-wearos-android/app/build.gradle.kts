import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
}

val keystorePropsFile = rootProject.file("keystore.properties")
val keystoreProps = Properties().apply {
    if (keystorePropsFile.exists()) {
        keystorePropsFile.inputStream().use { load(it) }
    }
}

fun resolveSigningValue(propKey: String, envKey: String): String? {
    return (keystoreProps.getProperty(propKey) ?: System.getenv(envKey))?.trim()?.takeIf { it.isNotEmpty() }
}

val releaseStorePath = resolveSigningValue("storeFile", "JARVIS_KEYSTORE_PATH")
val releaseStorePassword = resolveSigningValue("storePassword", "JARVIS_KEYSTORE_PASSWORD")
val releaseKeyAlias = resolveSigningValue("keyAlias", "JARVIS_KEY_ALIAS")
val releaseKeyPassword = resolveSigningValue("keyPassword", "JARVIS_KEY_PASSWORD")
val hasReleaseSigning = listOf(
    releaseStorePath,
    releaseStorePassword,
    releaseKeyAlias,
    releaseKeyPassword
).all { it != null } && file(releaseStorePath!!).exists()

android {
    namespace = "com.jarvis.wear"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.jarvis.wear"
        minSdk = 30 // Samsung Galaxy Watch 4 (SM-R860) — Wear OS 3.0 / Android 11
        targetSdk = 34
        versionCode = 6
        versionName = "6.0.0-SM-R860"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    signingConfigs {
        if (hasReleaseSigning) {
            create("release") {
                storeFile = file(releaseStorePath!!)
                storePassword = releaseStorePassword
                keyAlias = releaseKeyAlias
                keyPassword = releaseKeyPassword
            }
        }
    }

    buildTypes {
        debug {
            isDebuggable = true
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // Uses private release keystore configured via keystore.properties or JARVIS_KEYSTORE_* env vars.
            // Release builds never fall back to debug signing.
            if (hasReleaseSigning) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    gradle.taskGraph.whenReady {
        val isReleaseTask = allTasks.any {
            it.name.contains("Release", ignoreCase = true) && !it.name.contains("Lint", ignoreCase = true)
        }
        if (isReleaseTask && !hasReleaseSigning) {
            throw GradleException(
                "Release signing credentials are missing. Configure jarvis-wearos-android/keystore.properties " +
                    "or set JARVIS_KEYSTORE_PATH, JARVIS_KEYSTORE_PASSWORD, JARVIS_KEY_ALIAS, and JARVIS_KEY_PASSWORD. " +
                    "See docs/RELEASE_GUIDE.md."
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
        freeCompilerArgs += listOf(
            "-opt-in=androidx.wear.compose.material3.ExperimentalWearMaterial3Api",
            "-opt-in=androidx.compose.foundation.ExperimentalFoundationApi"
        )
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }
}

dependencies {
    // Core AndroidX & Wear OS
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.1")
    implementation("androidx.fragment:fragment-ktx:1.8.2")
    implementation("androidx.wear:wear:1.3.0")

    // Jetpack Compose Core & Canvas Drawing
    val composeBom = platform("androidx.compose:compose-bom:2024.06.00")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material:material-icons-extended")

    // Jetpack Compose for Wear OS & Wear Compose Material 3
    implementation("androidx.wear.compose:compose-foundation:1.3.1")
    implementation("androidx.wear.compose:compose-material3:1.0.0-alpha24")
    implementation("androidx.wear.compose:compose-navigation:1.3.1")

    // Lifecycle, ViewModel & StateFlow
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.4")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")

    // Kotlin Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // Networking (OkHttp for OpenAI, Gemini & OpenRouter REST APIs)
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // Room Database (Persistent On-Watch Conversation History)
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")

    // Android Keystore & Security Crypto (Zero-Exposure BYOK Storage)
    implementation("androidx.security:security-crypto:1.1.0-alpha06")

    // Unit Testing
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.1")
    testImplementation("org.json:json:20240303")
    debugImplementation("androidx.compose.ui:ui-tooling")
}

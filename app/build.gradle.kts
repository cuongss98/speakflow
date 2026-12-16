plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}

val versionFile = rootProject.file("version.json")
val versionText = if (versionFile.exists()) versionFile.readText() else ""
val appVersionCode = Regex("\"versionCode\"\\s*:\\s*(\\d+)").find(versionText)?.groupValues?.get(1)?.toIntOrNull() ?: 2
val appVersionName = Regex("\"versionName\"\\s*:\\s*\"([^\"]+)\"").find(versionText)?.groupValues?.get(1) ?: "3.1.0"

// APK size switches (docs/APK_SIZE.md). Defaults give the smallest APK that keeps every feature:
//   -Pspeakflow.abis=arm64-v8a,armeabi-v7a   also ship 32-bit native libs (old / Android Go phones)
//   -Pspeakflow.bundleVideo=true             ship assets/*/video/*.mp4 (the app has no video player yet)
val targetAbis = (findProperty("speakflow.abis") as String? ?: "arm64-v8a")
    .split(",").map { it.trim() }.filter { it.isNotEmpty() }
val bundleVideo = (findProperty("speakflow.bundleVideo") as String?)?.toBoolean() ?: false

android {
    namespace = "com.speakflow.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.speakflow.app"
        minSdk = 28
        targetSdk = 35
        versionCode = appVersionCode
        versionName = appVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        // Only the languages the app ships: drops translated strings of androidx / Material / Compose.
        resourceConfigurations += listOf("en", "vi")

        ndk {
            // 64-bit only by default: sherpa-onnx + MediaPipe add ~25 MB per extra ABI, and the
            // local LLM needs a 64-bit phone with several GB of RAM anyway.
            abiFilters += targetAbis
        }
    }

    androidResources {
        // AAPT defaults, plus the unit videos unless bundleVideo: nothing in the app plays them
        // (only their transcript / cloze text from the JSON is shown), and they are ~115 MB.
        ignoreAssetsPattern = listOfNotNull(
            "!.svn", "!.git", "!.ds_store", "!*.scc", ".*", "<dir>_*", "!CVS", "!thumbs.db", "!picasa.ini", "!*~",
            if (bundleVideo) null else "!*.mp4"
        ).joinToString(":")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
        // The APK that is shared / self-updated: same package and debug signing as "debug" (so it
        // installs over it and AppUpdateManager keeps working), but shrunk with R8 and not debuggable
        // (smaller dex, faster Compose). Build: gradlew :app:assembleDist → app/build/outputs/apk/dist/.
        create("dist") {
            initWith(getByName("debug"))
            isDebuggable = false
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("debug")
            matchingFallbacks += listOf("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
        // Skip the null-check intrinsics Kotlin inserts into every function (smaller dex).
        freeCompilerArgs += listOf(
            "-Xno-param-assertions", "-Xno-call-assertions", "-Xno-receiver-assertions"
        )
    }

    // No signed dependency-metadata blob in the APK / bundle.
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    packaging {
        resources {
            excludes += listOf(
                "/META-INF/{AL2.0,LGPL2.1}",
                "/META-INF/*.version",
                "/META-INF/INDEX.LIST",
                "/META-INF/proguard/**",
                "/META-INF/DEPENDENCIES",
                "/META-INF/LICENSE*",
                "/META-INF/NOTICE*",
                "/DebugProbesKt.bin",
                "/kotlin/**"
            )
        }
        jniLibs {
            // Only libsherpa-onnx-jni.so is loaded (System.loadLibrary in the AAR); it links to
            // libonnxruntime.so alone. The C / C++ API libs are for native callers: ~8 MB per ABI.
            excludes += listOf("**/libsherpa-onnx-c-api.so", "**/libsherpa-onnx-cxx-api.so")
            // Store native libs compressed (~60% smaller download); Android extracts them once on install.
            useLegacyPackaging = true
        }
    }
}

dependencies {
    // Optional local AARs (e.g., drop sherpa-onnx.aar into app/libs/ to enable ONNX Whisper & Piper)
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar", "*.aar"))))

    // Core Android & Lifecycle
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.activity:activity-compose:1.9.3")

    // Jetpack Compose (Material 3)
    val composeBom = platform("androidx.compose:compose-bom:2024.10.01")
    implementation(composeBom)
    androidTestImplementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.navigation:navigation-compose:2.8.4")

    // Coroutines, Serialization & Local Persistence
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    // On-device Local LLM (MediaPipe Tasks GenAI — runs Gemma / Qwen .task models 100% offline)
    implementation("com.google.mediapipe:tasks-genai:0.10.22")

    // Archive extraction for Sherpa-ONNX Whisper & Piper (.tar.bz2) model packs
    implementation("org.apache.commons:commons-compress:1.26.2")

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}

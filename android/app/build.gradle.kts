plugins {
    id("com.android.application")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.aistudio.richfarmaci"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        // Richiesto dal plugin delle notifiche (promemoria programmati).
        isCoreLibraryDesugaringEnabled = true
    }

    defaultConfig {
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "com.aistudio.richfarmaci"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        // Uses the version code from pubspec.yaml. When using split APKs, 1000 * ABI_VERSION
        // is added automatically by Flutter. (https://developer.android.com/studio/build/configure-apk-splits#configure-APK-versions)
        // You can force using the value of versionCode by specifying the `-P force-version-code-ignoring-abi=true`
        // flag during build.
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

dependencies {
    // Richiesto dal plugin delle notifiche (vedi isCoreLibraryDesugaringEnabled).
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.4")
}

flutter {
    source = "../.."
}

tasks.configureEach {
    if (name == "assembleDebug" || name == "assembleRelease") {
        val buildType = if (name == "assembleDebug") "debug" else "release"
        doLast {
            val apkDir = project.layout.buildDirectory.dir("outputs/apk/$buildType").get().asFile
            val outDir = project.layout.buildDirectory.dir("outputs/flutter-apk").get().asFile
            if (apkDir.exists()) {
                outDir.mkdirs()
                // outDir.listFiles()
                //     ?.filter { it.isFile && it.name.startsWith("RichFarmaci-") && it.name.endsWith("-$buildType.apk") }
                //     ?.forEach { it.delete() }
                apkDir.listFiles()
                    ?.filter { it.isFile && it.name.startsWith("app-") && it.name.endsWith("-$buildType.apk") }
                    ?.forEach { srcApk ->
                        val destName = srcApk.name
                            .replaceFirst("app-", "RichFarmaci-")
                            .replace("-v8a-", "-")
                            .replace("-v7a-", "-")
                        srcApk.copyTo(file("$outDir/$destName"), overwrite = true)
                    }
            }
        }
    }
}

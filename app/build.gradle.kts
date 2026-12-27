plugins {
    id("com.android.application")
}

android {
    namespace = "de.klimek.compass"
    compileSdk {
        version = release(37) { minorApiLevel = 2 }
    }

    signingConfigs {
        create("release") {
            keyAlias = "CompassKey"
            keyPassword = System.getenv("SIGNING_PASSWORD") ?: ""
            storeFile = file("../keystore.jks")
            storePassword = System.getenv("SIGNING_PASSWORD") ?: ""
        }
    }

    defaultConfig {
        applicationId = "de.klimek.compass"
        minSdk = 26
        targetSdk = 37
        versionCode = 10
        versionName = "1.6.0"
        proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.getByName("release")
        }
    }

    dependenciesInfo {
        // Disable proprietary dependency metadata
        includeInApk = false
        includeInBundle = false
    }
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.8.0")
}

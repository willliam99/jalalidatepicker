@file:Suppress("UnstableApiUsage")

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)
}

android {
    namespace = "com.willliam99.jalalidatepickerdemo"
    compileSdk = libs.versions.android.compileSdk.get().toInt()
    compileSdkMinor = libs.versions.android.compileSdkMinor.get().toInt()
    buildToolsVersion = libs.versions.android.buildToolsVersion.get()

    defaultConfig {
        applicationId = "com.willliam99.jalalidatepickerdemo"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 11
        versionName = "2.0.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        debug {
            versionNameSuffix = " - Debug"
            applicationIdSuffix = ".dev.debug"
        }

        release {
            isMinifyEnabled = true
            isShrinkResources = true
            ndk.debugSymbolLevel = "FULL" // Include native debug symbols file in app bundle

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    buildFeatures {
        buildConfig = true
        compose = true
        resValues = true
    }

    compileOptions {
        // Java 8+ API Desugaring Support
        isCoreLibraryDesugaringEnabled = true

        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    bundle {
        language {
            // Disables splitting of language-specific resources (e.g., strings for different languages).
            enableSplit = false
        }

        density {
            // Disables splitting of density-specific resources (e.g., drawables for different screen densities).
            enableSplit = false
        }

        countrySet {
            // Disables splitting of country-specific resources (e.g., drawables for different countries).
            enableSplit = false
        }

        abi {
            // Disables splitting of ABI-specific resources (e.g., native libraries for different architectures).
            enableSplit = false
        }
    }
}

dependencies {
    implementation(project(":sample:shared"))

    // Java 8+ API Desugaring Support
    coreLibraryDesugaring(libs.android.desugarJdkLibs)

    implementation(libs.bundles.androidx.essentials)
    implementation(libs.androidx.activityCompose)
}
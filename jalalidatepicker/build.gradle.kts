import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.androidKmpLibrary)
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.mavenPublish)
}

group = "io.github.willliam99"
version = "2.0.2"

kotlin {
    android {
        namespace = "com.willliam99.jalalidatepicker"
        compileSdk {
            version = release(libs.versions.android.compileSdk.get().toInt()) {
                minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
            }
        }
        minSdk = libs.versions.android.minSdk.get().toInt()
        buildToolsVersion = libs.versions.android.buildToolsVersion.get()

        androidResources {
            enable = true
        }

        withHostTest {
            isIncludeAndroidResources = true
        }

        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    jvm { // desktop: Windows / Linux / macOS
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    iosArm64()
    iosSimulatorArm64()

    js {
        browser()
    }

    wasmJs {
        browser()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.bundles.common.essentials)
            implementation(libs.bundles.common.compose)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

compose.resources {
    packageOfResClass = "com.willliam99.jalalidatepicker.resources"
    publicResClass = false
    generateResClass = always
}

mavenPublishing {
    publishToMavenCentral()

    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }

    coordinates(group.toString(), "jalalidatepicker", version.toString())

    pom {
        name.set("Jalali Date Picker")
        description.set("Jalali Date Picker is a highly customizable and user-friendly date picker for Compose Multiplatform.")
        inceptionYear.set("2025")
        url.set("https://github.com/willliam99/jalalidatepicker")

        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/licenses/MIT")
                distribution.set("repo")
            }
        }

        developers {
            developer {
                id.set("willliam99")
                name.set("William J. Gates")
                url.set("https://github.com/willliam99")
            }
        }

        scm {
            url.set("https://github.com/willliam99/jalalidatepicker")
            connection.set("scm:git:git://github.com/willliam99/jalalidatepicker.git")
            developerConnection.set("scm:git:ssh://git@github.com/willliam99/jalalidatepicker.git")
        }
    }
}
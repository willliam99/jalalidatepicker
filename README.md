# Compose Multiplatform Jalali Date Picker
![JitPack](https://img.shields.io/jitpack/version/com.github.willliam99/jalalidatepicker)&nbsp;![GitHub](https://img.shields.io/github/license/willliam99/jalalidatepicker)&nbsp;![platform](https://img.shields.io/badge/platform-android%20%7C%20ios%20%7C%20desktop%20%7C%20web-red)

**Jalali Date Picker** is a highly customizable and user-friendly date picker for **Compose Multiplatform**.<br>
Built for the Persian (Jalali / Shamsi) calendar, it lets users pick a date through a smooth, modern wheel interface, and it works on **Android**, **iOS**, **Desktop** (Windows, macOS, Linux), and **Web** (Wasm and JS) from a single code base.

<p align="center">
  <img src="/resources/record_english.gif" width="33%" alt="Jalali Date Picker - English Interface"/>
  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
  <img src="/resources/record_persian.gif" width="33%" alt="Jalali Date Picker - Persian Interface"/>
</p>

## Features
* Persian (Jalali) calendar with built-in Gregorian to Jalali conversion
* Wheel-style picker with smooth scrolling, written entirely in Compose
* One shared implementation for Android, and Desktop
* English and Persian labels, chosen automatically from the system locale
* Show or hide the year, month and day wheels independently
* Limit the selectable years, and allow or block future dates
* Customizable text style and dividers

## Supported platforms
| Platform | Status |
|----------|--------|
| Android (minSdk 24) | ✅ Supported |
| Desktop JVM (Windows, macOS, Linux) | ✅ Supported |
| iOS (iosArm64, iosSimulatorArm64) | ✅ Supported |
| Web (wasmJs, js) | ✅ Supported |

## Installation
### 1. Add the JitPack repository to your `settings.gradle.kts`:
<details open>
<summary><b>Kotlin DSL</b></summary>

```kotlin
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
```
</details>

<details>
<summary><b>Groovy</b></summary>

```groovy
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```
</details>

### 2. Add the dependency:
Use the same coordinates for every project type. Gradle picks the right platform artifact automatically.

<details open>
<summary><b>Compose Multiplatform / Kotlin Multiplatform project</b></summary>

In the `build.gradle.kts` of your shared module:

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("com.github.willliam99.jalalidatepicker:jalalidatepicker:2.0.1")
        }
    }
}
```
</details>

<details>
<summary><b>Android-only project</b></summary>

In your app module's `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.willliam99.jalalidatepicker:jalalidatepicker:2.0.1")
}
```

Groovy:
```groovy
dependencies {
    implementation 'com.github.willliam99.jalalidatepicker:jalalidatepicker:2.0.1'
}
```
</details>

<details>
<summary><b>iOS and Web</b></summary>

No extra setup. Add the dependency to `commonMain` as shown above and enable the targets in your shared module:

```kotlin
kotlin {
    iosArm64()
    iosSimulatorArm64()

    js { browser() }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs { browser() }
}
```

On Web, the month names are loaded asynchronously by Compose resources, so the month wheel can be blank for the first frame.
</details>

<details>
<summary><b>Desktop-only (Kotlin/JVM) project</b></summary>

```kotlin
dependencies {
  implementation("com.github.willliam99.jalalidatepicker:jalalidatepicker:2.0.1")
}
```
</details>

<details>
<summary><b>Android apps with minSdk below 26</b></summary>

The library uses `kotlinx-datetime`, which needs core library desugaring on Android API levels below 26:

```kotlin
android {
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
    }
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.5")
}
```
</details>

## Usage
Use the `JalaliDatePicker` composable:

```kotlin
import com.willliam99.jalalidatepicker.JalaliDatePicker

JalaliDatePicker(
    onSelectedDateChange = { newSelectedDate ->
        val (year, month, day) = newSelectedDate
        println("Selected Jalali Date: $year/$month/$day")
    },
    modifier = Modifier.fillMaxWidth()
)
```

### Customization
```kotlin
JalaliDatePicker(
    onSelectedDateChange = { selectedDate = it },
    isSelectFromFutureEnabled = true,
    showMonthNumber = true,
    dividersColor = MaterialTheme.colorScheme.outline,
    textStyle = MaterialTheme.typography.titleLarge,
    modifier = Modifier.fillMaxWidth()
)
```

Show only the year and month:
```kotlin
JalaliDatePicker(
    onSelectedDateChange = { selectedDate = it },
    showDayWheel = false,
    modifier = Modifier.fillMaxWidth()
)
```

### Keeping the selection across configuration changes
`SelectedJalaliDate` is a plain data class. Pass the provided `Saver` to `rememberSaveable` to keep it across Android configuration changes and process death:

```kotlin
var selectedDate by rememberSaveable(stateSaver = SelectedJalaliDate.Saver) {
    mutableStateOf(SelectedJalaliDate(0, 0, 0)) // initial placeholder
}
```

### Parameters
| Parameter | Description |
|-----------|-------------|
| `onSelectedDateChange` | Callback invoked when the selected date changes. |
| `initialSelectedDate` | The initial selected date, in the Gregorian calendar. |
| `selectableYearsRange` | An optional range of years that can be selected. |
| `isSelectFromFutureEnabled` | If `false`, the maximum selectable date is the current date. If `true`, future dates can be selected. |
| `datePickerDefaults` | Configuration options such as the number of selectable years and future years. |
| `dividersHeight` | Height of the dividers between the wheels. |
| `dividersColor` | Color of the dividers. |
| `textStyle` | Text style used for the picker labels. |
| `showMonthNumber` | If `true`, the month number is shown next to the month name. |
| `showYearWheel` | If `true`, the year wheel is displayed. |
| `showMonthWheel` | If `true`, the month wheel is displayed. |
| `showDayWheel` | If `true`, the day wheel is displayed. |
| `modifier` | Modifier applied to the picker. |

## Sample app
The repository includes a sample for Android, iOS, Desktop and Web. The UI lives in `:sample:shared`, and each platform has a thin launcher module:

| Platform | Module | How to run |
|----------|--------|------------|
| Android | `:sample:androidApp` | `./gradlew :sample:androidApp:installDebug` |
| Desktop | `:sample:desktopApp` | `./gradlew :sample:desktopApp:run` |
| Web (Wasm) | `:sample:webApp` | `./gradlew :sample:webApp:wasmJsBrowserDevelopmentRun` |
| Web (JS) | `:sample:webApp` | `./gradlew :sample:webApp:jsBrowserDevelopmentRun` |
| iOS | `sample/iosApp` | Open `sample/iosApp/iosApp.xcodeproj` in Xcode and run, or use the iOS run configuration in Android Studio |

For a physical iPhone, set `TEAM_ID` in `sample/iosApp/Configuration/Config.xcconfig`. The iOS Simulator doesn't need it. Building for iOS requires a Mac with Xcode.

## Contribution
Contributions of every size are welcome: bug fixes, new features, translations, documentation, and platform support.

* **Report a bug or request a feature:** open an [issue](https://github.com/willliam99/JalaliDatePicker/issues). For bugs, include the library version, the platform (Android version or desktop OS) and steps to reproduce.
* **Contribute code:**
    1. Fork the repository and create a branch from `main`.
    2. Make your change and run the tests with `./gradlew :jalalidatepicker:jvmTest`.
    3. Check your change in the sample app on Android, Desktop, iOS, and Web if it touches UI or platform behavior.
    4. Open a pull request that describes what changed and why.

## License
This project is released under the [MIT License](LICENSE). You are free to use, modify and distribute it in personal and commercial projects.
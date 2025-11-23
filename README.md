
# EShopApp - Android Native Application

## 📱 Project Overview

**EShopApp** is a high-performance native Android application built with **Kotlin** and modern **Jetpack libraries**. It integrates seamlessly with the Next.js E-commerce platform (`https://next-ecommerce-beta-mocha.vercel.app/`) while providing offline resilience, native device integration, and Firebase-powered services.

This project is configured to provide a production-ready environment with support for push notifications, offline handling, and deep system integration.

---

## ✨ Key Features

* **Modern Native Architecture**: Built with Kotlin, Jetpack Compose, and AndroidX libraries.
* **Declarative UI**: Compose + Material 3 for responsive layouts across phone and tablet.
* **Offline Support**: Room database caching and DataStore for preferences/flags.
* **Push Notifications**: Firebase Cloud Messaging integration with support for feature toggles via Remote Config.
* **Barcode Scanning**: CameraX + ML Kit for reliable barcode input.
* **Dependency Injection**: Hilt for app-wide DI, with optional Koin for modular prototyping.
* **Custom Assets**: Dedicated pipeline for generating app icons and header images.

---

## 🎨 UI/UX Design

The design philosophy for EShopApp focuses on **native-first invisibility**—users should feel they are in a fully native shopping app.

### Design Principles

* **Content-First**: Compose layouts maximize screen real estate for the e-commerce interface.
* **Seamless Navigation**: Navigation Component manages multi-screen flows with type-safe arguments.
* **Brand Consistency**: Custom icons, splash screens, and theming ensure a unified identity from home screen to checkout.

### Customization

* **Styles**: Compose theming with Material 3 overrides.
* **Behavior**: Native-specific logic injected via ViewModels and Firebase Remote Config.

---

## 🛠 Project Implementation

### Tech Stack

* **Platform**: Android (Min SDK 21+, Target SDK 34)
* **Language**: Kotlin (primary) + Java (interop where needed)
* **Runtime**: JDK 21 toolchain via Gradle toolchains
* **Concurrency**: Coroutines + Flow (virtual threads only where Loom is compatible)
* **Build System**: Gradle 9.0.0
* **UI Framework**: Jetpack Compose + Material 3

### Jetpack Libraries

* **Compose**: Declarative UI
* **Navigation Component**: Structured navigation graph
* **Room**: Local cache and offline billing
* **WorkManager**: Background sync, retries, constraints
* **Lifecycle/ViewModel**: StateFlow-based state holders
* **DataStore**: Preferences/Proto for settings and flags
* **CameraX + ML Kit**: Barcode scanning

### Firebase Services

* **Auth**: Email/Password, OAuth providers, RBAC via Custom Claims
* **Firestore / Realtime Database**: Products, sales, settings with offline persistence
* **Cloud Functions**: Role assignment, receipt generation, webhooks
* **Cloud Storage**: Logos, CSV exports, PDFs
* **Crashlytics & Analytics**: Stability and insights
* **Remote Config**: Feature flags and emergency toggles

### Dependency Injection

* **Hilt**: Primary DI framework
* **Koin**: Optional for feature modules/prototyping

### Configuration Architecture

The core behavior of the app is driven by a central configuration file:
`android/app/src/main/assets/appConfig.json`

Key configurations include:

* **`initialUrl`**: Entry point of the web application.
* **`appName`**: Display name of the application.
* **`androidPackageName`**: Unique identifier for the Play Store (`co.peanech.android.eshopapp`).
* **`navigation`**: Controls navigation graph and offline behavior.

### Folder Structure

```
android/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── assets/          # Config, offline pages, custom Compose themes
│   │   │   ├── java/            # Interop code
│   │   │   ├── kotlin/          # Primary source code (Compose, ViewModels, DI)
│   │   │   ├── res/             # Resources (Drawables, Strings)
│   │   │   └── AndroidManifest.xml
│   └── build.gradle             # App-level build configuration
├── AppIcon/                     # Source files for App Icons
├── HeaderImage/                 # Source files for Header Images
├── generate-app-icons.sh        # Script to auto-generate icon densities
└── settings.gradle              # Project module settings
```

---

## 🚀 Getting Started

### Prerequisites

* **Android Studio**: Koala Feature Drop or newer recommended.
* **JDK**: Version 21 via Gradle toolchains.
* **Android SDK**: API Level 34 installed.

### Installation

1. **Clone the Repository**:

    ```bash
    git clone <repository-url>
    cd EShopApp/android
    ```

2. **Open in Android Studio**:
    * Launch Android Studio.
    * Select **Open** and navigate to the `android` directory.
    * Allow Gradle to sync and download dependencies.

3. **Configuration**:
    * Open `app/src/main/assets/appConfig.json`.
    * Verify the `initialUrl` points to your desired web environment.

### Building the App

#### Debug Build

To run the app on a connected device or emulator:

1. Select the `app` configuration in the toolbar.
2. Click the **Run** button (Green Play Icon) or press `Shift + F10`.

#### Release Build

To generate a signed APK/AAB for the Play Store:

1. Go to **Build > Generate Signed Bundle / APK**.
2. Select **Android App Bundle** or **APK**.
3. Create or select your Keystore.
4. Select the `release` build variant.

---

## ⚙️ Customization Guide

### Changing the App Icon

1. Place your high-resolution icon in the `AppIcon` folder.
2. Run the generation script (requires ImageMagick):

    ```bash
    ./generate-app-icons.sh
    ```

### Modifying Permissions

Permissions are managed in `app/src/main/AndroidManifest.xml`. Currently enabled permissions include:

* `INTERNET`: Required for web access.
* `ACCESS_NETWORK_STATE`: For checking connectivity.
* `CAMERA`: For barcode scanning.
* `VIBRATE`: For haptic feedback.

### Updating the Web URL

To point the app to a different URL (e.g., staging or production):

1. Edit `app/src/main/assets/appConfig.json`.
2. Change the value of `general.initialUrl`.
3. Rebuild the application.

---

## 📄 License

This project is based on open-source Android and Firebase libraries. Please refer to the specific license agreements associated with Jetpack, Firebase, and included dependencies.

---

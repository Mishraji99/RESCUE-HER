# RESCUE HER

**Your Safety. One Trigger Away.**

An open-source, privacy-conscious Android personal safety application built with Kotlin and Jetpack Compose. It simplifies emergency communication by allowing users to quickly send SMS alerts and share their GPS location with trusted contacts.

The Android Studio project is in the `RESCUE-HER/` subfolder. Open that folder in Android Studio.

## Features

* **SOS Emergency Alerts:** Send emergency SMS messages to trusted contacts.
* **Location Sharing:** Share device GPS coordinates during an emergency.
* **Trusted Contacts:** Store emergency contact details locally on the device.
* **Camera Support:** Optional camera capture using CameraX with explicit user consent.
* **Privacy-Focused:** Core features operate locally without requiring a remote cloud backend.
* **Dark Interface:** Clean, accessible UI built for quick interaction.

## Tech Stack

| Technology | Purpose |
| :--- | :--- |
| **Kotlin** | Core programming language |
| **Jetpack Compose** | Modern declarative UI |
| **Android SDK (35)** | Android platform framework |
| **Play Services Location** | GPS and location tracking |
| **CameraX** | Camera integration |
| **Gradle** | Build automation |

## Getting Started

### Prerequisites
* Android Studio
* JDK 17 & Android SDK 35
* Android device or emulator (Android 10+)

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Mishraji99/RESCUE-HER.git
   cd RESCUE-HER
   ```
2. **Open & Run:**
   Open the `RESCUE-HER/` folder in Android Studio, let Gradle sync, and run the app on a connected device or emulator.
   
   *Or build via terminal:*
   ```bash
   cd RESCUE-HER
   ./gradlew assembleDebug
   ```

## Project Structure

```text
RESCUE-HER/
├── app/src/main/
│   ├── java/com/mishraji/rescueher/
│   │   ├── MainActivity.kt
│   │   └── CameraActivity.kt
│   └── AndroidManifest.xml
├── .github/workflows/
├── build.gradle.kts
├── LICENSE
└── README.md
```

## Privacy & Safety Notice

* **Local First:** Emergency contacts stay on your device, and permissions (Location, SMS, Camera) are only used with explicit user consent.
* **Experimental Status:** This is an independent project and **not a replacement for official emergency services**. SMS delivery and GPS accuracy depend on network conditions and hardware. Do not rely on this app as your sole means of emergency communication.

## Contributing

Contributions are welcome! 

1. Fork the repository.
2. Create a feature branch (`git checkout -b feature/your-feature`).
3. Commit your changes and open a Pull Request.

## License

Copyright (C) 2026 RESCUE HER contributors.  
Licensed under the **GNU General Public License v3.0 (GPL-3.0)**. See the [LICENSE](LICENSE) file for details.

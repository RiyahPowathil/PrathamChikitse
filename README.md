# Pratham-Chikitse Android Implementation

This directory contains the Kotlin conversion of the Pratham-Chikitse web application.

## How to use in Android Studio

1. **Open the Project**:
   - You can now directly open the `android_conversion` directory in Android Studio as a project.
   - Alternatively, copy the files into an existing project.

2. **File Structure**:
   - `build.gradle.kts` & `settings.gradle.kts`: Project configuration.
   - `app/build.gradle.kts`: App dependencies (Compose, Icons, Navigation).
   - `app/src/main/AndroidManifest.xml`: Permissions (Audio, Phone, Internet).
   - `MainActivity.kt`, `Data.kt`, `Models.kt`: Application logic and data.

3. **Update build.gradle (Module: app)**:
   Ensure you have the following dependencies in your `dependencies` block:
   ```gradle
   implementation "androidx.compose.material:material-icons-extended:$compose_version"
   implementation "androidx.navigation:navigation-compose:2.7.7"
   ```

4. **Update AndroidManifest.xml**:
   Add the following permissions inside the `<manifest>` tag but outside the `<application>` tag:
   ```xml
   <uses-permission android:name="android.permission.RECORD_AUDIO" />
   <uses-permission android:name="android.permission.INTERNET" />
   <uses-permission android:name="android.permission.CALL_PHONE" />
   ```

5. **Run the App**:
   - Connect your Android device or start an emulator.
   - Click **Run** (Green Play button).

## Features Included
- **Splash Screen**: 2.5s delay with premium animation.
- **Language Selection**: Toggle between English and Kannada.
- **Dashboard**: Search emergency scenarios and quick actions for SOS/Hospitals.
- **Voice Commands**: Tap the mic to say "Go Back" or "Emergency".
- **Step-by-Step Guidance**: Visual and Audio guidance for each first aid scenario.
- **Hospital Finder**: List of nearby hospitals with call and map functionality.
- **Emergency SOS**: High-contrast emergency screen with one-tap dialing.

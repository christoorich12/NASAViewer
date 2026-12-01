# NASAViewer

An Android viewer for NASA Astronomy Picture of the Day (APOD), with date search and locally saved favourites.

## Build and run

Open the project in Android Studio, install Android SDK 36, sync Gradle, and run the `app` configuration on an emulator or device with Android 9 (API 28) or newer. The repository includes the Gradle wrapper; use a JDK supported by Android Gradle Plugin 9.2.1.

From a configured Android development environment:

```powershell
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug
```

On macOS or Linux, use `./gradlew` instead. Internet access is required for API requests and initial build dependencies.

## NASA API access

The source uses NASA's public `DEMO_KEY`, which has a shared, limited quota. API failures may occur when the quota is exhausted. See [NASA API documentation](https://api.nasa.gov/) for current limits and APOD usage.

Do not commit personal API keys. An Android application can be inspected, so embedding a key in an APK does not keep it secret. A deployed application that requires a private upstream credential should keep it on a controlled backend.

A personal key was previously embedded in this repository. It has been removed from current source, but remains in existing Git history. The credential owner must revoke or rotate it; removing the literal does not revoke it. This change preserves existing history.

## Project scope

This is a portfolio Android project. Favourites are stored locally in SQLite. APOD content may include media and rights held by third parties; consult the API response and NASA's usage guidance before reusing content.

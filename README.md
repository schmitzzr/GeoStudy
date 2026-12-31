# GeoStudy

GeoStudy is an offline-first Android app for learning country flags and capitals. After an initial sync, study, quiz, and country-reference flows read from local storage, so the app stays usable without a network connection.

## Features

- **Country list** with search, pull-to-refresh, sorting by name or population, and grouping by region, subregion, or first letter
- **Country detail** with flag, population, capital, region, subregion, and continents
- **Flag and capital flashcards** filtered by region, with known-item progress, undo, and per-topic reset
- **Quizzes** of 10–30 questions on flags, capitals, or a mix of both, with typed answers and autocomplete suggestions
- **Settings** for sovereign-only filtering, progress reset, theme mode, and color scheme
- **Study reminders** scheduled with WorkManager, including frequency, day, and time controls

## Architecture

The project uses a multi-module layout that keeps UI, domain rules, and data access separate:

```text
:app            Application, Koin startup, WorkManager reminders
:presentation   Jetpack Compose screens, ViewModels, navigation
:domain         Models and repository/preference contracts (pure Kotlin)
:data           Room, Retrofit, DataStore, and repository implementations
```

```mermaid
flowchart LR
    app[":app"] --> presentation[":presentation"]
    app --> data[":data"]
    app --> domain[":domain"]
    presentation --> domain
    data --> domain
```

UI layers depend on domain contracts. `:data` implements those contracts with Room as the source of truth:

1. On launch, the app reads cached countries from Room.
2. If the cache is empty or older than 7 days, it pages country records from the [REST Countries API](https://restcountries.com/) and writes them to Room.
3. Flag images are preloaded into Coil’s disk cache so study and quiz screens can render offline.
4. Known flags/capitals, theme choices, and reminder settings persist in Room and DataStore.

## Tech stack

| Area | Libraries |
| --- | --- |
| Language | Kotlin |
| UI | Jetpack Compose, Material 3, Navigation Compose |
| Architecture | Multi-module, ViewModel, unidirectional actions/state |
| DI | Koin |
| Local storage | Room, DataStore Preferences |
| Networking | Retrofit, OkHttp, kotlinx.serialization |
| Images | Coil |
| Background work | WorkManager |
| Async | Coroutines, Flow |

## Requirements

- Android Studio with Android SDK 37
- JDK 17 or newer
- A device or emulator running Android 7.0 (API 24) or higher
- A [REST Countries](https://restcountries.com/) API key

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/schmitzzr/GeoStudy.git
   cd GeoStudy
   ```

2. Create an account at [restcountries.com](https://restcountries.com/) and copy your API key.

3. Add the key to `local.properties` in the project root. Android Studio creates this file automatically with your SDK path:

   ```properties
   REST_COUNTRIES_API_KEY=your_api_key_here
   ```

   `local.properties` is gitignored. Do not commit the API key.

4. Open the project in Android Studio and run the `app` configuration, or build from the command line:

   ```bash
   # macOS / Linux
   ./gradlew :app:assembleDebug

   # Windows
   .\gradlew.bat :app:assembleDebug
   ```

The first launch needs a network connection so GeoStudy can download country data and flag images. Later launches can use the local cache.

## Project notes

- Minimum SDK: 24
- Target / compile SDK: 37
- Gradle wrapper: 9.5.0
- Application ID: `com.schmitzzr.geostudy`

## Data source

Country data comes from the [REST Countries API](https://restcountries.com/). Flag images are loaded from the URLs returned by that API and cached locally with Coil.

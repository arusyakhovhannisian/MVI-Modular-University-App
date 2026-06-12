# MVI Modular University App

Android sample application built with MVI and modular Clean Architecture.

The app loads a list of universities from the Hipolabs API for `United Arab Emirates`, caches the result in Room, and opens a details screen for the selected university without performing an additional API call.

## Tech Stack

- Kotlin
- Modular architecture
- MVI
- Clean Architecture
- Retrofit
- Room
- Dagger Hilt
- Jetpack Compose
- XML + ViewBinding
- Coroutines

## Project Structure

```text
app/
core/
  android/
  model/
feature/
  university_list/
  university_list-contract/
  university_detail/
  university_detail-contract/
```

## Architecture

The project is split into clear layers:

- Presentation layer: Activities, Compose/XML UI, ViewModels, MVI intents/state/events
- Domain layer: use cases and repository contracts
- Data layer: Retrofit API, Room database, DTO/entity mapping, repository implementations

Feature modules are separated into:

- `*-contract`: public launch contracts and cross-feature interfaces
- feature implementation module: presentation, domain, and data code for that feature

## Features

### University List

- Launch screen
- Fetches universities from:
  `http://universities.hipolabs.com/search?country=United%20Arab%20Emirates`
- Saves successful results into Room
- If API fails:
  - uses cached Room data when available
  - otherwise shows an error state
- Built with Jetpack Compose

### University Detail

- Opens when a university is selected from the list
- Receives the selected `University` object directly from the list screen
- Does not perform an extra API request
- Built with XML + ViewBinding
- Contains a `Refresh` button

When `Refresh` is pressed:

- the detail screen closes
- control returns to the list screen
- the list screen triggers a new API request
- cache is updated again on success

## Testing

Unit tests cover:

- MVI ViewModels
- use cases
- repository behavior
- mapper logic

## Build

```bash
./gradlew :app:assembleDebug
```

## Run Unit Tests

```bash
./gradlew :feature:university_list:testDebugUnitTest :feature:university_detail:testDebugUnitTest
```

## Notes

- The Hipolabs endpoint used here is HTTP, so cleartext traffic is currently enabled for the app.
- The details screen intentionally stays lightweight and reads navigation data from `SavedStateHandle`.

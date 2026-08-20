# RAWG Games Browser (Android)

## Tech stack

- Kotlin, Coroutines + Flow
- Jetpack Compose (Material 3)
- Clean Architecture (data / domain / presentation)
- Hilt (DI)
- Retrofit + OkHttp + Moshi
- Room (cache)


## Why I Chose the MVVM Architecture

- I have extensive experience working with the MVVM architecture across multiple projects
-Good Fit for My Project Size
-Better scalability and maintainability as the project grows
- separation between UI and business logic, which makes the code clean and organized

## Libraries used

- Jetpack Compose (UI)
- Material 3
- Navigation Compose
- Hilt (dependency injection)
- Retrofit (HTTP)
- OkHttp + Logging Interceptor
- Moshi (JSON)
- Coil (image loading)
- Room (local cache)
- DataStore Preferences (save theme)
- Compose Material Icons (for UI icons)


## Offline behavior (Room)

Room is used to cache:

- Genres
- Games by genre (only what you already loaded before)
- Game details (only games you opened before)

How it behaves:

- **Online**: fetch from network, save to Room
- **Offline / request fails**: read from Room


## Requirements

- Android Studio (recommended)
- JDK 17 (Android Studio Embedded JDK / JBR 17 is fine)
- A RAWG API key



## Project structure (high level)

- `presentation/`
  - Compose screens + ViewModels (MVVM)
- `domain/`
  - Models + repository interfaces + use cases
- `data/`
  - `remote/` Retrofit API + DTOs
  - `local/` Room database, entities, DAOs
  - `repository/` implementations (network + cache)


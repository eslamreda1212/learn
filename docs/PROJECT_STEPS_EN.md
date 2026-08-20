# RAWG Games App (Kotlin + Jetpack Compose) — Step-by-Step Guide (EN)

## 0) What you will build
- A simple Android app to browse games from RAWG.
- **Screens**: Games List (pagination + search + genre filter), Game Details.
- **Architecture**: Clean Architecture (data/domain/presentation), MVVM with Coroutines + Flow.
- **Networking**: Retrofit + OkHttp.
- **Caching**: Room for genres / game list / game details.
- **UI**: Compose Material3, cards, rating stars, genre dropdown overlay.
- **Theme**: Dark/Light toggle + persistence.

## 1) Create the project
1. Create a new Android Studio project.
2. Choose **Empty Activity (Jetpack Compose)**.
3. Set:
   - Min SDK: 24+
   - Kotlin
   - Compose enabled

## 2) Configure Gradle + Versions Catalog
1. Use a compatible stack (example):
   - AGP: 8.6.x
   - Kotlin: 1.9.24
   - Compose BOM: 2024.06.00
2. Put versions and libraries in `gradle/libs.versions.toml`.
3. In `app/build.gradle.kts` enable:
   - `buildFeatures { compose = true; buildConfig = true }`
   - `composeOptions { kotlinCompilerExtensionVersion = ... }`

## 3) RAWG API Key (safe injection)
1. Put your key in **ONE** place:
   - `local.properties`: `RAWG_API_KEY=xxxx`
   - OR `gradle.properties`
   - OR environment variable
2. Read it in `app/build.gradle.kts` and expose:
   - `buildConfigField("String", "RAWG_API_KEY", "\"$rawgApiKey\"")`
3. Add `ApiKeyInterceptor` (OkHttp) to attach `key=...` to requests.

## 4) Project structure (Clean Architecture)
Create packages:
- `data/`
  - `remote/` (Retrofit service, DTOs)
  - `local/` (Room database, entities, DAOs)
  - `repository/` (impl)
- `domain/`
  - `model/` (Game, Genre, GameDetails)
  - `repository/` (interfaces)
  - `usecase/` (GetGames, SearchGames, GetGenres, GetGameDetails)
- `presentation/`
  - `gameslist/` (screen + ViewModel + UI state)
  - `gamedetails/`
  - `navigation/`

## 5) Networking layer
1. Create RAWG endpoints:
   - `GET /games` (pagination)
   - `GET /games/{id}` (details)
   - `GET /genres`
2. Create DTOs + mappers to domain models.
3. Create Retrofit module + OkHttp client (with ApiKeyInterceptor).

## 6) Domain layer
1. Define repository interfaces:
   - `GamesRepository` (list, details, search)
   - `GenresRepository` (genres)
2. Define models:
   - `Game(id, name, imageUrl, rating, released, genres...)`
   - `Genre(id, name)`
   - `GameDetails(...)`
3. Create usecases:
   - `GetGamesUseCase(page, genreId)`
   - `SearchGamesUseCase(query, cachedList)` (local search)
   - `GetGenresUseCase()`
   - `GetGameDetailsUseCase(id)`

## 7) Room caching
1. Create entities:
   - `GenreEntity`, `GameEntity`, `GameDetailsEntity`
2. Create DAOs:
   - Genres: `upsertAll()`, `observeAll()`
   - Games list: `upsertPage()`, `observeByGenre()`
   - Details: `upsert(details)`, `observeById(id)`
3. Repository strategy:
   - Return cached data immediately.
   - Refresh from network and update DB.

## 8) Presentation: Navigation
1. Create `AppNavHost` with routes:
   - `games_list`
   - `game_details/{id}`
2. On click game card: navigate to details.

## 9) Games List Screen (Compose)
Goals:
- Cards list with `LazyColumn`.
- Pagination (load next page near bottom).
- Search bar filtering (local in-memory is OK).
- Genre selector dropdown anchored under field as popup overlay.

Implementation steps:
1. Create `GamesListUiState`:
   - `games`, `isLoading`, `errorMessage`
   - `genres`, `isGenresLoading`, `genresErrorMessage`
   - `selectedGenre`, `searchQuery`
2. Create `GamesListViewModel`:
   - Holds state in `StateFlow`.
   - `loadNextPage()`.
   - `onSearchQueryChange()`.
   - `onGenreSelected()`.
3. Build composables:
   - `SearchBar()`
   - `GenreSelector()` (DropdownMenu overlay)
   - `GameCard()`

## 10) Game Details Screen
1. Show:
   - image
   - name
   - released
   - rating + stars (fractional fill)
   - description
2. ViewModel loads details by id (cache first, refresh next).

## 11) Rating Stars (fractional fill)
Implement stars without relying on half/outline icons:
- Draw an "empty" star (low alpha)
- Overlay a "filled" star clipped to `fillPercent`.
This supports 40%, 45%, any value.

## 12) Dark/Light theme + persistence
1. Add a toggle in TopAppBar:
   - Keep title centered.
   - Put the switch at the start (`navigationIcon`).
2. Persist value using DataStore Preferences:
   - `ThemePreferences` provides `isDarkThemeFlow` and `setDarkTheme()`.
3. In `MainActivity`:
   - Collect theme flow and pass into `GameTheme(darkTheme = ...)`.

## 13) Final checks
- Add loading and error UI for list/details/genres.
- Verify pagination.
- Verify genre dropdown (anchored under field, overlay, scroll).
- Verify theme toggle is saved after restart.

## 14) How we will discuss step-by-step
When you want to proceed, tell me:
- The **step number** you are on (e.g., “Step 5”).
- Any errors (copy/paste).
- What you want to improve next (UI/UX / caching / performance).

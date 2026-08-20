# تطبيق RAWG (Kotlin + Jetpack Compose) — خطوات من البداية (AR)

## 0) ماذا سنبني؟
- تطبيق أندرويد بسيط لتصفح الألعاب من RAWG.
- **الشاشات**:
  - قائمة الألعاب (Pagination + بحث + فلتر Genres)
  - تفاصيل اللعبة
- **المعمارية**: Clean Architecture (data/domain/presentation) + MVVM + Coroutines/Flow
- **الشبكة**: Retrofit + OkHttp
- **التخزين**: Room (للـ genres وقائمة الألعاب والتفاصيل)
- **الواجهة**: Compose Material3 + Cards + Stars + Dropdown overlay
- **الثيم**: Dark/Light Toggle + حفظ الاختيار

## 1) إنشاء المشروع
1. افتح Android Studio وأنشئ مشروع جديد.
2. اختر **Empty Activity (Jetpack Compose)**.
3. الإعدادات:
   - Min SDK: 24+
   - Kotlin
   - تفعيل Compose

## 2) إعداد Gradle و Versions Catalog
1. استخدم نسخ متوافقة (مثال):
   - AGP: 8.6.x
   - Kotlin: 1.9.24
   - Compose BOM: 2024.06.00
2. ضع النسخ والمكتبات في `gradle/libs.versions.toml`.
3. في `app/build.gradle.kts` فعّل:
   - `buildFeatures { compose = true; buildConfig = true }`
   - `composeOptions { kotlinCompilerExtensionVersion = ... }`

## 3) مفتاح RAWG API بطريقة آمنة
1. ضع المفتاح في مكان واحد:
   - `local.properties`: `RAWG_API_KEY=xxxx`
   - أو `gradle.properties`
   - أو متغيرات البيئة
2. في `app/build.gradle.kts` اقرأ المفتاح وأضفه إلى BuildConfig:
   - `buildConfigField("String", "RAWG_API_KEY", "\"$rawgApiKey\"")`
3. أضف `ApiKeyInterceptor` لإرفاق `key=...` في كل طلب.

## 4) تقسيم المشروع (Clean Architecture)
أنشئ الباكجات:
- `data/`
  - `remote/` (Retrofit service + DTO)
  - `local/` (Room DB + Entities + DAOs)
  - `repository/` (التنفيذ)
- `domain/`
  - `model/` (Game / Genre / GameDetails)
  - `repository/` (Interfaces)
  - `usecase/` (UseCases)
- `presentation/`
  - `gameslist/`
  - `gamedetails/`
  - `navigation/`

## 5) طبقة الشبكة (Networking)
1. Endpoints:
   - `GET /games` (صفحات)
   - `GET /games/{id}` (تفاصيل)
   - `GET /genres`
2. DTOs + تحويل إلى Domain Models.
3. إعداد Retrofit + OkHttp client مع Interceptor.

## 6) طبقة الدومين (Domain)
1. Interfaces:
   - `GamesRepository`
   - `GenresRepository`
2. Models:
   - `Game(id, name, imageUrl, rating, released, ...)`
   - `Genre(id, name)`
   - `GameDetails(...)`
3. UseCases:
   - `GetGamesUseCase(page, genreId)`
   - `SearchGamesUseCase(query, cachedList)` (بحث محلي)
   - `GetGenresUseCase()`
   - `GetGameDetailsUseCase(id)`

## 7) التخزين المحلي (Room)
1. Entities:
   - `GenreEntity`, `GameEntity`, `GameDetailsEntity`
2. DAOs:
   - genres: `upsertAll()`, `observeAll()`
   - games: `upsertPage()`, `observeByGenre()`
   - details: `upsert()`, `observeById()`
3. استراتيجية الريبو:
   - أعرض الكاش أولاً.
   - ثم حدّث من الشبكة واحفظ في DB.

## 8) التنقل (Navigation)
1. `AppNavHost` مع Routes:
   - `games_list`
   - `game_details/{id}`
2. عند الضغط على GameCard انتقل للتفاصيل.

## 9) شاشة قائمة الألعاب (Games List)
المطلوب:
- `LazyColumn` تعرض Cards.
- Pagination.
- Search محلي.
- Genre dropdown overlay تحت الحقل بدون ما يزقّ باقي الواجهة.

خطوات التنفيذ:
1. `GamesListUiState`:
   - `games`, `isLoading`, `errorMessage`
   - `genres`, `isGenresLoading`, `genresErrorMessage`
   - `selectedGenre`, `searchQuery`
2. `GamesListViewModel`:
   - `StateFlow` للـ state.
   - `loadNextPage()`
   - `onSearchQueryChange()`
   - `onGenreSelected()`
3. Composables:
   - SearchBar
   - GenreSelector (DropdownMenu overlay)
   - GameCard

## 10) شاشة التفاصيل (Game Details)
1. عرض:
   - صورة
   - الاسم
   - تاريخ الإصدار
   - Rating + Stars
   - الوصف
2. ViewModel يجلب من الكاش أولاً ثم تحديث من الشبكة.

## 11) نجوم التقييم (Stars) بنسبة حقيقية
بدون الاعتماد على أيقونات نصف نجمة:
- ارسم نجمة "فاضية" (شفافية قليلة)
- ثم ارسم نجمة "ممتلئة" فوقها مع قصّ (clip) حسب النسبة
وبكذا تدعم 40% / 45% / أي نسبة.

## 12) الثيم (Dark/Light) + حفظ الاختيار
1. ضع Toggle في الـ TopBar:
   - العنوان في المنتصف.
   - السويتش في بداية الشريط (`navigationIcon`).
2. احفظ الاختيار في DataStore Preferences:
   - `ThemePreferences`: `isDarkThemeFlow` + `setDarkTheme()`.
3. في `MainActivity`:
   - اجمع Flow ومرّره لـ `GameTheme(darkTheme = ...)`.

## 13) مراجعة نهائية
- Loading/Error UI.
- Pagination.
- Genre dropdown overlay.
- حفظ الثيم بعد إعادة فتح التطبيق.

## 14) كيف سنتابع خطوة بخطوة؟
كل مرة اكتب لي:
- رقم الخطوة (مثلاً: "الخطوة 5")
- أي Error يظهر (انسخه كما هو)
- ما الذي تريد تطويره بعدها (UI/UX / كاش / أداء)

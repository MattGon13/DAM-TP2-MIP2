# Prompts usados

## Prompt 1 
### Goal
Introduce the agent to the application and giving it a role as a software engineer. Asking the agent to read all the markdown files, and give any recommendations to improve the implementation.
### Prompt used
You are a software engineer who is tasked to build a mobile android app. To develop this app, you must read all the mardown files present in the project in the /app path. After that, give me a list of recommendations to improve the implementation, if needed.

### Result

### Step 1: Android Project Setup

#### [NEW] Project scaffolding

Initialize an Android project via the command line with the required Gradle structure, or scaffold it manually with:
- Root `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties`
- `app/build.gradle.kts` with dependencies: Retrofit, Glide, RecyclerView, Navigation, ViewModel, LiveData, Material Design
- `AndroidManifest.xml` with internet permission and single activity

---

### Step 2: Data Models

#### [NEW] `model/CatImage.kt`
Data class with fields: `id`, `url`, `width`, `height`, `breeds`, `favourite`, `categories`

#### [NEW] `model/Breed.kt`
Data class for breed info from API

#### [NEW] `model/Favourite.kt`
Data class for favourite API responses (id, image_id, image object)

#### [NEW] `model/FavouriteRequest.kt`
Data class for POST body when creating a favourite

---

### Step 3: API Service & Repository

#### [NEW] `api/CatApiService.kt`
Retrofit interface with endpoints:
- `GET /images/search` — fetch random images (with optional `breed_ids`, `limit`, `has_breeds` query params)
- `GET /images/{id}` — get single image
- `GET /breeds` — list all breeds
- `GET /favourites` — list user favourites
- `POST /favourites` — create a favourite
- `DELETE /favourites/{id}` — remove a favourite

#### [NEW] `api/RetrofitClient.kt`
Singleton Retrofit builder with:
- Base URL: `https://api.thecatapi.com/v1/`
- API key interceptor header: `x-api-key`
- Gson converter factory

#### [NEW] `repository/CatRepository.kt`
Repository class wrapping `CatApiService` calls, exposing suspend functions

---

### Step 4: XML Layouts

#### [NEW] `res/layout/activity_main.xml`
FragmentContainerView + BottomNavigationView

#### [NEW] `res/layout/fragment_gallery.xml`
AutoCompleteTextView + refresh ImageButton + RecyclerView

#### [NEW] `res/layout/fragment_favourites.xml`
RecyclerView for favourites grid

#### [NEW] `res/layout/item_cat_image.xml`
ImageView + favourite button + category text

#### [NEW] `res/layout/item_favourite_image.xml`
ImageView + remove button

#### [NEW] `res/menu/bottom_nav_menu.xml`
Two items: Gallery & Favourites

#### [NEW] `res/navigation/nav_graph.xml`
Navigation graph with two fragment destinations

---

### Step 5 & 6: ViewModels + Repository Connection

#### [NEW] `viewmodel/GalleryViewModel.kt`
- `LiveData<List<CatImage>>` for images
- `LiveData<List<Breed>>` for autocomplete
- `LiveData<Boolean>` for loading state
- `LiveData<String?>` for errors
- Functions: `loadImages()`, `searchByBreed(breedId)`, `toggleFavourite(image)`, `loadBreeds()`

#### [NEW] `viewmodel/FavouritesViewModel.kt`
- `LiveData<List<Favourite>>` for favourites
- Functions: `loadFavourites()`, `removeFavourite(favouriteId)`

---

### Step 7 & 8: Views + ViewModel Connection

#### [NEW] `ui/MainActivity.kt`
Single activity hosting fragments with BottomNavigationView + NavController

#### [NEW] `ui/GalleryFragment.kt`
- Observes GalleryViewModel LiveData
- Sets up RecyclerView with GridLayoutManager(2)
- Sets up AutoCompleteTextView with breeds adapter
- Handles refresh button, search, and favourite toggle

#### [NEW] `ui/FavouritesFragment.kt`
- Observes FavouritesViewModel LiveData
- Sets up RecyclerView with GridLayoutManager(2)
- Handles remove favourite

#### [NEW] `adapter/CatImageAdapter.kt`
RecyclerView.Adapter for gallery grid items — loads images with Glide, shows category, favourite button

#### [NEW] `adapter/FavouriteImageAdapter.kt`
RecyclerView.Adapter for favourite grid items — loads images with Glide, remove button

## Prompt 2
### Goal
Ask the agent to implement the application step by step following the new implementation plan and all the other markdown files. Make sure that it asks for feedback during implementation.

### Prompt used
Follow the information on the markdown files and the new implementation plan, and implement the app step by step, asking for approval when needed.

### Result

1. **Android Project Scaffold**: Created the Android Gradle structure from scratch in the `app` directory.
   - Built the setup using [settings.gradle.kts](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/settings.gradle.kts) and [build.gradle.kts](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/build.gradle.kts).
   - Setup an [.env](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/.env) file management for the API Key so it's not hardcoded in source control.
2. **Data Models (`com.catllery.model`)**: Mapped the required TheCatAPI JSON structures.
   - [CatImage](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/java/com/catllery/model/CatImage.kt#5-14)
   - [Breed](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/java/com/catllery/model/Breed.kt#5-15)
   - [Favourite](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/java/com/catllery/model/Favourite.kt#5-12)
   - [FavouriteRequest](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/java/com/catllery/model/FavouriteRequest.kt#5-9)
3. **API Integration (`com.catllery.api & repository`)**: Used Retrofit with Coroutines.
   - [CatApiService](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/java/com/catllery/api/CatApiService.kt#16-50): Contains endpoints for fetching images, breeds, and favourites.
   - `RetrofitClient`: Includes interceptor to attach API key.
   - [CatRepository](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/java/com/catllery/repository/CatRepository.kt#11-83): Wraps API calls ensuring clean Architecture.
4. **Layout Configurations (`res/layout`)**:
   - Bottom navigation menu with "Gallery" and "Favourites".
   - [fragment_gallery.xml](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/res/layout/fragment_gallery.xml): AutoComplete Search + Refresh + Grid.
   - [fragment_favourites.xml](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/res/layout/fragment_favourites.xml): Favourites Grid.
   - Material Card components for Grid Items displaying image, buttons, and category.
5. **ViewModels (`com.catllery.viewmodel`)**: Implemented MVVM logic handling state (loading, error, content) via `LiveData`.
   - [GalleryViewModel](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/java/com/catllery/viewmodel/GalleryViewModel.kt#12-114) & [FavouritesViewModel](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/app/src/main/java/com/catllery/viewmodel/FavouritesViewModel.kt#11-56).
6. **Fragments and MainActivity (`com.catllery.ui`)**: Tied XML, Navigation Graph, ViewModels together using View binding lookups and Adapters.
7. **Adapters (`com.catllery.adapter`)**: Used `Glide` to load remote images.

## Validation and Issues Handled

- **Gradle Gradle Wrapper setup**: The system didn't have Gradle by default. Retrieved binary wrappers from an existing `CoolWeatherApp` project inside the workspace to allow hermetic building via `.gradlew`.
- **Java 25 Incompatibility**: The user's system runs Java 25.0.2 which is not supported by the current Kotlin compiler versions. Resolved by updating the `org.gradle.java.home` in [gradle.properties](file:///c:/ISEL/6_SEMESTRE/Desenvolvimento_de_Aplicacoes_Moveis/DAM-TP2/DAM-TP2-MIP-2/gradle.properties) to target Java 20 installed locally on the system.
- **Resource Compilation Error**: Missing application icon mapping caused compilation errors. Provided `ic_launcher` vector drawables dynamically to pass the assemble check.

## Prompt 3
### Goal
Make the agent fix bugs related with the project structure and graddle bugs.

### Prompt used
Please fix this following errors (error trace copied to prompt) and make the app have a structure of a Android studio project.

### Result
### Validation and Issues Handled

- **Gradle Gradle Wrapper setup**: The system didn't have Gradle by default. Retrieved binary wrappers from an existing `CoolWeatherApp` project inside the workspace to allow hermetic building via `.gradlew`.
- **Java 25 Incompatibility**: The user's system runs Java 25.0.2 which is not supported by the current Kotlin compiler versions. Resolved by updating the `org.gradle.java.home` in [gradle.properties] to target Java 20 installed locally on the system.
- **Resource Compilation Error**: Missing application icon mapping caused compilation errors. Provided `ic_launcher` vector drawables dynamically to pass the assemble check.

### Verification
- Succesfully executed `.\gradlew assembleDebug` compiling the complete app with 0 errors.
🥘 FlavorVault – Smart Recipe Finder
FlavorVault is a sophisticated Android application designed for modern home cooks. It bridges the gap between massive online recipe databases and the need for reliable offline access. Built with Kotlin and Jetpack Compose, it demonstrates a high-level "Offline-First" architecture using Room for local persistence and Supabase for cloud synchronization and authentication.

📂 Comprehensive Project Structure
The project follows Clean Architecture and MVVM (Model-View-ViewModel) to ensure a separation of concerns and a testable codebase.

🛠️ Detailed File Purpose & Workflow
1. Data Management (data/)
   RecipeRepository.kt: Acts as the single source of truth. It abstracts the data source from the UI, choosing between the Retrofit network caller and the Room local database.

SupabaseManager.kt: Integrates the Supabase GoTrue client to manage user sessions and secure cloud data synchronization.

2. User Interface (ui/)
   NavGraph.kt: Uses a centralized Routes object with pattern matching (details/{recipeId}). This prevents IllegalArgumentException by ensuring the navigation controller always finds a valid destination.

LandingScreen.kt: Features a 7-second delayed engagement popup. Using a LaunchedEffect timer, it encourages user conversion only after providing immediate value.

DetailScreen.kt: Handles complex UI states including ingredient mapping, instructions with TextAlign.Justify for readability, and YouTube integration via Intent.ACTION_VIEW.

3. Core Application Logic
   FlavorVaultApp.kt: A custom Application class that initializes the dependency graph (Database and Supabase) as soon as the app process starts, ensuring no "null-pointer" crashes during background tasks.

✨ Key "Power" Features
Offline-First Strategy: All bookmarked recipes are stored in a local SQLite database via Room. Your recipes are accessible in the kitchen, even with zero connectivity.

Modern Material 3 UI: Built entirely in Jetpack Compose, featuring LazyVerticalStaggeredGrid for the feed and ModalBottomSheet for authentication prompts.

Dynamic Search & Filtering: Real-time search using StateFlow and category-based filtering for a seamless browsing experience.

Cloud Synchronization: Logged-in users can sync their "Vault" across different Android devices using the Supabase backend.

🚀 Technical Requirements & Stack
Environment
JDK: 11

Min SDK: 24 (Android 8.0)

Target SDK: 34 (Android 14)

Design Pattern: MVVM with Clean Architecture

Core Packages & Dependencies
📖 How to Use
Browse & Search: Use the search bar on the Landing screen to find any recipe.

Wait for the Vault: After 7 seconds of browsing, the app will invite you to sign up.

View Details: Click any recipe to see full measurements and steps.

Watch Tutorial: Use the "Watch Tutorial" button to launch the official video guide on YouTube.

Bookmark: Tap the heart icon on any recipe to save it to your local offline Vault.

Access Vault: Navigate to the Profile screen (User icon) to view your saved recipes anytime.

com.example.flavorvault
├── data
│   ├── local              
│   │   ├── RecipeDatabase.kt    # Main Room DB entry point.
│   │   ├── RecipeDao.kt         # SQL queries for saving/deleting recipes.
│   │   └── entities/            
│   │       └── RecipeEntity.kt  # The Database Table definition for bookmarks.
│   ├── remote             
│   │   ├── RecipeApiService.kt  # Retrofit interface to fetch recipes from TheMealDB.
│   │   ├── SupabaseManager.kt   # Initializes Supabase for Auth and Cloud storage.
│   │   └── dto/                 
│   │       └── RecipeDto.kt     # Data classes for parsing API JSON responses.
│   └── repository         
│       ├── RecipeRepository.kt  # The "Brain" - decides to fetch from API or Room.
│       └── AuthRepository.kt    # Handles Login/Signup logic via Supabase.
├── ui
│   ├── theme              # Custom colors, typography, and Material 3 styling.
│   ├── components         # Reusable UI parts (RecipeCard, AuthPopup, etc.).
│   ├── navigation         
│   │   └── NavGraph.kt      # Manages screen transitions and ID passing.
│   └── screens
│       ├── landing        # The Home Feed with search and the 7-second popup logic.
│       ├── auth           # Login and Registration UI.
│       ├── detail         # Recipe instructions, ingredients, and bookmarking.
│       └── profile        # User's personal "Vault" showing saved recipes.
├── util                   # Utility classes for network state and constants.
└── FlavorVaultApp.kt      # Global Application class (Initializes DB on startup).

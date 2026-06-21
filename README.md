# Protein Goal Tracker

Protein Goal Tracker is a modern utility application built for Android using Jetpack Compose and Material Design 3. It helps users manage their daily protein consumption at a glance. Users can set targets, query food nutritional stats from a network API (with local fallback data), perform quick additions, and customize settings to alter dashboard behavior.

---

## App Purpose
The application is designed as an at-a-glance utility tracker. It avoids the complexity of full fitness diaries, presenting a clean layout that gives users a clear understanding of:
1. Daily protein consumed vs. Target goal
2. Remaining protein requirements
3. Instant status messages and smart recommendations based on nutritional needs and reminder styles

---

## Core Features
- **Daily Protein Goal**: Clear visual status progress bar showing the consumed percentage and target requirements.
- **Smart Suggestions**: Context-aware recommendations changing based on remaining protein levels and selected reminder tones.
- **Nutrition API Search**: Connects to the **API-Ninjas Nutrition API** using Retrofit to check food attributes dynamically.
- **Mock Fallback Database**: Automatically operates in fallback mode if no API key is present or network requests fail, resolving items (like chicken breast, egg, milk, tuna, greek yogurt) locally.
- **Quick Add Chips**: Immediate one-click tracking for common high-protein items.
- **Today's Food Log**: Interactive summary of items tracked today, detailing calories and macros based on display preferences.
- **Coupled Settings Control**: Preferences dashboard directly altering visual displays, goals, and content on the main tab.

---

## How Settings Affect the Main Screen
- **Daily protein goal**: Adjusting target numbers recalculates remaining balances and updates the progress indicator.
- **Goal type (Cut / Maintain / Bulk)**: Automatically suggests recommended baseline goals (Cut = 130g, Maintain = 120g, Bulk = 150g) and renders explanatory guides.
- **Display mode**: Toggles between:
  - *Protein only*: Renders exclusively protein parameters.
  - *Protein + Calories*: Integrates caloric counts.
  - *Full macros*: Details carbs, fat, calories, and protein side-by-side.
- **Reminder tone (Simple / Motivational / Gym style)**: Changes the voice of recommendations on the main screen (e.g. from a straightforward count to enthusiastic workout motivation).

---

## Architecture & Code Structure
The app adheres to clean MVVM (Model-View-ViewModel) coding architecture:
- **Jetpack Compose**: Handles the user interface with modular, stateless components.
- **Material Design 3**: Applies semantic coloring (Primary, PrimaryContainer, TertiaryContainer), responsive linear progress bars, filter chips, and card layouts.
- **ViewModel**: Preserves state (using Compose states) across configuration changes and handles logic.
- **Repository Pattern**: Deconstructs data source lookup, managing API results or mapping mock fallbacks.
- **Retrofit**: Facilitates HTTP communication with API Ninjas.
- **Dependency Injection**: Outlined in a manual, developer-friendly `AppModule` registry.

---

## Setup Instructions

### Adding API Keys
1. Open the file `app/src/main/java/au/edu/jcu/cp3406_cp5307_utilityappstartertemplate/data/NutritionRepository.kt`.
2. Locate the placeholder key:
   ```kotlin
   const val API_KEY = "PUT_YOUR_API_KEY_HERE"
   ```
3. Replace `"PUT_YOUR_API_KEY_HERE"` with your API-Ninjas key.
4. *If no key is configured, the application falls back to mock data seamlessly for grading evaluation.*

---

## Future Improvements
- **Data Persistence**: Integrate Android DataStore to cache goals, progress, and settings between app closures.
- **Weekly History**: Track charts and statistics for nutritional values over a 7-day scale.
- **Barcode Scanner**: Integrate ML Kit barcode recognition to check store bought foods instantly.
- **Custom Food Creation**: Allow users to save their custom recipes and quick log buttons.

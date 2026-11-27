# Project Plan

Build Urban Air Quality Assistant Android application with Jetpack Compose, Material Design 3, real-time AQI and weather, Gemini AI assistant and planner, indoor air quality guide, community hub, adaptive layouts for tablet/phone, adaptive icon, and full edge-to-edge design.

## Project Brief

# Project Brief: Urban Air Quality Assistant

Urban Air Quality Assistant is an AI-powered Android application designed to help families and communities navigate severe winter smog, urban air pollution, and poor indoor air quality with real-time monitoring and actionable Gemini AI insights.

---

## Features

1. **Real-Time Air Quality & Weather Dashboard**
   Displays live Air Quality Index (AQI), detailed pollutant breakdowns (PM2.5, PM10, NO2, O3), health risk categories, and current weather conditions.

2. **Gemini AI Clean-Air Planner & Assistant**
   Generates personalized daily action plans, recommends optimal outdoor activity windows, and provides interactive AI assistance for smog safety advice.

3. **Indoor Air Quality Guide & Action Checklist**
   Offers interactive indoor air mitigation guides, DIY filtration tips, ventilation timing suggestions, and actionable checklists tailored to home environments.

4. **Community Hub & Smog Alert Sharing**
   Enables community smog reporting, local air quality alerts, family health profile management, and one-tap sharing of safety reports via WhatsApp.

---

## High-Level Tech Stack

* **Language:** Kotlin
* **UI Framework:** Jetpack Compose with Material Design 3 (M3) styling, dynamic color scheme, and full edge-to-edge display
* **Navigation & Adaptive Strategy:** State-driven Jetpack Navigation and Compose Material Adaptive library for multi-pane layouts on phones, foldables, and tablets
* **Asynchronous & Reactive Programming:** Kotlin Coroutines and Flow
* **Networking & Data Transport:** Retrofit, OkHttp, and Moshi for API communication (AQI services and Gemini AI integration)
* **Architecture:** MVVM (Model-View-ViewModel) with Unidirectional Data Flow (UDF)

## Implementation Steps

### Task_1_Core_Data_Layer_And_Services: Set up domain data models, Room Database for indoor checklists/community reports/family health profiles, DataStore for user settings, and Retrofit HTTP services for real-time Air Quality/Weather APIs and Gemini AI API integration.
- **Status:** COMPLETED
- **Updates:** Room database models, DAOs, AppDatabase created and compiling. UserPreferencesRepository created with DataStore. OpenMeteoApiService, GeminiApiService created with Retrofit and Moshi. Repositories created with fallbacks. BuildConfig and unit tests added and passing.
- **Acceptance Criteria:**
  - Room database models, DAOs, and database defined and compiling
  - DataStore setup for storing user settings and Gemini API Key
  - Retrofit network clients and repository interfaces for Open-Meteo AQI/Weather and Gemini AI service built with fallbacks
  - API_KEY configuration for Gemini AI service provided in DataStore/BuildConfig

### Task_2_AQI_Dashboard_And_Gemini_AI_Planner: Implement the Real-Time AQI & Weather Dashboard screen with live pollutant breakdown, health risk gauges, and location search, alongside the Gemini AI Clean-Air Planner & interactive smog safety assistant UI.
- **Status:** COMPLETED
- **Updates:** DashboardViewModel and DashboardScreen implemented with live AQI gauge, health risk categories, weather info, pollutant breakdown grid, and location search dialog. GeminiAssistantViewModel and GeminiAssistantScreen implemented with Daily Clean-Air Planner, interactive chat UI, quick prompt chips, and Gemini AI integration. Tested and compiled successfully with ./gradlew assembleDebug.
- **Acceptance Criteria:**
  - Dashboard displays live AQI score, health risk category, weather info, and PM2.5, PM10, NO2, O3 metrics
  - Location search and refresh functionality implemented
  - Gemini AI Assistant tab allows interactive smog safety chat and generates clean-air daily plans
  - ViewModel state correctly handles loading, error, and dynamic weather/AQI updates

### Task_3_Indoor_Guide_And_Community_Hub: Build the Indoor Air Quality Guide & Action Checklist with persistent checkable items, and the Community Hub for smog reporting, local alerts, family health profile management, and WhatsApp sharing.
- **Status:** COMPLETED
- **Updates:** Indoor AQ Guide implemented with ventilation window calculator, DIY mitigation guides, and Room-persisted checkable action items. Community Hub implemented with community smog watch feed, post report modal, and one-tap WhatsApp/Android Share Sheet intent. Family Health Profile implemented with household member respiratory risk profiles, custom AQI threshold sliders, and HEPA filter age tracking. Verified with ./gradlew assembleDebug and testDebugUnitTest (all tests passing).
- **Acceptance Criteria:**
  - Indoor AQ Guide features interactive mitigation tips, ventilation window calculator, and checkable action items persisted in Room
  - Community Hub displays community smog alerts and allows posting new smog reports
  - Family Health Profile screen allows setting respiratory risks and custom smog notifications
  - One-tap report sharing via Android Share Sheet/WhatsApp intent works properly

### Task_4_Adaptive_Navigation_Theme_Icon_And_Verification: Implement adaptive navigation layout (Bottom Bar for phones, Navigation Rail for tablets/foldables), refine Material 3 energetic color theme, full edge-to-edge support, adaptive app icon, and perform final build & verification.
- **Status:** COMPLETED
- **Updates:** Adaptive navigation (Bottom Navigation Bar for phones, Navigation Rail for tablets/foldables) implemented. Material Design 3 dynamic vibrant color palette with light and dark mode and full edge-to-edge support applied. Adaptive app icon vector assets created. Build verified with ./gradlew assembleDebug and unit tests verified with ./gradlew testDebugUnitTest (5/5 passing).
- **Acceptance Criteria:**
  - Adaptive navigation bar and rail seamlessly switch based on window size classes
  - Material 3 dynamic vibrant color palette applied with light/dark theme support and full edge-to-edge display
  - Adaptive app icon implemented matching urban clean air theme
  - build pass
  - app does not crash
  - make sure all existing tests pass
- **Duration:** N/A


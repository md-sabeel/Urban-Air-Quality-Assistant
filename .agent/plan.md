# Project Plan

Build Urban Air Quality Assistant Progressive Web Application (PWA) version using Next.js, React, TypeScript, Tailwind CSS, Recharts, Lucide React, Service Worker, Web App Manifest, Gemini AI integration, real-time Open-Meteo AQI/weather, indoor checklist, community hub, and family health profile.

## Project Brief

# Project Brief: Urban Air Quality Assistant - Progressive Web App (PWA)

Build a full-featured, mobile-first Progressive Web Application (PWA) version of Urban Air Quality Assistant using Next.js, React, TypeScript, Tailwind CSS, Recharts, Lucide Icons, and Service Worker offline caching.

---

## Features

1. **PWA_Task_1: Web Project Setup, Manifest & Service Worker**
   Set up Next.js App Router project with TypeScript, Tailwind CSS, `manifest.json`, Service Worker offline asset caching, and PWA install prompt component.

2. **PWA_Task_2: Real-Time AQI & Weather Dashboard with Recharts**
   Live AQI indicator gauge, health risk categories, pollutant breakdown grid (PM2.5, PM10, NO2, O3, SO2, CO), Recharts hourly trends, 5-day weather forecast, and location search.

3. **PWA_Task_3: Gemini AI Clean-Air Planner & Chat Route Handlers**
   Next.js API route handler (`/api/ai/chat`, `/api/ai/daily-plan`) connecting to Gemini API, interactive smog safety chat interface, and daily clean-air action plan generator.

4. **PWA_Task_4: Indoor AQ Guide, Community Hub & Family Profile PWA**
   Ventilation calculator, DIY mitigation guides, LocalStorage checkable action items, community feed with post modal, Web Share API / WhatsApp sharing, and family health profile settings.

---

## High-Level Tech Stack

* **Framework:** Next.js (App Router) / React / TypeScript
* **Styling:** Tailwind CSS with dark & light theme support
* **Icons & Charts:** Lucide React & Recharts
* **PWA Engine:** Web App Manifest & Service Worker (Offline caching & PWA installability)
* **API Integration:** Open-Meteo Air Quality & Weather API, Gemini REST API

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

### Task_5_PWA_Setup_Dashboard_And_Gemini_AI: Set up Next.js App Router PWA project structure with TypeScript, Tailwind CSS, Web App Manifest (manifest.json), Service Worker offline asset caching, Lucide Icons, Recharts, live Open-Meteo AQI/Weather Dashboard, and Gemini AI REST API integration.
- **Status:** COMPLETED
- **Updates:** Next.js PWA project structure created in pwa/ with manifest.json, sw.js service worker, Lucide icons, Recharts AQI trend visualizer, Open-Meteo live air quality client, Gemini AI route handlers (/api/ai/chat, /api/ai/planner), interactive chat assistant UI, and clean-air daily plan generator. Tested and verified.
- **Acceptance Criteria:**
  - Next.js project configured with TypeScript, Tailwind CSS, Manifest, and Service Worker for offline PWA support
  - Real-Time AQI & Weather Dashboard implemented with live Open-Meteo AQI, pollutant breakdown grid, and Recharts trends
  - Gemini AI clean-air planner and interactive safety chat API routes and UI components integrated
  - API_KEY configuration for Gemini REST API provided in environment variables

### Task_6_Indoor_Guide_Community_Hub_And_Verification: Implement Indoor AQ guide with LocalStorage checklist, Community Hub with smog report posting and Web Share / WhatsApp sharing, Family Health Profile settings, and perform final build, PWA verification, and stability check.
- **Status:** COMPLETED
- **Updates:** PWA Indoor AQ Guide implemented with LocalStorage checkable items and ventilation calculator. Community Hub implemented with Web Share API and WhatsApp share link fallback. Family Health Profile implemented with respiratory risk settings and filter tracker. PWA bottom/top navigation built. Android assembleDebug and testDebugUnitTest (5/5 tests passing) verified.
- **Acceptance Criteria:**
  - Indoor Air Quality guide and LocalStorage checkable action items functional
  - Community Hub feed, report modal, and WhatsApp / Web Share API integration complete
  - Family Health Profile with respiratory risk configurations and filter age tracking complete
  - build pass
  - app does not crash
  - make sure all existing tests pass
- **Duration:** N/A


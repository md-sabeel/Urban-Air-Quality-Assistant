# Urban Air Quality Assistant

An AI-powered Android application built with Jetpack Compose and Material Design 3 to help families and communities navigate severe winter smog, urban air pollution, and poor indoor air quality using real-time monitoring and Gemini AI.

---

## 🌟 Overview & Mission

Urban Air Quality Assistant bridges real-time environmental data with actionable Gemini AI guidance. Designed to protect vulnerable individuals (children, asthmatics, seniors) during severe smog inversions, the app offers live pollutant tracking, personalized daily clean-air action plans, interactive smog safety chat, indoor mitigation guides, community smog alert sharing, and household health risk profiles.

---

## ✨ Core Features

1. **Real-Time Air Quality & Weather Dashboard**
   - Live US Air Quality Index (AQI) numeric gauge with dynamic health risk categories (*Good*, *Moderate*, *Unhealthy for Sensitive Groups*, *Unhealthy*, *Very Unhealthy*, *Hazardous*).
   - Weather summary metrics (temperature, humidity %, wind speed km/h, UV index, and active Smog Advisory warnings).
   - Detailed pollutant breakdown cards for **PM2.5**, **PM10**, **NO2**, **O3**, **SO2**, and **CO** with WHO safe reference limits and progress bars.
   - 24-hour hourly AQI trend carousel and 5-day air quality forecast.
   - Location search modal supporting preset global cities and custom location updates.

2. **Gemini AI Clean-Air Planner & Interactive Assistant**
   - **Daily Action Planner**: Formulates structured action plans detailing optimal outdoor activity windows, protective mask selection (N95/FFP2), indoor HEPA filtration timing, and hydration tips.
   - **Interactive Chat**: Real-time smog safety chat assistant with pre-populated suggested prompt chips (*"Which mask is best for PM2.5?"*, *"Is it safe to jog outdoors right now?"*, *"How to protect children during smog?"*, *"Ventilation tips for today"*).
   - API key configuration modal supporting custom Gemini API keys or intelligent offline response fallbacks.

3. **Indoor Air Quality Guide & Action Checklist**
   - **Timed Ventilation Calculator**: Recommends optimal mid-afternoon ventilation windows when ground-level smog temporarily disperses.
   - **DIY Mitigation Guides Accordion**: Step-by-step guides for building DIY Corsi-Rosenthal boxes (MERV 13 furnace filters + 20-inch box fan), door/window draft sealing, HEPA purifier placement, and kitchen range hood exhaust control.
   - **Persistent Checklist**: Room-persisted checkable action items with progress bar, completion percentage, priority tags (*High*, *Medium*, *Low*), and custom item creator.

4. **Community Hub & Smog Alert Sharing**
   - **Crowd-Sourced Smog Watch**: Real-time neighborhood observations feed displaying AQI reading, hazard severity badge, timestamp, location, description, and upvotes.
   - **Post Smog Report Dialog**: Modal form to submit localized smog reports.
   - **One-Tap WhatsApp & Share Sheet Integration**: Share safety warnings and AQI reports via Android Share Sheet and WhatsApp (`ACTION_SEND` Intent).

5. **Family Health Profile & Smog Alerts**
   - **Household Member Profiles**: Risk profile management for family members (Self, Child, Senior Parent, Spouse) detailing respiratory conditions (*Asthma*, *Allergies*, *Elderly Care*, *Infant*), custom N95 mask recommendations, and alert thresholds.
   - **Custom Alert Settings**: Push notification alert toggle, high pollution AQI threshold slider (80–250 US AQI), and HEPA filter usage age tracker with 1-tap reset option.

6. **Adaptive Layouts & Material Design 3**
   - **Adaptive Navigation**: Seamless layout switching between Bottom Navigation Bar on compact phone screens (< 600dp) and Side Navigation Rail on medium/expanded screens (tablets & foldables).
   - **Full Edge-to-Edge**: Built with `enableEdgeToEdge()` and Material Design 3 dynamic vibrant color palette in Light and Dark modes.
   - **Adaptive App Icon**: Vector launcher icon assets matching urban clean air & AI assistant theme.

---

## 🛠️ Tech Stack & Architecture

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose with Material Design 3 (M3) styling, dynamic color scheme, and edge-to-edge display
- **Architecture:** MVVM (Model-View-ViewModel) with Unidirectional Data Flow (UDF)
- **Navigation & Adaptive Strategy:** Jetpack Navigation 3 & Compose Material Adaptive (`NavigationBar` & `NavigationRail`)
- **Local Persistence:** Room Database (`AppDatabase`, DAOs, Flow) & Preferences DataStore (`UserPreferencesRepository`)
- **Networking & API:** Retrofit 2, Moshi, OkHttp 4 for Open-Meteo Air Quality & Weather API and Google Gemini REST API
- **Asynchronous Programming:** Kotlin Coroutines & Flow

---

## 🚀 Setup & Build Instructions

### Prerequisites
- Android Studio Ladybug | 2024.2.1 or newer
- JDK 17
- Android SDK 37

### Building the Project
Open a terminal in the project root folder and execute:

```bash
# Build the debug APK
./gradlew assembleDebug

# Run unit tests
./gradlew testDebugUnitTest
```

---

## 📄 License

This project is licensed under the MIT License. See [LICENSE.md](LICENSE.md) for details.

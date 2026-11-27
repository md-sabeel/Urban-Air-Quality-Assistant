package com.urbanairquality.app.data.local.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.urbanairquality.app.BuildConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_settings")

data class UserSettings(
    val locationName: String = "New York, NY",
    val latitude: Double = 40.7128,
    val longitude: Double = -74.0060,
    val useCelsius: Boolean = true,
    val geminiApiKey: String = "",
    val highPollutionAlertThreshold: Int = 150,
    val notificationsEnabled: Boolean = true,
    val airPurifierFilterAgeDays: Int = 45
)

class UserPreferencesRepository(private val context: Context) {

    private object PreferencesKeys {
        val LOCATION_NAME = stringPreferencesKey("location_name")
        val LATITUDE = doublePreferencesKey("latitude")
        val LONGITUDE = doublePreferencesKey("longitude")
        val USE_CELSIUS = booleanPreferencesKey("use_celsius")
        val GEMINI_API_KEY = stringPreferencesKey("gemini_api_key")
        val HIGH_POLLUTION_THRESHOLD = intPreferencesKey("high_pollution_threshold")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val AIR_PURIFIER_FILTER_AGE_DAYS = intPreferencesKey("air_purifier_filter_age_days")
    }

    val userSettingsFlow: Flow<UserSettings> = context.dataStore.data.map { preferences ->
        val savedKey = preferences[PreferencesKeys.GEMINI_API_KEY]
        val effectiveKey = if (!savedKey.isNullOrBlank()) savedKey else BuildConfig.GEMINI_API_KEY

        UserSettings(
            locationName = preferences[PreferencesKeys.LOCATION_NAME] ?: "New York, NY",
            latitude = preferences[PreferencesKeys.LATITUDE] ?: 40.7128,
            longitude = preferences[PreferencesKeys.LONGITUDE] ?: -74.0060,
            useCelsius = preferences[PreferencesKeys.USE_CELSIUS] ?: true,
            geminiApiKey = effectiveKey ?: "",
            highPollutionAlertThreshold = preferences[PreferencesKeys.HIGH_POLLUTION_THRESHOLD] ?: 150,
            notificationsEnabled = preferences[PreferencesKeys.NOTIFICATIONS_ENABLED] ?: true,
            airPurifierFilterAgeDays = preferences[PreferencesKeys.AIR_PURIFIER_FILTER_AGE_DAYS] ?: 45
        )
    }

    suspend fun updateLocation(name: String, lat: Double, lon: Double) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.LOCATION_NAME] = name
            preferences[PreferencesKeys.LATITUDE] = lat
            preferences[PreferencesKeys.LONGITUDE] = lon
        }
    }

    suspend fun updateGeminiApiKey(apiKey: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.GEMINI_API_KEY] = apiKey
        }
    }

    suspend fun updateTemperatureUnit(useCelsius: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.USE_CELSIUS] = useCelsius
        }
    }

    suspend fun updateThreshold(threshold: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.HIGH_POLLUTION_THRESHOLD] = threshold
        }
    }

    suspend fun updateNotifications(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.NOTIFICATIONS_ENABLED] = enabled
        }
    }

    suspend fun updateFilterAge(days: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.AIR_PURIFIER_FILTER_AGE_DAYS] = days
        }
    }
}

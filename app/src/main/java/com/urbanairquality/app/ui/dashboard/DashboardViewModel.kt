package com.urbanairquality.app.ui.dashboard

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.urbanairquality.app.data.local.db.AppDatabase
import com.urbanairquality.app.data.local.preferences.UserPreferencesRepository
import com.urbanairquality.app.data.local.preferences.UserSettings
import com.urbanairquality.app.data.model.AirQualityData
import com.urbanairquality.app.data.model.WeatherData
import com.urbanairquality.app.data.repository.AirQualityRepository
import com.urbanairquality.app.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DashboardUiState(
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val airQuality: AirQualityData? = null,
    val weather: WeatherData? = null,
    val locationName: String = "New York, NY",
    val latitude: Double = 40.7128,
    val longitude: Double = -74.0060,
    val errorMessage: String? = null,
    val userSettings: UserSettings = UserSettings()
)

data class CityLocation(
    val name: String,
    val latitude: Double,
    val longitude: Double
)

val PRESET_CITIES = listOf(
    CityLocation("New York, NY", 40.7128, -74.0060),
    CityLocation("Los Angeles, CA", 34.0522, -118.2437),
    CityLocation("London, UK", 51.5074, -0.1278),
    CityLocation("Tokyo, Japan", 35.6762, 139.6503),
    CityLocation("New Delhi, India", 28.6139, 77.2090),
    CityLocation("Beijing, China", 39.9042, 116.4074),
    CityLocation("Paris, France", 48.8566, 2.3522),
    CityLocation("Sydney, Australia", -33.8688, 151.2093),
    CityLocation("Lahore, Pakistan", 31.5204, 74.3587),
    CityLocation("São Paulo, Brazil", -23.5505, -46.6333)
)

class DashboardViewModel(application: Application) : AndroidViewModel(application) {

    private val userPrefsRepo = UserPreferencesRepository(application)
    private val airQualityRepo = AirQualityRepository()
    private val weatherRepo = WeatherRepository()

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            userPrefsRepo.userSettingsFlow.collectLatest { settings ->
                _uiState.update {
                    it.copy(
                        userSettings = settings,
                        locationName = settings.locationName,
                        latitude = settings.latitude,
                        longitude = settings.longitude
                    )
                }
                loadDashboardData(
                    lat = settings.latitude,
                    lon = settings.longitude,
                    locName = settings.locationName,
                    isRefresh = false
                )
            }
        }
    }

    fun loadDashboardData(
        lat: Double = _uiState.value.latitude,
        lon: Double = _uiState.value.longitude,
        locName: String = _uiState.value.locationName,
        isRefresh: Boolean = false
    ) {
        viewModelScope.launch {
            if (isRefresh) {
                _uiState.update { it.copy(isRefreshing = true) }
            } else {
                _uiState.update { it.copy(isLoading = true) }
            }

            val aqiResult = airQualityRepo.fetchAirQuality(lat, lon, locName)
            val weatherResult = weatherRepo.fetchWeather(lat, lon, locName)

            val fetchedAqi = aqiResult.getOrNull() ?: airQualityRepo.getFallbackAirQuality(locName)
            val fetchedWeather = weatherResult.getOrNull() ?: weatherRepo.getFallbackWeather(locName)

            _uiState.update {
                it.copy(
                    isLoading = false,
                    isRefreshing = false,
                    airQuality = fetchedAqi,
                    weather = fetchedWeather,
                    locationName = locName,
                    latitude = lat,
                    longitude = lon,
                    errorMessage = null
                )
            }
        }
    }

    fun selectCity(city: CityLocation) {
        viewModelScope.launch {
            userPrefsRepo.updateLocation(city.name, city.latitude, city.longitude)
        }
    }

    fun refreshData() {
        loadDashboardData(isRefresh = true)
    }

    fun dismissError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}

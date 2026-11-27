package com.urbanairquality.app.data.model

data class HourlyForecast(
    val time: String, // "12:00"
    val temperatureC: Double,
    val weatherCondition: String, // "Sunny", "Smoggy", "Cloudy", "Rain"
    val humidity: Int,
    val popPercentage: Int // Probability of precipitation
)

data class DailyForecast(
    val dayName: String, // "Today", "Thu", "Fri"
    val date: String,
    val maxTempC: Double,
    val minTempC: Double,
    val weatherCondition: String
)

data class WeatherData(
    val temperatureC: Double,
    val apparentTemperatureC: Double,
    val humidity: Int,
    val windSpeedKmH: Double,
    val windDirectionDegrees: Int,
    val uvIndex: Double,
    val weatherCondition: String, // e.g., "Heavy Smog", "Partly Cloudy", "Clear"
    val isSmogAlert: Boolean = false,
    val hourlyForecast: List<HourlyForecast> = emptyList(),
    val dailyForecast: List<DailyForecast> = emptyList(),
    val locationName: String = "Current Location"
)

package com.urbanairquality.app.data.remote

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CurrentAirQuality(
    @Json(name = "us_aqi") val usAqi: Double? = null,
    @Json(name = "pm2_5") val pm25: Double? = null,
    @Json(name = "pm10") val pm10: Double? = null,
    @Json(name = "nitrogen_dioxide") val no2: Double? = null,
    @Json(name = "ozone") val ozone: Double? = null,
    @Json(name = "sulphur_dioxide") val so2: Double? = null,
    @Json(name = "carbon_monoxide") val co: Double? = null
)

@JsonClass(generateAdapter = true)
data class HourlyAirQuality(
    @Json(name = "time") val time: List<String>? = null,
    @Json(name = "us_aqi") val usAqi: List<Double?>? = null,
    @Json(name = "pm2_5") val pm25: List<Double?>? = null
)

@JsonClass(generateAdapter = true)
data class OpenMeteoAirQualityResponse(
    @Json(name = "latitude") val latitude: Double? = null,
    @Json(name = "longitude") val longitude: Double? = null,
    @Json(name = "current") val current: CurrentAirQuality? = null,
    @Json(name = "hourly") val hourly: HourlyAirQuality? = null
)

@JsonClass(generateAdapter = true)
data class CurrentWeather(
    @Json(name = "temperature_2m") val temperature2m: Double? = null,
    @Json(name = "relative_humidity_2m") val relativeHumidity2m: Double? = null,
    @Json(name = "apparent_temperature") val apparentTemperature: Double? = null,
    @Json(name = "weather_code") val weatherCode: Int? = null,
    @Json(name = "wind_speed_10m") val windSpeed10m: Double? = null,
    @Json(name = "wind_direction_10m") val windDirection10m: Int? = null,
    @Json(name = "uv_index") val uvIndex: Double? = null
)

@JsonClass(generateAdapter = true)
data class HourlyWeather(
    @Json(name = "time") val time: List<String>? = null,
    @Json(name = "temperature_2m") val temperature2m: List<Double?>? = null,
    @Json(name = "weather_code") val weatherCode: List<Int?>? = null,
    @Json(name = "relative_humidity_2m") val relativeHumidity2m: List<Int?>? = null,
    @Json(name = "precipitation_probability") val precipitationProbability: List<Int?>? = null
)

@JsonClass(generateAdapter = true)
data class DailyWeather(
    @Json(name = "time") val time: List<String>? = null,
    @Json(name = "temperature_2m_max") val tempMax: List<Double?>? = null,
    @Json(name = "temperature_2m_min") val tempMin: List<Double?>? = null,
    @Json(name = "weather_code") val weatherCode: List<Int?>? = null
)

@JsonClass(generateAdapter = true)
data class OpenMeteoWeatherResponse(
    @Json(name = "latitude") val latitude: Double? = null,
    @Json(name = "longitude") val longitude: Double? = null,
    @Json(name = "current") val current: CurrentWeather? = null,
    @Json(name = "hourly") val hourly: HourlyWeather? = null,
    @Json(name = "daily") val daily: DailyWeather? = null
)

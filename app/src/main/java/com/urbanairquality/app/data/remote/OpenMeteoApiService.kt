package com.urbanairquality.app.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface OpenMeteoApiService {

    @GET("https://air-quality-api.open-meteo.com/v1/air-quality")
    suspend fun getAirQuality(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") currentParams: String = "us_aqi,pm2_5,pm10,nitrogen_dioxide,ozone,sulphur_dioxide,carbon_monoxide",
        @Query("hourly") hourlyParams: String = "us_aqi,pm2_5,pm10",
        @Query("forecast_days") forecastDays: Int = 7,
        @Query("timezone") timezone: String = "auto"
    ): OpenMeteoAirQualityResponse

    @GET("https://api.open-meteo.com/v1/forecast")
    suspend fun getWeatherForecast(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") currentParams: String = "temperature_2m,relative_humidity_2m,apparent_temperature,weather_code,wind_speed_10m,wind_direction_10m,uv_index",
        @Query("hourly") hourlyParams: String = "temperature_2m,weather_code,relative_humidity_2m,precipitation_probability",
        @Query("daily") dailyParams: String = "temperature_2m_max,temperature_2m_min,weather_code",
        @Query("timezone") timezone: String = "auto"
    ): OpenMeteoWeatherResponse
}

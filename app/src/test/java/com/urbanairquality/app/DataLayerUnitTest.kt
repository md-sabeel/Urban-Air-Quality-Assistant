package com.urbanairquality.app

import com.urbanairquality.app.data.model.AirQualityCategory
import com.urbanairquality.app.data.repository.AirQualityRepository
import com.urbanairquality.app.data.repository.GeminiRepository
import com.urbanairquality.app.data.repository.WeatherRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DataLayerUnitTest {

    @Test
    fun testAirQualityCategoryMapping() {
        assertEquals(AirQualityCategory.GOOD, AirQualityCategory.fromAqi(30))
        assertEquals(AirQualityCategory.MODERATE, AirQualityCategory.fromAqi(75))
        assertEquals(AirQualityCategory.UNHEALTHY_SENSITIVE, AirQualityCategory.fromAqi(130))
        assertEquals(AirQualityCategory.UNHEALTHY, AirQualityCategory.fromAqi(180))
        assertEquals(AirQualityCategory.VERY_UNHEALTHY, AirQualityCategory.fromAqi(250))
        assertEquals(AirQualityCategory.HAZARDOUS, AirQualityCategory.fromAqi(350))
    }

    @Test
    fun testAirQualityRepositoryFallback() {
        val repo = AirQualityRepository()
        val data = repo.getFallbackAirQuality("Test City")
        assertEquals("Test City", data.locationName)
        assertTrue(data.aqi > 0)
        assertTrue(data.hourlyForecast.isNotEmpty())
        assertTrue(data.dailyForecast.isNotEmpty())
    }

    @Test
    fun testWeatherRepositoryFallback() {
        val repo = WeatherRepository()
        val data = repo.getFallbackWeather("Test City")
        assertEquals("Test City", data.locationName)
        assertTrue(data.temperatureC > -50 && data.temperatureC < 60)
        assertTrue(data.hourlyForecast.isNotEmpty())
    }

    @Test
    fun testGeminiRepositoryOfflineResponse() = runTest {
        val repo = GeminiRepository()
        val plan = repo.generateDailyPlan(
            aqi = 165,
            location = "New York",
            familyProfiles = listOf("Leo (Son) - Asthma"),
            apiKey = ""
        )
        assertNotNull(plan)
        assertTrue(plan.contains("Daily Clean-Air Action Plan") || plan.contains("Optimal Outdoor Window"))
    }
}

package com.urbanairquality.app.data.model

enum class AirQualityCategory(
    val label: String,
    val description: String,
    val recommendation: String,
    val colorHex: String
) {
    GOOD(
        label = "Good",
        description = "Air quality is satisfactory, and air pollution poses little or no risk.",
        recommendation = "Enjoy outdoor activities freely. Great day to ventilate indoors.",
        colorHex = "#4CAF50" // Green
    ),
    MODERATE(
        label = "Moderate",
        description = "Air quality is acceptable. However, sensitive individuals may experience minor irritation.",
        recommendation = "Unusually sensitive people should consider reducing prolonged outdoor exertion.",
        colorHex = "#FBC02D" // Yellow/Amber
    ),
    UNHEALTHY_SENSITIVE(
        label = "Unhealthy for Sensitive Groups",
        description = "Members of sensitive groups (children, elderly, asthmatics) may experience health effects.",
        recommendation = "Sensitive individuals should wear N95 masks outdoors and use indoor air purifiers.",
        colorHex = "#FB8C00" // Orange
    ),
    UNHEALTHY(
        label = "Unhealthy",
        description = "Everyone may begin to experience health effects; sensitive groups may experience serious effects.",
        recommendation = "Wear N95/FFP2 mask outside. Keep windows closed and run HEPA air filtration.",
        colorHex = "#E53935" // Red
    ),
    VERY_UNHEALTHY(
        label = "Very Unhealthy",
        description = "Health alert: everyone may experience more serious health effects.",
        recommendation = "Avoid all outdoor exertion. Use high-efficiency indoor air purifiers.",
        colorHex = "#8E24AA" // Purple
    ),
    HAZARDOUS(
        label = "Hazardous",
        description = "Health warnings of emergency conditions. The entire population is more likely to be affected.",
        recommendation = "Remain indoors, seal drafty windows/doors, and run continuous air purification.",
        colorHex = "#B71C1C" // Deep Maroon
    );

    companion object {
        fun fromAqi(aqi: Int): AirQualityCategory {
            return when {
                aqi <= 50 -> GOOD
                aqi <= 100 -> MODERATE
                aqi <= 150 -> UNHEALTHY_SENSITIVE
                aqi <= 200 -> UNHEALTHY
                aqi <= 300 -> VERY_UNHEALTHY
                else -> HAZARDOUS
            }
        }
    }
}

data class HourlyAqi(
    val time: String, // e.g. "14:00"
    val aqi: Int,
    val category: AirQualityCategory
)

data class DailyAqi(
    val dayName: String, // e.g. "Mon", "Tue"
    val date: String,    // e.g. "2025-02-28"
    val maxAqi: Int,
    val minAqi: Int,
    val category: AirQualityCategory
)

data class AirQualityData(
    val aqi: Int,
    val category: AirQualityCategory = AirQualityCategory.fromAqi(aqi),
    val primaryPollutant: String = "PM2.5",
    val pm25: Double,
    val pm10: Double,
    val no2: Double,
    val o3: Double,
    val so2: Double = 3.5,
    val co: Double = 0.8,
    val locationName: String = "Current Location",
    val healthAdvice: String = category.recommendation,
    val hourlyForecast: List<HourlyAqi> = emptyList(),
    val dailyForecast: List<DailyAqi> = emptyList(),
    val timestamp: Long = System.currentTimeMillis()
)

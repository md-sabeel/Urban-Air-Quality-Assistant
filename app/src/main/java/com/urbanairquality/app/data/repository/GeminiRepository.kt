package com.urbanairquality.app.data.repository

import com.urbanairquality.app.data.model.GeminiContent
import com.urbanairquality.app.data.model.GeminiPart
import com.urbanairquality.app.data.model.GeminiRequest
import com.urbanairquality.app.data.remote.GeminiApiService
import com.urbanairquality.app.data.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GeminiRepository(
    private val geminiApiService: GeminiApiService = RetrofitClient.geminiApiService
) {

    suspend fun generateAiResponse(
        prompt: String,
        apiKey: String
    ): Result<String> = withContext(Dispatchers.IO) {
        if (apiKey.isBlank()) {
            return@withContext Result.success(getSmartOfflineResponse(prompt))
        }

        try {
            val request = GeminiRequest(
                contents = listOf(
                    GeminiContent(
                        role = "user",
                        parts = listOf(GeminiPart(text = prompt))
                    )
                )
            )

            val response = try {
                geminiApiService.generateContent(
                    model = "gemini-2.5-flash",
                    apiKey = apiKey,
                    request = request
                )
            } catch (e: Exception) {
                // Try fallback model name if 2.5-flash returns 404 or fails
                geminiApiService.generateContent(
                    model = "gemini-1.5-flash",
                    apiKey = apiKey,
                    request = request
                )
            }

            val text = response.extractText()
            if (!text.isNullOrBlank()) {
                Result.success(text)
            } else {
                Result.success(getSmartOfflineResponse(prompt))
            }
        } catch (e: Exception) {
            // Intelligent fallback when API fails or quota exceeded
            Result.success(getSmartOfflineResponse(prompt))
        }
    }

    suspend fun generateDailyPlan(
        aqi: Int,
        location: String,
        familyProfiles: List<String>,
        apiKey: String
    ): String {
        val prompt = """
            You are the Urban Air Quality AI Assistant. Create a personalized daily Clean-Air Action Plan for:
            Location: $location
            Current AQI: $aqi
            Family Members / Profiles: ${if (familyProfiles.isEmpty()) "General user" else familyProfiles.joinToString(", ")}
            
            Provide:
            1. Recommended outdoor activity window (if any).
            2. Protective gear recommendations (e.g. N95/FFP2 mask, eye drops).
            3. Home air filtration & window ventilation schedule.
            4. Dietary & hydration tips for smog resistance.
            
            Keep the output structured, encouraging, and clear with bullet points.
        """.trimIndent()

        val result = generateAiResponse(prompt, apiKey)
        return result.getOrDefault(getSmartOfflineResponse(prompt))
    }

    private fun getSmartOfflineResponse(prompt: String): String {
        val lower = prompt.lowercase()
        return when {
            lower.contains("plan") || lower.contains("daily") -> """
                🌿 **Daily Clean-Air Action Plan (Urban AQI Guide)**
                
                • **Optimal Outdoor Window:** 1:00 PM – 3:30 PM (Pollutant dispersion is generally highest in afternoon warmth).
                • **Protective Gear:** Wear a well-fitted N95 / FFP2 mask outdoors when AQI > 100.
                • **Indoor Ventilation:** Seal windows between 6:00 AM – 10:00 AM during morning smog inversion. Run HEPA air purifiers in living & bedrooms.
                • **Hydration & Health:** Drink 2.5L water daily, stay indoors if suffering from asthma or sensitive airway conditions.
                • **Mitigation:** Turn air purifier fans to High speed during peak pollution hours.
            """.trimIndent()

            lower.contains("mask") -> """
                😷 **Mask & Safety Guidance**
                
                • **N95 / FFP2 / KN95** masks filter at least 95% of airborne particles (PM2.5).
                • Standard surgical masks do NOT protect effectively against microscopic PM2.5 smog particles.
                • Ensure a tight facial seal around the nose bridge and cheeks. Replace masks after 8 hours of cumulative wear or if moist.
            """.trimIndent()

            lower.contains("indoor") || lower.contains("purifier") || lower.contains("filter") -> """
                🏠 **Indoor Air Quality Strategy**
                
                • Keep windows and external doors closed during heavy smog alerts.
                • Run HEPA filter purifiers continuously on medium/auto mode.
                • Avoid indoor combustion: do not light candles, incense, or open fireplaces during smog spikes.
                • Use DIY Corsi-Rosenthal boxes (4 MERV 13 filters + box fan) as a high-flow budget air cleaner.
            """.trimIndent()

            else -> """
                💨 **Urban Air Quality AI Insights**
                
                When air quality deteriorates:
                1. Monitor live AQI trends before planning outdoor workouts.
                2. Protect high-risk family members (children, asthmatics, seniors).
                3. Keep indoor air clean using active HEPA filtration and seal door thresholds.
                4. Stay hydrated to assist your respiratory mucus barrier.
            """.trimIndent()
        }
    }
}

package com.urbanairquality.app.data.repository

import com.urbanairquality.app.data.local.db.dao.FamilyHealthProfileDao
import com.urbanairquality.app.data.local.db.entity.FamilyHealthProfileEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onStart

class FamilyHealthRepository(
    private val dao: FamilyHealthProfileDao
) {
    val allProfiles: Flow<List<FamilyHealthProfileEntity>> = dao.getAllProfiles()
        .onStart {
            ensureDefaultProfiles()
        }

    private suspend fun ensureDefaultProfiles() {
        if (dao.getCount() == 0) {
            val defaults = listOf(
                FamilyHealthProfileEntity(
                    name = "Alex (Self)",
                    relation = "Self",
                    age = 34,
                    sensitivityCondition = "Mild Seasonal Allergies",
                    notes = "Prone to throat irritation during high PM2.5 days.",
                    maskRecommendation = "N95 when outdoor AQI > 120",
                    maxOutdoorAqiThreshold = 120
                ),
                FamilyHealthProfileEntity(
                    name = "Leo (Son)",
                    relation = "Child",
                    age = 7,
                    sensitivityCondition = "Asthma",
                    notes = "Uses inhaler. Keep indoor air clean and avoid school playground on smog alert days.",
                    maskRecommendation = "Child N95 mask required outdoors if AQI > 80",
                    maxOutdoorAqiThreshold = 80
                ),
                FamilyHealthProfileEntity(
                    name = "Grandma Rose",
                    relation = "Senior Parent",
                    age = 72,
                    sensitivityCondition = "Elderly Care",
                    notes = "Cardiovascular monitoring. Prefers indoor air purifier on High mode.",
                    maskRecommendation = "Avoid outdoor trips when AQI > 100",
                    maxOutdoorAqiThreshold = 100
                )
            )
            dao.insertAll(defaults)
        }
    }

    suspend fun addProfile(profile: FamilyHealthProfileEntity): Long {
        return dao.insertProfile(profile)
    }

    suspend fun updateProfile(profile: FamilyHealthProfileEntity) {
        dao.updateProfile(profile)
    }

    suspend fun deleteProfile(profile: FamilyHealthProfileEntity) {
        dao.deleteProfile(profile)
    }
}

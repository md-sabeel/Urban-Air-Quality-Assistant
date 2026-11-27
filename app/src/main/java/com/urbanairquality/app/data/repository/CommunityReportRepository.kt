package com.urbanairquality.app.data.repository

import com.urbanairquality.app.data.local.db.dao.CommunityReportDao
import com.urbanairquality.app.data.local.db.entity.CommunityReportEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onStart

class CommunityReportRepository(
    private val dao: CommunityReportDao
) {
    val allReports: Flow<List<CommunityReportEntity>> = dao.getAllReports()
        .onStart {
            ensureDefaultReports()
        }

    private suspend fun ensureDefaultReports() {
        if (dao.getCount() == 0) {
            val now = System.currentTimeMillis()
            val defaults = listOf(
                CommunityReportEntity(
                    authorName = "Elena R.",
                    locationName = "Downtown Tech Hub",
                    aqiReading = 168,
                    hazardLevel = "Severe",
                    observation = "Heavy localized vehicular smog and dust. Visibility under 500m. Wear N95 masks!",
                    timestamp = now - (35 * 60 * 1000),
                    upvotes = 24,
                    isUserSubmitted = false
                ),
                CommunityReportEntity(
                    authorName = "Marcus K.",
                    locationName = "North Industrial District",
                    aqiReading = 195,
                    hazardLevel = "Hazardous",
                    observation = "Pungent smoke odor near thermal power station. Avoid outdoor running today.",
                    timestamp = now - (2 * 60 * 60 * 1000),
                    upvotes = 42,
                    isUserSubmitted = false
                ),
                CommunityReportEntity(
                    authorName = "Sarah L.",
                    locationName = "Westside Botanical Park",
                    aqiReading = 92,
                    hazardLevel = "Moderate",
                    observation = "Air feels much fresher near park greenery. Good spot for light walking.",
                    timestamp = now - (4 * 60 * 60 * 1000),
                    upvotes = 15,
                    isUserSubmitted = false
                )
            )
            dao.insertAll(defaults)
        }
    }

    suspend fun addReport(report: CommunityReportEntity): Long {
        return dao.insertReport(report)
    }

    suspend fun upvoteReport(id: Long) {
        dao.upvoteReport(id)
    }

    suspend fun deleteReport(report: CommunityReportEntity) {
        dao.deleteReport(report)
    }
}

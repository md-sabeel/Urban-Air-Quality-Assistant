package com.urbanairquality.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "community_reports")
data class CommunityReportEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val authorName: String,
    val locationName: String,
    val aqiReading: Int,
    val hazardLevel: String, // e.g. "Low", "Moderate", "Severe", "Hazardous"
    val observation: String,
    val timestamp: Long = System.currentTimeMillis(),
    val upvotes: Int = 0,
    val isUserSubmitted: Boolean = false,
    val photoUri: String? = null
)

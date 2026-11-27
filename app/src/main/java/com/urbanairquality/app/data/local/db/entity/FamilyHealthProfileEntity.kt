package com.urbanairquality.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "family_health_profiles")
data class FamilyHealthProfileEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val relation: String, // e.g., "Self", "Child", "Parent", "Spouse"
    val age: Int,
    val sensitivityCondition: String, // e.g., "Asthma", "Allergies", "Elderly Care", "Infant", "None"
    val notes: String = "",
    val maskRecommendation: String = "N95 recommended on high smog days",
    val maxOutdoorAqiThreshold: Int = 100 // Alert when AQI > this value
)

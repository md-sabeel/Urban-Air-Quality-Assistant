package com.urbanairquality.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "indoor_checklist")
data class IndoorChecklistEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val category: String, // e.g., "Air Filtration", "Ventilation", "Seal & Protect", "HVAC Maintenance"
    val title: String,
    val description: String,
    val isCompleted: Boolean = false,
    val isCustom: Boolean = false,
    val priority: String = "Medium" // "High", "Medium", "Low"
)

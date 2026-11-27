package com.urbanairquality.app.data.repository

import com.urbanairquality.app.data.local.db.dao.IndoorChecklistDao
import com.urbanairquality.app.data.local.db.entity.IndoorChecklistEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onStart

class IndoorChecklistRepository(
    private val dao: IndoorChecklistDao
) {
    val allChecklistItems: Flow<List<IndoorChecklistEntity>> = dao.getAllChecklistItems()
        .onStart {
            ensureDefaultData()
        }

    private suspend fun ensureDefaultData() {
        if (dao.getCount() == 0) {
            val defaults = listOf(
                IndoorChecklistEntity(
                    category = "Air Filtration",
                    title = "Inspect & Replace HEPA Filters",
                    description = "Check main room purifier filter status. Replace every 3-6 months in high smog seasons.",
                    priority = "High"
                ),
                IndoorChecklistEntity(
                    category = "Seal & Protect",
                    title = "Seal Drafty Doors & Windows",
                    description = "Use foam tape or draft stoppers on external doors to prevent PM2.5 infiltration.",
                    priority = "High"
                ),
                IndoorChecklistEntity(
                    category = "Ventilation",
                    title = "Timed Mid-Day Ventilation",
                    description = "Open windows briefly (10-15 mins) only during lowest pollution hours (usually 1 PM - 3 PM).",
                    priority = "Medium"
                ),
                IndoorChecklistEntity(
                    category = "HVAC Maintenance",
                    title = "Set HVAC to Internal Recirculation",
                    description = "Ensure air conditioning or heating unit recirculates internal air rather than drawing outside smog.",
                    priority = "Medium"
                ),
                IndoorChecklistEntity(
                    category = "DIY Mitigation",
                    title = "Assemble DIY Corsi-Rosenthal Air Filter",
                    description = "Attach 4 MERV-13 furnace filters to a 20-inch box fan for high-CADR low-cost air cleaning.",
                    priority = "Low"
                )
            )
            dao.insertAll(defaults)
        }
    }

    suspend fun toggleCompleted(id: Long, completed: Boolean) {
        dao.setCompleted(id, completed)
    }

    suspend fun addItem(item: IndoorChecklistEntity): Long {
        return dao.insertItem(item)
    }

    suspend fun deleteItem(item: IndoorChecklistEntity) {
        dao.deleteItem(item)
    }
}

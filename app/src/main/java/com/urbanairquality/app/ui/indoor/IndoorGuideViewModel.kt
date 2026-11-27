package com.urbanairquality.app.ui.indoor

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.urbanairquality.app.data.local.db.AppDatabase
import com.urbanairquality.app.data.local.db.entity.IndoorChecklistEntity
import com.urbanairquality.app.data.repository.AirQualityRepository
import com.urbanairquality.app.data.repository.IndoorChecklistRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class VentilationRecommendation(
    val recommendedTimeWindow: String = "1:30 PM - 3:30 PM",
    val targetAqi: Int = 85,
    val recommendationSummary: String = "Mid-afternoon solar heating creates thermal updrafts that temporarily disperse ground-level winter smog. Keep windows open for 15-20 mins max during this window.",
    val isSafeToVentilate: Boolean = true
)

data class IndoorGuideUiState(
    val checklistItems: List<IndoorChecklistEntity> = emptyList(),
    val completedCount: Int = 0,
    val totalCount: Int = 0,
    val completionPercentage: Float = 0f,
    val ventilationInfo: VentilationRecommendation = VentilationRecommendation(),
    val isLoading: Boolean = true
)

class IndoorGuideViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val checklistRepo = IndoorChecklistRepository(db.indoorChecklistDao())
    private val airQualityRepo = AirQualityRepository()

    private val _uiState = MutableStateFlow(IndoorGuideUiState())
    val uiState: StateFlow<IndoorGuideUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            checklistRepo.allChecklistItems.collectLatest { items ->
                val completed = items.count { it.isCompleted }
                val total = items.size
                val percentage = if (total > 0) completed.toFloat() / total.toFloat() else 0f

                _uiState.update {
                    it.copy(
                        checklistItems = items,
                        completedCount = completed,
                        totalCount = total,
                        completionPercentage = percentage,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun toggleItemCompleted(item: IndoorChecklistEntity) {
        viewModelScope.launch {
            checklistRepo.toggleCompleted(item.id, !item.isCompleted)
        }
    }

    fun addCustomItem(title: String, category: String, description: String, priority: String) {
        viewModelScope.launch {
            checklistRepo.addItem(
                IndoorChecklistEntity(
                    category = category,
                    title = title,
                    description = description,
                    priority = priority,
                    isCustom = true,
                    isCompleted = false
                )
            )
        }
    }

    fun deleteItem(item: IndoorChecklistEntity) {
        viewModelScope.launch {
            checklistRepo.deleteItem(item)
        }
    }
}

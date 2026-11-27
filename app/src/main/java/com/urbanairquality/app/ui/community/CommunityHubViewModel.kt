package com.urbanairquality.app.ui.community

import android.app.Application
import android.content.Context
import android.content.Intent
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.urbanairquality.app.data.local.db.AppDatabase
import com.urbanairquality.app.data.local.db.entity.CommunityReportEntity
import com.urbanairquality.app.data.repository.CommunityReportRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CommunityHubUiState(
    val reports: List<CommunityReportEntity> = emptyList(),
    val isLoading: Boolean = true,
    val totalAlertsCount: Int = 0
)

class CommunityHubViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val communityRepo = CommunityReportRepository(db.communityReportDao())

    private val _uiState = MutableStateFlow(CommunityHubUiState())
    val uiState: StateFlow<CommunityHubUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            communityRepo.allReports.collectLatest { list ->
                _uiState.update {
                    it.copy(
                        reports = list,
                        totalAlertsCount = list.size,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun submitReport(
        authorName: String,
        locationName: String,
        aqiReading: Int,
        hazardLevel: String,
        observation: String
    ) {
        viewModelScope.launch {
            communityRepo.addReport(
                CommunityReportEntity(
                    authorName = authorName.ifBlank { "Anonymous Reporter" },
                    locationName = locationName.ifBlank { "Local District" },
                    aqiReading = aqiReading,
                    hazardLevel = hazardLevel,
                    observation = observation.ifBlank { "High particulate matter smog observed." },
                    isUserSubmitted = true
                )
            )
        }
    }

    fun upvoteReport(id: Long) {
        viewModelScope.launch {
            communityRepo.upvoteReport(id)
        }
    }

    fun shareReport(context: Context, report: CommunityReportEntity) {
        val shareText = """
            ⚠️ *Urban Smog Community Alert* ⚠️
            
            📍 *Location:* ${report.locationName}
            📊 *AQI Reading:* ${report.aqiReading} US AQI (${report.hazardLevel})
            🗣️ *Observation:* "${report.observation}"
            👤 *Reported by:* ${report.authorName}
            
            Stay protected! Wear N95 masks outdoors & check Urban Air Quality Assistant for live updates.
        """.trimIndent()

        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, shareText)
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, "Share Smog Alert via")
        shareIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(shareIntent)
    }
}

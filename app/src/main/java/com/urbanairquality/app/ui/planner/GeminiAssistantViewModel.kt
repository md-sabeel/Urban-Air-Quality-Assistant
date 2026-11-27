package com.urbanairquality.app.ui.planner

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.urbanairquality.app.data.local.db.AppDatabase
import com.urbanairquality.app.data.local.preferences.UserPreferencesRepository
import com.urbanairquality.app.data.repository.FamilyHealthRepository
import com.urbanairquality.app.data.repository.GeminiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val sender: String, // "user" or "assistant"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)

data class GeminiAssistantUiState(
    val chatMessages: List<ChatMessage> = emptyList(),
    val isGeneratingPlan: Boolean = false,
    val isSendingMessage: Boolean = false,
    val dailyPlan: String? = null,
    val geminiApiKey: String = "",
    val locationName: String = "New York, NY",
    val currentAqi: Int = 125,
    val familyProfilesSummary: List<String> = emptyList(),
    val errorMessage: String? = null
)

class GeminiAssistantViewModel(application: Application) : AndroidViewModel(application) {

    private val geminiRepo = GeminiRepository()
    private val userPrefsRepo = UserPreferencesRepository(application)
    private val familyHealthRepo = FamilyHealthRepository(
        AppDatabase.getInstance(application).familyHealthProfileDao()
    )

    private val _uiState = MutableStateFlow(GeminiAssistantUiState())
    val uiState: StateFlow<GeminiAssistantUiState> = _uiState.asStateFlow()

    init {
        // Welcome message
        val welcomeMsg = ChatMessage(
            sender = "assistant",
            text = "Hello! I am your Gemini Clean-Air Assistant. Ask me anything about winter smog safety, mask selection, indoor air purification, or press 'Generate Plan' to build a custom daily action strategy!"
        )
        _uiState.update { it.copy(chatMessages = listOf(welcomeMsg)) }

        viewModelScope.launch {
            userPrefsRepo.userSettingsFlow.collectLatest { settings ->
                _uiState.update {
                    it.copy(
                        geminiApiKey = settings.geminiApiKey,
                        locationName = settings.locationName
                    )
                }
            }
        }

        viewModelScope.launch {
            familyHealthRepo.allProfiles.collectLatest { profiles ->
                val summaries = profiles.map { "${it.name} (${it.sensitivityCondition})" }
                _uiState.update { it.copy(familyProfilesSummary = summaries) }
            }
        }
    }

    fun sendMessage(userText: String) {
        if (userText.isBlank()) return

        val userMessage = ChatMessage(sender = "user", text = userText.trim())
        _uiState.update {
            it.copy(
                chatMessages = it.chatMessages + userMessage,
                isSendingMessage = true,
                errorMessage = null
            )
        }

        viewModelScope.launch {
            val apiKey = _uiState.value.geminiApiKey
            val prompt = "Context: Current location is ${_uiState.value.locationName}, AQI level is ${_uiState.value.currentAqi}.\nUser Query: $userText"

            val result = geminiRepo.generateAiResponse(prompt, apiKey)
            val assistantText = result.getOrElse { "Sorry, I couldn't generate a response. Please try again." }

            val assistantMsg = ChatMessage(sender = "assistant", text = assistantText)

            _uiState.update {
                it.copy(
                    chatMessages = it.chatMessages + assistantMsg,
                    isSendingMessage = false
                )
            }
        }
    }

    fun generateDailyPlan(aqi: Int = _uiState.value.currentAqi, location: String = _uiState.value.locationName) {
        _uiState.update { it.copy(isGeneratingPlan = true, errorMessage = null) }

        viewModelScope.launch {
            val apiKey = _uiState.value.geminiApiKey
            val profiles = _uiState.value.familyProfilesSummary

            val plan = geminiRepo.generateDailyPlan(
                aqi = aqi,
                location = location,
                familyProfiles = profiles,
                apiKey = apiKey
            )

            _uiState.update {
                it.copy(
                    dailyPlan = plan,
                    isGeneratingPlan = false
                )
            }
        }
    }

    fun updateApiKey(newKey: String) {
        viewModelScope.launch {
            userPrefsRepo.updateGeminiApiKey(newKey.trim())
        }
    }

    fun clearChat() {
        val welcomeMsg = ChatMessage(
            sender = "assistant",
            text = "Chat cleared. How can I assist you with air quality and smog protection today?"
        )
        _uiState.update { it.copy(chatMessages = listOf(welcomeMsg)) }
    }
}

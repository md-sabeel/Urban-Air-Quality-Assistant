package com.urbanairquality.app.ui.profile

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.urbanairquality.app.data.local.db.AppDatabase
import com.urbanairquality.app.data.local.db.entity.FamilyHealthProfileEntity
import com.urbanairquality.app.data.local.preferences.UserPreferencesRepository
import com.urbanairquality.app.data.local.preferences.UserSettings
import com.urbanairquality.app.data.repository.FamilyHealthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FamilyHealthProfileUiState(
    val profiles: List<FamilyHealthProfileEntity> = emptyList(),
    val userSettings: UserSettings = UserSettings(),
    val isLoading: Boolean = true
)

class FamilyHealthProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val familyRepo = FamilyHealthRepository(db.familyHealthProfileDao())
    private val userPrefsRepo = UserPreferencesRepository(application)

    private val _uiState = MutableStateFlow(FamilyHealthProfileUiState())
    val uiState: StateFlow<FamilyHealthProfileUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            familyRepo.allProfiles.collectLatest { list ->
                _uiState.update { it.copy(profiles = list, isLoading = false) }
            }
        }

        viewModelScope.launch {
            userPrefsRepo.userSettingsFlow.collectLatest { settings ->
                _uiState.update { it.copy(userSettings = settings) }
            }
        }
    }

    fun addProfile(
        name: String,
        relation: String,
        age: Int,
        sensitivityCondition: String,
        notes: String,
        threshold: Int
    ) {
        viewModelScope.launch {
            val maskRec = when (sensitivityCondition) {
                "Asthma", "Infant" -> "High protection N95 required outdoors when AQI > 80"
                "Elderly Care" -> "Avoid outdoor exposure when AQI > 100; run indoor air purifier"
                "Allergies" -> "N95 mask recommended when AQI > 120"
                else -> "Standard N95 mask when AQI > 150"
            }

            familyRepo.addProfile(
                FamilyHealthProfileEntity(
                    name = name.ifBlank { "Family Member" },
                    relation = relation,
                    age = age,
                    sensitivityCondition = sensitivityCondition,
                    notes = notes,
                    maskRecommendation = maskRec,
                    maxOutdoorAqiThreshold = threshold
                )
            )
        }
    }

    fun updateProfile(profile: FamilyHealthProfileEntity) {
        viewModelScope.launch {
            familyRepo.updateProfile(profile)
        }
    }

    fun deleteProfile(profile: FamilyHealthProfileEntity) {
        viewModelScope.launch {
            familyRepo.deleteProfile(profile)
        }
    }

    fun updateAlertThreshold(threshold: Int) {
        viewModelScope.launch {
            userPrefsRepo.updateThreshold(threshold)
        }
    }

    fun updateNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            userPrefsRepo.updateNotifications(enabled)
        }
    }

    fun updateFilterAge(days: Int) {
        viewModelScope.launch {
            userPrefsRepo.updateFilterAge(days)
        }
    }
}

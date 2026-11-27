package com.urbanairquality.app.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.FilterAlt
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.urbanairquality.app.data.local.db.entity.FamilyHealthProfileEntity
import com.urbanairquality.app.ui.theme.UrbanAirQualityAssistantTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamilyHealthProfileScreen(
    viewModel: FamilyHealthProfileViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    FamilyHealthProfileContent(
        uiState = uiState,
        onToggleNotifications = { viewModel.updateNotificationsEnabled(it) },
        onThresholdChange = { viewModel.updateAlertThreshold(it) },
        onFilterAgeChange = { viewModel.updateFilterAge(it) },
        onDeleteProfile = { viewModel.deleteProfile(it) },
        onOpenAddDialog = { showAddDialog = true }
    )

    if (showAddDialog) {
        AddFamilyProfileDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { name, relation, age, sensitivity, notes, threshold ->
                viewModel.addProfile(name, relation, age, sensitivity, notes, threshold)
                showAddDialog = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FamilyHealthProfileContent(
    uiState: FamilyHealthProfileUiState,
    onToggleNotifications: (Boolean) -> Unit,
    onThresholdChange: (Int) -> Unit,
    onFilterAgeChange: (Int) -> Unit,
    onDeleteProfile: (FamilyHealthProfileEntity) -> Unit,
    onOpenAddDialog: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.MedicalServices,
                            contentDescription = "Family Health",
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Family Health & Smog Alerts",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onOpenAddDialog,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Outlined.PersonAdd, contentDescription = "Add Family Member")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Smog Alert & Air Purifier Filter Settings Card
            item {
                SmogSettingsCard(
                    settings = uiState.userSettings,
                    onToggleNotifications = onToggleNotifications,
                    onThresholdChange = onThresholdChange,
                    onFilterAgeChange = onFilterAgeChange
                )
            }

            // Household Profiles Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Household Health Profiles",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "${uiState.profiles.size} Members",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            items(uiState.profiles) { profile ->
                FamilyMemberCard(
                    profile = profile,
                    onDelete = { onDeleteProfile(profile) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(64.dp))
            }
        }
    }
}

@Composable
fun SmogSettingsCard(
    settings: com.urbanairquality.app.data.local.preferences.UserSettings,
    onToggleNotifications: (Boolean) -> Unit,
    onThresholdChange: (Int) -> Unit,
    onFilterAgeChange: (Int) -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.NotificationsActive,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Smog Alert Push Notifications",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
                Switch(
                    checked = settings.notificationsEnabled,
                    onCheckedChange = onToggleNotifications
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Alert Threshold: AQI > ${settings.highPollutionAlertThreshold}",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
            )

            Slider(
                value = settings.highPollutionAlertThreshold.toFloat(),
                onValueChange = { onThresholdChange(it.toInt()) },
                valueRange = 80f..250f,
                steps = 17
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.FilterAlt,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "HEPA Purifier Filter Age",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "${settings.airPurifierFilterAgeDays} days in active use",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    TextButton(onClick = { onFilterAgeChange(0) }) {
                        Text("Reset Filter")
                    }
                }
            }
        }
    }
}

@Composable
fun FamilyMemberCard(
    profile: FamilyHealthProfileEntity,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = profile.name,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = profile.relation,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    Text(
                        text = "Age ${profile.age} • Sensitivity: ${profile.sensitivityCondition}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Outlined.Delete,
                        contentDescription = "Delete Profile",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Shield,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = profile.maskRecommendation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            if (profile.notes.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Notes: ${profile.notes}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddFamilyProfileDialog(
    onDismiss: () -> Unit,
    onAdd: (name: String, relation: String, age: Int, sensitivity: String, notes: String, threshold: Int) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var relation by remember { mutableStateOf("Child") }
    var ageSlider by remember { mutableFloatStateOf(8f) }
    var sensitivity by remember { mutableStateOf("Asthma") }
    var notes by remember { mutableStateOf("") }
    var thresholdSlider by remember { mutableFloatStateOf(100f) }

    val relations = listOf("Child", "Spouse", "Self", "Senior Parent", "Relative")
    val sensitivities = listOf("Asthma", "Allergies", "Elderly Care", "Infant", "Cardiovascular", "None")

    var relationExpanded by remember { mutableStateOf(false) }
    var sensitivityExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Household Health Profile") },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Member Name") },
                    placeholder = { Text("e.g. Leo") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                ExposedDropdownMenuBox(
                    expanded = relationExpanded,
                    onExpandedChange = { relationExpanded = !relationExpanded }
                ) {
                    OutlinedTextField(
                        value = relation,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Relationship") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = relationExpanded) },
                        modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = relationExpanded,
                        onDismissRequest = { relationExpanded = false }
                    ) {
                        relations.forEach { rel ->
                            DropdownMenuItem(
                                text = { Text(rel) },
                                onClick = {
                                    relation = rel
                                    relationExpanded = false
                                }
                            )
                        }
                    }
                }

                Text(
                    text = "Age: ${ageSlider.toInt()} years",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                )
                Slider(
                    value = ageSlider,
                    onValueChange = { ageSlider = it },
                    valueRange = 0f..100f,
                    steps = 100
                )

                ExposedDropdownMenuBox(
                    expanded = sensitivityExpanded,
                    onExpandedChange = { sensitivityExpanded = !sensitivityExpanded }
                ) {
                    OutlinedTextField(
                        value = sensitivity,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Respiratory Sensitivity") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = sensitivityExpanded) },
                        modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = sensitivityExpanded,
                        onDismissRequest = { sensitivityExpanded = false }
                    ) {
                        sensitivities.forEach { sens ->
                            DropdownMenuItem(
                                text = { Text(sens) },
                                onClick = {
                                    sensitivity = sens
                                    sensitivityExpanded = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Special Health Notes") },
                    placeholder = { Text("e.g. Uses inhaler on smoggy days") },
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Alert AQI Threshold: ${thresholdSlider.toInt()}",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                )
                Slider(
                    value = thresholdSlider,
                    onValueChange = { thresholdSlider = it },
                    valueRange = 50f..200f,
                    steps = 15
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isNotBlank()) {
                        onAdd(name.trim(), relation, ageSlider.toInt(), sensitivity, notes.trim(), thresholdSlider.toInt())
                    }
                },
                enabled = name.isNotBlank()
            ) {
                Text("Save Profile")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Preview(showBackground = true, device = "id:pixel_7")
@Composable
fun FamilyHealthProfileScreenPreview() {
    UrbanAirQualityAssistantTheme {
        FamilyHealthProfileContent(
            uiState = FamilyHealthProfileUiState(
                profiles = listOf(
                    FamilyHealthProfileEntity(
                        id = 1,
                        name = "Leo",
                        relation = "Child",
                        age = 7,
                        sensitivityCondition = "Asthma",
                        notes = "Keep indoor air clean.",
                        maskRecommendation = "Child N95 mask required outdoors if AQI > 80"
                    )
                )
            ),
            onToggleNotifications = {},
            onThresholdChange = {},
            onFilterAgeChange = {},
            onDeleteProfile = {},
            onOpenAddDialog = {}
        )
    }
}

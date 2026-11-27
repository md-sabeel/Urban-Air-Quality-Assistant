package com.urbanairquality.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.HomeWork
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.urbanairquality.app.ui.assistant.GeminiAssistantScreen
import com.urbanairquality.app.ui.assistant.GeminiAssistantViewModel
import com.urbanairquality.app.ui.community.CommunityHubScreen
import com.urbanairquality.app.ui.community.CommunityHubViewModel
import com.urbanairquality.app.ui.dashboard.DashboardScreen
import com.urbanairquality.app.ui.dashboard.DashboardViewModel
import com.urbanairquality.app.ui.indoor.IndoorGuideScreen
import com.urbanairquality.app.ui.indoor.IndoorGuideViewModel
import com.urbanairquality.app.ui.profile.FamilyHealthProfileScreen
import com.urbanairquality.app.ui.profile.FamilyHealthProfileViewModel
import com.urbanairquality.app.ui.theme.UrbanAirQualityAssistantTheme

class MainActivity : ComponentActivity() {

    private val dashboardViewModel: DashboardViewModel by viewModels()
    private val geminiViewModel: GeminiAssistantViewModel by viewModels()
    private val indoorViewModel: IndoorGuideViewModel by viewModels()
    private val communityViewModel: CommunityHubViewModel by viewModels()
    private val profileViewModel: FamilyHealthProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UrbanAirQualityAssistantTheme {
                MainAppContainer(
                    dashboardViewModel = dashboardViewModel,
                    geminiViewModel = geminiViewModel,
                    indoorViewModel = indoorViewModel,
                    communityViewModel = communityViewModel,
                    profileViewModel = profileViewModel
                )
            }
        }
    }
}

sealed class NavTab(val title: String, val icon: ImageVector) {
    object Dashboard : NavTab("Dashboard", Icons.Outlined.Air)
    object Planner : NavTab("AI Planner", Icons.Outlined.AutoAwesome)
    object IndoorGuide : NavTab("Indoor Guide", Icons.Outlined.HomeWork)
    object Community : NavTab("Community", Icons.Outlined.People)
    object FamilyHealth : NavTab("Health Profile", Icons.Outlined.MedicalServices)
}

@Composable
fun MainAppContainer(
    dashboardViewModel: DashboardViewModel,
    geminiViewModel: GeminiAssistantViewModel,
    indoorViewModel: IndoorGuideViewModel,
    communityViewModel: CommunityHubViewModel,
    profileViewModel: FamilyHealthProfileViewModel
) {
    var currentTabScreen by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        NavTab.Dashboard,
        NavTab.Planner,
        NavTab.IndoorGuide,
        NavTab.Community,
        NavTab.FamilyHealth
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideScreen = maxWidth >= 600.dp

        if (isWideScreen) {
            // Adaptive Tablet & Foldable Navigation Rail Layout
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    header = {
                        Spacer(modifier = Modifier.height(12.dp))
                        Icon(
                            imageVector = Icons.Outlined.Air,
                            contentDescription = "Urban Air Assistant",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                    }
                ) {
                    tabs.forEachIndexed { index, tab ->
                        NavigationRailItem(
                            selected = currentTabScreen == index,
                            onClick = { currentTabScreen = index },
                            icon = { Icon(tab.icon, contentDescription = tab.title) },
                            label = { Text(tab.title) }
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TabContentScreen(
                        currentTabScreen = currentTabScreen,
                        dashboardViewModel = dashboardViewModel,
                        geminiViewModel = geminiViewModel,
                        indoorViewModel = indoorViewModel,
                        communityViewModel = communityViewModel,
                        profileViewModel = profileViewModel,
                        onNavigate = { currentTabScreen = it }
                    )
                }
            }
        } else {
            // Adaptive Compact Mobile Bottom Navigation Bar Layout
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                bottomBar = {
                    NavigationBar {
                        tabs.forEachIndexed { index, tab ->
                            NavigationBarItem(
                                selected = currentTabScreen == index,
                                onClick = { currentTabScreen = index },
                                icon = { Icon(tab.icon, contentDescription = tab.title) },
                                label = { Text(tab.title) }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TabContentScreen(
                        currentTabScreen = currentTabScreen,
                        dashboardViewModel = dashboardViewModel,
                        geminiViewModel = geminiViewModel,
                        indoorViewModel = indoorViewModel,
                        communityViewModel = communityViewModel,
                        profileViewModel = profileViewModel,
                        onNavigate = { currentTabScreen = it }
                    )
                }
            }
        }
    }
}

@Composable
fun TabContentScreen(
    currentTabScreen: Int,
    dashboardViewModel: DashboardViewModel,
    geminiViewModel: GeminiAssistantViewModel,
    indoorViewModel: IndoorGuideViewModel,
    communityViewModel: CommunityHubViewModel,
    profileViewModel: FamilyHealthProfileViewModel,
    onNavigate: (Int) -> Unit
) {
    when (currentTabScreen) {
        0 -> DashboardScreen(
            viewModel = dashboardViewModel,
            onNavigateToPlanner = { onNavigate(1) },
            onNavigateToChecklist = { onNavigate(2) },
            onNavigateToCommunity = { onNavigate(3) }
        )
        1 -> GeminiAssistantScreen(
            viewModel = geminiViewModel
        )
        2 -> IndoorGuideScreen(
            viewModel = indoorViewModel
        )
        3 -> CommunityHubScreen(
            viewModel = communityViewModel
        )
        4 -> FamilyHealthProfileScreen(
            viewModel = profileViewModel
        )
    }
}

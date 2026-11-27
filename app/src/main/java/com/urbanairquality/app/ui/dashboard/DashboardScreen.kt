package com.urbanairquality.app.ui.dashboard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Thermostat
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material.icons.outlined.WindPower
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.urbanairquality.app.data.model.AirQualityCategory
import com.urbanairquality.app.data.model.AirQualityData
import com.urbanairquality.app.data.model.DailyAqi
import com.urbanairquality.app.data.model.HourlyAqi
import com.urbanairquality.app.data.model.WeatherData
import com.urbanairquality.app.ui.theme.AqiGoodColor
import com.urbanairquality.app.ui.theme.AqiHazardousColor
import com.urbanairquality.app.ui.theme.AqiModerateColor
import com.urbanairquality.app.ui.theme.AqiUnhealthyColor
import com.urbanairquality.app.ui.theme.AqiUnhealthySensitiveColor
import com.urbanairquality.app.ui.theme.AqiVeryUnhealthyColor
import com.urbanairquality.app.ui.theme.UrbanAirQualityAssistantTheme

@Composable
fun getCategoryColor(category: AirQualityCategory): Color {
    return when (category) {
        AirQualityCategory.GOOD -> AqiGoodColor
        AirQualityCategory.MODERATE -> AqiModerateColor
        AirQualityCategory.UNHEALTHY_SENSITIVE -> AqiUnhealthySensitiveColor
        AirQualityCategory.UNHEALTHY -> AqiUnhealthyColor
        AirQualityCategory.VERY_UNHEALTHY -> AqiVeryUnhealthyColor
        AirQualityCategory.HAZARDOUS -> AqiHazardousColor
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    onNavigateToPlanner: () -> Unit = {},
    onNavigateToChecklist: () -> Unit = {},
    onNavigateToCommunity: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    var showLocationDialog by remember { mutableStateOf(false) }

    DashboardContent(
        uiState = uiState,
        onRefresh = { viewModel.refreshData() },
        onOpenLocationDialog = { showLocationDialog = true },
        onNavigateToPlanner = onNavigateToPlanner,
        onNavigateToChecklist = onNavigateToChecklist,
        onNavigateToCommunity = onNavigateToCommunity
    )

    if (showLocationDialog) {
        LocationSearchDialog(
            currentCity = uiState.locationName,
            onDismiss = { showLocationDialog = false },
            onSelectCity = { city ->
                viewModel.selectCity(city)
                showLocationDialog = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardContent(
    uiState: DashboardUiState,
    onRefresh: () -> Unit,
    onOpenLocationDialog: () -> Unit,
    onNavigateToPlanner: () -> Unit,
    onNavigateToChecklist: () -> Unit,
    onNavigateToCommunity: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { onOpenLocationDialog() }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.LocationOn,
                            contentDescription = "Location",
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = uiState.locationName,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = "Search location",
                            modifier = Modifier.padding(start = 4.dp).size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onRefresh) {
                        if (uiState.isRefreshing) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Outlined.Refresh,
                                contentDescription = "Refresh Data"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        if (uiState.isLoading && uiState.airQuality == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Fetching live air quality & weather...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            val aqi = uiState.airQuality ?: return@Scaffold
            val weather = uiState.weather

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Main AQI Score Card
                item {
                    MainAqiCard(aqiData = aqi, onPlannerClick = onNavigateToPlanner)
                }

                // Smog Alert Banner if applicable
                if (weather?.isSmogAlert == true || aqi.aqi >= 150) {
                    item {
                        SmogAlertBanner(aqi = aqi.aqi)
                    }
                }

                // Weather Summary Bar
                if (weather != null) {
                    item {
                        WeatherSummaryCard(weatherData = weather)
                    }
                }

                // Quick Navigation Action Row
                item {
                    QuickActionsRow(
                        onPlannerClick = onNavigateToPlanner,
                        onChecklistClick = onNavigateToChecklist,
                        onCommunityClick = onNavigateToCommunity
                    )
                }

                // Pollutant Breakdown Grid
                item {
                    Text(
                        text = "Pollutant Breakdown",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                    )
                    PollutantBreakdownSection(aqiData = aqi)
                }

                // Hourly AQI Forecast Timeline
                if (aqi.hourlyForecast.isNotEmpty()) {
                    item {
                        Text(
                            text = "24-Hour Air Quality Trend",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                        )
                        HourlyAqiCarousel(hourlyList = aqi.hourlyForecast)
                    }
                }

                // 5-Day AQI Forecast
                if (aqi.dailyForecast.isNotEmpty()) {
                    item {
                        Text(
                            text = "5-Day Air Outlook",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                        )
                        DailyAqiForecastSection(dailyList = aqi.dailyForecast)
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
fun MainAqiCard(aqiData: AirQualityData, onPlannerClick: () -> Unit) {
    val categoryColor = getCategoryColor(aqiData.category)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = categoryColor.copy(alpha = 0.12f)
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = categoryColor,
                    contentColor = Color.White
                ) {
                    Text(
                        text = aqiData.category.label,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                Text(
                    text = "Primary: ${aqiData.primaryPollutant}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Big AQI Number Display
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${aqiData.aqi}",
                    fontSize = 64.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = categoryColor
                )
                Text(
                    text = " US AQI",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 12.dp, start = 4.dp)
                )
            }

            // AQI Level Scale Bar
            Spacer(modifier = Modifier.height(8.dp))
            AqiScaleBar(currentAqi = aqiData.aqi)

            Spacer(modifier = Modifier.height(16.dp))

            // Health Advice Banner
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Shield,
                        contentDescription = "Health Advice",
                        tint = categoryColor,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = aqiData.healthAdvice,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onPlannerClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = categoryColor)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Air,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Get Gemini Clean-Air Plan", color = Color.White)
            }
        }
    }
}

@Composable
fun AqiScaleBar(currentAqi: Int) {
    val progress = (currentAqi.toFloat() / 300f).coerceIn(0f, 1f)
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(
                    brush = androidx.compose.ui.graphics.Brush.horizontalGradient(
                        colors = listOf(
                            AqiGoodColor,
                            AqiModerateColor,
                            AqiUnhealthySensitiveColor,
                            AqiUnhealthyColor,
                            AqiVeryUnhealthyColor,
                            AqiHazardousColor
                        )
                    )
                )
        )
    }
}

@Composable
fun SmogAlertBanner(aqi: Int) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.Warning,
                contentDescription = "Smog Alert",
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "Winter Smog Advisory Active",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
                Text(
                    text = "AQI reaches $aqi. Wear N95 masks outdoors and run indoor HEPA purifiers.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    }
}

@Composable
fun WeatherSummaryCard(weatherData: WeatherData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            WeatherMetricItem(
                icon = Icons.Outlined.Thermostat,
                value = "${weatherData.temperatureC.toInt()}°C",
                label = weatherData.weatherCondition
            )
            WeatherMetricItem(
                icon = Icons.Outlined.WaterDrop,
                value = "${weatherData.humidity}%",
                label = "Humidity"
            )
            WeatherMetricItem(
                icon = Icons.Outlined.WindPower,
                value = "${weatherData.windSpeedKmH.toInt()} km/h",
                label = "Wind Speed"
            )
            WeatherMetricItem(
                icon = Icons.Outlined.WbSunny,
                value = "${weatherData.uvIndex}",
                label = "UV Index"
            )
        }
    }
}

@Composable
fun WeatherMetricItem(icon: ImageVector, value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun QuickActionsRow(
    onPlannerClick: () -> Unit,
    onChecklistClick: () -> Unit,
    onCommunityClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedButton(
            onClick = onPlannerClick,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("AI Planner", fontSize = 12.sp)
        }
        OutlinedButton(
            onClick = onChecklistClick,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Indoor Guide", fontSize = 12.sp)
        }
        OutlinedButton(
            onClick = onCommunityClick,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Community Hub", fontSize = 12.sp)
        }
    }
}

@Composable
fun PollutantBreakdownSection(aqiData: AirQualityData) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            PollutantCard(
                name = "PM2.5",
                value = "${aqiData.pm25} µg/m³",
                safeLimit = "15 µg/m³ (WHO)",
                progress = (aqiData.pm25 / 100).toFloat().coerceIn(0f, 1f),
                isHigh = aqiData.pm25 > 35.0,
                modifier = Modifier.weight(1f)
            )
            PollutantCard(
                name = "PM10",
                value = "${aqiData.pm10} µg/m³",
                safeLimit = "45 µg/m³ (WHO)",
                progress = (aqiData.pm10 / 150).toFloat().coerceIn(0f, 1f),
                isHigh = aqiData.pm10 > 75.0,
                modifier = Modifier.weight(1f)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            PollutantCard(
                name = "NO2",
                value = "${aqiData.no2} µg/m³",
                safeLimit = "25 µg/m³",
                progress = (aqiData.no2 / 100).toFloat().coerceIn(0f, 1f),
                isHigh = aqiData.no2 > 40.0,
                modifier = Modifier.weight(1f)
            )
            PollutantCard(
                name = "O3",
                value = "${aqiData.o3} µg/m³",
                safeLimit = "100 µg/m³",
                progress = (aqiData.o3 / 160).toFloat().coerceIn(0f, 1f),
                isHigh = aqiData.o3 > 100.0,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun PollutantCard(
    name: String,
    value: String,
    safeLimit: String,
    progress: Float,
    isHigh: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isHigh) MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
                if (isHigh) {
                    Icon(
                        imageVector = Icons.Rounded.Warning,
                        contentDescription = "Elevated",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.SemiBold),
                color = if (isHigh) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = if (isHigh) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Safe: $safeLimit",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun HourlyAqiCarousel(hourlyList: List<HourlyAqi>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(vertical = 4.dp)
    ) {
        items(hourlyList) { item ->
            val color = getCategoryColor(item.category)
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.15f)),
                modifier = Modifier.width(80.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = item.time,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${item.aqi}",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = color
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        shape = CircleShape,
                        color = color,
                        modifier = Modifier.size(8.dp)
                    ) {}
                }
            }
        }
    }
}

@Composable
fun DailyAqiForecastSection(dailyList: List<DailyAqi>) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            dailyList.forEach { daily ->
                val color = getCategoryColor(daily.category)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = daily.dayName,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                        Text(
                            text = daily.date,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = color.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = daily.category.label,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = color,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Text(
                        text = "${daily.minAqi} - ${daily.maxAqi} AQI",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(start = 12.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun LocationSearchDialog(
    currentCity: String,
    onDismiss: () -> Unit,
    onSelectCity: (CityLocation) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val filteredCities = remember(query) {
        if (query.isBlank()) PRESET_CITIES
        else PRESET_CITIES.filter { it.name.contains(query, ignoreCase = true) }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select City / Location") },
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search city name...") },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Preset Cities",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(modifier = Modifier.height(240.dp)) {
                    items(filteredCities) { city ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSelectCity(city) }
                                .padding(vertical = 10.dp, horizontal = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = city.name,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = if (city.name == currentCity) FontWeight.Bold else FontWeight.Normal
                            )
                            if (city.name == currentCity) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Selected",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Preview(showBackground = true, device = "id:pixel_7")
@Composable
fun DashboardScreenPreview() {
    UrbanAirQualityAssistantTheme {
        DashboardContent(
            uiState = DashboardUiState(
                isLoading = false,
                airQuality = AirQualityData(
                    aqi = 142,
                    category = AirQualityCategory.UNHEALTHY_SENSITIVE,
                    pm25 = 52.4,
                    pm10 = 94.1,
                    no2 = 41.2,
                    o3 = 35.8,
                    locationName = "New York, NY",
                    healthAdvice = "Unhealthy for Sensitive Groups. Keep windows closed and wear N95 mask outside."
                ),
                weather = WeatherData(
                    temperatureC = 16.5,
                    apparentTemperatureC = 15.0,
                    humidity = 72,
                    windSpeedKmH = 8.5,
                    windDirectionDegrees = 140,
                    uvIndex = 3.5,
                    weatherCondition = "Winter Smog & Haze",
                    isSmogAlert = true,
                    locationName = "New York, NY"
                )
            ),
            onRefresh = {},
            onOpenLocationDialog = {},
            onNavigateToPlanner = {},
            onNavigateToChecklist = {},
            onNavigateToCommunity = {}
        )
    }
}

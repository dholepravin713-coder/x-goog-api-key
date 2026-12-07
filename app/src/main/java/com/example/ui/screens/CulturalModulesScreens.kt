package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddAlert
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CitiesAndStatesData
import com.example.data.DinvisheshAndCultureData
import com.example.data.VerifiedCalendarData
import com.example.localization.AppStrings
import com.example.model.AppConfigDoc
import com.example.model.AppLanguage
import com.example.model.CustomCalendarEntryDoc
import com.example.model.IndianCity
import com.example.model.VratEvent
import com.example.model.VratType
import com.example.ui.components.NaturalAdPlacementCard
import com.example.ui.theme.LocalKaalyogiColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubModuleTopBar(title: String, onBack: () -> Unit) {
    TopAppBar(
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        navigationIcon = {
            IconButton(onClick = onBack, modifier = Modifier.testTag("sub_screen_back")) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Composable
fun FestivalsScreen(
    lang: AppLanguage,
    customEntries: List<CustomCalendarEntryDoc>,
    onQuickRemind: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    val adminFestivals = customEntries.filter { it.entryType == "FESTIVAL" && it.published }
    Scaffold(topBar = { SubModuleTopBar(AppStrings.t("festivals", lang), onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(adminFestivals, key = { "adm_${it.id}" }) { doc ->
                val title = when (lang) {
                    AppLanguage.MARATHI -> doc.titleMr
                    AppLanguage.HINDI -> doc.titleHi
                    AppLanguage.GUJARATI -> doc.titleGu
                    AppLanguage.ENGLISH -> doc.titleEn
                }
                val summary = when (lang) {
                    AppLanguage.MARATHI -> doc.summaryMr
                    AppLanguage.HINDI -> doc.summaryHi
                    AppLanguage.GUJARATI -> doc.summaryGu
                    AppLanguage.ENGLISH -> doc.summaryEn
                }
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = ext.saffronSoftBg),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("${doc.dateIso} • Official Update", style = MaterialTheme.typography.labelSmall, color = ext.saffronAccent)
                        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(summary, style = MaterialTheme.typography.bodySmall)
                        Text("${AppStrings.t("source_label", lang)}: ${doc.sourceRef}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            items(VerifiedCalendarData.festivals, key = { it.id }) { fest ->
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(shape = RoundedCornerShape(8.dp), color = ext.saffronSoftBg) {
                                Text(
                                    text = fest.dateIso,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = ext.saffronAccent,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            TextButton(onClick = { onQuickRemind(fest.name.get(lang), fest.dateIso) }) {
                                Icon(Icons.Filled.AddAlert, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(AppStrings.t("add_reminder", lang), style = MaterialTheme.typography.labelSmall)
                            }
                        }
                        Text(fest.name.get(lang), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                        Text("${AppStrings.t("tithi", lang)}: ${fest.associatedTithi.get(lang)}", style = MaterialTheme.typography.labelMedium, color = ext.saffronAccent)
                        Text(fest.shortSummary.get(lang), style = MaterialTheme.typography.bodyMedium)
                        Text(fest.significance.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        fest.pujaMuhurat?.let {
                            Surface(shape = RoundedCornerShape(8.dp), color = ext.auspiciousGreenBg) {
                                Text(
                                    text = it.get(lang),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ext.auspiciousGreen,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                        fest.regionalVariation?.let {
                            Text(it.get(lang), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                        }
                        Text("${AppStrings.t("source_label", lang)}: ${fest.sourceRef}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun VratEkadashiScreen(
    year: Int,
    city: IndianCity,
    vrats: List<VratEvent>,
    lang: AppLanguage,
    onQuickRemind: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    var selectedType by remember { mutableStateOf<VratType?>(VratType.EKADASHI) }
    val filtered = remember(vrats, selectedType) {
        if (selectedType == null) vrats else vrats.filter { it.type == selectedType }
    }

    Scaffold(topBar = { SubModuleTopBar("${AppStrings.t("ekadashi_vrat", lang)} ($year)", onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                val filterChips = listOf(
                    null to AppStrings.t("all", lang),
                    VratType.EKADASHI to AppStrings.tithiNames[10].get(lang),
                    VratType.PRADOSH to "Pradosh / प्रदोष",
                    VratType.SANKASHTI_CHATURTHI to "Sankashti / संकष्टी",
                    VratType.VINAYAKI_CHATURTHI to "Vinayaki / विनायकी",
                    VratType.PURNIMA_VRAT to AppStrings.tithiNames[14].get(lang),
                    VratType.AMAVASYA_VRAT to AppStrings.tithiNames[15].get(lang)
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(filterChips) { (type, label) ->
                        val active = type == selectedType
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.clickable { selectedType = type }
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (active) Color.White else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }

            items(filtered, key = { it.id }) { vrat ->
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Surface(shape = RoundedCornerShape(8.dp), color = ext.saffronSoftBg) {
                                Text(vrat.dateIso, style = MaterialTheme.typography.labelLarge, color = ext.saffronAccent, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                            }
                            TextButton(onClick = { onQuickRemind(vrat.name.get(lang), vrat.dateIso) }) {
                                Text(AppStrings.t("add_reminder", lang), style = MaterialTheme.typography.labelSmall)
                            }
                        }
                        Text(vrat.name.get(lang), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text("${AppStrings.t("tithi", lang)}: ${vrat.tithiStartEnd}", style = MaterialTheme.typography.bodySmall)
                        Text("Parana (${vrat.paranaDateIso}): ${vrat.paranaWindow}", style = MaterialTheme.typography.labelMedium, color = ext.auspiciousGreen)
                        Text(vrat.significance.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(vrat.regionalNote.get(lang), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                    }
                }
            }
        }
    }
}

@Composable
fun EclipsesScreen(
    city: IndianCity,
    lang: AppLanguage,
    onBack: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    Scaffold(topBar = { SubModuleTopBar(AppStrings.t("eclipses", lang), onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = ext.skyBannerBg,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "${AppStrings.t("select_city", lang)}: ${city.name.get(lang)} (${city.stateName.get(lang)}) • NASA GSFC & IMD Verified Visibility",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
            items(VerifiedCalendarData.eclipses, key = { it.id }) { ec ->
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, if (ec.visibleInIndia) ext.saffronAccent else MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(ec.dateIso, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (ec.visibleInIndia) ext.saffronSoftBg else MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = if (ec.visibleInIndia) AppStrings.t("eclipse_india_visible", lang) else AppStrings.t("eclipse_india_not_visible", lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (ec.visibleInIndia) ext.saffronAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Text(ec.title.get(lang), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                        Text("${ec.startTimeIst} → ${ec.endTimeIst} (Max: ${ec.maxTimeIst})", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                        Text("Global: ${ec.visibleGlobally.get(lang)}", style = MaterialTheme.typography.bodySmall)
                        Text("India: ${ec.indiaVisibilityDetail.get(lang)}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                        Text("Maharashtra / ${city.name.get(lang)}: ${ec.maharashtraVisibilityDetail.get(lang)}", style = MaterialTheme.typography.bodySmall)
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (ec.sutakApplicableInIndia) ext.warningAmberBg else ext.auspiciousGreenBg,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "${if (ec.sutakApplicableInIndia) AppStrings.t("sutak_applicable", lang) else AppStrings.t("sutak_not_applicable", lang)}: ${ec.sutakInfo.get(lang)}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (ec.sutakApplicableInIndia) ext.warningAmber else ext.auspiciousGreen,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                        Text(ec.regionalNote.get(lang), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("${AppStrings.t("source_label", lang)}: ${ec.sourceRef}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                    }
                }
            }
        }
    }
}

@Composable
fun RashiBhavishyaScreen(
    lang: AppLanguage,
    onBack: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    var selectedRashiIdx by remember { mutableIntStateOf(0) }
    var periodTab by remember { mutableIntStateOf(0) } // 0=Daily, 1=Weekly, 2=Monthly
    val rashi = DinvisheshAndCultureData.rashis[selectedRashiIdx]

    Scaffold(topBar = { SubModuleTopBar(AppStrings.t("rashi_bhavishya", lang), onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(MaterialTheme.shapes.large)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_rashi_cosmos_1796636080218),
                        contentDescription = "Vedic Zodiac Sky",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.45f))
                            .padding(16.dp),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Column {
                            Text("${rashi.symbol} ${rashi.name.get(lang)}", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                            Text("${rashi.rulingPlanet.get(lang)} • ${rashi.element.get(lang)} • ${rashi.luckyColor.get(lang)} (#${rashi.luckyNumber})", style = MaterialTheme.typography.labelMedium, color = ext.goldAccent)
                        }
                    }
                }
            }

            // Mandatory Traditional Guidance Disclaimer
            item {
                Surface(shape = MaterialTheme.shapes.medium, color = ext.warningAmberBg, modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Info, contentDescription = null, tint = ext.warningAmber, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(AppStrings.t("horoscope_disclaimer", lang), style = MaterialTheme.typography.labelSmall, color = ext.warningAmber)
                    }
                }
            }

            // 12 Rashi Selector Carousel
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(DinvisheshAndCultureData.rashis, key = { it.index }) { item ->
                        val active = item.index == selectedRashiIdx
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .clickable { selectedRashiIdx = item.index }
                                .testTag("rashi_chip_${item.index}")
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(item.symbol, style = MaterialTheme.typography.titleLarge, color = if (active) ext.goldAccent else MaterialTheme.colorScheme.primary)
                                Text(
                                    text = item.name.get(lang).substringBefore(" "),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (active) Color.White else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // Period Switcher (Daily / Weekly / Monthly)
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(
                        0 to AppStrings.t("daily", lang),
                        1 to AppStrings.t("weekly", lang),
                        2 to AppStrings.t("monthly", lang)
                    ).forEach { (idx, lbl) ->
                        val active = periodTab == idx
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) ext.saffronAccent else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { periodTab = idx }
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 9.dp)) {
                                Text(lbl, style = MaterialTheme.typography.labelLarge, color = if (active) Color.White else MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }

            // Selected Guidance Card + 5 Life Aspects
            item {
                val mainGuidance = when (periodTab) {
                    0 -> rashi.dailyGuidance.get(lang)
                    1 -> rashi.weeklyGuidance.get(lang)
                    else -> rashi.monthlyGuidance.get(lang)
                }
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(mainGuidance, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                        HorizontalDivider()
                        AspectLine("Career / कार्यक्षेत्र", rashi.career.get(lang))
                        AspectLine("Education / शिक्षण", rashi.education.get(lang))
                        AspectLine("Finance / आर्थिक", rashi.finance.get(lang))
                        AspectLine("Family / कुटुंब", rashi.family.get(lang))
                        AspectLine("Health / आरोग्य", rashi.health.get(lang))
                    }
                }
            }
        }
    }
}

@Composable
private fun AspectLine(label: String, text: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun MarriageMuhuratScreen(
    lang: AppLanguage,
    onBack: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    Scaffold(topBar = { SubModuleTopBar(AppStrings.t("marriage_muhurat", lang), onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(shape = MaterialTheme.shapes.medium, color = ext.warningAmberBg, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = AppStrings.t("muhurat_disclaimer", lang),
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.warningAmber,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
            items(VerifiedCalendarData.marriageMuhurats, key = { it.id }) { m ->
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(m.dateIso, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Surface(shape = RoundedCornerShape(8.dp), color = ext.auspiciousGreenBg) {
                                Text(m.muhuratWindow, style = MaterialTheme.typography.labelMedium, color = ext.auspiciousGreen, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                            }
                        }
                        Text("${AppStrings.t("nakshatra", lang)}: ${m.nakshatra.get(lang)} • ${AppStrings.t("tithi", lang)}: ${m.tithi.get(lang)}", style = MaterialTheme.typography.bodyMedium)
                        Text(m.planetaryNote.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(m.regionalNote.get(lang), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                        Text("${AppStrings.t("source_label", lang)}: ${m.sourceRef}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun GovernmentHolidaysScreen(
    selectedStateCode: String,
    lang: AppLanguage,
    onChangeState: (String) -> Unit,
    onBack: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    var showMode by remember { mutableIntStateOf(0) } // 0=All, 1=Public Gazetted Only, 2=Restricted/Optional Only
    val filtered = remember(selectedStateCode, showMode) {
        VerifiedCalendarData.governmentHolidays.filter { h ->
            val stateMatch = "ALL" in h.stateCodes || selectedStateCode in h.stateCodes
            val modeMatch = when (showMode) {
                1 -> h.isGazettedPublic
                2 -> !h.isGazettedPublic
                else -> true
            }
            stateMatch && modeMatch
        }
    }

    Scaffold(topBar = { SubModuleTopBar(AppStrings.t("govt_holidays", lang), onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // State selector carousel (Maharashtra default)
            item {
                Text(AppStrings.t("select_state", lang), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(CitiesAndStatesData.states, key = { it.code }) { st ->
                        val active = st.code == selectedStateCode
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.clickable { onChangeState(st.code) }
                        ) {
                            Text(
                                text = st.name.get(lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = if (active) Color.White else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }

            // Strict Public vs Restricted Separation Filter
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(0 to AppStrings.t("all", lang), 1 to "Gazetted Public", 2 to "Restricted / Optional").forEach { (idx, lbl) ->
                        val active = showMode == idx
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) ext.holidayRed else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { showMode = idx }
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 8.dp)) {
                                Text(lbl, style = MaterialTheme.typography.labelSmall, color = if (active) Color.White else MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }

            items(filtered, key = { it.id }) { h ->
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, if (h.isGazettedPublic) ext.holidayRed.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text(h.dateIso, style = MaterialTheme.typography.labelLarge, color = if (h.isGazettedPublic) ext.holidayRed else MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = if (h.isGazettedPublic) ext.holidayRedBg else ext.skyBannerBg
                            ) {
                                Text(
                                    text = h.category.name.replace('_', ' '),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (h.isGazettedPublic) ext.holidayRed else MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Text(h.name.get(lang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(h.description.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("${AppStrings.t("source_label", lang)}: ${h.sourceRef}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun PreviousPagesMagazineScreen(
    lang: AppLanguage,
    appConfig: AppConfigDoc,
    onBack: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    var expandedId by remember { mutableStateOf<String?>(DinvisheshAndCultureData.heritageArticles.first().id) }

    Scaffold(topBar = { SubModuleTopBar(AppStrings.t("previous_pages", lang), onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                        .clip(MaterialTheme.shapes.large)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_magazine_heritage_1796636080091),
                        contentDescription = "Traditional Calendar Almanac Pages",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.35f))
                            .padding(16.dp),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Column {
                            Text(AppStrings.t("previous_pages", lang), style = MaterialTheme.typography.headlineMedium, color = Color.White)
                            Text("Ayurveda • Agriculture • Recipes • Sahyadri History • GK", style = MaterialTheme.typography.labelMedium, color = ext.goldAccent)
                        }
                    }
                }
            }

            DinvisheshAndCultureData.heritageArticles.forEachIndexed { index, article ->
                item(key = article.id) {
                    val isOpen = expandedId == article.id
                    Card(
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = ext.paperCardBg),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expandedId = if (isOpen) null else article.id }
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Surface(shape = RoundedCornerShape(6.dp), color = ext.saffronSoftBg) {
                                    Text(article.category.name, style = MaterialTheme.typography.labelSmall, color = ext.saffronAccent, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                                }
                                Text("${article.readMinutes} min read", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text(article.title.get(lang), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                            Text(article.subtitle.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            if (isOpen) {
                                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                                Text(article.body.get(lang), style = MaterialTheme.typography.bodyMedium)
                                Text("${AppStrings.t("source_label", lang)}: ${article.sourceRef}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                            }
                        }
                    }
                }

                // Native Ad Card inside article list after 2nd article
                if (index == 1) {
                    item(key = "native_ad_articles") {
                        NaturalAdPlacementCard(
                            adsEnabled = appConfig.adsEnabled && appConfig.articlesAdEnabled,
                            placementTitle = "Native Almanac Article Partner",
                            lang = lang,
                            appConfig = appConfig
                        )
                    }
                }
            }
        }
    }
}

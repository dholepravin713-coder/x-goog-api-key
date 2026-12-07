package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.localization.AppStrings
import com.example.model.AppConfigDoc
import com.example.model.AppLanguage
import com.example.model.ChoghadiyaQuality
import com.example.model.PanchangDay
import com.example.ui.components.AnimatedSunMoonHorizon
import com.example.ui.components.NaturalAdPlacementCard
import com.example.ui.theme.LocalKaalyogiColors
import java.util.Calendar

@Composable
fun PanchangScreen(
    panchang: PanchangDay,
    lang: AppLanguage,
    reducedMotion: Boolean,
    appConfig: AppConfigDoc,
    onOpenCityPicker: () -> Unit,
    onShiftDate: (Int) -> Unit
) {
    val ext = LocalKaalyogiColors.current
    var showDayChoghadiya by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Date & City Switcher Card
        item {
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(onClick = { onShiftDate(-1) }, modifier = Modifier.testTag("panchang_prev_day")) {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Previous Day", tint = Color.White)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${panchang.day} ${AppStrings.gregorianMonths[panchang.month - 1].get(lang)} ${panchang.year}",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White
                            )
                            Text(
                                text = "${AppStrings.weekdaysFull[panchang.dayOfWeekIndex].get(lang)} • ${panchang.hinduMonthName.get(lang)} ${panchang.pakshaName.get(lang)}",
                                style = MaterialTheme.typography.labelMedium,
                                color = ext.goldAccent
                            )
                        }
                        IconButton(onClick = { onShiftDate(1) }, modifier = Modifier.testTag("panchang_next_day")) {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Next Day", tint = Color.White)
                        }
                    }

                    Spacer(Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White.copy(alpha = 0.16f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenCityPicker)
                            .testTag("panchang_city_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.LocationOn, contentDescription = null, tint = ext.goldAccent, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${panchang.city.name.get(lang)}, ${panchang.city.stateName.get(lang)}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.White
                                )
                                Text(
                                    text = "${panchang.calculationMethod} • ${panchang.timezoneLabel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Sun & Moon Horizon
        item {
            AnimatedSunMoonHorizon(
                sunrise = panchang.sunrise,
                sunset = panchang.sunset,
                moonrise = panchang.moonrise,
                moonset = panchang.moonset,
                lang = lang,
                reducedMotion = reducedMotion
            )
        }

        // Core Panchang Anga Table (with explicit start & end times for every time-based element)
        item {
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = AppStrings.t("today_panchang", lang),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    PanchangDetailRow(
                        label = AppStrings.t("saka_samvat", lang),
                        value = "${panchang.sakaYear} • ${panchang.sakaMonthName.get(lang)} ${panchang.sakaDay} (${AppStrings.t("vikram_samvat", lang)} ${panchang.vikramSamvat})",
                        timing = null
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    PanchangDetailRow(
                        label = AppStrings.t("tithi", lang),
                        value = "${panchang.pakshaName.get(lang)} ${panchang.tithi.name.get(lang)}",
                        timing = "${panchang.tithi.startTime} – ${panchang.tithi.endTime}"
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    PanchangDetailRow(
                        label = AppStrings.t("nakshatra", lang),
                        value = panchang.nakshatra.name.get(lang),
                        timing = "${panchang.nakshatra.startTime} – ${panchang.nakshatra.endTime}"
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    PanchangDetailRow(
                        label = AppStrings.t("yoga", lang),
                        value = panchang.yoga.name.get(lang),
                        timing = "${panchang.yoga.startTime} – ${panchang.yoga.endTime}"
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    PanchangDetailRow(
                        label = AppStrings.t("karana", lang),
                        value = "${panchang.karana.name.get(lang)} / ${panchang.secondKarana.name.get(lang)}",
                        timing = "${panchang.karana.startTime} – ${panchang.karana.endTime}"
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    PanchangDetailRow(
                        label = AppStrings.t("moon_rashi", lang),
                        value = panchang.moonRashi.get(lang),
                        timing = null
                    )
                }
            }
        }

        // Auspicious Muhurats vs Inauspicious Kaals
        item {
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    TimingBadgeRow(
                        label = AppStrings.t("brahma_muhurat", lang),
                        window = "${panchang.brahmaMuhurat.startTime} – ${panchang.brahmaMuhurat.endTime}",
                        bg = ext.auspiciousGreenBg,
                        fg = ext.auspiciousGreen
                    )
                    TimingBadgeRow(
                        label = AppStrings.t("abhijit_muhurat", lang),
                        window = "${panchang.abhijitMuhurat.startTime} – ${panchang.abhijitMuhurat.endTime}",
                        bg = if (panchang.abhijitMuhurat.auspicious) ext.auspiciousGreenBg else ext.warningAmberBg,
                        fg = if (panchang.abhijitMuhurat.auspicious) ext.auspiciousGreen else ext.warningAmber,
                        note = panchang.abhijitMuhurat.note?.get(lang)
                    )
                    TimingBadgeRow(
                        label = AppStrings.t("amrit_kaal", lang),
                        window = "${panchang.amritKaal.startTime} – ${panchang.amritKaal.endTime}",
                        bg = ext.auspiciousGreenBg,
                        fg = ext.auspiciousGreen
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    TimingBadgeRow(
                        label = AppStrings.t("rahu_kaal", lang),
                        window = "${panchang.rahuKaal.startTime} – ${panchang.rahuKaal.endTime}",
                        bg = ext.holidayRedBg,
                        fg = ext.holidayRed
                    )
                    TimingBadgeRow(
                        label = AppStrings.t("yamaganda", lang),
                        window = "${panchang.yamaganda.startTime} – ${panchang.yamaganda.endTime}",
                        bg = ext.warningAmberBg,
                        fg = ext.warningAmber
                    )
                    TimingBadgeRow(
                        label = AppStrings.t("gulika_kaal", lang),
                        window = "${panchang.gulikaKaal.startTime} – ${panchang.gulikaKaal.endTime}",
                        bg = ext.warningAmberBg,
                        fg = ext.warningAmber
                    )
                    TimingBadgeRow(
                        label = AppStrings.t("dur_muhurat", lang),
                        window = "${panchang.durMuhurat.startTime} – ${panchang.durMuhurat.endTime}",
                        bg = ext.holidayRedBg,
                        fg = ext.holidayRed
                    )
                }
            }
        }

        // Panchak & Bhadra Status Row
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = if (panchang.panchakActive) ext.warningAmberBg else ext.auspiciousGreenBg,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(AppStrings.t("panchak", lang), style = MaterialTheme.typography.labelSmall)
                        Text(
                            text = if (panchang.panchakActive) AppStrings.t("active", lang) else AppStrings.t("inactive", lang),
                            style = MaterialTheme.typography.titleSmall,
                            color = if (panchang.panchakActive) ext.warningAmber else ext.auspiciousGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = if (panchang.bhadraWindow != null) ext.holidayRedBg else ext.auspiciousGreenBg,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(AppStrings.t("bhadra", lang), style = MaterialTheme.typography.labelSmall)
                        Text(
                            text = panchang.bhadraWindow?.let { "${it.startTime} – ${it.endTime}" }
                                ?: AppStrings.t("inactive", lang),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (panchang.bhadraWindow != null) ext.holidayRed else ext.auspiciousGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Day & Night Choghadiya Card
        item {
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(AppStrings.t("choghadiya", lang), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (showDayChoghadiya) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .clickable { showDayChoghadiya = true }
                                    .testTag("choghadiya_day_tab")
                            ) {
                                Text(
                                    text = AppStrings.t("day_choghadiya", lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (showDayChoghadiya) Color.White else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (!showDayChoghadiya) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .clickable { showDayChoghadiya = false }
                                    .testTag("choghadiya_night_tab")
                            ) {
                                Text(
                                    text = AppStrings.t("night_choghadiya", lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (!showDayChoghadiya) Color.White else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    val slots = if (showDayChoghadiya) panchang.dayChoghadiya else panchang.nightChoghadiya
                    slots.forEach { slot ->
                        val (bg, fg) = when (slot.quality) {
                            ChoghadiyaQuality.BEST -> ext.auspiciousGreenBg to ext.auspiciousGreen
                            ChoghadiyaQuality.GOOD -> ext.skyBannerBg to MaterialTheme.colorScheme.tertiary
                            ChoghadiyaQuality.NEUTRAL -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurface
                            ChoghadiyaQuality.INAUSPICIOUS -> ext.holidayRedBg to ext.holidayRed
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                                .background(bg.copy(alpha = 0.65f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(slot.name.get(lang), style = MaterialTheme.typography.titleSmall, color = fg, fontWeight = FontWeight.Bold)
                            Text("${slot.startTime} – ${slot.endTime}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            }
        }

        // Source & Method Attribution Footer
        item {
            Text(
                text = "${AppStrings.t("calculation_method", lang)}: ${panchang.calculationMethod} • ${AppStrings.t("source_label", lang)}: ${panchang.lastUpdatedLabel}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Panchang Details Ad Placement
        item {
            NaturalAdPlacementCard(
                adsEnabled = appConfig.adsEnabled && appConfig.panchangAdEnabled,
                placementTitle = "Vedic Panchang & Astrology Reference Sponsor",
                lang = lang,
                appConfig = appConfig
            )
        }
    }
}

@Composable
private fun PanchangDetailRow(label: String, value: String, timing: String?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.36f)
        )
        Column(modifier = Modifier.weight(0.64f), horizontalAlignment = Alignment.End) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )
            if (timing != null) {
                Text(
                    text = timing,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun TimingBadgeRow(label: String, window: String, bg: Color, fg: Color, note: String? = null) {
    Surface(shape = RoundedCornerShape(10.dp), color = bg.copy(alpha = 0.7f), modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(label, style = MaterialTheme.typography.labelLarge, color = fg, fontWeight = FontWeight.Bold)
                Text(window, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurface)
            }
            if (note != null) {
                Text(note, style = MaterialTheme.typography.labelSmall, color = fg)
            }
        }
    }
}

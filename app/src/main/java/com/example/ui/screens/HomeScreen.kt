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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.DinvisheshAndCultureData
import com.example.data.VerifiedCalendarData
import com.example.localization.AppStrings
import com.example.model.AppConfigDoc
import com.example.model.AppLanguage
import com.example.model.PanchangDay
import com.example.ui.components.AnimatedSunMoonHorizon
import com.example.ui.components.KaalyogiBrandBadge
import com.example.ui.components.NaturalAdPlacementCard
import com.example.ui.theme.LocalKaalyogiColors

@Composable
fun HomeScreen(
    today: PanchangDay,
    lang: AppLanguage,
    stateCode: String,
    reducedMotion: Boolean,
    appConfig: AppConfigDoc,
    onOpenCityPicker: () -> Unit,
    onOpenSearch: () -> Unit,
    onNavigateTab: (Int) -> Unit,
    onOpenSubModule: (String) -> Unit
) {
    val ext = LocalKaalyogiColors.current
    val todaysFestivals = VerifiedCalendarData.festivalsOnDate(today.dateIso)
    val todaysHolidays = VerifiedCalendarData.holidaysOnDate(today.dateIso, stateCode)
    val nextFestival = VerifiedCalendarData.nextUpcomingFestival(today.dateIso)
    val todaysDinvishesh = DinvisheshAndCultureData.entriesForDate(today.month, today.day)
    val quote = DinvisheshAndCultureData.dailyQuotes[(today.day + today.month) % DinvisheshAndCultureData.dailyQuotes.size]

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hero Atmospheric Banner with Brand & Today's Date Card
        item {
            Box(modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_sunrise_1796636110835),
                    contentDescription = "Kaalyogi Sunrise Horizon",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    ext.royalGradientStart.copy(alpha = 0.85f),
                                    ext.royalGradientEnd.copy(alpha = 0.62f),
                                    MaterialTheme.colorScheme.background
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        KaalyogiBrandBadge(lang = lang, modifier = Modifier.weight(1f))
                        IconButton(
                            onClick = onOpenSearch,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.16f))
                                .testTag("home_search_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = AppStrings.t("search", lang),
                                tint = Color.White
                            )
                        }
                    }

                    Spacer(Modifier.height(10.dp))

                    // Location Chip
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.18f),
                        modifier = Modifier
                            .clickable(onClick = onOpenCityPicker)
                            .testTag("home_city_chip")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = null,
                                tint = ext.goldAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = "${today.city.name.get(lang)} • ${today.timezoneLabel.substringBefore(" ")}",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(Modifier.height(14.dp))

                    // Elegant Today's Date Paper Card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateTab(0) }
                            .testTag("home_today_date_card"),
                        shape = MaterialTheme.shapes.extraLarge,
                        colors = CardDefaults.cardColors(containerColor = ext.paperCardBg),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        border = BorderStroke(1.2.dp, ext.goldAccent.copy(alpha = 0.55f))
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = AppStrings.weekdaysFull[today.dayOfWeekIndex].get(lang),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (today.dayOfWeekIndex == 0) ext.holidayRed else ext.saffronAccent,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${today.day} ${AppStrings.gregorianMonths[today.month - 1].get(lang)} ${today.year}",
                                        style = MaterialTheme.typography.headlineLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = "${AppStrings.t("saka_samvat", lang)} ${today.sakaYear} • ${today.sakaMonthName.get(lang)} ${today.sakaDay}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = "${today.hinduMonthName.get(lang)} • ${today.pakshaName.get(lang)}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                // Calendar tear-off date medallion
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = if (today.dayOfWeekIndex == 0 || todaysHolidays.any { it.isGazettedPublic }) ext.holidayRed else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(64.dp)
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = AppStrings.gregorianMonths[today.month - 1].get(lang).take(3).uppercase(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White.copy(alpha = 0.85f)
                                        )
                                        Text(
                                            text = today.day.toString(),
                                            style = MaterialTheme.typography.headlineMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.height(12.dp))

                            // Compact 5-element Panchang summary pills
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                PanchangMiniChip(
                                    title = AppStrings.t("tithi", lang),
                                    value = today.tithi.name.get(lang),
                                    modifier = Modifier.weight(1f)
                                )
                                PanchangMiniChip(
                                    title = AppStrings.t("nakshatra", lang),
                                    value = today.nakshatra.name.get(lang),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                PanchangMiniChip(
                                    title = AppStrings.t("yoga", lang),
                                    value = today.yoga.name.get(lang),
                                    modifier = Modifier.weight(1f)
                                )
                                PanchangMiniChip(
                                    title = AppStrings.t("karana", lang),
                                    value = today.karana.name.get(lang),
                                    modifier = Modifier.weight(1f)
                                )
                                PanchangMiniChip(
                                    title = AppStrings.t("moon_rashi", lang),
                                    value = today.moonRashi.get(lang).substringBefore(" "),
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Optional Remote Admin Banner Notice
        if (appConfig.bannerNotice.isNotBlank()) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = MaterialTheme.shapes.medium,
                    color = ext.saffronSoftBg,
                    border = BorderStroke(1.dp, ext.saffronAccent.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = appConfig.bannerNotice,
                        style = MaterialTheme.typography.bodyMedium,
                        color = ext.saffronAccent,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        // Animated Sun & Moon Horizon Card
        item {
            AnimatedSunMoonHorizon(
                sunrise = today.sunrise,
                sunset = today.sunset,
                moonrise = today.moonrise,
                moonset = today.moonset,
                lang = lang,
                reducedMotion = reducedMotion,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // Today's Festival / Special Occasion & Next Upcoming Festival
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (todaysFestivals.isNotEmpty() || todaysHolidays.isNotEmpty() || todaysDinvishesh.isNotEmpty()) {
                    Card(
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = ext.saffronSoftBg),
                        border = BorderStroke(1.dp, ext.saffronAccent.copy(alpha = 0.45f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateTab(3) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Celebration, contentDescription = null, tint = ext.saffronAccent)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = AppStrings.t("todays_occasion", lang),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = ext.saffronAccent
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            todaysFestivals.forEach { f ->
                                Text(f.name.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(f.shortSummary.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            todaysHolidays.forEach { h ->
                                Text("• ${h.name.get(lang)}", style = MaterialTheme.typography.bodyMedium, color = ext.holidayRed, fontWeight = FontWeight.SemiBold)
                            }
                            todaysDinvishesh.take(1).forEach { dv ->
                                Text("• ${dv.title.get(lang)}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }

                if (nextFestival != null) {
                    Card(
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenSubModule("festivals") }
                            .testTag("home_upcoming_festival_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = AppStrings.t("upcoming_festival", lang),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ext.saffronAccent
                                )
                                Text(
                                    text = nextFestival.name.get(lang),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${nextFestival.dateIso} • ${nextFestival.associatedTithi.get(lang)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick Module Shortcuts Carousel
        item {
            val quickLinks = listOf(
                Triple(AppStrings.t("tab_calendar", lang), Icons.Filled.CalendarMonth, "tab:0"),
                Triple(AppStrings.t("ekadashi_vrat", lang), Icons.Filled.WbSunny, "sub:vrat"),
                Triple(AppStrings.t("tab_special", lang), Icons.Filled.School, "tab:3"),
                Triple(AppStrings.t("rashi_bhavishya", lang), Icons.Filled.AutoAwesome, "sub:rashi"),
                Triple(AppStrings.t("eclipses", lang), Icons.Filled.Public, "sub:eclipses"),
                Triple(AppStrings.t("previous_pages", lang), Icons.Filled.MenuBook, "sub:articles"),
                Triple(AppStrings.t("reminders", lang), Icons.Filled.NotificationsActive, "sub:reminders")
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(quickLinks) { (label, icon, target) ->
                    QuickActionTile(
                        label = label,
                        icon = icon,
                        onClick = {
                            if (target.startsWith("tab:")) onNavigateTab(target.removePrefix("tab:").toInt())
                            else onOpenSubModule(target.removePrefix("sub:"))
                        }
                    )
                }
            }
        }

        // Today's Muhurat Highlight Strip (Abhijit & Rahu Kaal)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clickable { onNavigateTab(2) },
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = ext.auspiciousGreenBg,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(AppStrings.t("abhijit_muhurat", lang), style = MaterialTheme.typography.labelSmall, color = ext.auspiciousGreen)
                        Text(
                            "${today.abhijitMuhurat.startTime} – ${today.abhijitMuhurat.endTime}",
                            style = MaterialTheme.typography.labelLarge,
                            color = ext.auspiciousGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = ext.warningAmberBg,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(AppStrings.t("rahu_kaal", lang), style = MaterialTheme.typography.labelSmall, color = ext.warningAmber)
                        Text(
                            "${today.rahuKaal.startTime} – ${today.rahuKaal.endTime}",
                            style = MaterialTheme.typography.labelLarge,
                            color = ext.warningAmber,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Daily Inspirational Quote Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = ext.skyBannerBg.copy(alpha = 0.65f)),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.25f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = AppStrings.t("daily_quote", lang),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "“${quote.quote.get(lang)}”",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "— ${quote.attribution.get(lang)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Non-obtrusive Home Bottom Banner Ad Placement
        item {
            NaturalAdPlacementCard(
                adsEnabled = appConfig.adsEnabled && appConfig.homeBannerEnabled,
                placementTitle = "Kaalyogi Cultural Almanac Partner Banner",
                lang = lang,
                modifier = Modifier.padding(horizontal = 16.dp),
                appConfig = appConfig
            )
        }
    }
}

@Composable
private fun PanchangMiniChip(title: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
    ) {
        Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun QuickActionTile(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .width(106.dp)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = label, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

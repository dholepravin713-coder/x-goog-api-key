package com.example.ui.components

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.LocationManager
import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import com.example.R
import com.example.data.CitiesAndStatesData
import com.example.data.GoogleAuthHelper
import com.example.localization.AppStrings
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.viewinterop.AndroidView
import com.example.model.AppConfigDoc
import com.example.model.AppLanguage
import com.example.model.IndianCity
import com.example.ui.theme.LocalKaalyogiColors
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun KaalyogiBrandBadge(
    lang: AppLanguage,
    modifier: Modifier = Modifier,
    lightOnDark: Boolean = true
) {
    val ext = LocalKaalyogiColors.current
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_kaalyogi_icon_1796636081346),
            contentDescription = "Kaalyogi Emblem",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .border(1.5.dp, ext.goldAccent, CircleShape)
        )
        Spacer(Modifier.width(10.dp))
        Column {
            Text(
                text = if (lang == AppLanguage.ENGLISH) "KAALYOGI • कालयोगी" else "${AppStrings.t("brand_title", lang)} • KAALYOGI",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (lightOnDark) Color.White else MaterialTheme.colorScheme.primary
            )
            Text(
                text = AppStrings.t("brand_subtitle", lang),
                style = MaterialTheme.typography.labelSmall,
                color = if (lightOnDark) Color.White.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun AnimatedSunMoonHorizon(
    sunrise: String,
    sunset: String,
    moonrise: String,
    moonset: String,
    lang: AppLanguage,
    reducedMotion: Boolean,
    modifier: Modifier = Modifier
) {
    val ext = LocalKaalyogiColors.current
    val pulse = if (reducedMotion) {
        0.5f
    } else {
        val transition = rememberInfiniteTransition(label = "sun_moon")
        val value by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 4800, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "glow"
        )
        value
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(74.dp)
            ) {
                val w = size.width
                val h = size.height
                val horizonY = h * 0.82f

                // Horizon gradient glow
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            ext.royalGradientStart.copy(alpha = 0.14f),
                            ext.saffronAccent.copy(alpha = 0.08f),
                            Color.Transparent
                        )
                    )
                )

                // Solar trajectory dashed arc
                drawArc(
                    color = ext.saffronAccent.copy(alpha = 0.45f),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(w * 0.12f, h * 0.14f),
                    size = androidx.compose.ui.geometry.Size(w * 0.76f, h * 1.32f),
                    style = Stroke(
                        width = 2.5f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
                    )
                )

                // Horizon line
                drawLine(
                    color = ext.goldAccent.copy(alpha = 0.5f),
                    start = Offset(w * 0.06f, horizonY),
                    end = Offset(w * 0.94f, horizonY),
                    strokeWidth = 2f
                )

                // Radiant Sun on left-center arc
                val sunAngle = (218f + pulse * 14f) * (PI / 180.0)
                val cx = w * 0.5f
                val rx = w * 0.38f
                val ry = h * 0.66f
                val sunX = (cx + rx * cos(sunAngle)).toFloat()
                val sunY = (horizonY + ry * sin(sunAngle)).toFloat()

                drawCircle(
                    color = ext.goldAccent.copy(alpha = 0.22f + pulse * 0.14f),
                    radius = 22f + pulse * 5f,
                    center = Offset(sunX, sunY)
                )
                drawCircle(
                    color = ext.saffronAccent,
                    radius = 12f,
                    center = Offset(sunX, sunY)
                )
                drawCircle(
                    color = Color(0xFFFFE082),
                    radius = 7f,
                    center = Offset(sunX, sunY)
                )

                // Crescent Moon on right-upper sky
                val moonX = w * 0.80f
                val moonY = h * 0.32f + (pulse - 0.5f) * 6f
                drawCircle(
                    color = Color(0xFF818CF8).copy(alpha = 0.25f),
                    radius = 18f,
                    center = Offset(moonX, moonY)
                )
                drawCircle(
                    color = Color(0xFFE0E7FF),
                    radius = 10f,
                    center = Offset(moonX, moonY)
                )
                drawCircle(
                    color = ext.royalGradientStart,
                    radius = 8.5f,
                    center = Offset(moonX + 4.5f, moonY - 2f)
                )
            }

            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CelestialMiniStat(AppStrings.t("sunrise", lang), sunrise, ext.saffronAccent)
                CelestialMiniStat(AppStrings.t("sunset", lang), sunset, ext.holidayRed)
                CelestialMiniStat(AppStrings.t("moonrise", lang), moonrise, MaterialTheme.colorScheme.primary)
                CelestialMiniStat(AppStrings.t("moonset", lang), moonset, MaterialTheme.colorScheme.tertiary)
            }
        }
    }
}

@Composable
private fun CelestialMiniStat(label: String, time: String, accent: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = time,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = accent
        )
    }
}

/**
 * Policy-compliant, non-obtrusive dual-mode Advertising slot:
 * 1. Live Google AdMob Banner (AdView) using the Admin-configured AdMob Banner Unit ID
 *    (defaults to Google's official Test Banner ID for safe development & verification).
 * 2. Direct Local / Business Sponsor Banner configured remotely from the Admin Dashboard.
 * Never covers calendar dates, clearly labeled Sponsored/Ad, and respects remote ON/OFF toggles.
 */
@Composable
fun NaturalAdPlacementCard(
    adsEnabled: Boolean,
    placementTitle: String,
    lang: AppLanguage,
    modifier: Modifier = Modifier,
    appConfig: AppConfigDoc = AppConfigDoc()
) {
    if (!adsEnabled || !appConfig.adsEnabled) return
    val ext = LocalKaalyogiColors.current
    val context = LocalContext.current
    val showAdMob = appConfig.adMode == "ADMOB" || appConfig.adMode == "BOTH"
    val hasCustomSponsor = appConfig.sponsorTitle.isNotBlank() &&
        (appConfig.adMode == "SPONSOR" || appConfig.adMode == "BOTH")
    val adUnitId = appConfig.admobBannerUnitId.ifBlank { "ca-app-pub-3940256099942544/6300978111" }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("ad_placement_card"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // 1. Live Google AdMob Banner Slot
        if (showAdMob) {
            var adFailed by remember(adUnitId) { mutableStateOf(false) }
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp, horizontal = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = AppStrings.t("sponsored_label", lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                            )
                        }
                        Text(
                            text = placementTitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    if (!adFailed) {
                        val adView = remember(adUnitId) {
                            AdView(context).apply {
                                setAdSize(AdSize.BANNER)
                                this.adUnitId = adUnitId
                                adListener = object : AdListener() {
                                    override fun onAdFailedToLoad(error: LoadAdError) {
                                        Log.w("KaalyogiAds", "AdMob banner failed to load: ${error.message}")
                                        adFailed = true
                                    }
                                }
                                loadAd(AdRequest.Builder().build())
                            }
                        }
                        DisposableEffect(adView) {
                            onDispose { adView.destroy() }
                        }
                        AndroidView(
                            factory = { adView },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 50.dp)
                        )
                    } else {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp, horizontal = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Campaign,
                                contentDescription = AppStrings.t("sponsored_label", lang),
                                tint = ext.saffronAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Google AdMob Banner Connected • Ready for Live Impressions",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // 2. Direct Local / Business Custom Sponsor Banner (Admin-configured)
        if (hasCustomSponsor) {
            val safeUrl = appConfig.sponsorTargetUrl.trim()
            val canOpenLink = safeUrl.startsWith("https://") || Regex("^tel:[+0-9\\- ]+$").matches(safeUrl)
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = ext.saffronSoftBg.copy(alpha = 0.78f),
                border = BorderStroke(1.dp, ext.saffronAccent.copy(alpha = 0.55f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (canOpenLink) {
                            Modifier.clickable {
                                runCatching {
                                    val action = if (safeUrl.startsWith("tel:")) Intent.ACTION_DIAL else Intent.ACTION_VIEW
                                    context.startActivity(Intent(action, Uri.parse(safeUrl)))
                                }
                            }
                        } else Modifier
                    )
                    .testTag("custom_sponsor_ad_card")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 11.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(ext.saffronAccent.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Campaign,
                            contentDescription = AppStrings.t("sponsored_label", lang),
                            tint = ext.saffronAccent,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = AppStrings.t("sponsored_label", lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                            )
                        }
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = appConfig.sponsorTitle,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (appConfig.sponsorSubtitle.isNotBlank()) {
                            Text(
                                text = appConfig.sponsorSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    if (canOpenLink) {
                        Spacer(Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = ext.saffronAccent
                        ) {
                            Text(
                                text = appConfig.sponsorCtaLabel.ifBlank { "Visit" },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GoogleSignInCard(
    lang: AppLanguage,
    onAuthSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = "Account",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    text = AppStrings.t("sign_in_google", lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = AppStrings.t("cloud_sync_prompt", lang),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (errorMessage != null) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = errorMessage!!,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = {
                    isLoading = true
                    errorMessage = null
                    GoogleAuthHelper.onGoogleSignInClicked(
                        context = context,
                        credentialManager = credentialManager,
                        onAuthSuccess = {
                            isLoading = false
                            onAuthSuccess()
                        },
                        onAuthError = { msg ->
                            isLoading = false
                            errorMessage = msg
                        },
                        scope = scope,
                        onAuthCancelled = { isLoading = false }
                    )
                },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("google_sign_in_button")
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(AppStrings.t("sign_in_google", lang))
                }
            }
        }
    }
}

/**
 * Dedicated Short Menu (संक्षिप्त मेनू) for selecting Year, Month, and Language cleanly.
 */
@Composable
fun ShortMenuDialog(
    currentYear: Int,
    currentMonth: Int,
    minYear: Int,
    maxYear: Int,
    currentLanguage: AppLanguage,
    onSelectYearMonth: (Int, Int) -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onDismiss: () -> Unit
) {
    var pickedYear by remember { mutableIntStateOf(currentYear) }
    var pickedMonth by remember { mutableIntStateOf(currentMonth) }
    val years = remember(minYear, maxYear) { (minYear..maxYear).toList() }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = AppStrings.t("short_menu", currentLanguage),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = AppStrings.t("close", currentLanguage))
                    }
                }

                // Year selector row
                Text(
                    text = AppStrings.t("select_year", currentLanguage),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { if (pickedYear > years.first()) pickedYear-- },
                        enabled = pickedYear > years.first(),
                        contentPadding = PaddingValues(horizontal = 14.dp)
                    ) { Text("-1") }

                    Text(
                        text = pickedYear.toString(),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    OutlinedButton(
                        onClick = { if (pickedYear < years.last()) pickedYear++ },
                        enabled = pickedYear < years.last(),
                        contentPadding = PaddingValues(horizontal = 14.dp)
                    ) { Text("+1") }
                }

                Spacer(Modifier.height(14.dp))
                Text(
                    text = AppStrings.t("select_month", currentLanguage),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.height(190.dp)
                ) {
                    itemsIndexed(AppStrings.gregorianMonths) { idx, mName ->
                        val monthNum = idx + 1
                        val selected = monthNum == pickedMonth
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .heightIn(min = 42.dp)
                                .clickable { pickedMonth = monthNum }
                                .testTag("short_menu_month_$monthNum")
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(4.dp)) {
                                Text(
                                    text = mName.get(currentLanguage),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))
                HorizontalDivider()
                Spacer(Modifier.height(10.dp))

                Text(
                    text = AppStrings.t("choose_language", currentLanguage),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AppLanguage.entries.forEach { lang ->
                        val active = lang == currentLanguage
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = if (active) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 40.dp)
                                .clickable { onSelectLanguage(lang) }
                                .testTag("short_menu_lang_${lang.code}")
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(4.dp)) {
                                Text(
                                    text = lang.nativeLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (active) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = {
                        onSelectYearMonth(pickedYear, pickedMonth)
                        onDismiss()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("short_menu_apply_button")
                ) {
                    Text(AppStrings.t("save", currentLanguage))
                }
            }
        }
    }
}

@Composable
fun CitySelectorDialog(
    selectedCity: IndianCity,
    lang: AppLanguage,
    onSelectCity: (IndianCity) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var detectStatus by remember { mutableStateOf<String?>(null) }

    @SuppressLint("MissingPermission")
    fun resolveNearestCityFromDevice() {
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
        val loc = lm?.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
            ?: lm?.getLastKnownLocation(LocationManager.GPS_PROVIDER)
        if (loc != null) {
            val nearest = CitiesAndStatesData.nearestCity(loc.latitude, loc.longitude)
            onSelectCity(nearest)
            onDismiss()
        } else {
            detectStatus = "Last known location unavailable. Please pick your city below."
        }
    }

    val permLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            resolveNearestCityFromDevice()
        } else {
            detectStatus = "Location permission denied. Select any city manually below."
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = AppStrings.t("select_city", lang),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = AppStrings.t("close", lang))
                    }
                }

                OutlinedButton(
                    onClick = {
                        val granted = ContextCompat.checkSelfPermission(
                            context, Manifest.permission.ACCESS_COARSE_LOCATION
                        ) == PackageManager.PERMISSION_GRANTED
                        if (granted) resolveNearestCityFromDevice()
                        else permLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("detect_city_button")
                ) {
                    Icon(Icons.Filled.MyLocation, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(AppStrings.t("detect_city", lang))
                }

                if (detectStatus != null) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = detectStatus!!,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }

                Spacer(Modifier.height(10.dp))
                LazyColumn(
                    modifier = Modifier.height(320.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(CitiesAndStatesData.cities, key = { it.id }) { city ->
                        val isSelected = city.id == selectedCity.id
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectCity(city)
                                    onDismiss()
                                }
                                .testTag("city_item_${city.id}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LocationOn,
                                    contentDescription = null,
                                    tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = city.name.get(lang),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${city.stateName.get(lang)} • ${String.format("%.2f°N, %.2f°E", city.latitude, city.longitude)}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (isSelected) {
                                    Icon(Icons.Filled.Check, contentDescription = "Selected", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

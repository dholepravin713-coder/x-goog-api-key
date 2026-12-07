package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccessTimeFilled
import androidx.compose.material.icons.filled.AddAlert
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.zIndex
import com.example.R
import com.example.data.DinvisheshAndCultureData
import com.example.data.VerifiedCalendarData
import com.example.localization.AppStrings
import com.example.model.AppConfigDoc
import com.example.model.AppLanguage
import com.example.model.CalendarViewStyle
import com.example.model.IndianCity
import com.example.model.PanchangDay
import com.example.panchang.LiveMuhuratTracker
import com.example.ui.components.NaturalAdPlacementCard
import com.example.ui.theme.LocalKaalyogiColors
import kotlinx.coroutines.launch
import kotlin.math.abs

@Composable
fun WallCalendarScreen(
    year: Int,
    month: Int,
    todayPanchang: PanchangDay,
    monthDays: List<PanchangDay>,
    prevMonthDays: List<PanchangDay>,
    nextMonthDays: List<PanchangDay>,
    selectedCity: IndianCity,
    selectedDateIso: String,
    todayIso: String,
    lang: AppLanguage,
    stateCode: String,
    viewStyle: CalendarViewStyle,
    reducedMotion: Boolean,
    appConfig: AppConfigDoc,
    onPrevMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onJumpToday: () -> Unit,
    onJumpToDate: (year: Int, month: Int, day: Int) -> Unit,
    onOpenShortMenu: () -> Unit,
    onOpenCityPicker: () -> Unit,
    onOpenSearch: () -> Unit,
    onChangeViewStyle: (CalendarViewStyle) -> Unit,
    onSelectDate: (PanchangDay) -> Unit,
    onQuickAddReminder: (title: String, dateIso: String) -> Unit,
    onOpenFullPanchang: (PanchangDay) -> Unit
) {
    val ext = LocalKaalyogiColors.current
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()

    // Horizontal physical book/calendar page turn: -1f (turned left -> next month) .. 0f .. +1f (turned right -> prev month)
    val horizFlip = remember { Animatable(0f) }
    // Vertical top-spiral wall-calendar page turn (triggered by tapping bottom-right curled corner): 0f .. 1f
    val spiralUpFlip = remember { Animatable(0f) }

    var sheetWidthPx by remember { mutableFloatStateOf(900f) }
    var lastDragDelta by remember { mutableFloatStateOf(0f) }
    var isFlipping by remember { mutableStateOf(false) }
    var detailDay by remember { mutableStateOf<PanchangDay?>(null) }

    val (prevYear, prevMonth) = if (month == 1) (year - 1) to 12 else year to (month - 1)
    val (nextYear, nextMonth) = if (month == 12) (year + 1) to 1 else year to (month + 1)

    // Real-time Muhurat & Astronomical Countdowns
    val liveMuhurat = remember(todayPanchang.dateIso, todayPanchang.city.id, lang) {
        LiveMuhuratTracker.evaluateCurrentMoment(todayPanchang, lang)
    }
    val nextEkadashi = remember(todayPanchang.dateIso, selectedCity.id, lang) {
        LiveMuhuratTracker.findNextEkadashi(todayPanchang, selectedCity, lang)
    }
    val nextFestival = remember(todayPanchang.dateIso, lang) {
        LiveMuhuratTracker.findNextFestival(todayPanchang, lang)
    }

    fun animateHorizontalTurn(forward: Boolean) {
        if (isFlipping) return
        if (reducedMotion) {
            if (forward) onNextMonth() else onPrevMonth()
            return
        }
        scope.launch {
            isFlipping = true
            try {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                val target = if (forward) -1f else 1f
                horizFlip.animateTo(
                    targetValue = target,
                    animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing)
                )
                if (forward) onNextMonth() else onPrevMonth()
                horizFlip.snapTo(0f)
            } finally {
                isFlipping = false
            }
        }
    }

    fun animateTopSpiralFlipNext() {
        if (isFlipping) return
        if (reducedMotion) {
            onNextMonth()
            return
        }
        scope.launch {
            isFlipping = true
            try {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                spiralUpFlip.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 460, easing = FastOutSlowInEasing)
                )
                onNextMonth()
                spiralUpFlip.snapTo(0f)
            } finally {
                isFlipping = false
            }
        }
    }

    val monthlyFestivals = remember(year, month) {
        val prefix = String.format("%04d-%02d", year, month)
        VerifiedCalendarData.festivals.filter { it.dateIso.startsWith(prefix) }
    }
    val monthlyHolidays = remember(year, month, stateCode) {
        val prefix = String.format("%04d-%02d", year, month)
        VerifiedCalendarData.governmentHolidays.filter {
            it.dateIso.startsWith(prefix) && ("ALL" in it.stateCodes || stateCode in it.stateCodes)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 8.dp, end = 8.dp, top = 6.dp, bottom = 22.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // 1. Sleek Top Brand & Utility Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_kaalyogi_icon_1796636081346),
                        contentDescription = "Kaalyogi Emblem",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .border(1.5.dp, ext.goldAccent, CircleShape)
                    )
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text(
                            text = if (lang == AppLanguage.ENGLISH) "KAALYOGI" else AppStrings.t("brand_title", lang),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clickable(onClick = onOpenCityPicker)
                                .testTag("calendar_city_chip")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = null,
                                tint = ext.saffronAccent,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(Modifier.width(2.dp))
                            Text(
                                text = selectedCity.name.get(lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier
                            .clickable(onClick = onJumpToday)
                            .testTag("calendar_today_btn")
                    ) {
                        Text(
                            text = AppStrings.t("today_btn", lang),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = ext.saffronAccent,
                        modifier = Modifier
                            .clickable(onClick = onOpenShortMenu)
                            .testTag("calendar_short_menu_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Tune,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = AppStrings.t("short_menu", lang),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                    IconButton(
                        onClick = onOpenSearch,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .testTag("calendar_search_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = AppStrings.t("search", lang),
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        // 2. PHYSICAL PRINTED WALL CALENDAR WITH DUAL-SIDED 170° REAL PAPER PAGE-FLIP
        item {
            val hProg = horizFlip.value
            val absH = abs(hProg).coerceIn(0f, 1f)
            val vProg = spiralUpFlip.value.coerceIn(0f, 1f)
            val isSpiralFlipping = vProg > 0.005f
            val activeFlipAmount = maxOf(absH, vProg)

            val horizAngle = hProg * 168f
            val spiralAngle = vProg * 168f
            val showingBackside = if (isSpiralFlipping) spiralAngle > 90f else abs(horizAngle) > 90f

            Box(modifier = Modifier.fillMaxWidth()) {
                // Spiral binding stays visually anchored at the top edge above the turning sheets
                WallCalendarSpiralBinding(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(22.dp)
                        .padding(horizontal = 14.dp)
                        .zIndex(3f)
                )

                // Stacked Calendar Pages Container
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp)
                        .onSizeChanged { size ->
                            if (size.width > 0) sheetWidthPx = size.width.toFloat()
                        }
                        .pointerInput(year, month, reducedMotion) {
                            detectHorizontalDragGestures(
                                onDragStart = { lastDragDelta = 0f },
                                onDragEnd = {
                                    if (isFlipping) return@detectHorizontalDragGestures
                                    val p = horizFlip.value
                                    val fastLeftFlick = lastDragDelta < -14f && p < -0.05f
                                    val fastRightFlick = lastDragDelta > 14f && p > 0.05f
                                    when {
                                        p <= -0.16f || fastLeftFlick -> animateHorizontalTurn(forward = true)
                                        p >= 0.16f || fastRightFlick -> animateHorizontalTurn(forward = false)
                                        else -> scope.launch {
                                            horizFlip.animateTo(
                                                0f,
                                                spring(
                                                    dampingRatio = Spring.DampingRatioMediumBouncy,
                                                    stiffness = Spring.StiffnessMedium
                                                )
                                            )
                                        }
                                    }
                                },
                                onDragCancel = {
                                    scope.launch {
                                        horizFlip.animateTo(0f, spring(stiffness = Spring.StiffnessMedium))
                                    }
                                },
                                onHorizontalDrag = { change, dragAmount ->
                                    if (isFlipping) return@detectHorizontalDragGestures
                                    change.consume()
                                    lastDragDelta = dragAmount
                                    val delta = (dragAmount / (sheetWidthPx * 0.78f))
                                    val nextVal = (horizFlip.value + delta).coerceIn(-0.96f, 0.96f)
                                    scope.launch { horizFlip.snapTo(nextVal) }
                                }
                            )
                        }
                        .testTag("wall_calendar_grid")
                ) {
                    // Thick stacked 12-month paper pad edges underneath
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .padding(start = 6.dp, end = 6.dp, top = 8.dp)
                            .clip(RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp))
                            .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.28f))
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .padding(start = 3.dp, end = 3.dp, top = 4.dp)
                            .clip(RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    )

                    // UNDERLAYER SHEET: Actual Next Month or Previous Month revealed smoothly as top page lifts
                    if (activeFlipAmount > 0.005f) {
                        val revealingNext = isSpiralFlipping || hProg < 0f
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 5.dp)
                        ) {
                            PhysicalCalendarPageSheet(
                                year = if (revealingNext) nextYear else prevYear,
                                month = if (revealingNext) nextMonth else prevMonth,
                                monthDays = if (revealingNext) nextMonthDays else prevMonthDays,
                                selectedDateIso = selectedDateIso,
                                todayIso = todayIso,
                                lang = lang,
                                stateCode = stateCode,
                                viewStyle = viewStyle,
                                showCornerCurl = false,
                                onPrevMonth = {},
                                onNextMonth = {},
                                onCornerFlipNext = {},
                                onOpenShortMenu = {},
                                onSelectDay = {}
                            )
                            // Realistic moving shadow cast by the turning top page onto the revealed sheet
                            val shadowStrength = (0.42f * (1f - activeFlipAmount)).coerceIn(0f, 0.42f)
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (isSpiralFlipping) {
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color.Black.copy(alpha = shadowStrength),
                                                    Color.Black.copy(alpha = shadowStrength * 0.35f),
                                                    Color.Transparent
                                                )
                                            )
                                        } else if (revealingNext) {
                                            Brush.horizontalGradient(
                                                colors = listOf(
                                                    Color.Black.copy(alpha = shadowStrength),
                                                    Color.Black.copy(alpha = shadowStrength * 0.3f),
                                                    Color.Transparent
                                                )
                                            )
                                        } else {
                                            Brush.horizontalGradient(
                                                colors = listOf(
                                                    Color.Transparent,
                                                    Color.Black.copy(alpha = shadowStrength * 0.3f),
                                                    Color.Black.copy(alpha = shadowStrength)
                                                )
                                            )
                                        }
                                    )
                            )
                        }
                    }

                    // TOP ACTIVE CALENDAR SHEET WITH DUAL-SIDED REALISTIC PAPER PHYSICS
                    val turningForwardHoriz = hProg <= 0f
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 5.dp)
                            .graphicsLayer {
                                cameraDistance = 24f * density
                                if (isSpiralFlipping) {
                                    // True hanging wall-calendar flip upward over the TOP spiral rings!
                                    transformOrigin = TransformOrigin(0.5f, 0.0f)
                                    rotationX = spiralAngle
                                    val lift = 1f - (vProg * 0.03f)
                                    scaleX = lift
                                    scaleY = lift
                                    alpha = if (vProg > 0.90f) ((1f - vProg) / 0.10f).coerceIn(0f, 1f) else 1f
                                } else {
                                    // Natural book/wall-almanac left-right page turn!
                                    transformOrigin = if (turningForwardHoriz) {
                                        TransformOrigin(0.01f, 0.35f)
                                    } else {
                                        TransformOrigin(0.99f, 0.35f)
                                    }
                                    rotationY = horizAngle
                                    translationY = -absH * 8f
                                    val lift = 1f - (absH * 0.025f)
                                    scaleX = lift
                                    scaleY = lift
                                    alpha = if (absH > 0.92f) ((1f - absH) / 0.08f).coerceIn(0f, 1f) else 1f
                                }
                            }
                            .shadow(
                                elevation = (4 + (activeFlipAmount * 14)).dp,
                                shape = RoundedCornerShape(10.dp),
                                clip = false
                            )
                    ) {
                        if (!showingBackside) {
                            PhysicalCalendarPageSheet(
                                year = year,
                                month = month,
                                monthDays = monthDays,
                                selectedDateIso = selectedDateIso,
                                todayIso = todayIso,
                                lang = lang,
                                stateCode = stateCode,
                                viewStyle = viewStyle,
                                showCornerCurl = true,
                                onPrevMonth = { animateHorizontalTurn(forward = false) },
                                onNextMonth = { animateHorizontalTurn(forward = true) },
                                onCornerFlipNext = { animateTopSpiralFlipNext() },
                                onOpenShortMenu = onOpenShortMenu,
                                onSelectDay = { cellDay ->
                                    onSelectDate(cellDay)
                                    detailDay = cellDay
                                }
                            )
                        } else {
                            // Actual warm ivory backside of the printed calendar sheet as it turns past 90°!
                            CalendarPaperBackside(
                                lang = lang,
                                flipVertical = isSpiralFlipping,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(
                                        when (viewStyle) {
                                            CalendarViewStyle.TRADITIONAL -> 510.dp
                                            CalendarViewStyle.MODERN -> 455.dp
                                            CalendarViewStyle.COMPACT -> 365.dp
                                        }
                                    )
                            )
                        }

                        // Paper curvature specular highlight & fold shadow across the turning page
                        if (activeFlipAmount > 0.01f) {
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (isSpiralFlipping) {
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    Color.Black.copy(alpha = 0.22f * vProg),
                                                    Color.White.copy(alpha = 0.16f * vProg),
                                                    Color.Black.copy(alpha = 0.14f * vProg)
                                                )
                                            )
                                        } else {
                                            Brush.horizontalGradient(
                                                colors = if (turningForwardHoriz) {
                                                    listOf(
                                                        Color.Black.copy(alpha = 0.22f * absH),
                                                        Color.White.copy(alpha = 0.16f * absH),
                                                        Color.Black.copy(alpha = 0.14f * absH)
                                                    )
                                                } else {
                                                    listOf(
                                                        Color.Black.copy(alpha = 0.14f * absH),
                                                        Color.White.copy(alpha = 0.16f * absH),
                                                        Color.Black.copy(alpha = 0.22f * absH)
                                                    )
                                                }
                                            )
                                        }
                                    )
                            )
                        }
                    }
                }
            }
        }

        // 3. UNIQUE SMART FEATURE: Live Muhurat & Choghadiya Status Right Now
        item {
            val statusBg = if (liveMuhurat.isRahuKaalNow) {
                ext.holidayRedBg
            } else if (liveMuhurat.isAuspicious) {
                ext.auspiciousGreenBg
            } else {
                ext.warningAmberBg
            }
            val statusFg = if (liveMuhurat.isRahuKaalNow) {
                ext.holidayRed
            } else if (liveMuhurat.isAuspicious) {
                ext.auspiciousGreen
            } else {
                ext.warningAmber
            }
            val statusHeadline = when {
                liveMuhurat.isRahuKaalNow -> when (lang) {
                    AppLanguage.MARATHI -> "राहुकाळ सुरू • शुभ कार्य टाळा"
                    AppLanguage.HINDI -> "राहुकाल चालू • शुभ कार्य टालें"
                    AppLanguage.GUJARATI -> "રાહુકાળ ચાલુ • શુભ કાર્ય ટાળો"
                    AppLanguage.ENGLISH -> "Rahu Kaal Active • Avoid New Ventures"
                }
                liveMuhurat.isAbhijitNow -> when (lang) {
                    AppLanguage.MARATHI -> "अभिजीत मुहूर्त सुरू • अत्यंत शुभ वेळ"
                    AppLanguage.HINDI -> "अभिजीत मुहूर्त चालू • अत्यंत शुभ समय"
                    AppLanguage.GUJARATI -> "અભિજીત મુહૂર્ત ચાલુ • અત્યંત શુભ સમય"
                    AppLanguage.ENGLISH -> "Abhijit Muhurat Active • Highly Auspicious"
                }
                liveMuhurat.isAuspicious -> when (lang) {
                    AppLanguage.MARATHI -> "${liveMuhurat.activeSlotTitle} चौघडिया • शुभ वेळ सुरू"
                    AppLanguage.HINDI -> "${liveMuhurat.activeSlotTitle} चौघड़िया • शुभ समय"
                    AppLanguage.GUJARATI -> "${liveMuhurat.activeSlotTitle} ચોઘડિયું • શુભ સમય"
                    AppLanguage.ENGLISH -> "${liveMuhurat.activeSlotTitle} Choghadiya • Auspicious Now"
                }
                else -> when (lang) {
                    AppLanguage.MARATHI -> "${liveMuhurat.activeSlotTitle} चौघडिया • सामान्य वेळ"
                    AppLanguage.HINDI -> "${liveMuhurat.activeSlotTitle} चौघड़िया • सामान्य समय"
                    AppLanguage.GUJARATI -> "${liveMuhurat.activeSlotTitle} ચોઘડિયું • સામાન્ય સમય"
                    AppLanguage.ENGLISH -> "${liveMuhurat.activeSlotTitle} Choghadiya • Caution Window"
                }
            }

            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = statusBg.copy(alpha = 0.85f)),
                border = BorderStroke(1.dp, statusFg.copy(alpha = 0.4f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenFullPanchang(todayPanchang) }
                    .testTag("live_muhurat_card")
            ) {
                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(
                                imageVector = if (liveMuhurat.isRahuKaalNow) Icons.Filled.WarningAmber else Icons.Filled.AccessTimeFilled,
                                contentDescription = null,
                                tint = statusFg,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(7.dp))
                            Text(
                                text = statusHeadline,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = statusFg,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = liveMuhurat.timeRange,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { liveMuhurat.progressFraction },
                        color = statusFg,
                        trackColor = statusFg.copy(alpha = 0.18f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                }
            }
        }

        // 4. UNIQUE SMART FEATURE: Next Ekadashi & Next Festival Tap-to-Jump Countdowns
        if (nextEkadashi != null || nextFestival != null) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    nextEkadashi?.let { ek ->
                        val dayBadge = when {
                            ek.daysRemaining == 0 -> AppStrings.t("today_btn", lang)
                            lang == AppLanguage.MARATHI -> "${ek.daysRemaining} दिवसांत"
                            lang == AppLanguage.HINDI -> "${ek.daysRemaining} दिन बाद"
                            lang == AppLanguage.GUJARATI -> "${ek.daysRemaining} દિવસમાં"
                            else -> "In ${ek.daysRemaining}d"
                        }
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, ext.goldAccent.copy(alpha = 0.65f)),
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onJumpToDate(ek.year, ek.month, ek.day) }
                                .testTag("countdown_next_ekadashi")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = ext.saffronAccent, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(7.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(dayBadge, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.ExtraBold, color = ext.saffronAccent)
                                    Text(ek.label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        }
                    }
                    nextFestival?.let { fest ->
                        val dayBadge = when {
                            fest.daysRemaining == 0 -> AppStrings.t("today_btn", lang)
                            lang == AppLanguage.MARATHI -> "${fest.daysRemaining} दिवसांत"
                            lang == AppLanguage.HINDI -> "${fest.daysRemaining} दिन बाद"
                            lang == AppLanguage.GUJARATI -> "${fest.daysRemaining} દિવસમાં"
                            else -> "In ${fest.daysRemaining}d"
                        }
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onJumpToDate(fest.year, fest.month, fest.day) }
                                .testTag("countdown_next_festival")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.Celebration, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(7.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(dayBadge, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
                                    Text(fest.label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 5. Compact View Style Switcher + Legend Strip
        item {
            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(
                            CalendarViewStyle.TRADITIONAL to AppStrings.t("view_traditional", lang),
                            CalendarViewStyle.MODERN to AppStrings.t("view_modern", lang),
                            CalendarViewStyle.COMPACT to AppStrings.t("view_compact", lang)
                        ).forEach { (style, label) ->
                            val active = style == viewStyle
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onChangeViewStyle(style) }
                                    .testTag("calendar_style_${style.name.lowercase()}")
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                                    color = if (active) Color.White else MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 7.dp)
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LegendDot(ext.holidayRed, AppStrings.t("govt_holidays", lang).substringBefore(" "))
                        LegendDot(ext.saffronAccent, AppStrings.t("festivals", lang).substringBefore(" "))
                        LegendDot(ext.goldAccent, AppStrings.tithiNames[14].get(lang))
                        LegendDot(MaterialTheme.colorScheme.onSurface, AppStrings.tithiNames[15].get(lang))
                    }
                    Text(
                        text = AppStrings.t("swipe_hint", lang),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // 6. Monthly Festivals & Holidays Print Ledger
        item {
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "${AppStrings.gregorianMonths[month - 1].get(lang)} $year • ${AppStrings.t("festivals", lang)} & ${AppStrings.t("govt_holidays", lang)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(8.dp))
                    if (monthlyFestivals.isEmpty() && monthlyHolidays.isEmpty()) {
                        val ekadashis = monthDays.filter { it.isEkadashi || it.isPurnima || it.isAmavasya }
                        ekadashis.forEach { d ->
                            val tag = when {
                                d.isEkadashi -> AppStrings.tithiNames[10].get(lang)
                                d.isPurnima -> AppStrings.tithiNames[14].get(lang)
                                else -> AppStrings.tithiNames[15].get(lang)
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { detailDay = d }
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(shape = RoundedCornerShape(6.dp), color = ext.saffronSoftBg) {
                                    Text(
                                        text = "${d.day}",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = ext.saffronAccent,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                Text("${d.hinduMonthName.get(lang)} $tag", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                            }
                        }
                    } else {
                        monthlyFestivals.forEach { f ->
                            val dayNum = f.dateIso.takeLast(2).toIntOrNull() ?: 1
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        monthDays.firstOrNull { it.dateIso == f.dateIso }?.let { detailDay = it }
                                    }
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(shape = RoundedCornerShape(6.dp), color = ext.saffronSoftBg) {
                                    Text(
                                        text = dayNum.toString(),
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = ext.saffronAccent,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(f.name.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(f.associatedTithi.get(lang), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                        }
                        monthlyHolidays.forEach { h ->
                            val dayNum = h.dateIso.takeLast(2).toIntOrNull() ?: 1
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(shape = RoundedCornerShape(6.dp), color = ext.holidayRedBg) {
                                    Text(
                                        text = dayNum.toString(),
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = ext.holidayRed,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                    )
                                }
                                Spacer(Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(h.name.get(lang), style = MaterialTheme.typography.titleSmall, color = ext.holidayRed, fontWeight = FontWeight.Bold)
                                    Text(h.category.name.replace('_', ' '), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 7. Non-obtrusive Ad Placement strictly outside the calendar sheet
        item {
            NaturalAdPlacementCard(
                adsEnabled = appConfig.adsEnabled && appConfig.calendarAdEnabled,
                placementTitle = "Monthly Panchang & Almanac Sponsor",
                lang = lang,
                appConfig = appConfig
            )
        }

        // 8. Discreet tiny creator credit at very bottom
        item {
            Text(
                text = "powered by Pravin Dhole",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.5.sp,
                    letterSpacing = 0.7.sp
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, bottom = 2.dp)
            )
        }
    }

    // Detailed Day Information Modal when any date box is tapped
    detailDay?.let { chosen ->
        DayDetailModal(
            day = chosen,
            lang = lang,
            stateCode = stateCode,
            onDismiss = { detailDay = null },
            onAddReminder = {
                val festName = VerifiedCalendarData.festivalsOnDate(chosen.dateIso).firstOrNull()?.name?.get(lang)
                onQuickAddReminder(festName ?: "${chosen.tithi.name.get(lang)} (${chosen.dateIso})", chosen.dateIso)
                detailDay = null
            },
            onOpenFullPanchang = {
                onOpenFullPanchang(chosen)
                detailDay = null
            }
        )
    }
}

/**
 * Warm ivory paper backside rendered when the physical wall calendar sheet turns past 90°,
 * completing a true 170° dual-sided paper flip!
 */
@Composable
private fun CalendarPaperBackside(
    lang: AppLanguage,
    flipVertical: Boolean,
    modifier: Modifier = Modifier
) {
    val ext = LocalKaalyogiColors.current
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFFF7F1E3),
        border = BorderStroke(1.5.dp, Color(0xFFD6C7A9)),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    if (flipVertical) scaleY = -1f else scaleX = -1f
                }
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFFFAF6EC), Color(0xFFF0E6D2), Color(0xFFF7F0E0))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "॥ श्री गणेशाय नमः ॥",
                    style = MaterialTheme.typography.labelMedium,
                    color = ext.saffronAccent.copy(alpha = 0.55f)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${AppStrings.t("brand_title", lang)} • KAALYOGI",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = ext.royalGradientStart.copy(alpha = 0.35f)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = AppStrings.t("previous_pages", lang),
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.royalGradientStart.copy(alpha = 0.28f)
                )
            }
        }
    }
}

/**
 * Authentic Spiral-Bound Hanging Wall Calendar Top Wire Rings & Brass Eyelet.
 */
@Composable
private fun WallCalendarSpiralBinding(modifier: Modifier = Modifier) {
    val ext = LocalKaalyogiColors.current
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val ringCount = 11
        val spacing = w / (ringCount + 1)

        // Subtle horizontal binder rod
        drawLine(
            color = ext.royalGradientStart.copy(alpha = 0.25f),
            start = Offset(spacing * 0.5f, h * 0.65f),
            end = Offset(w - spacing * 0.5f, h * 0.65f),
            strokeWidth = 3f
        )

        // Center brass hanging loop
        drawArc(
            color = ext.goldAccent,
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.5f - 18f, 2f),
            size = Size(36f, h * 1.1f),
            style = Stroke(width = 4.5f)
        )

        // Metallic spiral wire loops
        for (i in 1..ringCount) {
            val x = spacing * i
            drawCircle(
                color = Color(0xFF1F1638).copy(alpha = 0.55f),
                radius = 5.5f,
                center = Offset(x, h * 0.88f)
            )
            drawRoundRect(
                color = Color(0xFFD6DAE4),
                topLeft = Offset(x - 3.5f, h * 0.22f),
                size = Size(7f, h * 0.78f),
                cornerRadius = CornerRadius(4f, 4f)
            )
            drawRoundRect(
                color = Color(0xFF5D5378),
                topLeft = Offset(x - 3.5f, h * 0.22f),
                size = Size(7f, h * 0.78f),
                cornerRadius = CornerRadius(4f, 4f),
                style = Stroke(width = 1.6f)
            )
        }
    }
}

/**
 * Single Crystal-Clear Printed Indian Wall Calendar Sheet.
 */
@Composable
private fun PhysicalCalendarPageSheet(
    year: Int,
    month: Int,
    monthDays: List<PanchangDay>,
    selectedDateIso: String,
    todayIso: String,
    lang: AppLanguage,
    stateCode: String,
    viewStyle: CalendarViewStyle,
    showCornerCurl: Boolean,
    onPrevMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onCornerFlipNext: () -> Unit,
    onOpenShortMenu: () -> Unit,
    onSelectDay: (PanchangDay) -> Unit
) {
    val ext = LocalKaalyogiColors.current
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val firstDay = monthDays.firstOrNull()
    val lastDay = monthDays.lastOrNull()
    val leadingBlanks = firstDay?.dayOfWeekIndex ?: 0

    val hinduSpan = remember(monthDays, lang) {
        if (firstDay == null || lastDay == null) ""
        else if (firstDay.hinduMonthName == lastDay.hinduMonthName) {
            "${firstDay.hinduMonthName.get(lang)} • ${AppStrings.t("saka_samvat", lang)} ${firstDay.sakaYear}"
        } else {
            "${firstDay.hinduMonthName.get(lang)} – ${lastDay.hinduMonthName.get(lang)} • ${AppStrings.t("saka_samvat", lang)} ${lastDay.sakaYear}"
        }
    }

    val crispPaperBg = if (isDark) MaterialTheme.colorScheme.surface else Color(0xFFFFFFFF)
    val crispGridLine = if (isDark) Color(0xFF4C3D73) else Color(0xFFC5BBD9)
    val outerBorderColor = if (viewStyle == CalendarViewStyle.TRADITIONAL) ext.royalGradientEnd else MaterialTheme.colorScheme.outline

    Surface(
        shape = RoundedCornerShape(10.dp),
        color = crispPaperBg,
        border = BorderStroke(1.5.dp, outerBorderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Printed Ceremonial Month Header Band
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(ext.royalGradientStart, ext.royalGradientEnd, Color(0xFF5A1D7A))
                            )
                        )
                        .padding(horizontal = 4.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onPrevMonth,
                        modifier = Modifier.testTag("calendar_prev_month")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Previous Month",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(1f)
                            .clickable(onClick = onOpenShortMenu)
                            .testTag("calendar_month_title")
                    ) {
                        Text(
                            text = "${AppStrings.gregorianMonths[month - 1].get(lang)} $year",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontSize = 23.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.3.sp
                            ),
                            color = Color.White,
                            maxLines = 1
                        )
                        Text(
                            text = hinduSpan,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = Color(0xFFFFD873),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    IconButton(
                        onClick = onNextMonth,
                        modifier = Modifier.testTag("calendar_next_month")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Next Month",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                // Gold ceremonial hairline under header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.5.dp)
                        .background(
                            Brush.horizontalGradient(
                                listOf(ext.saffronAccent, ext.goldAccent, ext.saffronAccent)
                            )
                        )
                )

                // Crisp 7-Column Weekday Header Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                        .background(if (isDark) Color(0xFF231942) else Color(0xFFF3EFFB))
                ) {
                    AppStrings.weekdaysShort.forEachIndexed { idx, dayName ->
                        val isSun = idx == 0
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(if (isSun) ext.holidayRed else Color.Transparent)
                                .padding(vertical = 7.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = dayName.get(lang),
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold
                                ),
                                color = if (isSun) Color.White else MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                        }
                        if (idx < 6) {
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .fillMaxHeight()
                                    .background(crispGridLine)
                            )
                        }
                    }
                }

                // Crisp Table Grid Body
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(crispGridLine)
                )

                val totalSlots = leadingBlanks + monthDays.size
                val numRows = (totalSlots + 6) / 7
                val rowHeight = when (viewStyle) {
                    CalendarViewStyle.TRADITIONAL -> 78.dp
                    CalendarViewStyle.MODERN -> 68.dp
                    CalendarViewStyle.COMPACT -> 52.dp
                }

                for (row in 0 until numRows) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(rowHeight)
                    ) {
                        for (col in 0 until 7) {
                            val slotIdx = row * 7 + col
                            val dayIndex = slotIdx - leadingBlanks
                            if (dayIndex in monthDays.indices) {
                                val cellDay = monthDays[dayIndex]
                                val cellFestivals = VerifiedCalendarData.festivalsOnDate(cellDay.dateIso)
                                val cellHolidays = VerifiedCalendarData.holidaysOnDate(cellDay.dateIso, stateCode)
                                val isPublicHoliday = cellDay.dayOfWeekIndex == 0 || cellHolidays.any { it.isGazettedPublic }
                                val isToday = cellDay.dateIso == todayIso
                                val isSelected = cellDay.dateIso == selectedDateIso

                                CrystalClearCalendarBox(
                                    day = cellDay,
                                    lang = lang,
                                    viewStyle = viewStyle,
                                    isHolidayRed = isPublicHoliday,
                                    hasFestival = cellFestivals.isNotEmpty(),
                                    festivalShort = cellFestivals.firstOrNull()?.name?.get(lang),
                                    isToday = isToday,
                                    isSelected = isSelected,
                                    isDark = isDark,
                                    onClick = { onSelectDay(cellDay) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                        .background(if (isDark) Color(0xFF141022) else Color(0xFFFAF8FD))
                                )
                            }

                            if (col < 6) {
                                Box(
                                    modifier = Modifier
                                        .width(1.dp)
                                        .fillMaxHeight()
                                        .background(crispGridLine)
                                )
                            }
                        }
                    }
                    if (row < numRows - 1) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(crispGridLine)
                        )
                    }
                }
            }

            // Interactive Bottom-Right Curled Paper Corner (Tap to lift & flip page upward over spiral rings!)
            if (showCornerCurl) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(38.dp)
                        .clickable(onClick = onCornerFlipNext)
                        .testTag("calendar_page_curl_corner")
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height
                        val backPath = Path().apply {
                            moveTo(w, 0f)
                            lineTo(w, h)
                            lineTo(0f, h)
                            close()
                        }
                        drawPath(backPath, color = Color(0xFF2B1359).copy(alpha = 0.24f))

                        val curlPath = Path().apply {
                            moveTo(w, 0f)
                            lineTo(0f, h)
                            lineTo(w * 0.14f, h * 0.14f)
                            close()
                        }
                        drawPath(
                            path = curlPath,
                            brush = Brush.linearGradient(
                                colors = listOf(Color(0xFFFFF8EC), Color(0xFFE4D3B4)),
                                start = Offset(0f, h),
                                end = Offset(w, 0f)
                            )
                        )
                        drawLine(
                            color = Color(0xFFB59F7C),
                            start = Offset(0f, h),
                            end = Offset(w, 0f),
                            strokeWidth = 1.6f
                        )
                    }
                }
            }
        }
    }
}

/**
 * Ultra-Crisp, Crystal-Clear Calendar Date Box.
 */
@Composable
private fun CrystalClearCalendarBox(
    day: PanchangDay,
    lang: AppLanguage,
    viewStyle: CalendarViewStyle,
    isHolidayRed: Boolean,
    hasFestival: Boolean,
    festivalShort: String?,
    isToday: Boolean,
    isSelected: Boolean,
    isDark: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalKaalyogiColors.current

    val cellBg = when {
        isToday -> if (isDark) Color(0xFF3A2310) else Color(0xFFFFF4E0)
        isSelected -> if (isDark) Color(0xFF2A1D52) else Color(0xFFEDE7FA)
        hasFestival -> if (isDark) Color(0xFF2E1E12) else Color(0xFFFFF8EE)
        isHolidayRed -> if (isDark) Color(0xFF2C131C) else Color(0xFFFFF4F4)
        else -> if (isDark) MaterialTheme.colorScheme.surface else Color(0xFFFFFFFF)
    }

    val crispNumberColor = when {
        isToday -> Color.White
        isHolidayRed -> if (isDark) Color(0xFFFF6B7A) else Color(0xFFC62828)
        else -> if (isDark) Color(0xFFF8F5FF) else Color(0xFF111018)
    }

    val crispTithiColor = when {
        hasFestival -> if (isDark) Color(0xFFFFB266) else Color(0xFFC44900)
        isHolidayRed -> if (isDark) Color(0xFFFF98A2) else Color(0xFFA82020)
        else -> if (isDark) Color(0xFFD0C7E6) else Color(0xFF2D273D)
    }

    val numberSize = when (viewStyle) {
        CalendarViewStyle.TRADITIONAL -> 21.sp
        CalendarViewStyle.MODERN -> 19.sp
        CalendarViewStyle.COMPACT -> 16.sp
    }

    Box(
        modifier = modifier
            .background(cellBg)
            .then(
                when {
                    isToday -> Modifier.border(2.dp, ext.saffronAccent)
                    isSelected -> Modifier.border(1.8.dp, MaterialTheme.colorScheme.primary)
                    else -> Modifier
                }
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 2.dp, vertical = 3.dp)
            .testTag("calendar_cell_${day.dateIso}")
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = if (isToday) {
                        Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(ext.saffronAccent)
                    } else {
                        Modifier
                    },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = day.day.toString(),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = if (isToday) 17.sp else numberSize,
                            fontWeight = FontWeight.ExtraBold,
                            platformStyle = PlatformTextStyle(includeFontPadding = false)
                        ),
                        color = crispNumberColor,
                        maxLines = 1
                    )
                }

                when {
                    day.isPurnima -> Box(
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(9.dp)
                            .clip(CircleShape)
                            .background(ext.goldAccent)
                            .border(0.8.dp, ext.saffronAccent, CircleShape)
                    )
                    day.isAmavasya -> Box(
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(9.dp)
                            .clip(CircleShape)
                            .background(if (isDark) Color(0xFFE2DAF7) else Color(0xFF1F1B2E))
                    )
                    day.isEkadashi -> Box(
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(ext.saffronAccent)
                    )
                    hasFestival -> Box(
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                }
            }

            if (viewStyle != CalendarViewStyle.COMPACT) {
                if (hasFestival && festivalShort != null) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = if (isDark) Color(0xFF4A2A10) else Color(0xFFFFE7C7),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = festivalShort,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 9.5.sp,
                                lineHeight = 11.sp,
                                fontWeight = FontWeight.Bold,
                                platformStyle = PlatformTextStyle(includeFontPadding = false)
                            ),
                            color = crispTithiColor,
                            maxLines = if (viewStyle == CalendarViewStyle.TRADITIONAL) 2 else 1,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 2.dp, vertical = 2.dp)
                        )
                    }
                } else {
                    Text(
                        text = day.tithi.name.get(lang),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            lineHeight = 12.sp,
                            fontWeight = FontWeight.Medium,
                            platformStyle = PlatformTextStyle(includeFontPadding = false)
                        ),
                        color = crispTithiColor,
                        maxLines = if (viewStyle == CalendarViewStyle.TRADITIONAL) 2 else 1,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 1.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier
                .size(9.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun DayDetailModal(
    day: PanchangDay,
    lang: AppLanguage,
    stateCode: String,
    onDismiss: () -> Unit,
    onAddReminder: () -> Unit,
    onOpenFullPanchang: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    val festivals = VerifiedCalendarData.festivalsOnDate(day.dateIso)
    val holidays = VerifiedCalendarData.holidaysOnDate(day.dateIso, stateCode)
    val dinvishesh = DinvisheshAndCultureData.entriesForDate(day.month, day.day)

    // Smart Auspiciousness / Vrat Verdict Pill
    val verdictBadge = when {
        day.isEkadashi -> AppStrings.tithiNames[10].get(lang) to ext.saffronAccent
        day.isPurnima -> AppStrings.tithiNames[14].get(lang) to ext.goldAccent
        day.isAmavasya -> AppStrings.tithiNames[15].get(lang) to MaterialTheme.colorScheme.primary
        day.panchakActive -> "${AppStrings.t("panchak", lang)} • ${AppStrings.t("active", lang)}" to ext.warningAmber
        else -> null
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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${day.day} ${AppStrings.gregorianMonths[day.month - 1].get(lang)} ${day.year}",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${AppStrings.weekdaysFull[day.dayOfWeekIndex].get(lang)} • ${day.hinduMonthName.get(lang)} ${day.pakshaName.get(lang)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = AppStrings.t("close", lang))
                    }
                }

                verdictBadge?.let { (label, tint) ->
                    Spacer(Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = tint.copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = "✦ $label",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = tint,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("${AppStrings.t("tithi", lang)}: ${day.tithi.name.get(lang)} (${day.tithi.startTime} – ${day.tithi.endTime})", style = MaterialTheme.typography.bodySmall)
                        Text("${AppStrings.t("nakshatra", lang)}: ${day.nakshatra.name.get(lang)} (${day.nakshatra.endTime})", style = MaterialTheme.typography.bodySmall)
                        Text("${AppStrings.t("yoga", lang)}: ${day.yoga.name.get(lang)} • ${AppStrings.t("karana", lang)}: ${day.karana.name.get(lang)}", style = MaterialTheme.typography.bodySmall)
                        Text("${AppStrings.t("sunrise", lang)}: ${day.sunrise} • ${AppStrings.t("sunset", lang)}: ${day.sunset}", style = MaterialTheme.typography.bodySmall)
                        Text("${AppStrings.t("rahu_kaal", lang)}: ${day.rahuKaal.startTime} – ${day.rahuKaal.endTime}", style = MaterialTheme.typography.bodySmall, color = ext.warningAmber)
                    }
                }

                if (festivals.isNotEmpty()) {
                    Spacer(Modifier.height(10.dp))
                    festivals.forEach { f ->
                        Text("★ ${f.name.get(lang)}", style = MaterialTheme.typography.titleSmall, color = ext.saffronAccent, fontWeight = FontWeight.Bold)
                        Text(f.shortSummary.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                if (holidays.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    holidays.forEach { h ->
                        Text("• ${h.name.get(lang)} (${h.category.name})", style = MaterialTheme.typography.labelLarge, color = ext.holidayRed)
                    }
                }
                if (dinvishesh.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    dinvishesh.take(2).forEach { dv ->
                        Text("📘 ${dv.title.get(lang)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                    }
                }

                Spacer(Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TextButton(
                        onClick = onAddReminder,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("day_detail_add_reminder")
                    ) {
                        Icon(Icons.Filled.AddAlert, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(AppStrings.t("add_reminder", lang), maxLines = 1)
                    }
                    Button(
                        onClick = onOpenFullPanchang,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("day_detail_open_panchang")
                    ) {
                        Text(AppStrings.t("tab_panchang", lang))
                    }
                }
            }
        }
    }
}

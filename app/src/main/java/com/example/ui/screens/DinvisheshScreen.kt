package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.DinvisheshAndCultureData
import com.example.localization.AppStrings
import com.example.model.AppLanguage
import com.example.model.CustomCalendarEntryDoc
import com.example.model.DinvisheshEntry
import com.example.model.PanchangDay
import com.example.ui.theme.LocalKaalyogiColors

@Composable
fun DinvisheshScreen(
    selectedDay: PanchangDay,
    lang: AppLanguage,
    quizScore: Int,
    customExamEntries: List<CustomCalendarEntryDoc>,
    onCorrectAnswer: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    var subTab by remember { mutableIntStateOf(0) } // 0 = Dinvishesh, 1 = Daily Quiz, 2 = Revision
    var selectedExamFilter by remember { mutableStateOf("ALL") }

    val examFilters = listOf("ALL", "MPSC", "UPSC", "SSC", "Railway", "Banking", "Police Bharti", "TET", "CTET")
    val todaysEntries = remember(selectedDay.month, selectedDay.day) {
        DinvisheshAndCultureData.entriesForDate(selectedDay.month, selectedDay.day)
    }
    val allFilteredEntries = remember(selectedExamFilter) {
        if (selectedExamFilter == "ALL") DinvisheshAndCultureData.dinvisheshEntries
        else DinvisheshAndCultureData.dinvisheshEntries.filter { selectedExamFilter in it.examTags }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header Banner
        item {
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.School, contentDescription = null, tint = ext.goldAccent)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = AppStrings.t("competitive_exams", lang),
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "MPSC • UPSC • SSC • Railway • Banking • Police Bharti • TET • CTET",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SubTabPill(AppStrings.t("tab_special", lang), subTab == 0, { subTab = 0 }, "dinvishesh_tab_facts", Modifier.weight(1f))
                        SubTabPill(AppStrings.t("daily_quiz", lang), subTab == 1, { subTab = 1 }, "dinvishesh_tab_quiz", Modifier.weight(1f))
                        SubTabPill(AppStrings.t("revision_deck", lang), subTab == 2, { subTab = 2 }, "dinvishesh_tab_revision", Modifier.weight(1f))
                    }
                }
            }
        }

        when (subTab) {
            0 -> {
                // Today's Highlighted Dinvishesh
                item {
                    Text(
                        text = "${selectedDay.day} ${AppStrings.gregorianMonths[selectedDay.month - 1].get(lang)} • ${AppStrings.t("todays_occasion", lang)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                if (todaysEntries.isEmpty()) {
                    item {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = AppStrings.t("data_unavailable", lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                } else {
                    items(todaysEntries, key = { it.id }) { entry ->
                        DinvisheshFactCard(entry = entry, lang = lang, highlighted = true)
                    }
                }

                // Admin published exam facts if any
                val examDocs = customExamEntries.filter { it.entryType == "EXAM_FACT" && it.published }
                if (examDocs.isNotEmpty()) {
                    items(examDocs, key = { it.id }) { doc ->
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
                                Text("${doc.dateIso} • Admin Verified", style = MaterialTheme.typography.labelSmall, color = ext.saffronAccent)
                                Text(title, style = MaterialTheme.typography.titleMedium)
                                Text(summary, style = MaterialTheme.typography.bodySmall)
                                Text("${AppStrings.t("source_label", lang)}: ${doc.sourceRef}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }

                // Exam Filter Pills + Verified Curated Archive
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(examFilters) { tag ->
                            val selected = tag == selectedExamFilter
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = if (selected) ext.saffronAccent else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, if (selected) ext.saffronAccent else MaterialTheme.colorScheme.outline),
                                modifier = Modifier
                                    .clickable { selectedExamFilter = tag }
                                    .testTag("exam_filter_$tag")
                            ) {
                                Text(
                                    text = if (tag == "ALL") AppStrings.t("all", lang) else tag,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                )
                            }
                        }
                    }
                }

                items(allFilteredEntries, key = { "all_${it.id}" }) { entry ->
                    DinvisheshFactCard(entry = entry, lang = lang, highlighted = false)
                }
            }

            1 -> {
                item {
                    DailyExamQuizCard(
                        lang = lang,
                        totalScore = quizScore,
                        onCorrect = onCorrectAnswer
                    )
                }
            }

            2 -> {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = AppStrings.t("revision_deck", lang),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                items(DinvisheshAndCultureData.dinvisheshEntries, key = { "rev_${it.id}" }) { entry ->
                    Card(
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Surface(shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(entry.monthDay, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                    entry.yearOfEvent?.let {
                                        Text(it.toString(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                    }
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(entry.title.get(lang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(3.dp))
                                Text(entry.examImportance.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SubTabPill(label: String, active: Boolean, onClick: () -> Unit, tag: String, modifier: Modifier = Modifier) {
    val ext = LocalKaalyogiColors.current
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (active) ext.saffronAccent else Color.White.copy(alpha = 0.16f),
        modifier = modifier
            .heightIn(min = 38.dp)
            .clickable(onClick = onClick)
            .testTag(tag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White, fontWeight = FontWeight.SemiBold, maxLines = 1)
        }
    }
}

@Composable
private fun DinvisheshFactCard(entry: DinvisheshEntry, lang: AppLanguage, highlighted: Boolean) {
    val ext = LocalKaalyogiColors.current
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = if (highlighted) ext.saffronSoftBg.copy(alpha = 0.65f) else MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, if (highlighted) ext.saffronAccent.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                    Text(
                        text = "${entry.monthDay}${entry.yearOfEvent?.let { " • $it" } ?: ""}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Text(
                    text = entry.subject.get(lang),
                    style = MaterialTheme.typography.labelSmall,
                    color = ext.saffronAccent,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Text(entry.title.get(lang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(entry.explanation.get(lang), style = MaterialTheme.typography.bodyMedium)
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = ext.skyBannerBg.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = entry.examImportance.get(lang),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(10.dp)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = entry.examTags.joinToString(" • "),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = entry.sourceRef,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun DailyExamQuizCard(
    lang: AppLanguage,
    totalScore: Int,
    onCorrect: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    val questions = DinvisheshAndCultureData.dailyQuizQuestions
    var qIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableIntStateOf(-1) }
    val current = questions[qIndex % questions.size]

    Card(
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "${AppStrings.t("daily_quiz", lang)} (${qIndex + 1}/${questions.size})",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Surface(shape = RoundedCornerShape(14.dp), color = ext.auspiciousGreenBg) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = ext.auspiciousGreen)
                        Spacer(Modifier.width(4.dp))
                        Text("$totalScore", style = MaterialTheme.typography.labelLarge, color = ext.auspiciousGreen, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Surface(shape = RoundedCornerShape(8.dp), color = ext.saffronSoftBg) {
                Text(
                    text = current.subject.get(lang),
                    style = MaterialTheme.typography.labelMedium,
                    color = ext.saffronAccent,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Text(
                text = current.question.get(lang),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            current.options.forEachIndexed { idx, opt ->
                val answered = selectedOption != -1
                val isCorrectOpt = idx == current.correctIndex
                val isChosen = idx == selectedOption
                val bg = when {
                    !answered -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                    isCorrectOpt -> ext.auspiciousGreenBg
                    isChosen -> ext.holidayRedBg
                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                }
                val border = when {
                    !answered -> MaterialTheme.colorScheme.outline
                    isCorrectOpt -> ext.auspiciousGreen
                    isChosen -> ext.holidayRed
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                }
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = bg,
                    border = BorderStroke(1.2.dp, border),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .clickable(enabled = !answered) {
                            selectedOption = idx
                            if (idx == current.correctIndex) onCorrect()
                        }
                        .testTag("quiz_option_$idx")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${('A' + idx)}. ",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(opt.get(lang), style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                        if (answered && isCorrectOpt) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = "Correct", tint = ext.auspiciousGreen)
                        }
                    }
                }
            }

            if (selectedOption != -1) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = ext.skyBannerBg.copy(alpha = 0.7f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(current.explanation.get(lang), style = MaterialTheme.typography.bodySmall)
                        Spacer(Modifier.height(4.dp))
                        Text("${AppStrings.t("source_label", lang)}: ${current.sourceRef}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Button(
                    onClick = {
                        selectedOption = -1
                        qIndex = (qIndex + 1) % questions.size
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("quiz_next_button")
                ) {
                    Text(if (lang == AppLanguage.ENGLISH) "Next Question" else "पुढील प्रश्न / अगला प्रश्न")
                }
            }
        }
    }
}

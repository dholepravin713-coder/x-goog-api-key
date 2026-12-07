package com.example.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.credentials.CredentialManager
import com.example.data.CitiesAndStatesData
import com.example.data.GoogleAuthHelper
import com.example.data.LocalNotificationHelper
import com.example.data.LocalUserPreferences
import com.example.localization.AppStrings
import com.example.model.AppConfigDoc
import com.example.model.AppLanguage
import com.example.model.AuditLogDoc
import com.example.model.CalendarViewStyle
import com.example.model.CustomCalendarEntryDoc
import com.example.model.SearchResultCategory
import com.example.model.SearchResultItem
import com.example.model.UiState
import com.example.model.UserFeedbackDoc
import com.example.model.UserReminderDoc
import com.example.ui.components.GoogleSignInCard
import com.example.ui.theme.LocalKaalyogiColors
import com.google.firebase.auth.FirebaseUser

@Composable
fun GlobalSearchScreen(
    lang: AppLanguage,
    onSearch: (String, SearchResultCategory?, Int?) -> List<SearchResultItem>,
    onNavigateResult: (SearchResultItem) -> Unit,
    onBack: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    var selectedCat by remember { mutableStateOf<SearchResultCategory?>(null) }
    var selectedMonth by remember { mutableStateOf<Int?>(null) }
    val results = remember(query, selectedCat, selectedMonth, lang) {
        onSearch(query, selectedCat, selectedMonth)
    }

    Scaffold(topBar = { SubModuleTopBar(AppStrings.t("search", lang), onBack) }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Festival, Ekadashi, Rashi, Date, Exam fact...") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("global_search_input")
            )
            Spacer(Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                item {
                    FilterChipBox(AppStrings.t("all", lang), selectedCat == null) { selectedCat = null }
                }
                items(SearchResultCategory.entries) { cat ->
                    FilterChipBox(cat.name.replace('_', ' '), selectedCat == cat) { selectedCat = cat }
                }
            }
            Spacer(Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                item {
                    FilterChipBox("${AppStrings.t("select_month", lang)}: ${AppStrings.t("all", lang)}", selectedMonth == null) { selectedMonth = null }
                }
                items((1..12).toList()) { m ->
                    FilterChipBox(AppStrings.gregorianMonths[m - 1].get(lang).take(3), selectedMonth == m) { selectedMonth = m }
                }
            }
            Spacer(Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (results.isEmpty() && query.isNotBlank()) {
                    item {
                        Text(AppStrings.t("data_unavailable", lang), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                items(results, key = { "${it.category}_${it.id}" }) { item ->
                    Card(
                        shape = MaterialTheme.shapes.medium,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateResult(item) }
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(item.category.name.replace('_', ' '), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                            Text(item.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(item.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterChipBox(label: String, active: Boolean, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (active) Color.White else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
fun RemindersScreen(
    currentUser: FirebaseUser?,
    remindersState: UiState<List<UserReminderDoc>>,
    defaultDateIso: String,
    lang: AppLanguage,
    onAuthSuccess: () -> Unit,
    onAddReminder: (title: String, dateIso: String, timeText: String, category: String, note: String) -> Unit,
    onToggleReminder: (String, Boolean) -> Unit,
    onDeleteReminder: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var showAddDialog by remember { mutableStateOf(false) }
    val notifLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { _ -> }

    Scaffold(
        topBar = { SubModuleTopBar(AppStrings.t("reminders", lang), onBack) },
        floatingActionButton = {
            if (currentUser != null) {
                FloatingActionButton(
                    onClick = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !LocalNotificationHelper.hasNotificationPermission(context)) {
                            notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                        showAddDialog = true
                    },
                    modifier = Modifier.testTag("reminders_fab_add")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = AppStrings.t("add_reminder", lang))
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (currentUser == null) {
                item {
                    GoogleSignInCard(lang = lang, onAuthSuccess = onAuthSuccess)
                }
            } else {
                when (remindersState) {
                    is UiState.Loading -> item { CircularProgressIndicator() }
                    is UiState.Error -> item {
                        Text(remindersState.message, color = MaterialTheme.colorScheme.error)
                    }
                    is UiState.Success -> {
                        if (remindersState.data.isEmpty()) {
                            item {
                                Surface(shape = MaterialTheme.shapes.large, color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = "No personal reminders yet. Tap + to add Ekadashi, Festival, Birthday, or Exam alerts.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(16.dp)
                                    )
                                }
                            }
                        } else {
                            items(remindersState.data, key = { it.id }) { rem ->
                                Card(
                                    shape = MaterialTheme.shapes.large,
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(rem.category, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                            Text(rem.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                            Text("${rem.dateIso} • ${rem.timeText}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                            if (rem.note.isNotBlank()) {
                                                Text(rem.note, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                            }
                                        }
                                        Switch(
                                            checked = rem.active,
                                            onCheckedChange = { onToggleReminder(rem.id, it) }
                                        )
                                        IconButton(onClick = { onDeleteReminder(rem.id) }) {
                                            Icon(Icons.Filled.Delete, contentDescription = AppStrings.t("delete", lang), tint = MaterialTheme.colorScheme.error)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        var title by remember { mutableStateOf("") }
        var dateIso by remember { mutableStateOf(defaultDateIso) }
        var timeText by remember { mutableStateOf("07:00") }
        var category by remember { mutableStateOf("FESTIVAL") }
        var note by remember { mutableStateOf("") }

        Dialog(onDismissRequest = { showAddDialog = false }) {
            Surface(shape = MaterialTheme.shapes.extraLarge, color = MaterialTheme.colorScheme.surface, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(AppStrings.t("add_reminder", lang), style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
                    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(value = dateIso, onValueChange = { dateIso = it }, label = { Text("YYYY-MM-DD") }, singleLine = true, modifier = Modifier.weight(1.2f))
                        OutlinedTextField(value = timeText, onValueChange = { timeText = it }, label = { Text("HH:mm") }, singleLine = true, modifier = Modifier.weight(0.8f))
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(listOf("EKADASHI", "FESTIVAL", "BIRTHDAY", "HOLIDAY", "EXAM", "PERSONAL")) { cat ->
                            FilterChipBox(cat, category == cat) { category = cat }
                        }
                    }
                    OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Note (optional)") }, modifier = Modifier.fillMaxWidth())
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        TextButton(onClick = { showAddDialog = false }) { Text(AppStrings.t("cancel", lang)) }
                        Button(
                            onClick = {
                                if (title.isNotBlank()) {
                                    onAddReminder(title, dateIso, timeText, category, note)
                                    showAddDialog = false
                                }
                            },
                            modifier = Modifier.testTag("save_reminder_dialog_btn")
                        ) { Text(AppStrings.t("save", lang)) }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsAndInfoScreen(
    prefs: LocalUserPreferences,
    currentUser: FirebaseUser?,
    onSelectLanguage: (AppLanguage) -> Unit,
    onOpenCityPicker: () -> Unit,
    onChangeCalendarStyle: (CalendarViewStyle) -> Unit,
    onToggleDarkTheme: (Boolean) -> Unit,
    onToggleReducedMotion: (Boolean) -> Unit,
    onToggleNotifications: (Boolean) -> Unit,
    onAuthSuccess: () -> Unit,
    onSignOut: () -> Unit,
    onSubmitFeedback: (category: String, message: String, rating: Int) -> Unit,
    onBack: () -> Unit
) {
    val lang = prefs.language
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var feedbackText by remember { mutableStateOf("") }
    var feedbackCat by remember { mutableStateOf("GENERAL") }

    val notifLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        onToggleNotifications(granted)
    }

    Scaffold(topBar = { SubModuleTopBar(AppStrings.t("settings", lang), onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Language Switcher
            item {
                Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(AppStrings.t("choose_language", lang), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            AppLanguage.entries.forEach { l ->
                                val active = l == lang
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { onSelectLanguage(l) }
                                        .testTag("settings_lang_${l.code}")
                                ) {
                                    Text(
                                        text = l.nativeLabel,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (active) Color.White else MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Location, Calendar View, Theme, Accessibility & Notifications
            item {
                Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(onClick = onOpenCityPicker),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(AppStrings.t("select_city", lang), style = MaterialTheme.typography.titleSmall)
                            Text(CitiesAndStatesData.cityById(prefs.cityId).name.get(lang), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        }
                        HorizontalDivider()
                        ToggleSettingRow(AppStrings.t("dark_theme", lang), prefs.darkTheme, onToggleDarkTheme)
                        ToggleSettingRow(AppStrings.t("reduced_motion", lang), prefs.reducedMotion, onToggleReducedMotion)
                        ToggleSettingRow(AppStrings.t("enable_notifications", lang), prefs.notificationsEnabled) { want ->
                            if (want && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !LocalNotificationHelper.hasNotificationPermission(context)) {
                                notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                            } else {
                                onToggleNotifications(want)
                            }
                        }
                    }
                }
            }

            // Account & Cloud Sync
            item {
                if (currentUser == null) {
                    GoogleSignInCard(lang = lang, onAuthSuccess = onAuthSuccess)
                } else {
                    Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(currentUser.displayName ?: "Kaalyogi User", style = MaterialTheme.typography.titleMedium)
                                Text(currentUser.email ?: "", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            OutlinedButton(
                                onClick = {
                                    GoogleAuthHelper.signOut(
                                        credentialManager = credentialManager,
                                        scope = scope,
                                        beforeAuthSignOut = onSignOut
                                    )
                                },
                                modifier = Modifier.testTag("settings_sign_out_btn")
                            ) {
                                Text(AppStrings.t("sign_out", lang))
                            }
                        }
                    }
                }
            }

            // Contact & Feedback
            item {
                Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(AppStrings.t("contact_us", lang), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(listOf("PANCHANG_CORRECTION", "FESTIVAL", "EXAM_FACT", "FEATURE", "GENERAL")) { cat ->
                                FilterChipBox(cat.replace('_', ' '), feedbackCat == cat) { feedbackCat = cat }
                            }
                        }
                        OutlinedTextField(
                            value = feedbackText,
                            onValueChange = { feedbackText = it },
                            label = { Text("Share suggestion or Panchang correction...") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(
                            onClick = {
                                if (feedbackText.trim().length >= 3) {
                                    onSubmitFeedback(feedbackCat, feedbackText, 5)
                                    feedbackText = ""
                                }
                            },
                            enabled = currentUser != null && feedbackText.trim().length >= 3,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
                        ) {
                            Text(if (currentUser != null) AppStrings.t("save", lang) else AppStrings.t("sign_in_google", lang))
                        }
                    }
                }
            }

            // About Us & Privacy Policy
            item {
                Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(AppStrings.t("about_us", lang), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                        Text(
                            "Kaalyogi – कालयोगी combines traditional Indian wall calendar craft with deterministic Drik Ganita Panchang, verified Government Holidays, NASA Eclipse data, and Competitive Exam preparation.",
                            style = MaterialTheme.typography.bodySmall
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                        Text(AppStrings.t("privacy_policy", lang), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                        Text(
                            "Guest browsing requires no account. Coarse location is requested only if you tap 'Detect Nearest City'. Personal reminders and feedback are stored securely in per-user isolated Cloud Firestore.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ToggleSettingRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.titleSmall)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun AdminDashboardScreen(
    currentUser: FirebaseUser?,
    lang: AppLanguage,
    appConfig: AppConfigDoc,
    customEntries: List<CustomCalendarEntryDoc>,
    feedbackList: List<UserFeedbackDoc>,
    auditLogs: List<AuditLogDoc>,
    onAuthSuccess: () -> Unit,
    onCreateEntry: (String, String, String, String, String, String, String, String, String, String, String, Boolean) -> Unit,
    onTogglePublish: (String, Boolean) -> Unit,
    onSaveConfig: (AppConfigDoc) -> Unit,
    onResolveFeedback: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val ext = LocalKaalyogiColors.current
    val isAdmin = GoogleAuthHelper.isBootstrappedAdmin()
    var adminTab by remember { mutableIntStateOf(0) } // 0=Content, 1=Ads & Config, 2=Feedback, 3=Audit

    Scaffold(topBar = { SubModuleTopBar(AppStrings.t("admin_dashboard", lang), onBack) }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (currentUser == null) {
                item { GoogleSignInCard(lang = lang, onAuthSuccess = onAuthSuccess) }
            } else if (!isAdmin) {
                item {
                    Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = ext.warningAmberBg)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Role-Based Access Control (RBAC)", style = MaterialTheme.typography.titleMedium, color = ext.warningAmber, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(6.dp))
                            Text(
                                "Signed in as ${currentUser.email}. Only authorized Kaalyogi administrators can modify official calendar data, remote ad configuration, or view audit logs.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            } else {
                item {
                    Surface(shape = MaterialTheme.shapes.medium, color = ext.auspiciousGreenBg, modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.VerifiedUser, contentDescription = null, tint = ext.auspiciousGreen)
                            Spacer(Modifier.width(8.dp))
                            Text("Admin Verified: ${currentUser.email}", style = MaterialTheme.typography.labelLarge, color = ext.auspiciousGreen)
                        }
                    }
                }

                item {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("Content", "Ads/Config", "Feedback", "Audit").forEachIndexed { idx, label ->
                            FilterChipBox(label, adminTab == idx) { adminTab = idx }
                        }
                    }
                }

                when (adminTab) {
                    0 -> {
                        item {
                            AdminCreateEntryForm(onCreateEntry = onCreateEntry)
                        }
                        items(customEntries, key = { it.id }) { doc ->
                            Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${doc.entryType} • ${doc.dateIso}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                        Text(doc.titleEn, style = MaterialTheme.typography.titleSmall)
                                        Text(doc.titleMr, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Switch(checked = doc.published, onCheckedChange = { onTogglePublish(doc.id, it) })
                                }
                            }
                        }
                    }

                    1 -> {
                        item {
                            var adsEnabled by remember(appConfig) { mutableStateOf(appConfig.adsEnabled) }
                            var calendarAd by remember(appConfig) { mutableStateOf(appConfig.calendarAdEnabled) }
                            var homeBanner by remember(appConfig) { mutableStateOf(appConfig.homeBannerEnabled) }
                            var panchangAd by remember(appConfig) { mutableStateOf(appConfig.panchangAdEnabled) }
                            var articlesAd by remember(appConfig) { mutableStateOf(appConfig.articlesAdEnabled) }
                            var adMode by remember(appConfig) { mutableStateOf(appConfig.adMode.ifBlank { "BOTH" }) }
                            var admobUnitId by remember(appConfig) { mutableStateOf(appConfig.admobBannerUnitId) }
                            var sponsorTitle by remember(appConfig) { mutableStateOf(appConfig.sponsorTitle) }
                            var sponsorSubtitle by remember(appConfig) { mutableStateOf(appConfig.sponsorSubtitle) }
                            var sponsorCta by remember(appConfig) { mutableStateOf(appConfig.sponsorCtaLabel.ifBlank { "Visit" }) }
                            var sponsorUrl by remember(appConfig) { mutableStateOf(appConfig.sponsorTargetUrl) }
                            var minY by remember(appConfig) { mutableStateOf(appConfig.minYear.toString()) }
                            var maxY by remember(appConfig) { mutableStateOf(appConfig.maxYear.toString()) }
                            var version by remember(appConfig) { mutableStateOf(appConfig.appVersionLabel) }
                            var notice by remember(appConfig) { mutableStateOf(appConfig.bannerNotice) }

                            Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text("Advertising Control Center • जाहिरात व्यवस्थापन", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                    ToggleSettingRow("Master Ads Switch (सर्व जाहिराती)", adsEnabled) { adsEnabled = it }
                                    ToggleSettingRow("Calendar Page Ad (कॅलेंडर जाहिरात)", calendarAd) { calendarAd = it }
                                    ToggleSettingRow("Home Bottom Banner (मुख्यपृष्ठ जाहिरात)", homeBanner) { homeBanner = it }
                                    ToggleSettingRow("Panchang Page Ad (पंचांग जाहिरात)", panchangAd) { panchangAd = it }
                                    ToggleSettingRow("Previous Pages Native Ad (मागील पाने)", articlesAd) { articlesAd = it }

                                    HorizontalDivider()
                                    Text("Ad Network Mode", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        listOf("ADMOB", "SPONSOR", "BOTH").forEach { m ->
                                            FilterChipBox(m, adMode == m) { adMode = m }
                                        }
                                    }

                                    OutlinedTextField(
                                        value = admobUnitId,
                                        onValueChange = { admobUnitId = it },
                                        label = { Text("Google AdMob Banner Unit ID") },
                                        supportingText = { Text("Default: Google Test Banner ID. Paste your live ca-app-pub-.../... ID for revenue.") },
                                        singleLine = true,
                                        modifier = Modifier.fillMaxWidth()
                                    )

                                    HorizontalDivider()
                                    Text("Direct Business / Local Sponsor Ad (थेट जाहिरात)", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                                    OutlinedTextField(
                                        value = sponsorTitle,
                                        onValueChange = { sponsorTitle = it },
                                        label = { Text("Sponsor / Business Name") },
                                        singleLine = true,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    OutlinedTextField(
                                        value = sponsorSubtitle,
                                        onValueChange = { sponsorSubtitle = it },
                                        label = { Text("Offer / Advertisement Message") },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedTextField(
                                            value = sponsorCta,
                                            onValueChange = { sponsorCta = it },
                                            label = { Text("Button Text") },
                                            singleLine = true,
                                            modifier = Modifier.weight(0.9f)
                                        )
                                        OutlinedTextField(
                                            value = sponsorUrl,
                                            onValueChange = { sponsorUrl = it },
                                            label = { Text("https:// or tel:+91...") },
                                            singleLine = true,
                                            modifier = Modifier.weight(1.3f)
                                        )
                                    }

                                    HorizontalDivider()
                                    Text("Calendar Year Range & Notice", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedTextField(value = minY, onValueChange = { minY = it }, label = { Text("Min Year") }, modifier = Modifier.weight(1f))
                                        OutlinedTextField(value = maxY, onValueChange = { maxY = it }, label = { Text("Max Year") }, modifier = Modifier.weight(1f))
                                    }
                                    OutlinedTextField(value = version, onValueChange = { version = it }, label = { Text("App Version Label") }, modifier = Modifier.fillMaxWidth())
                                    OutlinedTextField(value = notice, onValueChange = { notice = it }, label = { Text("Global Announcement Banner") }, modifier = Modifier.fillMaxWidth())
                                    Button(
                                        onClick = {
                                            onSaveConfig(
                                                appConfig.copy(
                                                    adsEnabled = adsEnabled,
                                                    homeBannerEnabled = homeBanner,
                                                    calendarAdEnabled = calendarAd,
                                                    panchangAdEnabled = panchangAd,
                                                    articlesAdEnabled = articlesAd,
                                                    adMode = adMode,
                                                    admobBannerUnitId = admobUnitId,
                                                    sponsorTitle = sponsorTitle,
                                                    sponsorSubtitle = sponsorSubtitle,
                                                    sponsorCtaLabel = sponsorCta,
                                                    sponsorTargetUrl = sponsorUrl,
                                                    minYear = (minY.toIntOrNull() ?: 2020).toLong(),
                                                    maxYear = (maxY.toIntOrNull() ?: 2035).toLong(),
                                                    appVersionLabel = version,
                                                    bannerNotice = notice
                                                )
                                            )
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = 48.dp)
                                            .testTag("admin_save_ads_config_btn")
                                    ) { Text("Save Advertising & App Config") }
                                }
                            }
                        }
                    }

                    2 -> {
                        items(feedbackList, key = { it.id }) { fb ->
                            Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("${fb.category} • Status: ${fb.status}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    Text(fb.message, style = MaterialTheme.typography.bodyMedium)
                                    if (fb.status != "RESOLVED") {
                                        OutlinedButton(onClick = { onResolveFeedback(fb.id, "RESOLVED") }) {
                                            Text("Mark Resolved")
                                        }
                                    }
                                }
                            }
                        }
                    }

                    3 -> {
                        items(auditLogs, key = { it.id }) { log ->
                            Card(shape = MaterialTheme.shapes.medium, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text("${log.action} → ${log.targetCollection}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                                    Text(log.summary, style = MaterialTheme.typography.bodySmall)
                                    Text(log.actorEmail, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminCreateEntryForm(
    onCreateEntry: (String, String, String, String, String, String, String, String, String, String, String, Boolean) -> Unit
) {
    var entryType by remember { mutableStateOf("FESTIVAL") }
    var dateIso by remember { mutableStateOf("2026-12-25") }
    var titleEn by remember { mutableStateOf("") }
    var titleMr by remember { mutableStateOf("") }
    var summaryEn by remember { mutableStateOf("") }
    var sourceRef by remember { mutableStateOf("Rashtriya Panchang / Official Gazette") }

    Card(shape = MaterialTheme.shapes.large, colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Publish Multilingual Official Entry", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(listOf("FESTIVAL", "EXAM_FACT", "HOLIDAY", "ARTICLE", "ANNOUNCEMENT")) { t ->
                    FilterChipBox(t, entryType == t) { entryType = t }
                }
            }
            OutlinedTextField(value = dateIso, onValueChange = { dateIso = it }, label = { Text("Date (YYYY-MM-DD)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Title (English)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = titleMr, onValueChange = { titleMr = it }, label = { Text("Title (Marathi / देवनागरी)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = summaryEn, onValueChange = { summaryEn = it }, label = { Text("Verified Description") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = sourceRef, onValueChange = { sourceRef = it }, label = { Text("Authoritative Source Reference") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Button(
                onClick = {
                    if (titleEn.isNotBlank() && summaryEn.isNotBlank()) {
                        onCreateEntry(entryType, dateIso, titleEn, titleMr, titleMr, titleEn, summaryEn, summaryEn, summaryEn, summaryEn, sourceRef, true)
                        titleEn = ""
                        titleMr = ""
                        summaryEn = ""
                    }
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
            ) { Text("Publish & Log Audit") }
        }
    }
}

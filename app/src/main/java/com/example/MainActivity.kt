package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.GoogleAuthHelper
import com.example.localization.AppStrings
import com.example.ui.components.CitySelectorDialog
import com.example.ui.components.ShortMenuDialog
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.DinvisheshScreen
import com.example.ui.screens.EclipsesScreen
import com.example.ui.screens.FestivalsScreen
import com.example.ui.screens.GaneshSplashIntro
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.GovernmentHolidaysScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MarriageMuhuratScreen
import com.example.ui.screens.MoreHubScreen
import com.example.ui.screens.OnboardingLanguageScreen
import com.example.ui.screens.PanchangScreen
import com.example.ui.screens.PreviousPagesMagazineScreen
import com.example.ui.screens.RashiBhavishyaScreen
import com.example.ui.screens.RemindersScreen
import com.example.ui.screens.SettingsAndInfoScreen
import com.example.ui.screens.VratEkadashiScreen
import com.example.ui.screens.WallCalendarScreen
import com.example.ui.theme.KaalyogiTheme
import com.example.viewmodel.KaalyogiViewModel
import com.google.android.gms.ads.MobileAds
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import java.util.Calendar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        runCatching { MobileAds.initialize(this) {} }
        setContent {
            KaalyogiAppRoot()
        }
    }
}

private data class NavDestination(
    val index: Int,
    val labelKey: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
)

@Composable
private fun KaalyogiAppRoot() {
    val context = LocalContext.current
    val vm: KaalyogiViewModel = viewModel(factory = KaalyogiViewModel.Factory(context))
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val prefs by vm.preferences.collectAsStateWithLifecycle()
    val selectedDate by vm.selectedDate.collectAsStateWithLifecycle()
    val viewingYear by vm.viewingYear.collectAsStateWithLifecycle()
    val viewingMonth by vm.viewingMonth.collectAsStateWithLifecycle()
    val selectedCity by vm.selectedCity.collectAsStateWithLifecycle()
    val todayPanchang by vm.todayPanchang.collectAsStateWithLifecycle()
    val selectedPanchang by vm.selectedPanchang.collectAsStateWithLifecycle()
    val monthGrid by vm.monthPanchangGrid.collectAsStateWithLifecycle()
    val prevMonthGrid by vm.prevMonthPanchangGrid.collectAsStateWithLifecycle()
    val nextMonthGrid by vm.nextMonthPanchangGrid.collectAsStateWithLifecycle()
    val remindersState by vm.remindersState.collectAsStateWithLifecycle()
    val customEntries by vm.customEntries.collectAsStateWithLifecycle()
    val appConfig by vm.appConfig.collectAsStateWithLifecycle()
    val feedbackList by vm.feedbackList.collectAsStateWithLifecycle()
    val auditLogs by vm.auditLogs.collectAsStateWithLifecycle()
    val actionMessage by vm.actionMessage.collectAsStateWithLifecycle()

    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    var showGaneshSplash by rememberSaveable { mutableStateOf(true) }
    var activeTab by rememberSaveable { mutableIntStateOf(0) }
    var activeSubModule by rememberSaveable { mutableStateOf<String?>(null) }
    var showShortMenu by remember { mutableStateOf(false) }
    var showCityPicker by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }

    // Observe Firebase Auth state cleanly across the Activity lifecycle
    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    // Silent auto sign-in for previously authorized Google accounts; guest browsing works regardless
    LaunchedEffect(Unit) {
        GoogleAuthHelper.attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            onAuthSuccess = { currentUser = Firebase.auth.currentUser },
            onUnauthenticated = { /* Stay in guest browsing mode */ },
            scope = scope
        )
    }

    // Strict auth-gated Firestore sync lifecycle
    LaunchedEffect(currentUser?.uid) {
        val user = currentUser
        if (user != null) {
            vm.attachAuthenticatedSync(
                uid = user.uid,
                displayName = user.displayName ?: "Kaalyogi User"
            )
        } else {
            vm.detachAuthenticatedSync()
        }
    }

    LaunchedEffect(actionMessage) {
        val msg = actionMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            vm.clearActionMessage()
        }
    }

    // Back navigation handling for state-based routing
    BackHandler(enabled = activeSubModule != null) {
        activeSubModule = null
    }
    BackHandler(enabled = activeSubModule == null && activeTab != 0) {
        activeTab = 0
    }

    val lang = prefs.language

    fun handleQuickReminder(title: String, dateIso: String) {
        if (currentUser != null) {
            vm.addReminder(title, dateIso, "07:00", "FESTIVAL", "")
        } else {
            activeSubModule = "reminders"
        }
    }

    fun shiftSelectedDateBy(daysDelta: Int) {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, selectedDate.year)
            set(Calendar.MONTH, selectedDate.month - 1)
            set(Calendar.DAY_OF_MONTH, selectedDate.day)
            add(Calendar.DAY_OF_MONTH, daysDelta)
        }
        vm.selectDate(
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH) + 1,
            cal.get(Calendar.DAY_OF_MONTH)
        )
    }

    KaalyogiTheme(
        languageCode = lang.code,
        darkTheme = prefs.darkTheme
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            if (!prefs.hasCompletedOnboarding) {
                OnboardingLanguageScreen(
                    initialLanguage = lang,
                    onContinue = { chosen -> vm.setLanguage(chosen, completeOnboarding = true) }
                )
            } else if (activeSubModule != null) {
                Box(modifier = Modifier.fillMaxSize()) {
                    when (activeSubModule) {
                        "festivals" -> FestivalsScreen(
                            lang = lang,
                            customEntries = customEntries,
                            onQuickRemind = ::handleQuickReminder,
                            onBack = { activeSubModule = null }
                        )

                        "vrat" -> VratEkadashiScreen(
                            year = viewingYear,
                            city = selectedCity,
                            vrats = remember(viewingYear, selectedCity.id) {
                                vm.getVratsForYear(viewingYear, selectedCity)
                            },
                            lang = lang,
                            onQuickRemind = ::handleQuickReminder,
                            onBack = { activeSubModule = null }
                        )

                        "eclipses" -> EclipsesScreen(
                            city = selectedCity,
                            lang = lang,
                            onBack = { activeSubModule = null }
                        )

                        "rashi" -> RashiBhavishyaScreen(
                            lang = lang,
                            onBack = { activeSubModule = null }
                        )

                        "muhurat" -> MarriageMuhuratScreen(
                            lang = lang,
                            onBack = { activeSubModule = null }
                        )

                        "articles" -> PreviousPagesMagazineScreen(
                            lang = lang,
                            appConfig = appConfig,
                            onBack = { activeSubModule = null }
                        )

                        "holidays" -> GovernmentHolidaysScreen(
                            selectedStateCode = prefs.stateCode,
                            lang = lang,
                            onChangeState = { vm.setStateCode(it) },
                            onBack = { activeSubModule = null }
                        )

                        "reminders" -> RemindersScreen(
                            currentUser = currentUser,
                            remindersState = remindersState,
                            defaultDateIso = selectedDate.dateIso,
                            lang = lang,
                            onAuthSuccess = { currentUser = Firebase.auth.currentUser },
                            onAddReminder = { title, dateIso, timeText, category, note ->
                                vm.addReminder(title, dateIso, timeText, category, note)
                            },
                            onToggleReminder = { id, active -> vm.toggleReminder(id, active) },
                            onDeleteReminder = { id -> vm.deleteReminder(id) },
                            onBack = { activeSubModule = null }
                        )

                        "search" -> GlobalSearchScreen(
                            lang = lang,
                            onSearch = { q, cat, monthFilter ->
                                vm.searchGlobal(
                                    query = q,
                                    lang = lang,
                                    filterCategory = cat,
                                    filterMonth = monthFilter,
                                    filterYear = null
                                )
                            },
                            onNavigateResult = { item ->
                                item.dateIso?.let { iso ->
                                    val parts = iso.split("-")
                                    if (parts.size == 3) {
                                        val y = parts[0].toIntOrNull()
                                        val m = parts[1].toIntOrNull()
                                        val d = parts[2].toIntOrNull()
                                        if (y != null && m != null && d != null) {
                                            vm.selectDate(y, m, d)
                                        }
                                    }
                                }
                                when (item.targetSection) {
                                    "panchang" -> {
                                        activeSubModule = null
                                        activeTab = 2
                                    }
                                    "special" -> {
                                        activeSubModule = null
                                        activeTab = 3
                                    }
                                    "calendar" -> {
                                        activeSubModule = null
                                        activeTab = 0
                                    }
                                    else -> activeSubModule = item.targetSection
                                }
                            },
                            onBack = { activeSubModule = null }
                        )

                        "admin" -> AdminDashboardScreen(
                            currentUser = currentUser,
                            lang = lang,
                            appConfig = appConfig,
                            customEntries = customEntries,
                            feedbackList = feedbackList,
                            auditLogs = auditLogs,
                            onAuthSuccess = { currentUser = Firebase.auth.currentUser },
                            onCreateEntry = { type, dateIso, tEn, tMr, tHi, tGu, sEn, sMr, sHi, sGu, src, pub ->
                                vm.adminAddEntry(type, dateIso, tEn, tMr, tHi, tGu, sEn, sMr, sHi, sGu, src, pub)
                            },
                            onTogglePublish = { id, pub -> vm.adminTogglePublish(id, pub) },
                            onSaveConfig = { updatedCfg -> vm.adminSaveConfig(updatedCfg) },
                            onResolveFeedback = { id, status -> vm.adminResolveFeedback(id, status) },
                            onBack = { activeSubModule = null }
                        )

                        "settings" -> SettingsAndInfoScreen(
                            prefs = prefs,
                            currentUser = currentUser,
                            onSelectLanguage = { vm.setLanguage(it) },
                            onOpenCityPicker = { showCityPicker = true },
                            onChangeCalendarStyle = { vm.setCalendarViewStyle(it) },
                            onToggleDarkTheme = { vm.setDarkTheme(it) },
                            onToggleReducedMotion = { vm.setReducedMotion(it) },
                            onToggleNotifications = { vm.setNotificationsEnabled(it) },
                            onAuthSuccess = { currentUser = Firebase.auth.currentUser },
                            onSignOut = { vm.detachAuthenticatedSync() },
                            onSubmitFeedback = { cat, msg, rating -> vm.submitFeedback(cat, msg, rating) },
                            onBack = { activeSubModule = null }
                        )

                        else -> activeSubModule = null
                    }

                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 16.dp)
                    )
                }
            } else {
                val navItems = listOf(
                    NavDestination(0, "tab_calendar", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth, "nav_tab_calendar"),
                    NavDestination(1, "tab_home", Icons.Filled.Home, Icons.Outlined.Home, "nav_tab_home"),
                    NavDestination(2, "tab_panchang", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_tab_panchang"),
                    NavDestination(3, "tab_special", Icons.Filled.School, Icons.Outlined.School, "nav_tab_special"),
                    NavDestination(4, "tab_more", Icons.Filled.GridView, Icons.Outlined.GridView, "nav_tab_more")
                )

                val tabContent: @Composable (Modifier) -> Unit = { contentModifier ->
                    Box(modifier = contentModifier) {
                        when (activeTab) {
                            0 -> WallCalendarScreen(
                                year = viewingYear,
                                month = viewingMonth,
                                todayPanchang = todayPanchang,
                                monthDays = monthGrid,
                                prevMonthDays = prevMonthGrid,
                                nextMonthDays = nextMonthGrid,
                                selectedCity = selectedCity,
                                selectedDateIso = selectedDate.dateIso,
                                todayIso = vm.todaySelection.dateIso,
                                lang = lang,
                                stateCode = prefs.stateCode,
                                viewStyle = prefs.calendarViewStyle,
                                reducedMotion = prefs.reducedMotion,
                                appConfig = appConfig,
                                onPrevMonth = { vm.previousMonth() },
                                onNextMonth = { vm.nextMonth() },
                                onJumpToday = { vm.jumpToToday() },
                                onJumpToDate = { y, m, d -> vm.selectDate(y, m, d) },
                                onOpenShortMenu = { showShortMenu = true },
                                onOpenCityPicker = { showCityPicker = true },
                                onOpenSearch = { activeSubModule = "search" },
                                onChangeViewStyle = { vm.setCalendarViewStyle(it) },
                                onSelectDate = { d -> vm.selectDate(d.year, d.month, d.day) },
                                onQuickAddReminder = ::handleQuickReminder,
                                onOpenFullPanchang = { d ->
                                    vm.selectDate(d.year, d.month, d.day)
                                    activeTab = 2
                                }
                            )

                            1 -> HomeScreen(
                                today = todayPanchang,
                                lang = lang,
                                stateCode = prefs.stateCode,
                                reducedMotion = prefs.reducedMotion,
                                appConfig = appConfig,
                                onOpenCityPicker = { showCityPicker = true },
                                onOpenSearch = { activeSubModule = "search" },
                                onNavigateTab = { activeTab = it },
                                onOpenSubModule = { activeSubModule = it }
                            )

                            2 -> PanchangScreen(
                                panchang = selectedPanchang,
                                lang = lang,
                                reducedMotion = prefs.reducedMotion,
                                appConfig = appConfig,
                                onOpenCityPicker = { showCityPicker = true },
                                onShiftDate = ::shiftSelectedDateBy
                            )

                            3 -> DinvisheshScreen(
                                selectedDay = selectedPanchang,
                                lang = lang,
                                quizScore = prefs.localQuizScore,
                                customExamEntries = customEntries,
                                onCorrectAnswer = { vm.recordQuizAnswerCorrect() }
                            )

                            else -> MoreHubScreen(
                                lang = lang,
                                onOpenSubModule = { activeSubModule = it }
                            )
                        }
                    }
                }

                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val useNavigationRail = maxWidth >= 600.dp
                    if (useNavigationRail) {
                        Scaffold(
                            snackbarHost = { SnackbarHost(snackbarHostState) },
                            contentWindowInsets = WindowInsets.safeDrawing
                        ) { innerPadding ->
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                            ) {
                                NavigationRail(
                                    modifier = Modifier.fillMaxHeight(),
                                    containerColor = MaterialTheme.colorScheme.surface
                                ) {
                                    navItems.forEach { item ->
                                        val selected = activeTab == item.index
                                        NavigationRailItem(
                                            selected = selected,
                                            onClick = { activeTab = item.index },
                                            icon = {
                                                Icon(
                                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                    contentDescription = AppStrings.t(item.labelKey, lang)
                                                )
                                            },
                                            label = {
                                                Text(
                                                    text = AppStrings.t(item.labelKey, lang),
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            },
                                            modifier = Modifier.testTag(item.tag)
                                        )
                                    }
                                }
                                tabContent(Modifier.weight(1f).fillMaxHeight())
                            }
                        }
                    } else {
                        Scaffold(
                            snackbarHost = { SnackbarHost(snackbarHostState) },
                            contentWindowInsets = WindowInsets.safeDrawing,
                            bottomBar = {
                                NavigationBar(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    windowInsets = WindowInsets.navigationBars
                                ) {
                                    navItems.forEach { item ->
                                        val selected = activeTab == item.index
                                        NavigationBarItem(
                                            selected = selected,
                                            onClick = { activeTab = item.index },
                                            icon = {
                                                Icon(
                                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                    contentDescription = AppStrings.t(item.labelKey, lang)
                                                )
                                            },
                                            label = {
                                                Text(
                                                    text = AppStrings.t(item.labelKey, lang),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            },
                                            modifier = Modifier.testTag(item.tag)
                                        )
                                    }
                                }
                            }
                        ) { innerPadding ->
                            tabContent(
                                Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                            )
                        }
                    }
                }
            }

            if (showShortMenu) {
                ShortMenuDialog(
                    currentYear = viewingYear,
                    currentMonth = viewingMonth,
                    minYear = appConfig.minYear.toInt().coerceAtLeast(1950),
                    maxYear = appConfig.maxYear.toInt().coerceAtMost(2100),
                    currentLanguage = lang,
                    onSelectYearMonth = { y, m -> vm.jumpToMonth(y, m) },
                    onSelectLanguage = { vm.setLanguage(it) },
                    onDismiss = { showShortMenu = false }
                )
            }

            if (showCityPicker) {
                CitySelectorDialog(
                    selectedCity = selectedCity,
                    lang = lang,
                    onSelectCity = { city ->
                        vm.setCity(city.id)
                        vm.setStateCode(city.stateCode)
                    },
                    onDismiss = { showCityPicker = false }
                )
            }

            // Animated Sacred Ganesh Symbol Splash Intro fading directly into the Calendar front page
            AnimatedVisibility(
                visible = showGaneshSplash,
                exit = fadeOut(animationSpec = tween(durationMillis = 480))
            ) {
                GaneshSplashIntro(
                    lang = lang,
                    reducedMotion = prefs.reducedMotion,
                    onFinished = { showGaneshSplash = false }
                )
            }
        }
    }
}

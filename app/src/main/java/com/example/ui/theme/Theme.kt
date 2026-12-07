package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class KaalyogiExtendedColors(
    val holidayRed: Color,
    val holidayRedBg: Color,
    val auspiciousGreen: Color,
    val auspiciousGreenBg: Color,
    val saffronAccent: Color,
    val saffronSoftBg: Color,
    val goldAccent: Color,
    val skyBannerBg: Color,
    val paperCardBg: Color,
    val royalGradientStart: Color,
    val royalGradientEnd: Color,
    val warningAmber: Color,
    val warningAmberBg: Color
)

val LightExtendedColors = KaalyogiExtendedColors(
    holidayRed = KumkumCrimson,
    holidayRedBg = KumkumSoftBg,
    auspiciousGreen = ShubhEmerald,
    auspiciousGreenBg = ShubhSoftBg,
    saffronAccent = SacredSaffron,
    saffronSoftBg = SoftGoldTint,
    goldAccent = MarigoldGold,
    skyBannerBg = SkyBlueSoft,
    paperCardBg = CalendarSheetWhite,
    royalGradientStart = RoyalIndigoDeep,
    royalGradientEnd = RoyalPurple,
    warningAmber = RahuAmber,
    warningAmberBg = RahuSoftBg
)

val DarkExtendedColors = KaalyogiExtendedColors(
    holidayRed = NightCrimson,
    holidayRedBg = Color(0xFF3E1824),
    auspiciousGreen = Color(0xFF4ADE80),
    auspiciousGreenBg = Color(0xFF133325),
    saffronAccent = NightSaffronSecondary,
    saffronSoftBg = Color(0xFF382414),
    goldAccent = NightGoldPrimary,
    skyBannerBg = Color(0xFF132D3E),
    paperCardBg = NightIndigoCard,
    royalGradientStart = Color(0xFF1A0D3D),
    royalGradientEnd = Color(0xFF331B6E),
    warningAmber = Color(0xFFFBBF24),
    warningAmberBg = Color(0xFF3B2A12)
)

val LocalKaalyogiColors = staticCompositionLocalOf { LightExtendedColors }

private val KaalyogiLightColorScheme = lightColorScheme(
    primary = RoyalPurple,
    onPrimary = Color.White,
    primaryContainer = LavenderMist,
    onPrimaryContainer = RoyalIndigoDeep,
    secondary = SacredSaffron,
    onSecondary = Color.White,
    secondaryContainer = SoftGoldTint,
    onSecondaryContainer = SaffronDeep,
    tertiary = SkyIndigo,
    onTertiary = Color.White,
    tertiaryContainer = SkyBlueSoft,
    onTertiaryContainer = Color(0xFF0A4357),
    background = IvoryPaper,
    onBackground = InkDark,
    surface = CalendarSheetWhite,
    onSurface = InkDark,
    surfaceVariant = ParchmentContainer,
    onSurfaceVariant = InkMuted,
    outline = WarmDivider,
    outlineVariant = LavenderBorder,
    error = KumkumCrimson,
    onError = Color.White,
    errorContainer = KumkumSoftBg,
    onErrorContainer = KumkumCrimson
)

private val KaalyogiDarkColorScheme = darkColorScheme(
    primary = NightGoldPrimary,
    onPrimary = RoyalIndigoDeep,
    primaryContainer = RoyalPurple,
    onPrimaryContainer = LavenderMist,
    secondary = NightSaffronSecondary,
    onSecondary = Color(0xFF2B1200),
    secondaryContainer = Color(0xFF47250B),
    onSecondaryContainer = Color(0xFFFFDCBF),
    tertiary = NightSkyTertiary,
    onTertiary = Color(0xFF032C3B),
    tertiaryContainer = Color(0xFF103E52),
    onTertiaryContainer = SkyBlueSoft,
    background = NightIndigoBg,
    onBackground = NightIvoryText,
    surface = NightIndigoSurface,
    onSurface = NightIvoryText,
    surfaceVariant = NightIndigoCard,
    onSurfaceVariant = NightMutedText,
    outline = Color(0xFF45366B),
    outlineVariant = Color(0xFF332752),
    error = NightCrimson,
    onError = Color(0xFF3D0008),
    errorContainer = Color(0xFF4E1622),
    onErrorContainer = Color(0xFFFFDAD6)
)

val KaalyogiShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun KaalyogiTheme(
    languageCode: String = "mr",
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) KaalyogiDarkColorScheme else KaalyogiLightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors
    val typography = buildKaalyogiTypography(languageCode)

    CompositionLocalProvider(LocalKaalyogiColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = KaalyogiShapes,
            content = content
        )
    }
}

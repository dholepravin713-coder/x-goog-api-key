package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.localization.AppStrings
import com.example.model.AppLanguage
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun GaneshSplashIntro(
    lang: AppLanguage,
    reducedMotion: Boolean,
    onFinished: () -> Unit
) {
    val emblemScale = remember { Animatable(if (reducedMotion) 1f else 0.55f) }
    val emblemAlpha = remember { Animatable(if (reducedMotion) 1f else 0f) }
    val titleAlpha = remember { Animatable(if (reducedMotion) 1f else 0f) }
    val creditAlpha = remember { Animatable(if (reducedMotion) 1f else 0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "ganesh_aura")
    val auraRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 18000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "mandala_spin"
    )
    val glowPulse by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "aura_pulse"
    )

    LaunchedEffect(Unit) {
        if (!reducedMotion) {
            launch {
                emblemAlpha.animateTo(1f, tween(520, easing = FastOutSlowInEasing))
            }
            launch {
                emblemScale.animateTo(
                    1f,
                    spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                )
            }
            delay(360)
            launch { titleAlpha.animateTo(1f, tween(550)) }
            delay(260)
            launch { creditAlpha.animateTo(1f, tween(500)) }
            delay(1650)
        } else {
            delay(950)
        }
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF42187E),
                        Color(0xFF230C4F),
                        Color(0xFF12062B)
                    )
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onFinished
            )
            .testTag("ganesh_splash_intro")
    ) {
        // Center Sacred Ganesh Emblem + Branding
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(216.dp)
                    .graphicsLayer {
                        scaleX = emblemScale.value
                        scaleY = emblemScale.value
                        alpha = emblemAlpha.value
                    },
                contentAlignment = Alignment.Center
            ) {
                SacredGaneshEmblemCanvas(
                    rotationDeg = if (reducedMotion) 0f else auraRotation,
                    glowScale = if (reducedMotion) 1f else glowPulse,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(Modifier.height(14.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.graphicsLayer { alpha = titleAlpha.value }
            ) {
                Text(
                    text = "॥ श्री गणेशाय नमः ॥",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    ),
                    color = Color(0xFFFFD873),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = if (lang == AppLanguage.ENGLISH) "KAALYOGI • कालयोगी" else "${AppStrings.t("brand_title", lang)} • KAALYOGI",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    ),
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = AppStrings.t("brand_subtitle", lang),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.82f),
                    textAlign = TextAlign.Center
                )
            }
        }

        // Subtle tiny bottom credit — "powered by Pravin Dhole"
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 18.dp)
                .graphicsLayer { alpha = creditAlpha.value },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "powered by Pravin Dhole",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.9.sp
                ),
                color = Color(0xFFFFE4A3).copy(alpha = 0.78f),
                modifier = Modifier.testTag("splash_powered_by_credit")
            )
        }
    }
}

/**
 * Hand-crafted sacred stylized Shri Ganesh calligraphic emblem with rotating temple lotus aura,
 * radiant kumkum tilak, crown arch, and auspicious curved trunk.
 */
@Composable
private fun SacredGaneshEmblemCanvas(
    rotationDeg: Float,
    glowScale: Float,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = minOf(w, h) * 0.44f

        val goldBright = Color(0xFFFFDF7E)
        val goldDeep = Color(0xFFE89B1C)
        val saffron = Color(0xFFFF7A18)
        val kumkum = Color(0xFFE53935)

        // 1. Soft breathing radial temple aura
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    saffron.copy(alpha = 0.38f),
                    goldDeep.copy(alpha = 0.16f),
                    Color.Transparent
                ),
                center = Offset(cx, cy),
                radius = r * 1.18f * glowScale
            ),
            radius = r * 1.18f * glowScale,
            center = Offset(cx, cy)
        )

        // 2. Rotating 12-petal sacred lotus mandala ring
        rotate(degrees = rotationDeg, pivot = Offset(cx, cy)) {
            drawCircle(
                color = goldBright.copy(alpha = 0.30f),
                radius = r * 0.96f,
                center = Offset(cx, cy),
                style = Stroke(width = 2f)
            )
            drawCircle(
                color = saffron.copy(alpha = 0.25f),
                radius = r * 0.84f,
                center = Offset(cx, cy),
                style = Stroke(width = 1.5f)
            )
            val petals = 12
            for (i in 0 until petals) {
                val angle = (i * (360f / petals)) * (PI / 180.0)
                val px = cx + (r * 0.90f) * cos(angle).toFloat()
                val py = cy + (r * 0.90f) * sin(angle).toFloat()
                drawCircle(
                    color = goldBright.copy(alpha = 0.55f),
                    radius = 3.6f,
                    center = Offset(px, py)
                )
            }
        }

        // 3. Inner deep medallion backing so the sacred Ganesh symbol pops with crystal clarity
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF4D1A8A), Color(0xFF280D57)),
                center = Offset(cx, cy),
                radius = r * 0.78f
            ),
            radius = r * 0.78f,
            center = Offset(cx, cy)
        )
        drawCircle(
            brush = Brush.linearGradient(listOf(goldBright, saffron, goldBright)),
            radius = r * 0.78f,
            center = Offset(cx, cy),
            style = Stroke(width = 3.2f)
        )

        val strokeBrush = Brush.linearGradient(
            colors = listOf(goldBright, Color(0xFFFFB74D), saffron),
            start = Offset(cx, cy - r * 0.65f),
            end = Offset(cx, cy + r * 0.65f)
        )

        // 4. Sacred Mukut (3-tier stylized Ganesha crown arcs at top)
        val crownTier1 = Path().apply {
            moveTo(cx - r * 0.24f, cy - r * 0.34f)
            quadraticTo(cx, cy - r * 0.54f, cx + r * 0.24f, cy - r * 0.34f)
        }
        val crownTier2 = Path().apply {
            moveTo(cx - r * 0.16f, cy - r * 0.45f)
            quadraticTo(cx, cy - r * 0.61f, cx + r * 0.16f, cy - r * 0.45f)
        }
        drawPath(crownTier1, brush = strokeBrush, style = Stroke(width = 5.5f, cap = StrokeCap.Round))
        drawPath(crownTier2, brush = strokeBrush, style = Stroke(width = 4.5f, cap = StrokeCap.Round))
        // Crown Kalash Bindu (top jewel)
        drawCircle(color = goldBright, radius = 5.5f, center = Offset(cx, cy - r * 0.58f))

        // 5. Graceful Left & Right Stylized Ganesh Ears (Shurpakarna)
        val leftEar = Path().apply {
            moveTo(cx - r * 0.26f, cy - r * 0.22f)
            cubicTo(
                cx - r * 0.60f, cy - r * 0.26f,
                cx - r * 0.56f, cy + r * 0.18f,
                cx - r * 0.24f, cy + r * 0.12f
            )
        }
        val rightEar = Path().apply {
            moveTo(cx + r * 0.26f, cy - r * 0.22f)
            cubicTo(
                cx + r * 0.60f, cy - r * 0.26f,
                cx + r * 0.56f, cy + r * 0.18f,
                cx + r * 0.24f, cy + r * 0.12f
            )
        }
        drawPath(leftEar, brush = strokeBrush, style = Stroke(width = 6f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        drawPath(rightEar, brush = strokeBrush, style = Stroke(width = 6f, cap = StrokeCap.Round, join = StrokeJoin.Round))

        // 6. Iconic Sacred Sweeping Ganesh Head & Curved Trunk (Vakratunda S-curve)
        val trunkPath = Path().apply {
            moveTo(cx - r * 0.22f, cy - r * 0.24f)
            quadraticTo(cx, cy - r * 0.34f, cx + r * 0.22f, cy - r * 0.24f)
            cubicTo(
                cx + r * 0.26f, cy - r * 0.04f,
                cx + r * 0.08f, cy + r * 0.04f,
                cx + r * 0.02f, cy + r * 0.20f
            )
            cubicTo(
                cx - r * 0.04f, cy + r * 0.36f,
                cx + r * 0.22f, cy + r * 0.48f,
                cx + r * 0.34f, cy + r * 0.32f
            )
            quadraticTo(
                cx + r * 0.40f, cy + r * 0.24f,
                cx + r * 0.28f, cy + r * 0.20f
            )
        }
        drawPath(
            path = trunkPath,
            brush = strokeBrush,
            style = Stroke(width = 9.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Subtle serene eyes & single unbroken tusk (Ekadanta)
        drawCircle(color = goldBright, radius = 4f, center = Offset(cx - r * 0.11f, cy - r * 0.12f))
        drawCircle(color = goldBright, radius = 4f, center = Offset(cx + r * 0.11f, cy - r * 0.12f))
        val tuskPath = Path().apply {
            moveTo(cx - r * 0.15f, cy + r * 0.05f)
            quadraticTo(cx - r * 0.20f, cy + r * 0.19f, cx - r * 0.09f, cy + r * 0.22f)
        }
        drawPath(tuskPath, color = Color(0xFFFFF8E1), style = Stroke(width = 4.2f, cap = StrokeCap.Round))

        // 7. Auspicious Forehead Kumkum Tilak (Vermilion sacred mark)
        val tilak = Path().apply {
            moveTo(cx, cy - r * 0.30f)
            quadraticTo(cx + r * 0.05f, cy - r * 0.21f, cx, cy - r * 0.15f)
            quadraticTo(cx - r * 0.05f, cy - r * 0.21f, cx, cy - r * 0.30f)
            close()
        }
        drawPath(tilak, color = kumkum)
        drawCircle(color = goldBright, radius = 2.6f, center = Offset(cx, cy - r * 0.21f))

        // 8. Auspicious base lotus curve + Modak/Bindu dot
        val baseArc = Path().apply {
            moveTo(cx - r * 0.36f, cy + r * 0.48f)
            quadraticTo(cx, cy + r * 0.62f, cx + r * 0.36f, cy + r * 0.48f)
        }
        drawPath(baseArc, color = goldBright.copy(alpha = 0.72f), style = Stroke(width = 3.5f, cap = StrokeCap.Round))
        drawCircle(color = kumkum, radius = 5f, center = Offset(cx - r * 0.26f, cy + r * 0.36f))
        drawCircle(color = goldBright, radius = 2.5f, center = Offset(cx - r * 0.26f, cy + r * 0.36f))
    }
}

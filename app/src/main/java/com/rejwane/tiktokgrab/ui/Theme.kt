package com.rejwane.tiktokgrab.ui

import android.app.Activity
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat

val GrabPink = Color(0xFFFE2C55)
val GrabCyan = Color(0xFF25F4EE)
val GrabDarkBg = Color(0xFF0F0F12)
val GrabDarkSurface = Color(0xFF18181C)
val GrabDarkSurface2 = Color(0xFF222228)
val GrabLightBg = Color(0xFFFFFFFF)
val GrabLightSurface = Color(0xFFF8F8F8)
val GrabLightSurface2 = Color(0xFFF1F1F2)

private val DarkColors = darkColorScheme(
    primary = GrabPink,
    onPrimary = Color.White,
    secondary = GrabCyan,
    onSecondary = Color.Black,
    background = GrabDarkBg,
    onBackground = Color(0xFFF1F1F2),
    surface = GrabDarkSurface,
    onSurface = Color(0xFFF1F1F2),
    surfaceVariant = GrabDarkSurface2,
    onSurfaceVariant = Color(0xFFB0B0B8),
    outline = Color(0xFF33333A)
)

private val LightColors = lightColorScheme(
    primary = GrabPink,
    onPrimary = Color.White,
    secondary = GrabCyan,
    onSecondary = Color.Black,
    background = GrabLightBg,
    onBackground = Color(0xFF161823),
    surface = GrabLightSurface,
    onSurface = Color(0xFF161823),
    surfaceVariant = GrabLightSurface2,
    onSurfaceVariant = Color(0xFF5A5C68),
    outline = Color(0xFFE4E4E6)
)

val GrabShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp)
)

val GrabTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 19.sp
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp
    ),
    labelMedium = TextStyle(
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium
    )
)

@Composable
fun TikTokGrabTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            window.statusBarColor = colors.background.toArgb()
            window.navigationBarColor = colors.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
        }
    }
    MaterialTheme(
        colorScheme = colors,
        typography = GrabTypography,
        shapes = GrabShapes,
        content = content
    )
}

// Shared spring specs (Framer-motion-like feel, but respects reduced motion at call sites).
fun <T> grabSpring() = spring<T>(
    dampingRatio = 0.82f,
    stiffness = Spring.StiffnessMediumLow
)

fun <T> grabSpringBouncy() = spring<T>(
    dampingRatio = 0.72f,
    stiffness = Spring.StiffnessLow
)

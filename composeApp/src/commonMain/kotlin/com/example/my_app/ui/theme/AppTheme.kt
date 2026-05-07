package com.example.my_app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontFamily

private val DarkGreen = Color(0xFF1A2B1A)
private val DarkGreenContainer = Color(0xFF2D4A2D)
private val AccentGreen = Color(0xFF4CAF50)
private val AccentGreenContainer = Color(0xFF388E3C)
private val Background = Color(0xFF0F1A0F)
private val Surface = Color(0xFF1A2B1A)
private val OnPrimary = Color(0xFFFFFFFF)
private val OnBackground = Color(0xFFE8F5E9)

private val LightColors = lightColorScheme(
    primary = AccentGreen,
    onPrimary = OnPrimary,
    primaryContainer = DarkGreenContainer,
    secondary = DarkGreen,
    secondaryContainer = AccentGreenContainer,
    background = Background,
    surface = Surface,
    onBackground = OnBackground,
    onSurface = OnBackground,
)

// Шрифти
private val AppTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
    ),
)

@Composable
fun AppTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        content = content,
    )
}
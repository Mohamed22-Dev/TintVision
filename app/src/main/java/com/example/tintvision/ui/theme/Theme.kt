package com.example.tintvision.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.example.tintvision.data.AppPreferences

private val DarkColors = darkColorScheme(
    primary = Color(0xFF00E5FF),
    onPrimary = Color(0xFF050B14),
    background = Color(0xFF050B14),
    onBackground = Color.White,
    surface = Color(0xFF071726),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF0D2538),
    onSurfaceVariant = Color(0xFF9FB3C0)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF0088CC),
    onPrimary = Color.White,
    background = Color(0xFFF1F5F9),
    onBackground = Color(0xFF0F172A),
    surface = Color.White,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFE2E8F0),
    onSurfaceVariant = Color(0xFF475569)
)

@Composable
fun TintVisionTheme(
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val prefs = remember(context) { AppPreferences(context) }
    val isDarkMode by prefs.isDarkMode.collectAsState()

    val colorScheme = if (isDarkMode) DarkColors else LightColors

    MaterialTheme(colorScheme = colorScheme, content = content)
}
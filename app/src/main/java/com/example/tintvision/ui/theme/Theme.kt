package com.example.tintvision.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = Cyan,
    onPrimary = Background,
    background = Background,
    onBackground = androidx.compose.ui.graphics.Color.White,
    surface = Surface,
    onSurface = androidx.compose.ui.graphics.Color.White,
    onSurfaceVariant = OnSurfaceVariant
)

@Composable
fun TintVisionTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColors, content = content)
}
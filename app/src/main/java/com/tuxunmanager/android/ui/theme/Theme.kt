package com.tuxunmanager.android.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Material 3 official colour scheme; the primary is MT's blue
// (v0.1.18: the whole app is redone in MT's visual language).
// Surfaces are plain white / neutral dark (v0.1.20): the M3
// baseline surface carried a purple tint (#FEF7FF / #141218).
// Only official M3 components are used; nothing here is hand-drawn
// to look like M3.
private val LightColors = lightColorScheme(
    primary = Color(0xFF1E88E5),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE3F2FD),
    onPrimaryContainer = Color(0xFF0D47A1),
    secondary = Color(0xFF625B71),
    secondaryContainer = Color(0xFFE8DEF8),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1D1B20),
    onSurfaceVariant = Color(0xFF49454F),
    surfaceContainerHigh = Color(0xFFEEEEEE),
    error = Color(0xFFB3261E)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF90CAF9),
    onPrimary = Color(0xFF0D47A1),
    primaryContainer = Color(0xFF1565C0),
    onPrimaryContainer = Color(0xFFE3F2FD),
    secondary = Color(0xFFCCC2DC),
    secondaryContainer = Color(0xFF4A4458),
    surface = Color(0xFF212121),
    onSurface = Color(0xFFE6E0E9),
    onSurfaceVariant = Color(0xFFCAC4D0),
    surfaceContainerHigh = Color(0xFF2C2C2C),
    error = Color(0xFFF2B8B5)
)

@Composable
fun TXManagerTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}

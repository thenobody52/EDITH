package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val EdithDarkColorScheme = darkColorScheme(
    primary = ElectricCyan,
    onPrimary = CyberObsidian,
    primaryContainer = CyberCard,
    onPrimaryContainer = ElectricCyan,
    secondary = NeonViolet,
    onSecondary = CyberTextPrimary,
    secondaryContainer = CyberSurface,
    tertiary = MatrixGreen,
    onTertiary = CyberObsidian,
    background = CyberObsidian,
    onBackground = CyberTextPrimary,
    surface = CyberSurface,
    onSurface = CyberTextPrimary,
    surfaceVariant = CyberCard,
    onSurfaceVariant = CyberTextSecondary,
    outline = CyberBorder,
    error = CyberRed
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Preserve EDITH Futuristic HUD Theme
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EdithDarkColorScheme,
        typography = Typography,
        content = content
    )
}

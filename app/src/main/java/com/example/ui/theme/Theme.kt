package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GlassmorphicColorScheme = lightColorScheme(
    primary = Color(0xFF18181B),             // Dark Charcoal Primary (Pill buttons, active states)
    onPrimary = Color(0xFFFFFFFF),           // Pure White text on Primary
    primaryContainer = Color(0xFFF1F0EC),    // Soft Cream Container
    onPrimaryContainer = Color(0xFF18181B),  // Dark Charcoal on Container
    secondary = Color(0xFF2563EB),           // Crisp Accent Blue
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFEFF6FF),   // Light Blue Tint
    onSecondaryContainer = Color(0xFF1D4ED8),
    tertiary = Color(0xFF059669),            // Emerald Success
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFF7F5F0),         // Warm Alabaster Canvas
    onBackground = Color(0xFF141415),         // Deep Charcoal Text
    surface = Color(0xF2FFFFFF),            // High-Opacity Glass Surface
    onSurface = Color(0xFF141415),           // Deep Charcoal Text
    surfaceVariant = Color(0xDCFFFFFF),     // Soft Frosted Sub-Surface
    onSurfaceVariant = Color(0xFF5A5A5E),    // Refined Secondary Text
    outline = Color(0x33000000),             // Soft Edge Outline
    outlineVariant = Color(0x1F000000),      // Ultra Subtle Divider
    error = Color(0xFFDC2626)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GlassmorphicColorScheme,
        typography = Typography,
        content = content
    )
}




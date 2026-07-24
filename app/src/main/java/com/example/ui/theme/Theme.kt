package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val EdithDarkColorScheme = darkColorScheme(
    primary = AccentBlue,
    onPrimary = TextPrimary,
    primaryContainer = AccentBlueDark.copy(alpha = 0.2f),
    onPrimaryContainer = AccentBlue,
    secondary = AccentIndigo,
    onSecondary = TextPrimary,
    secondaryContainer = SlateSurface,
    tertiary = StatusSuccess,
    onTertiary = SlateDarkBackground,
    background = SlateDarkBackground,
    onBackground = TextPrimary,
    surface = SlateSurface,
    onSurface = TextPrimary,
    surfaceVariant = SlateCard,
    onSurfaceVariant = TextSecondary,
    outline = SlateBorder,
    error = StatusError
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EdithDarkColorScheme,
        typography = Typography,
        content = content
    )
}


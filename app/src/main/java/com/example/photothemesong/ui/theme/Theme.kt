package com.example.photothemesong.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = Beige40,
    onPrimary = Neutral99,
    primaryContainer = Beige90,
    onPrimaryContainer = Beige10,
    secondary = Amber40,
    onSecondary = Neutral99,
    secondaryContainer = Amber90,
    onSecondaryContainer = Amber10,
    background = Neutral99,
    onBackground = Neutral10,
    surface = Neutral99,
    onSurface = Neutral10,
    surfaceVariant = Neutral95,
    onSurfaceVariant = Neutral10,
    outline = NeutralVariant,
    error = ErrorLight,
)

private val DarkColors = darkColorScheme(
    primary = Beige80,
    onPrimary = Beige10,
    primaryContainer = BeigeContainerDark,
    onPrimaryContainer = Beige90,
    secondary = Amber80,
    onSecondary = Amber10,
    secondaryContainer = AmberContainerDark,
    onSecondaryContainer = Amber90,
    background = NeutralDark6,
    onBackground = Neutral95,
    surface = NeutralDark12,
    onSurface = Neutral95,
    surfaceVariant = NeutralDark20,
    onSurfaceVariant = Neutral95,
    outline = NeutralVariantDark,
    error = ErrorDark,
)

@Composable
fun PhotoThemeSongTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
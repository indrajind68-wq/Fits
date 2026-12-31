package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val FwwLightColorScheme = lightColorScheme(
    primary = FwwAccent,
    onPrimary = Color.White,
    primaryContainer = FwwAccentSoft,
    onPrimaryContainer = FwwAccent,
    secondary = FwwDark,
    onSecondary = Color.White,
    secondaryContainer = FwwSurfaceVariant,
    onSecondaryContainer = FwwText,
    tertiary = FwwSuccess,
    onTertiary = Color.White,
    background = FwwBackground,
    onBackground = FwwText,
    surface = FwwBackground,
    onSurface = FwwText,
    surfaceVariant = FwwSurface,
    onSurfaceVariant = FwwMuted,
    outline = FwwBorder,
    outlineVariant = FwwBorder
)

val FwwShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(20.dp)
)

@Composable
fun FitnessWorksWorldTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FwwLightColorScheme,
        typography = FwwTypography,
        shapes = FwwShapes,
        content = content
    )
}

package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = DeepForestGreen,
    onPrimary = CrispWhite,
    primaryContainer = SoftSageContainer,
    onPrimaryContainer = DeepForestGreen,
    secondary = AgriLeafGreen,
    onSecondary = CrispWhite,
    secondaryContainer = SoftCreamSurface,
    onSecondaryContainer = DeepEarthText,
    tertiary = GoldenAmber,
    onTertiary = DeepGoldText,
    tertiaryContainer = SoftGoldContainer,
    onTertiaryContainer = DeepGoldText,
    background = WarmCreamBackground,
    onBackground = DeepEarthText,
    surface = CrispWhite,
    onSurface = DeepEarthText,
    surfaceVariant = SoftCreamSurface,
    onSurfaceVariant = MutedSageText,
    outline = SubtleOutline,
    error = ErrorCrimson,
    onError = CrispWhite,
    errorContainer = ErrorContainerLight,
    onErrorContainer = ErrorCrimson
)

private val DarkColorScheme = darkColorScheme(
    primary = LightMintPrimary,
    onPrimary = DeepPineContainer,
    primaryContainer = AgriLeafGreen,
    onPrimaryContainer = CrispWhite,
    secondary = FreshPastureGreen,
    onSecondary = CrispWhite,
    secondaryContainer = DarkForestSurfaceHigh,
    onSecondaryContainer = Color(0xFFE3EFE8),
    tertiary = LightAmberTertiary,
    onTertiary = DeepGoldText,
    tertiaryContainer = Color(0xFF4A3500),
    onTertiaryContainer = SoftGoldContainer,
    background = DarkForestBackground,
    onBackground = Color(0xFFEBF3ED),
    surface = DarkForestSurface,
    onSurface = Color(0xFFEBF3ED),
    surfaceVariant = DarkForestSurfaceHigh,
    onSurfaceVariant = Color(0xFFB3C7BA),
    outline = Color(0xFF334C3D),
    error = Color(0xFFFF8A80),
    onError = Color(0xFF4A0000),
    errorContainer = Color(0xFF691818),
    onErrorContainer = Color(0xFFFFDAD6)
)

val RantaiTernakShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun RantaiTernakTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = RantaiTernakTypography,
        shapes = RantaiTernakShapes,
        content = content
    )
}

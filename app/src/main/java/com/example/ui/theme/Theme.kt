package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val GameDarkColorScheme = darkColorScheme(
    primary = ElectricCyan,
    onPrimary = Color(0xFF00242B),
    primaryContainer = CyanContainer,
    onPrimaryContainer = ElectricCyan,
    secondary = GoldCoin,
    onSecondary = Color(0xFF2B1E00),
    secondaryContainer = GoldContainer,
    onSecondaryContainer = GoldWarm,
    tertiary = NeonCoral,
    onTertiary = Color.White,
    tertiaryContainer = CoralContainer,
    onTertiaryContainer = Color(0xFFFFB2CD),
    background = DeepCosmic,
    onBackground = TextPrimary,
    surface = SurfaceCard,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = SurfaceBorder,
    error = WrongRed,
    onError = Color.White,
    errorContainer = WrongRedBg,
    onErrorContainer = Color(0xFFFFB4AB)
)

val GameShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun DimaagKaDahiTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = GameDarkColorScheme,
        typography = AppTypography,
        shapes = GameShapes,
        content = content
    )
}

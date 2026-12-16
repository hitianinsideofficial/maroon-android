package com.hitianinside.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColors = darkColorScheme(
    primary = Color(0xFFE57373),
    onPrimary = Color(0xFF3E0009),
    primaryContainer = Color(0xFF6B0014),
    onPrimaryContainer = Color(0xFFF7EAE4),
    secondary = Color(0xFFF2B8B5),
    onSecondary = Color(0xFF4A0A12),
    secondaryContainer = Color(0xFF4A1822),
    onSecondaryContainer = Color(0xFFF7EAE4),
    background = Color(0xFF140B0D),
    onBackground = Color(0xFFF7EAE4),
    surface = Color(0xFF211316),
    onSurface = Color(0xFFF7EAE4),
    surfaceVariant = Color(0xFF331D22),
    onSurfaceVariant = Color(0xFFD7C2C4),
    surfaceContainerLowest = Color(0xFF10080A),
    surfaceContainerLow = Color(0xFF1C1013),
    surfaceContainer = Color(0xFF241519),
    surfaceContainerHigh = Color(0xFF2E1B1F),
    surfaceContainerHighest = Color(0xFF382227),
    outline = Color(0xFF6E4B50)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF7F0000),
    onPrimary = Color.White,
    primaryContainer = Color(0xFF7F0000),
    onPrimaryContainer = Color(0xFFF7EAE4),
    secondary = Color(0xFF4A0A12),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF3DCD8),
    onSecondaryContainer = Color(0xFF4A0A12),
    background = Color(0xFFFAF6F4),
    onBackground = Color(0xFF1A1112),
    surface = Color.White,
    onSurface = Color(0xFF1A1112),
    surfaceVariant = Color(0xFFF3EAE7),
    onSurfaceVariant = Color(0xFF5C4A4D),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color.White,
    surfaceContainer = Color.White,
    surfaceContainerHigh = Color(0xFFF5EFEC),
    surfaceContainerHighest = Color(0xFFEBE0DB),
    outline = Color(0xFFEAE0DC)
)

private val MaroonShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(10.dp),
    large = RoundedCornerShape(10.dp),
    extraLarge = RoundedCornerShape(12.dp)
)

@Composable
fun HitianInsideTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        shapes = MaroonShapes,
        content = content
    )
}

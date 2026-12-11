package com.gikoo.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val GikooLightColorScheme = lightColorScheme(
    primary = DeepCharcoal,
    onPrimary = PureWhite,
    primaryContainer = WarmStone,
    onPrimaryContainer = DeepCharcoal,
    secondary = DeepForestGreen,
    onSecondary = PureWhite,
    secondaryContainer = SoftSageTint,
    onSecondaryContainer = DeepForestGreen,
    tertiary = WarmTerracotta,
    onTertiary = PureWhite,
    tertiaryContainer = SoftTerracottaTint,
    onTertiaryContainer = WarmTerracotta,
    background = WarmAlabaster,
    onBackground = DeepCharcoal,
    surface = PureWhite,
    onSurface = DeepCharcoal,
    surfaceVariant = WarmStone,
    onSurfaceVariant = MutedSlate,
    outline = BorderSand,
    outlineVariant = BorderSand
)

val GikooShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun GikooTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = GikooLightColorScheme,
        typography = GikooTypography,
        shapes = GikooShapes,
        content = content
    )
}

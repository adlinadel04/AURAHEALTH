package com.example.a216479_drnorizal_lab3.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = MochaPrimary,
    secondary = BeigeSecondary,
    background = CreamBackground,
    surface = PureWhite,
    onPrimary = PureWhite,
    onBackground = EspressoText,
    onSurface = EspressoText
)

@Composable
fun a216479_drnorizal_lab3Theme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
package com.example.a216479_adlina_drnorizal_project1.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val AuraHealthColorScheme = lightColorScheme(
    primary = MochaPrimary,
    secondary = BeigeSecondary,
    background = CreamBackground,
    surface = PureWhite,
    onPrimary = PureWhite,
    onSecondary = EspressoText,
    onBackground = EspressoText,
    onSurface = EspressoText,
    error = ErrorRed
)

@Composable
fun a216479_adlina_drnorizal_project1Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = AuraHealthColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
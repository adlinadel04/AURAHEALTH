package com.example.a216479_drnorizal_lab1.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = MochaDarkPrimary,
    secondary = MochaDarkSecondary,
    tertiary = GoldAccent,
    background = EspressoBackground,
    surface = EspressoSurface,
    onPrimary = EspressoBackground,
    onBackground = CreamBackground,
    onSurface = CreamBackground
)

private val LightColorScheme = lightColorScheme(
    primary = MochaPrimary,
    secondary = BeigeSecondary,
    tertiary = GoldAccent,
    background = CreamBackground,
    surface = PureWhite,
    onPrimary = PureWhite,
    onBackground = EspressoText,
    onSurface = EspressoText
)

@Composable
fun a216479_drnorizal_lab1Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Set false so Android wallpaper dynamic colors do not override the soft mocha theme
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
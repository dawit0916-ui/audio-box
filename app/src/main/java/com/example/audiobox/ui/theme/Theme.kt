package com.example.audiobox.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Coral,
    secondary = Peach,
    tertiary = RosePink,
    background = NightPlum,
    surface = NightCard,
    onPrimary = Color.White,
    onBackground = Cream,
    onSurface = Cream
)

private val LightColorScheme = lightColorScheme(
    primary = Coral,
    secondary = Peach,
    tertiary = RosePink,
    background = Cream,
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = Plum,
    onSurface = Plum
)

@Composable
fun AudioBoxTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
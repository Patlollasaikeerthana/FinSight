package com.saikeerthana.finsight.ui.theme

import android.app.Activity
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
    primary = DarkPrimary,
    onPrimary = DarkTextAccent,
    background = DarkBackground,
    surface = DarkBackground,
    surfaceContainer = DarkCard,
    // All surfaceContainer levels share one card colour so every component looks the same;
    // any level left unset falls back to Material's purple-tinted default.
    surfaceContainerLow = DarkCard,
    surfaceContainerHigh = DarkCard,
    surfaceContainerHighest = DarkCard,
    surfaceContainerLowest = DarkCard,
    onBackground = DarkMainText,
    onSurface = DarkMainText,
    onSurfaceVariant = DarkSecondaryText,
    secondaryContainer = DarkPrimary.copy(alpha = 0.12f),
    onSecondaryContainer = DarkMainText
)

private val LightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightTextAccent,
    background = LightBackground,
    surface = LightBackground,
    surfaceContainer = LightCard,
    surfaceContainerLow =   LightCard,
    surfaceContainerHigh = LightCard,
    surfaceContainerHighest = LightCard,
    surfaceContainerLowest = LightCard,
    onBackground = LightMainText,
    onSurface = LightMainText,
    onSurfaceVariant = LightSecondaryText,
    secondaryContainer = LightPrimary.copy(alpha = 0.12f),
    onSecondaryContainer = LightMainText
)

@Composable
fun FinSightTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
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

//dynamicColor is set to false because if it is true then On Android 12 and newer, the phone builds the whole colour
// scheme from the user's wallpaper. Your palette is ignored. On Android 11 it falls back to your palette,if its false then your palette is used
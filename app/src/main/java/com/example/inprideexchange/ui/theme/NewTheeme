package com.example.inprideexchange.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import com.example.inprideexchange.appThemeScreen.ThemePreferenceDataStore.AppColorScheme
import com.example.inprideexchange.appThemeScreen.ThemePreferenceDataStore.AppTheme


@Composable
fun InPrideExchangeTheme(
    appTheme: AppTheme,
    colorSchemeChoice: AppColorScheme = AppColorScheme.ORANGE,
    content: @Composable () -> Unit
) {
    val darkTheme = when (appTheme) {
        AppTheme.LIGHT -> false
        AppTheme.DARK -> true
        AppTheme.SYSTEM -> isSystemInDarkTheme()
    }

    val context = LocalContext.current

    val isDynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val useDynamic = colorSchemeChoice == AppColorScheme.DYNAMIC && isDynamicSupported

    val colors = when {
        useDynamic -> {
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }
        else -> {
            when (colorSchemeChoice) {
                AppColorScheme.ORANGE -> if (darkTheme) OrangeDarkColors else OrangeLightColors
                AppColorScheme.BLUE -> if (darkTheme) BlueDarkColors else BlueLightColors
                AppColorScheme.GREEN -> if (darkTheme) GreenDarkColors else GreenLightColors
                AppColorScheme.BLACK -> if (darkTheme) BlackDarkColors else BlackLightColors
                AppColorScheme.DYNAMIC -> if (darkTheme) OrangeDarkColors else OrangeLightColors
            }
        }
    }

    CompositionLocalProvider(
        LocalIsDarkTheme provides darkTheme
    ) {
        MaterialTheme(
            colorScheme = colors,
            typography = Typography
        ) {
            SetSystemBarsColor()
            content()
        }
    }
}



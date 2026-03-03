package com.example.inprideexchange.appThemeScreen

import android.content.Context
import android.os.Build
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("user_theme_settings")

class ThemePreferenceDataStore(private val context: Context) {

    // System appearance modes
    enum class AppTheme { LIGHT, DARK, SYSTEM }

    // Custom color schemes
    enum class AppColorScheme {
        DYNAMIC, ORANGE, BLUE, GREEN, BLACK
    }

    companion object {
        private val THEME_KEY = stringPreferencesKey("app_theme")
        private val COLOR_SCHEME_KEY = stringPreferencesKey("app_color_scheme")
    }

    suspend fun saveTheme(theme: AppTheme) {
        context.dataStore.edit { prefs ->
            prefs[THEME_KEY] = theme.name
        }
    }

    suspend fun saveColorScheme(color: AppColorScheme) {
        context.dataStore.edit { prefs ->
            prefs[COLOR_SCHEME_KEY] = color.name
        }
    }

    val getTheme: Flow<AppTheme> = context.dataStore.data.map { prefs ->
        when (prefs[THEME_KEY]) {
            AppTheme.LIGHT.name -> AppTheme.LIGHT
            AppTheme.DARK.name -> AppTheme.DARK
            else -> AppTheme.SYSTEM
        }
    }

    val getColorScheme: Flow<AppColorScheme> = context.dataStore.data.map { prefs ->
        prefs[COLOR_SCHEME_KEY]?.let { saved ->
            // Return saved value if exists
            when (saved) {
                AppColorScheme.DYNAMIC.name -> AppColorScheme.DYNAMIC
                AppColorScheme.ORANGE.name -> AppColorScheme.ORANGE
                AppColorScheme.BLUE.name -> AppColorScheme.BLUE
                AppColorScheme.GREEN.name -> AppColorScheme.GREEN
                AppColorScheme.BLACK.name -> AppColorScheme.BLACK
                else -> null
            }
        } ?: run {
            // First install: default based on Android version
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) AppColorScheme.DYNAMIC
            else AppColorScheme.ORANGE
        }
    }


}

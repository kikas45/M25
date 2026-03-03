package com.example.inprideexchange

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.appNavigation.AppNavigation
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.appThemeScreen.ThemePreferenceDataStore.AppColorScheme
import com.example.inprideexchange.appThemeScreen.ThemePreferenceDataStore.AppTheme
import com.example.inprideexchange.ui.theme.InPrideExchangeTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val themeViewModel: ThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        // ✅ THIS MUST BE FIRST
        installSplashScreen()
        super.onCreate(savedInstanceState)

        // ⚠️ Disable automatic insets handling
        WindowCompat.setDecorFitsSystemWindows(window, true)

        setContent {
            val currentTheme by themeViewModel.currentTheme.collectAsState()
            val currentColorScheme by themeViewModel.currentColorScheme.collectAsState()

            val navController = rememberNavController()

            // ✅ Use the new unified theme system
            InPrideExchangeTheme(
                appTheme = currentTheme,
                colorSchemeChoice = currentColorScheme
            ) {
                AppNavigation(
                    navController = navController,
                    themeViewModel = themeViewModel
                )
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
/*        val dataStore = NavigationPreferenceDataStore(applicationContext)

        lifecycleScope.launch {
            dataStore.removeNonEncrypted(
                Constants.USER_FIRST_NAME,
                Constants.USER_MIDDLE_NAME,
                Constants.USER_LAST_NAME,
                Constants.USER_PHONE,
                Constants.USER_REFERRAL
            )
        }*/
    }

    @Preview(showBackground = true)
    @Composable
    fun AppPreview() {
        InPrideExchangeTheme(
            appTheme = AppTheme.LIGHT,
            colorSchemeChoice = AppColorScheme.ORANGE
        ) {
            // You can preview any screen here
            // WelcomePageScreen()
        }
    }
}
package com.example.inprideexchange.AppScreens.appThemeScreen

import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.appThemeScreen.ThemePreferenceDataStore.AppColorScheme
import com.example.inprideexchange.appThemeScreen.ThemePreferenceDataStore.AppTheme

@Composable
fun SetAppThemeScreen(
    currentTheme: AppTheme,
    currentColorScheme: AppColorScheme,
    themeViewModel: ThemeViewModel
) {
    val lastSource by themeViewModel.lastSource.collectAsState()
    val isDynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    BackHandler {
        themeViewModel.navigateForward(Constants.WelcomePageScreen)
        themeViewModel.saveSource("")
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {




            Text(
                text = "Choose App Theme",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 16.dp)
            )



            Text(
                text = "Hi, I'm PIUS POWELLA DAVID, an Android developer. This is a prototype app, still in progress. Feel free to explore and test its features.",
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 16.dp)
            )


            val themeOptions = listOf(AppTheme.LIGHT, AppTheme.DARK, AppTheme.SYSTEM)
            val themeNames = mapOf(
                AppTheme.LIGHT to "Light Mode",
                AppTheme.DARK to "Dark Mode",
                AppTheme.SYSTEM to "Use System"
            )

            themeOptions.forEach { theme ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = currentTheme == theme,
                        onClick = { themeViewModel.setTheme(theme) },
                        colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary)
                    )
                    Text(
                        text = themeNames[theme] ?: "",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Choose Color Scheme",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Build color options based on Android version
            val colorOptions = remember(isDynamicSupported) {
                if (isDynamicSupported) {
                    listOf(AppColorScheme.DYNAMIC, AppColorScheme.ORANGE, AppColorScheme.BLUE, AppColorScheme.GREEN, AppColorScheme.BLACK)
                } else {
                    listOf(AppColorScheme.ORANGE, AppColorScheme.BLUE, AppColorScheme.GREEN, AppColorScheme.BLACK)
                }
            }


            val colorNames = mapOf(
                AppColorScheme.DYNAMIC to "Dynamic (Material You)",
                AppColorScheme.ORANGE to "Deep Orange",
                AppColorScheme.BLUE to "Blue",
                AppColorScheme.GREEN to "Green",
                AppColorScheme.BLACK to "Black"
            )

            colorOptions.forEach { color ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = currentColorScheme == color,
                        onClick = {
                            themeViewModel.setColorScheme(color)
                        },
                        colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary)
                    )
                    Text(
                        text = colorNames[color] ?: "",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    themeViewModel.navigateForward(Constants.WelcomePageScreen)
                    themeViewModel.saveSource("")
                },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Continue")
            }
        }
    }
}

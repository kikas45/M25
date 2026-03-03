package com.example.inprideexchange.AppScreens.appThemeScreen

import androidx.compose.runtime.Composable

import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.example.inprideexchange.ui.theme.BrandText



import androidx.compose.animation.animateColorAsState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.luminance

@Composable
fun SystemBarsColorController(isOverlay: Boolean) {
    val systemUiController = rememberSystemUiController()

    // Animate the color between overlay and normal theme
    val statusBarColor by animateColorAsState(
        targetValue = if (isOverlay) BrandText.heroInvertedBackground().copy(alpha = 0.8f)
        else MaterialTheme.colorScheme.background
    )

    val navBarColor by animateColorAsState(
        targetValue = if (isOverlay) BrandText.heroInvertedBackground().copy(alpha = 0.8f)
        else MaterialTheme.colorScheme.background
    )

    val useDarkIcons = MaterialTheme.colorScheme.background.luminance() > 0.5f

    systemUiController.setStatusBarColor(
        color = statusBarColor,
        darkIcons = !isOverlay && useDarkIcons // overlay: false, normal: depends on theme
    )
    systemUiController.setNavigationBarColor(
        color = navBarColor,
        darkIcons = !isOverlay && useDarkIcons
    )
}




/*
@Composable
fun SetSystemBarsColorForOverlay(
    overlayColor: Color = BrandText.heroInvertedBackground().copy(alpha = 0.8f)
) {
    val systemUiController = rememberSystemUiController()

    SideEffect {
        // Set status bar and nav bar to same overlay color
        systemUiController.setStatusBarColor(
            color = overlayColor,
            darkIcons = false // usually dark icons don't look good on semi-transparent overlays
        )
        systemUiController.setNavigationBarColor(
            color = overlayColor,
            darkIcons = false
        )
    }
}
*/

package com.example.inprideexchange.componets.UpgradedToolBar

import SimpleSmoothHelperToolBar
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.MajorLayoutWrappers.ResponsiveStandardContainer
import com.example.inprideexchange.componets.progressbars.AnimatedTopProgressBar
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel.NavigationDirection


@Composable
fun BaseNoToolBarSmoothLayout(
    themeViewModel: ThemeViewModel,
    content: @Composable () -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    val navigationDirection by themeViewModel
        .navigationDirection
        .collectAsState()

    val shouldAnimateEntrance =
        navigationDirection == NavigationDirection.FORWARD



    DisposableEffect(Unit) {
        onDispose { keyboardController?.hide() }
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(WindowInsets.safeDrawing.asPaddingValues())
        ) {
            val (bodyContent) = createRefs()
            ResponsiveStandardContainer(
                modifier = Modifier.constrainAs(bodyContent) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                    height = Dimension.fillToConstraints
                }
            ) {

                OneTimeFadeInContent(
                    playAnimation = shouldAnimateEntrance
                ) {
                    content()
                }

            }

        }
    }
}



package com.example.inprideexchange.componets.UpgradedToolBar

import SimpleConstraintTopBar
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
fun BaseStandardSmoothScreen(
    themeViewModel: ThemeViewModel,
    onBack: () -> Unit = {},
    helpText: String = "",
    showTopProgress: Boolean = false,
    showCardProgress: Boolean = false,
    content: @Composable () -> Unit
) {

    val keyboardController = LocalSoftwareKeyboardController.current
    val toolBarMargin = UtilityScreenSize.adaptiveHeight(8.dp, 20.dp)


    val navigationDirection by themeViewModel.navigationDirection.collectAsState()

    val shouldAnimateEntrance = navigationDirection == NavigationDirection.FORWARD



    DisposableEffect(Unit) {
        onDispose { keyboardController?.hide() }
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Box {

            ConstraintLayout(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(WindowInsets.safeDrawing.asPaddingValues())
            ) {

                val (topBar, progressBar, bodyContent) = createRefs()

                SimpleConstraintTopBar(
                    title = helpText.ifBlank { "" },
                    onBack = onBack,
                    modifier = Modifier.constrainAs(topBar) {
                        top.linkTo(parent.top, margin = toolBarMargin)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
                )

                AnimatedTopProgressBar(
                    visible = showTopProgress,
                    modifier = Modifier.constrainAs(progressBar) {
                        top.linkTo(topBar.bottom, margin = 2.dp)
                        start.linkTo(parent.start, margin = 15.dp)
                        end.linkTo(parent.end, margin = 15.dp)
                        width = Dimension.fillToConstraints
                    }
                )

                ResponsiveStandardContainer(
                    modifier = Modifier.constrainAs(bodyContent) {
                        top.linkTo(topBar.bottom, margin = 7.dp)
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

            // 👇 CARD PROGRESS OVERLAY  let use a pop dilaog
            if (showCardProgress) {
                CardProgressOverlay()
            }
        }
    }

}



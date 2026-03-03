package com.example.inprideexchange.componets.UpgradedToolBar

import SimpleConstraintTopBar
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
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel


@Composable
fun BaseStandardSmoothScreen_No_Delay_Progress_State(
    themeViewModel: ThemeViewModel,
    onBack: () -> Unit = {},
    helpText: String = "",
    content: @Composable () -> Unit
) {

    val keyboardController = LocalSoftwareKeyboardController.current
    val toolBarMargin = UtilityScreenSize.adaptiveHeight(8.dp, 20.dp)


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

                val (topBar, bodyContent) = createRefs()

                SimpleConstraintTopBar(
                    title = helpText.ifBlank { "" },
                    onBack = onBack,
                    modifier = Modifier.constrainAs(topBar) {
                        top.linkTo(parent.top, margin = toolBarMargin)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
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
                    content()

                }
            }

        }
    }

}



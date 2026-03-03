package com.example.inprideexchange.componets.MajorLayoutWrappers
import SimpleHelperToolBar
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
import com.example.inprideexchange.componets.progressbars.AnimatedTopProgressBar


@Composable
fun BaseHelperStandardScreen(
    onBack: () -> Unit = {},
    onHelp:()-> Unit = {},
    helpText: String = "",
    showTopProgress: Boolean = false,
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


        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(WindowInsets.safeDrawing.asPaddingValues())
        ) {
            val (topBar, progressBar, bodyContent) = createRefs()

            // 🔹 TOP BAR

            SimpleHelperToolBar(
                title = helpText.ifBlank { "" },
                onBack = onBack,
                onTitleClick = onHelp,
                modifier = Modifier.constrainAs(topBar) {
                    top.linkTo(parent.top, margin = toolBarMargin)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
            )


            // 🔹 ANIMATED PROGRESS BAR (JUST BELOW TOOLBAR)
            AnimatedTopProgressBar(
                visible = showTopProgress,
                modifier = Modifier.constrainAs(progressBar) {
                    top.linkTo(topBar.bottom, margin = 2.dp)
                    start.linkTo(parent.start, margin = 15.dp)
                    end.linkTo(parent.end, margin = 15.dp)
                    width = Dimension.fillToConstraints
                }
            )

            // 🔹 CONTENT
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


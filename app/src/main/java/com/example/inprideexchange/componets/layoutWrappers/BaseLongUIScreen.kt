package com.example.inprideexchange.componets.layoutWrappers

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


@Composable
fun BaseLongUIScreen(
    onBack: () -> Unit = {},
    helpText: String = "",
    content: @Composable () -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    val toolBarMargin = UtilityScreenSize.adaptiveHeight(10.dp, 20.dp)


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
            // ✅ Create layout references
            val (topBar, bodyContent) = createRefs()

            // ✅ TOP BAR — FIXED HEIGHT, ALWAYS VISIBLE
            SimpleConstraintTopBar(
                title = helpText.ifBlank { "Register User" },
                onBack = onBack,
                modifier = Modifier.constrainAs(topBar) {
                    top.linkTo(parent.top, margin = toolBarMargin)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
            )

            // ✅ SCREEN CONTENT — FILLS REMAINING SPACE
            ResponsiveLongUIContainer(
                modifier = Modifier.constrainAs(bodyContent) {
                    top.linkTo(topBar.bottom)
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
package com.example.inprideexchange.componets.layoutWrappers

import TopBarFlat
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
import com.example.inprideexchange.Utils.UtilityScreenSize


@Composable
fun BaseScreenLayoutWIthTopBar(
    onBack: () -> Unit = {},
    onChat: () -> Unit = {},
    helpText: String = "",
    content: @Composable () -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val toolBarMargin = UtilityScreenSize.adaptiveHeight(4.dp, 20.dp)

    DisposableEffect(Unit) {
        onDispose {
            keyboardController?.hide()
        }
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(WindowInsets.safeDrawing.asPaddingValues())
        ) {

            Spacer(modifier = Modifier.height(toolBarMargin))

            TopBarFlat(
                onBack = onBack,
                showChatIcon = true,
                onChat = onChat,
                helpText = helpText,
                tint = MaterialTheme.colorScheme.primary
            )

            ResponsiveLoginContainer {
                content()
            }

            // Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { content() }


        }
    }
}




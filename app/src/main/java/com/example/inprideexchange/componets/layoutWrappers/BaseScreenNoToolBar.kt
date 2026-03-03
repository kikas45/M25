package com.example.inprideexchange.componets.layoutWrappers


import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.ui.platform.LocalSoftwareKeyboardController


@Composable
fun BaseScreenNoToolBar(
    content: @Composable () -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    // Automatically hide keyboard when composable is disposed
    DisposableEffect(Unit) {
        onDispose {
            keyboardController?.hide()
        }
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(WindowInsets.safeDrawing.asPaddingValues())
        ) {
            // Just render the main content
            ResponsiveLoginContainer {
                content()
            }
        }
    }
}

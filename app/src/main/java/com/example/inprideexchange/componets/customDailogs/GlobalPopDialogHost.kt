package com.example.inprideexchange.componets.customDailogs


import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue


@Composable
fun GlobalPopDialogHost() {
    val dialogState by PopDialogController.state.collectAsState()

    dialogState?.let { state ->

        val hasTwoButtons =
            !state.tryAgainText.isNullOrBlank() && state.onTryAgain != null

        if (hasTwoButtons) {
            // 🔵 TWO BUTTON DIALOG
            TwoButtonPopDialog(
                message = state.message,
                tryAgainText = state.tryAgainText ?: "",
                confirmText = state.confirmText,
                onTryAgain = {
                    state.onTryAgain.invoke()
                    PopDialogController.dismiss()
                },
                onConfirm = {
                    state.onConfirm()
                    PopDialogController.dismiss()
                },
                onDismiss = {
                    PopDialogController.dismiss()
                }
            )
        } else {
            // 🟢 SINGLE BUTTON DIALOG
            SingleButtonPopDialog(
                message = state.message,
                confirmText = state.confirmText.ifBlank { "OK" },
                onConfirm = {
                    state.onConfirm()
                },
                onDismiss = {
                    PopDialogController.dismiss()
                }
            )
        }
    }
}



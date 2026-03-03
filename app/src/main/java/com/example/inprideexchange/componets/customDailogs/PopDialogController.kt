package com.example.inprideexchange.componets.customDailogs

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object PopDialogController {

    private val _state = MutableStateFlow<PopDialogState?>(null)
    val state: StateFlow<PopDialogState?> = _state

    fun show(
        message: String,
        confirmText: String,
        tryAgainText: String? = null,
        onConfirm: () -> Unit = {},
        onTryAgain: (() -> Unit)? = null
    ) {
        _state.value = PopDialogState(
            message = message,
            confirmText = confirmText,
            tryAgainText = tryAgainText,
            onConfirm = onConfirm,
            onTryAgain = onTryAgain
        )
    }

    fun dismiss() {
        _state.value = null
    }
}

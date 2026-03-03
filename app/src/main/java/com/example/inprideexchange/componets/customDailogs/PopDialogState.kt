package com.example.inprideexchange.componets.customDailogs


data class PopDialogState(
    val message: String,
    val confirmText: String,
    val tryAgainText: String? = null, // null = single button
    val onConfirm: () -> Unit,
    val onTryAgain: (() -> Unit)? = null
)

package com.example.inprideexchange.componets.UpgradedToolBar

sealed class ProgressUiState {
    object None : ProgressUiState()
    object TopBar : ProgressUiState()
    object Card : ProgressUiState()
}

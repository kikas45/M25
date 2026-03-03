package com.example.inprideexchange.networks.viewmodel

sealed class AuthUiEvent {
    data class Error(val message: String) : AuthUiEvent()
    object Loading : AuthUiEvent()
    object Idle : AuthUiEvent()
}


package com.example.inprideexchange.networks.viewmodel

sealed class RegisterUiEvent {
    data class ShowError(val message: String) : RegisterUiEvent()
    object OtpSent : RegisterUiEvent()
    object AccountExists : RegisterUiEvent()
}

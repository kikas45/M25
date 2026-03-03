package com.example.inprideexchange.networks.viewmodel

sealed class OtpEvent {
    object Success : OtpEvent()
    data class Error(val message: String) : OtpEvent()
}

package com.example.inprideexchange.networks.model

import com.google.gson.annotations.SerializedName

// == To login ===
data class LoginRequestDataModel(
    val email: String,
    val userPassword: String,
    val build_number: String,
    val remember_me: Boolean = false
)

//== TO create Account ==
data class CreateAccountRequest(
    val email: String,
    val userPassword: String,
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val phoneNumber: String,
    val bonusEmailCode: String,
    val build_number: String
)


// == for password update
data class UpdatePasswordRequest(
    @SerializedName("email") val email: String,
    @SerializedName("device_number") val deviceNumber: String,
    @SerializedName("device_name") val deviceName: String, // ✅ added
    @SerializedName("new_password") val newPassword: String
)


// == for verify login  after account unblock
data class VerifyOtpUnblockRequest(
    @SerializedName("email") val email: String,
    @SerializedName("otp") val otp: String,
    @SerializedName("device_number") val deviceNumber: String,
    @SerializedName("device_name") val deviceName: String, // ✅ add this
    @SerializedName("remember_me") val rememberMe: Boolean
)


////  for device verification
data class VerifyLoginDeviceRequest(
    @SerializedName("email") val email: String,
    @SerializedName("otp") val otp: String,
    @SerializedName("device_number") val deviceNumber: String,
    @SerializedName("device_name") val deviceName: String, // ✅ add this
    @SerializedName("remember_me") val rememberMe: Boolean
)


data class SendOtpForAccountRequest(
    val email: String,
    val build_number: String
)

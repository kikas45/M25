// ApiResponseBase.kt
package com.example.inprideexchange.networks.model

data class ApiResponseBase(
    val status: String? = null,
    val message: String? = null,
    val error: String? = null
)


//  == FOR LOGIN ===
data class SessionData(
    val token: String?,
    val expires_at: Long?
)
data class LoginResponse(
    val status: String?,
    val message: String?,
    val user_id: String?,
    val session: SessionData?,
    val step: String?,
    val error: String?
)
//  == FOR LOGIN ===




data class OtpResponse(
    val success: Boolean? = null,
    val status: String? = null,
    val message: String? = null,
    val token: String? = null,
    val expires_in: Int? = null,
    val error: String? = null
)


data class CreateAccountResponse(
    val status: String?,
    val message: String?,
    val userMail: String?,
    val userId: String?,
    val sessionToken: String?,
    val error: String?

)

data class CheckUserRawResponse(
    val exists: Boolean = false,
    val status: String? = null,
    val message: String? = null,
    val error: String? = null
)



// == For password update
data class PasswordResponse(
    val success: Boolean? = null,
    val message: String? = null,
    val error: String? = null
)






// UserAuthApi.kt
package com.example.inprideexchange.networks.api

import com.example.inprideexchange.networks.model.*
import com.example.inprideexchange.networks.model.CreateAccountRequest
import com.example.inprideexchange.networks.model.LoginRequestDataModel
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface UserAuthApi {

    //++TO CHECK USER ===
    @POST("userAuthAPI/check-user")
    suspend fun checkUserExistence(
        @Body body: Map<String, String>
    ): CheckUserRawResponse


    //==FOR LOGIN===
    @POST("userAuthAPI/login")
    suspend fun loginUser(
        @Body request: LoginRequestDataModel
    ): LoginResponse


    @POST("userAuthAPI/silent-login")
    suspend fun silentLogin(
        @Body body: Map<String, String>,
        @Header("Authorization") token: String
    ): ApiResponseBase

    @POST("userAuthAPI/logout")
    suspend fun logoutUser(
        @Body body: Map<String, String>,
        @Header("Authorization") token: String
    ): ApiResponseBase

    @POST("sendOTPForAccountRegistration/send-otp-for-acc")
    suspend fun sendOtp(
        @Body body: Map<String, String>
    ): OtpResponse

    @POST("sendOTPForAccountRegistration/send-otp-for-acc")
    suspend fun sendOtpForAccount(
        @Body request: SendOtpForAccountRequest
    ): OtpResponse




    @POST("sendOTPForAccountRegistration/verify-otp-for-acc")
    suspend fun verifyOtp(
        @Body body: Map<String, String>
    ): OtpResponse


    //++FOR CRAETE ACCOUNT
    @POST("createNewUserAccount")
    suspend fun createNewAccount(
        @Body request: CreateAccountRequest,
        @Header("Authorization") token: String
    ): CreateAccountResponse


    // == For password Update and Device Management ==
    @POST("verifyLoginStateOrPasswordUpdate/send-otp-for-device-n-update")
    suspend fun sendOtpForDevice(
        @Body body: Map<String, String>
    ): OtpResponse



    @POST("verifyLoginStateOrPasswordUpdate/verify-login-device")
    suspend fun verifyLoginDevice(
        @Body request: VerifyLoginDeviceRequest
    ): LoginResponse



    @POST("verifyLoginStateOrPasswordUpdate/verify-otp-and-login-session-after-acc-unblock")
    suspend fun verifyOtpAndLoginAfterUnblock(
        @Body request: VerifyOtpUnblockRequest
    ): LoginResponse



    @POST("verifyLoginStateOrPasswordUpdate/verify-otp-for-password-reset")
    suspend fun verifyOtpForPasswordReset(
        @Body body: Map<String, String>
    ): OtpResponse


    @POST("verifyLoginStateOrPasswordUpdate/update-password")
    suspend fun updatePasswordWithToken(
        @Body request: UpdatePasswordRequest,
        @Header("Authorization") token: String
    ): PasswordResponse


}

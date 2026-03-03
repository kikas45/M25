package com.example.snappay.inprideexchange.repository

import com.example.inprideexchange.networks.api.UserAuthApi
import com.example.inprideexchange.networks.api.parseErrorBody
import com.example.inprideexchange.networks.di.NetworkService
import com.example.inprideexchange.networks.model.ApiResponseBase
import com.example.inprideexchange.networks.model.CheckUserRawResponse
import com.example.inprideexchange.networks.model.CreateAccountRequest
import com.example.inprideexchange.networks.model.CreateAccountResponse
import com.example.inprideexchange.networks.model.LoginRequestDataModel
import com.example.inprideexchange.networks.model.LoginResponse
import com.example.inprideexchange.networks.model.OtpResponse
import com.example.inprideexchange.networks.model.PasswordResponse
import com.example.inprideexchange.networks.model.SendOtpForAccountRequest
import com.example.inprideexchange.networks.model.UpdatePasswordRequest
import com.example.inprideexchange.networks.model.VerifyLoginDeviceRequest
import com.example.inprideexchange.networks.model.VerifyOtpUnblockRequest
import retrofit2.HttpException


class AuthRepository(
    private val api: UserAuthApi = NetworkService.userAuthApi // inject manually
) {

    suspend fun checkUserExistence(email: String): Result<CheckUserRawResponse> {
        return try {
            val body = mapOf("email" to email)
            Result.success(api.checkUserExistence(body))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<CheckUserRawResponse>(e)?.let {
                    return Result.success(it)
                }
            }
            Result.failure(e)
        }
    }


    //  ==== FOR LOGIN ====

    suspend fun loginUser(
        email: String,
        password: String,
        buildNumber: String,
        rememberMe: Boolean
    ): Result<LoginResponse> {
        return try {
            val request = LoginRequestDataModel(email, password, buildNumber, rememberMe)
            Result.success(api.loginUser(request))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<LoginResponse>(e)?.let {
                    return Result.success(it)
                }
            }
            Result.failure(e)
        }
    }

    //  ==== FOR LOGIN ====


    suspend fun silentLogin(
        email: String,
        buildNumber: String,
        token: String
    ): Result<ApiResponseBase> {
        return try {
            val body = mapOf(
                "email" to email,
                "build_number" to buildNumber
            )
            Result.success(api.silentLogin(body, "Bearer $token"))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<ApiResponseBase>(e)?.let {
                    return Result.success(it)
                }
            }
            Result.failure(e)
        }
    }

    suspend fun logoutUser(
        email: String,
        buildNumber: String,
        token: String
    ): Result<ApiResponseBase> {
        return try {
            val body = mapOf(
                "email" to email,
                "build_number" to buildNumber
            )
            Result.success(api.logoutUser(body, "Bearer $token"))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<ApiResponseBase>(e)?.let {
                    return Result.success(it)
                }
            }
            Result.failure(e)
        }
    }

    suspend fun sendOtp(email: String, buildNumber: String): Result<OtpResponse> {
        return try {
            val body = mapOf(
                "email" to email,
                "build_number" to buildNumber
            )
            Result.success(api.sendOtp(body))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<OtpResponse>(e)?.let {
                    return Result.success(it.copy(success = false))
                }
            }
            Result.failure(e)
        }
    }





    suspend fun sendOtpForAccount(email: String, buildNumber: String): Result<OtpResponse> {
        return try {
            val request = SendOtpForAccountRequest(email, buildNumber)
            Result.success(api.sendOtpForAccount(request))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<OtpResponse>(e)?.let {
                    return Result.success(it.copy(success = false))
                }
            }
            Result.failure(e)
        }
    }




    suspend fun verifyOtp(email: String, buildNumber: String, otp: String): Result<OtpResponse> {
        return try {
            val body = mapOf(
                "email" to email,
                "build_number" to buildNumber,
                "otp" to otp
            )
            Result.success(api.verifyOtp(body))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<OtpResponse>(e)?.let {
                    return Result.success(it.copy(success = false))
                }
            }
            Result.failure(e)
        }
    }


    suspend fun createNewUserAccount(
        email: String,
        userPassword: String,
        firstName: String,
        middleName: String,
        lastName: String,
        phoneNumber: String,
        bonusEmailCode: String,
        buildNumber: String,
        token: String
    ): Result<CreateAccountResponse> {
        return try {
            val request = CreateAccountRequest(
                email = email,
                userPassword = userPassword,
                firstName = firstName,
                middleName = middleName,
                lastName = lastName,
                phoneNumber = phoneNumber,
                bonusEmailCode = bonusEmailCode,
                build_number = buildNumber
            )
            Result.success(api.createNewAccount(request, "Bearer $token"))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<CreateAccountResponse>(e)?.let {
                    return Result.success(it)
                }
            }
            Result.failure(e)
        }
    }



    /////  == For device update management
    /////  == For device update management
    /////  == For device update management
    /////  == For device update management
    suspend fun sendOtpForDevice(email: String, deviceNumber: String): Result<OtpResponse> {
        return try {
            val body = mapOf(
                "email" to email,
                "device_number" to deviceNumber
            )
            Result.success(api.sendOtpForDevice(body))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<OtpResponse>(e)?.let {
                    return Result.success(it.copy(success = false))
                }
            }
            Result.failure(e)
        }
    }




    suspend fun verifyLoginDevice(
        email: String,
        otp: String,
        deviceNumber: String,
        deviceName: String,
        rememberMe: Boolean
    ): Result<LoginResponse> {
        return try {
            val request = VerifyLoginDeviceRequest(
                email = email,
                otp = otp,
                deviceNumber = deviceNumber,
                deviceName = deviceName,
                rememberMe = rememberMe
            )
            Result.success(api.verifyLoginDevice(request))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<LoginResponse>(e)?.let {
                    return Result.success(it)
                }
            }
            Result.failure(e)
        }
    }


    suspend fun verifyOtpAndLoginAfterUnblock(
        email: String,
        otp: String,
        deviceNumber: String,
        deviceName: String,
        rememberMe: Boolean
    ): Result<LoginResponse> {
        return try {
            val request = VerifyOtpUnblockRequest(
                email = email,
                otp = otp,
                deviceNumber = deviceNumber,
                deviceName = deviceName,
                rememberMe = rememberMe
            )
            Result.success(api.verifyOtpAndLoginAfterUnblock(request))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<LoginResponse>(e)?.let {
                    return Result.success(it)
                }
            }
            Result.failure(e)
        }
    }




    suspend fun verifyOtpForPasswordReset(
        email: String,
        otp: String,
        deviceNumber: String
    ): Result<OtpResponse> {
        return try {
            val body = mapOf(
                "email" to email,
                "otp" to otp,
                "device_number" to deviceNumber
            )
            Result.success(api.verifyOtpForPasswordReset(body))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<OtpResponse>(e)?.let {
                    return Result.success(it.copy(success = false))
                }
            }
            Result.failure(e)
        }
    }



    suspend fun updatePasswordWithToken(
        token: String,
        email: String,
        deviceNumber: String,
        deviceName: String,
        newPassword: String
    ): Result<PasswordResponse> {
        return try {
            val body = UpdatePasswordRequest(
                email = email,
                deviceNumber = deviceNumber,
                deviceName = deviceName,
                newPassword = newPassword
            )
            Result.success(api.updatePasswordWithToken(body, "Bearer $token"))
        } catch (e: Exception) {
            if (e is HttpException) {
                parseErrorBody<PasswordResponse>(e)?.let {
                    return Result.success(it)
                }
            }
            Result.failure(e)
        }
    }




}

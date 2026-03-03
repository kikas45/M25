/*
package com.example.inprideexchange.networks.viewmodel

import androidx.lifecycle.*
import com.example.inprideexchange.networks.model.ApiResponseBase
import com.example.inprideexchange.networks.model.CheckUserRawResponse
import com.example.inprideexchange.networks.model.CreateAccountResponse
import com.example.inprideexchange.networks.model.LoginResponse
import com.example.inprideexchange.networks.model.OtpResponse
import com.example.inprideexchange.networks.model.PasswordResponse
import com.example.snappay.inprideexchange.repository.AuthRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow

class AuthViewModel222(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {


  //  private val _checkUserResult = MutableLiveData<Result<CheckUserRawResponse>>()
  //  val checkUserResult: LiveData<Result<CheckUserRawResponse>> = _checkUserResult


    private val _checkUserResult = MutableSharedFlow<Result<CheckUserRawResponse>>()
    val checkUserResult = _checkUserResult.asSharedFlow()



    private val _loginResult = MutableLiveData<Result<LoginResponse>>()
    val loginResult: LiveData<Result<LoginResponse>> = _loginResult

    private val _silentLoginResult = MutableLiveData<Result<ApiResponseBase>>()
    val silentLoginResult: LiveData<Result<ApiResponseBase>> = _silentLoginResult

    private val _logoutResult = MutableLiveData<Result<ApiResponseBase>>()
    val logoutResult: LiveData<Result<ApiResponseBase>> = _logoutResult

    private val _sendOtpResult = MutableLiveData<Result<OtpResponse>>()
    val sendOtpResult: LiveData<Result<OtpResponse>> = _sendOtpResult

    private val _verifyOtpResult = MutableLiveData<Result<OtpResponse>>()
    val verifyOtpResult: LiveData<Result<OtpResponse>> = _verifyOtpResult

    private val _createAccountResult = MutableLiveData<Result<CreateAccountResponse>>()
    val createAccountResult: LiveData<Result<CreateAccountResponse>> = _createAccountResult


    private val _sendOtpForDeviceResult = MutableLiveData<Result<OtpResponse>>()
    val sendOtpForDeviceResult: LiveData<Result<OtpResponse>> = _sendOtpForDeviceResult

    private val _verifyLoginDeviceResult = MutableLiveData<Result<LoginResponse>>()
    val verifyLoginDeviceResult: LiveData<Result<LoginResponse>> = _verifyLoginDeviceResult



    private val _verifyOtpUnblockResult = MutableLiveData<Result<LoginResponse>>()
    val verifyOtpUnblockResult: LiveData<Result<LoginResponse>> = _verifyOtpUnblockResult


    private val _verifyOtpForPasswordResetResult = MutableLiveData<Result<OtpResponse>>()
    val verifyOtpForPasswordResetResult: LiveData<Result<OtpResponse>> = _verifyOtpForPasswordResetResult


    private val _updatePasswordResult = MutableLiveData<Result<PasswordResponse>>()
    val updatePasswordResult: LiveData<Result<PasswordResponse>> = _updatePasswordResult



*/
/*
    fun checkUserExistence(email: String) {
        viewModelScope.launch {
            _checkUserResult.value = repository.checkUserExistence(email)
        }
    }
*//*




    fun checkUserExistence(email: String) {
        viewModelScope.launch {
            val result = repository.checkUserExistence(email)
            _checkUserResult.emit(result) // Always emits a new event
        }
    }


    fun loginUser(email: String, password: String, buildNumber: String, rememberMe: Boolean) {
        viewModelScope.launch {
            _loginResult.value = repository.loginUser(email, password, buildNumber, rememberMe)
        }
    }

    fun silentLogin(email: String, buildNumber: String, token: String) {
        viewModelScope.launch {
            _silentLoginResult.value = repository.silentLogin(email, buildNumber, token)
        }
    }

    fun logoutUser(email: String, buildNumber: String, token: String) {
        viewModelScope.launch {
            _logoutResult.value = repository.logoutUser(email, buildNumber, token)
        }
    }

    fun sendOtp(email: String, buildNumber: String) {
        viewModelScope.launch {
            _sendOtpResult.value = repository.sendOtp(email, buildNumber)
        }
    }

    fun verifyOtp(email: String, buildNumber: String, otp: String) {
        viewModelScope.launch {
            _verifyOtpResult.value = repository.verifyOtp(email, buildNumber, otp)
        }
    }

    fun createNewUserAccount(
        email: String,
        userPassword: String,
        firstName: String,
        middleName: String,
        lastName: String,
        phoneNumber: String,
        bonusEmailCode: String,
        buildNumber: String,
        token: String
    ) {
        viewModelScope.launch {
            _createAccountResult.value = repository.createNewUserAccount(
                email,
                userPassword,
                firstName,
                middleName,
                lastName,
                phoneNumber,
                bonusEmailCode,
                buildNumber,
                token
            )
        }
    }


    // == FOR Update Management
    // == FOR Update Management
    // == FOR Update Management
    // == FOR Update Management
    fun sendOtpForDevice(email: String, deviceNumber: String) {
        viewModelScope.launch {
            _sendOtpForDeviceResult.value = repository.sendOtpForDevice(email, deviceNumber)
        }
    }

    //  this one , let work on it

    fun verifyLoginDevice(email: String, otp: String, deviceNumber: String, deviceName: String,  rememberMe: Boolean = false) {
        viewModelScope.launch {
            _verifyLoginDeviceResult.value =
                repository.verifyLoginDevice(email, otp,  deviceNumber, deviceName, rememberMe, )
        }
    }




    fun verifyOtpAndLoginAfterUnblock(email: String, otp: String, deviceNumber: String, deviceName: String,rememberMe: Boolean = false) {
        viewModelScope.launch {
            val result = repository.verifyOtpAndLoginAfterUnblock(email, otp,  deviceNumber, deviceName, rememberMe, )
            _verifyOtpUnblockResult.postValue(result)
        }
    }


    fun verifyOtpForPasswordReset(email: String, otp: String, device_number: String) {
        viewModelScope.launch {
            _verifyOtpForPasswordResetResult.value =
                repository.verifyOtpForPasswordReset(email, otp, device_number)
        }
    }


    fun updatePasswordWithToken(
        token: String,
        email: String,
        deviceNumber: String,
        deviceName: String,
        newPassword: String
    ) {
        viewModelScope.launch {
            _updatePasswordResult.value =
                repository.updatePasswordWithToken(token, email, deviceNumber, deviceName, newPassword)
        }
    }



}
*/

package com.example.inprideexchange.networks.viewmodel

import android.annotation.SuppressLint
import androidx.lifecycle.*
import com.example.inprideexchange.networks.model.ApiResponseBase
import com.example.inprideexchange.networks.model.CheckUserRawResponse
import com.example.inprideexchange.networks.model.CreateAccountResponse
import com.example.inprideexchange.networks.model.LoginResponse
import com.example.inprideexchange.networks.model.OtpResponse
import com.example.inprideexchange.networks.model.PasswordResponse
import com.example.snappay.inprideexchange.repository.AuthRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class AuthViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {


    ////// Timer state/////

    private val TOTAL_TIME = 1 * 60 // 30 minutes

    private var timerStarted = false

    /* -------- RAW TIMER STATE -------- */

    private val _timeLeft = MutableStateFlow(TOTAL_TIME)
    val timeLeft: StateFlow<Int> = _timeLeft.asStateFlow()

    val timerRunning: StateFlow<Boolean> =
        timeLeft.map { it > 0 }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                true
            )

    /* -------- FORMATTED TIME -------- */

    @SuppressLint("DefaultLocale")
    val formattedTime: StateFlow<String> =
        timeLeft.map { seconds ->
            String.format(
                "%02d:%02d",
                seconds / 60,
                seconds % 60
            )
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            "30:00"
        )

    private var timerJob: Job? = null

    /* -------- TIMER CONTROL -------- */

    fun startOtpTimer() {
        if (timerJob != null) return   // ✅ already running → DO NOTHING

        timerJob = viewModelScope.launch {
            while (_timeLeft.value > 0) {
                delay(1_000)
                _timeLeft.value -= 1
            }
        }
    }

    fun resetOtpTimer() {
        startOtpTimer()
    }


    fun stopOtpTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    override fun onCleared() {
        timerJob?.cancel()
        super.onCleared()
    }
    ////// Timer state/////


    private val _checkUserResult = MutableSharedFlow<Result<CheckUserRawResponse>>()
    val checkUserResult = _checkUserResult.asSharedFlow()


    private val _sendOtpResult = MutableSharedFlow<Result<OtpResponse>>()
    val sendOtpResult = _sendOtpResult.asSharedFlow()


    private val _verifyOtpResult = MutableSharedFlow<Result<OtpResponse>>()
    val verifyOtpResult = _verifyOtpResult.asSharedFlow()


   // private val _loginResult = MutableLiveData<Result<LoginResponse>>()
   // val loginResult: LiveData<Result<LoginResponse>> = _loginResult

    private val _loginResult = MutableSharedFlow<Result<LoginResponse>>()
    val loginResult = _loginResult.asSharedFlow()




    private val _silentLoginResult = MutableLiveData<Result<ApiResponseBase>>()
    val silentLoginResult: LiveData<Result<ApiResponseBase>> = _silentLoginResult

    private val _logoutResult = MutableLiveData<Result<ApiResponseBase>>()
    val logoutResult: LiveData<Result<ApiResponseBase>> = _logoutResult


    private val _createAccountResult = MutableSharedFlow<Result<CreateAccountResponse>>()
    val createAccountResult = _createAccountResult.asSharedFlow()


    private val _sendOtpForDeviceResult = MutableSharedFlow<Result<OtpResponse>>()
    val sendOtpForDeviceResult = _sendOtpForDeviceResult.asSharedFlow()


   // private val _sendOtpForDeviceResult = MutableLiveData<Result<OtpResponse>>()
   // val sendOtpForDeviceResult: LiveData<Result<OtpResponse>> = _sendOtpForDeviceResult

    private val _verifyLoginDeviceResult = MutableLiveData<Result<LoginResponse>>()
    val verifyLoginDeviceResult: LiveData<Result<LoginResponse>> = _verifyLoginDeviceResult


    private val _verifyOtpUnblockResult = MutableLiveData<Result<LoginResponse>>()
    val verifyOtpUnblockResult: LiveData<Result<LoginResponse>> = _verifyOtpUnblockResult


    private val _verifyOtpForPasswordResetResult = MutableLiveData<Result<OtpResponse>>()
    val verifyOtpForPasswordResetResult: LiveData<Result<OtpResponse>> =
        _verifyOtpForPasswordResetResult


    private val _updatePasswordResult = MutableLiveData<Result<PasswordResponse>>()
    val updatePasswordResult: LiveData<Result<PasswordResponse>> = _updatePasswordResult


    fun checkUserExistence(email: String) {
        viewModelScope.launch {
            val result = repository.checkUserExistence(email)
            _checkUserResult.emit(result) // Always emits a new event
        }
    }


    fun loginUser(email: String, password: String, buildNumber: String, rememberMe: Boolean) {
        viewModelScope.launch {
            _loginResult.emit(repository.loginUser(email, password, buildNumber, rememberMe))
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
            _sendOtpResult.emit(repository.sendOtp(email, buildNumber))
        }
    }


    fun verifyOtp(email: String, buildNumber: String, otp: String) {
        viewModelScope.launch {
            val result = repository.verifyOtp(email, buildNumber, otp)
            _verifyOtpResult.emit(result)
        }
    }


    fun resendOtp(email: String, buildNumber: String) {
        viewModelScope.launch {
            val request = repository.sendOtp(email, buildNumber)
            _sendOtpResult.emit(request)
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
            _createAccountResult.emit(
                repository.createNewUserAccount(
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
            )
        }
    }


    // == FOR Update Management
    // == FOR Update Management
    fun sendOtpForDevice(email: String, deviceNumber: String) {
        viewModelScope.launch {
            _sendOtpForDeviceResult.emit( repository.sendOtpForDevice(email, deviceNumber))
        }
    }

    //  this one , let work on it

    fun verifyLoginDevice(
        email: String,
        otp: String,
        deviceNumber: String,
        deviceName: String,
        rememberMe: Boolean = false
    ) {
        viewModelScope.launch {
            _verifyLoginDeviceResult.value =
                repository.verifyLoginDevice(email, otp, deviceNumber, deviceName, rememberMe)
        }
    }


    fun verifyOtpAndLoginAfterUnblock(
        email: String,
        otp: String,
        deviceNumber: String,
        deviceName: String,
        rememberMe: Boolean = false
    ) {
        viewModelScope.launch {
            val result = repository.verifyOtpAndLoginAfterUnblock(
                email,
                otp,
                deviceNumber,
                deviceName,
                rememberMe,
            )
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
                repository.updatePasswordWithToken(
                    token,
                    email,
                    deviceNumber,
                    deviceName,
                    newPassword
                )
        }
    }


}
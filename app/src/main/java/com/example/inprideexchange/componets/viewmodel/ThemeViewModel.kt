package com.example.inprideexchange.componets.viewmodel

import android.app.Application
import android.os.Build
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.appThemeScreen.ThemePreferenceDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.math.pow

class ThemeViewModel(application: Application) : AndroidViewModel(application) {

    private val themePreference = ThemePreferenceDataStore(application)
    private val navPreference = NavigationPreferenceDataStore(application)

    private val _currentTheme = MutableStateFlow(ThemePreferenceDataStore.AppTheme.SYSTEM)
    val currentTheme: StateFlow<ThemePreferenceDataStore.AppTheme> = _currentTheme.asStateFlow()


    private val _currentColorScheme = MutableStateFlow(
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
            ThemePreferenceDataStore.AppColorScheme.DYNAMIC
        else
            ThemePreferenceDataStore.AppColorScheme.ORANGE
    )
    val currentColorScheme: StateFlow<ThemePreferenceDataStore.AppColorScheme> = _currentColorScheme.asStateFlow()


    private val _lastSource = MutableStateFlow("")
    val lastSource: StateFlow<String> = _lastSource.asStateFlow()

    // In ThemeViewModel
    var tempUserPassword: String? = null


    init {
        viewModelScope.launch {
            themePreference.getTheme.collect { savedTheme ->
                _currentTheme.value = savedTheme
            }
        }
        viewModelScope.launch {
            themePreference.getColorScheme.collect { savedColor ->
                _currentColorScheme.value = savedColor
            }
        }
        viewModelScope.launch {
            navPreference.getLastSource.collect { route ->
                _lastSource.value = route
            }
        }
    }

    fun setTheme(theme: ThemePreferenceDataStore.AppTheme) {
        viewModelScope.launch {
            themePreference.saveTheme(theme)
        }
    }

    fun setColorScheme(color: ThemePreferenceDataStore.AppColorScheme) {
        viewModelScope.launch {
            themePreference.saveColorScheme(color)
        }
    }



    fun saveSource(route: String) {
        viewModelScope.launch {
            navPreference.saveLastSource(route)
        }
    }


    //  old use case , later remove it
    fun navigateTo(screen: String) {
        viewModelScope.launch {
            _navigationEvent.emit(screen)
        }
    }



    ///  THE NEW NAVIGATION



    enum class NavigationDirection {
        FORWARD,
        BACK
    }

    private val _navigationDirection =
        MutableStateFlow(NavigationDirection.FORWARD)
    val navigationDirection: StateFlow<NavigationDirection> =
        _navigationDirection.asStateFlow()

    private val _navigationEvent = MutableSharedFlow<String>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    fun navigateForward(route: String) {
        viewModelScope.launch {
            _navigationDirection.value = NavigationDirection.FORWARD
            _navigationEvent.emit(route)
        }
    }

    fun navigateBack(route: String) {
        viewModelScope.launch {
            _navigationDirection.value = NavigationDirection.BACK
            _navigationEvent.emit(route)
        }
    }



    ///  THE NEW NAVIGATION


    ////  set up circular image animation
    // ✅ Animation progress for avatar

    private val _avatarProgress = MutableStateFlow(0f)
    val avatarProgress: StateFlow<Float> = _avatarProgress.asStateFlow()
    private var hasAnimated = false


    fun startAvatarAnimation(durationMillis: Long = 1500) {
        if (hasAnimated) return
        hasAnimated = true

        viewModelScope.launch {
            val steps = 60
            val delayTime = durationMillis / steps.toLong()

            repeat(steps) { step ->
                val t = step / steps.toFloat()
                val easedProgress = 1 - (1 - t).pow(6) // Quadratic ease-out
                _avatarProgress.value = easedProgress.coerceAtMost(1f)
                delay(delayTime)
            }

            _avatarProgress.value = 1f
        }

    }



}
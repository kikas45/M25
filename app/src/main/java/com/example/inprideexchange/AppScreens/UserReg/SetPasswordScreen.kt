package com.example.inprideexchange.AppScreens.UserReg

import android.os.Build
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.componets.customTexts.ErrorText
import com.example.inprideexchange.componets.buttons.SmartProgressBarButton
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.customDailogs.PopDialogController
import com.example.inprideexchange.componets.customInputFields.NumericPasswordField
import com.example.inprideexchange.componets.MajorLayoutWrappers.BaseStandardScreen
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.networks.viewmodel.AuthViewModel


@Composable
fun SetPasswordScreen(themeViewModel: ThemeViewModel) {
    val authViewModel: AuthViewModel = viewModel()

    val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current

    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var confirmTouched by rememberSaveable { mutableStateOf(false) }

    val dataStore = remember { NavigationPreferenceDataStore(context) }

    val email by dataStore.getEncrypted(Constants.USER_EMAIL).collectAsState(initial = "")

    val firstName by dataStore.getEncrypted(Constants.USER_FIRST_NAME).collectAsState(initial = "")
    val middleName by dataStore.getEncrypted(Constants.USER_MIDDLE_NAME).collectAsState(initial = "")
    val lastName by dataStore.getEncrypted(Constants.USER_LAST_NAME).collectAsState(initial = "")
    val phone by dataStore.getEncrypted(Constants.USER_PHONE).collectAsState(initial = "")
    val referral by dataStore.getEncrypted(Constants.USER_REFERRAL).collectAsState(initial = "")
    val token by dataStore.getEncrypted(Constants.account_auth_creation_token).collectAsState(initial = "")


    // Password is valid if both are non-empty, match, and confirmPassword has 6 digits
    val isPasswordValid =
        password.length == 6 &&
                confirmPassword.length == 6 &&
                password == confirmPassword &&
                !hasRepeatedOrConsecutiveDigits(password)


    // Show error if user has touched confirm field and passwords do not match
    val passwordsMatch = password == confirmPassword
    val hasInvalidPattern = password.length == 6 && hasRepeatedOrConsecutiveDigits(password)

    val showMismatchError = confirmTouched && confirmPassword.length == 6 && !passwordsMatch

    val showPatternError =
        confirmTouched && password.length == 6 && passwordsMatch && hasInvalidPattern


    // ---------- Loading / UI lock states ----------
    var isLoading by rememberSaveable { mutableStateOf(false) }
    var isUiLocked by rememberSaveable { mutableStateOf(false) }

    // ---------- Observe network callbacks ----------
    ObserveCreateAccCallbacks(
        authViewModel = authViewModel,
        onSuccess = {
            isLoading = false
            isUiLocked = false
            // Navigate on success
            themeViewModel.navigateTo(Constants.AutoLoginSettingsScreen)
            themeViewModel.saveSource(Constants.SetPasswordScreen)
        },
        onError = {
            isLoading = false
            isUiLocked = false
        },
        onFinished = {
            isLoading = false
            isUiLocked = false
        }
    )


    BaseStandardScreen(
        onBack = {
            themeViewModel.navigateTo(Constants.RegisterUserEmail)
            keyboardController?.hide()
        },
        helpText = "Secure account",
        showTopProgress = isLoading
    ) {

        // Global Pop Dialog Host
        GlobalPopDialogHost()


        Column(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth(UtilityScreenSize.adaptiveWidthFraction())
                .padding(horizontal = UtilityScreenSize.adaptiveMargin(24.dp, 48.dp)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(16.dp, 32.dp)))

            Text(
                text = "The password should contain numbers that cannot be repeated or consecutive.",
                fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 26.sp),
                lineHeight = UtilityScreenSize.adaptiveLineHeight(22.sp, 40.sp),
                textAlign = TextAlign.Justify,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            )

            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(44.dp, 60.dp)))


            NumericPasswordField(
                value = password,
                onValueChange = { password = it },
                label = "Enter 6-digit Password",
                autoFocus = true,
                modifier = Modifier.fillMaxWidth()
            )


            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(30.dp, 50.dp)))


            NumericPasswordField(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    confirmTouched = true
                },
                label = "Confirm 6-digit Password",
                autoFocus = false,
                modifier = Modifier.fillMaxWidth()
            )

            ErrorText(
                text = when {
                    showMismatchError -> "Passwords do not match"
                    showPatternError -> "Password cannot contain repeated or consecutive numbers"
                    else -> ""
                },
                visible = showMismatchError || showPatternError
            )

            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(24.dp, 48.dp)))


            SmartProgressBarButton(
                text = "Continue",
                isEnabled = isPasswordValid && !isUiLocked,
                isLoading = isLoading,
                onClick = {
                    if (isUiLocked) return@SmartProgressBarButton
                    keyboardController?.hide()
                    isUiLocked = true
                    isLoading = true

                    // Make network request
                    val buildNumber = Build.ID + Build.DEVICE

                    if (email.isBlank() || token.isBlank()) {
                        PopDialogController.show(
                            message = "Missing account data. Please restart registration.",
                            confirmText = "Okay"
                        )
                        isLoading = false
                        isUiLocked = false
                        return@SmartProgressBarButton
                    }

                    authViewModel.createNewUserAccount(
                        email = email,
                        userPassword = password,
                        firstName = firstName,
                        middleName = middleName,
                        lastName = lastName,
                        phoneNumber = phone,
                        bonusEmailCode = referral,
                        buildNumber = buildNumber,
                        token = token
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )




            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(32.dp, 48.dp)))
        }
    }
}


private fun hasRepeatedOrConsecutiveDigits(password: String): Boolean {
    if (password.length != 6) return true

    var repeatCount = 1

    for (i in 1 until password.length) {

        val prevChar = password[i - 1]
        val currChar = password[i]

        // 🔴 Count repeated digits
        if (currChar == prevChar) {
            repeatCount++
            if (repeatCount >= 3) return true   // ❌ 3+ repeated digits
        } else {
            repeatCount = 1
        }

        // 🔴 Check consecutive increasing digits (e.g. 1,2,3)
        val prevDigit = prevChar.digitToIntOrNull()
        val currDigit = currChar.digitToIntOrNull()

        if (prevDigit != null && currDigit != null) {
            if (currDigit == prevDigit + 1) return true
        }
    }

    return false // ✅ Valid password
}

@Composable
private fun ObserveCreateAccCallbacks(
    authViewModel: AuthViewModel,
    onSuccess: () -> Unit,
    onError: () -> Unit,
    onFinished: () -> Unit,
) {
    val context = LocalContext.current

    // listen to call back from create account
    LaunchedEffect(authViewModel) {
        authViewModel.createAccountResult.collect { result ->

            result.onSuccess { response ->

                val message = response.message ?: "No message"
                val error = response.error ?: "No error"
                val userMail = response.userMail ?: "No error"
                val userId = response.userId ?: "No error"
                val sessionToken = response.sessionToken ?: "No error"


                if (userId.isNotEmpty() && userMail.isNotEmpty() && sessionToken.isNotEmpty() && message == Constants.User_Account_Created_Successfully) {
                    //  saveToEncryptedPrefs(requireContext(), userId, userMail, sessionToken)
                    PopDialogController.show(
                        message = message,
                        confirmText = "Okay"
                    )

                } else {

                    if (userMail.isEmpty() || sessionToken.isEmpty()) {
                        PopDialogController.show(
                            message = "No session token",
                            confirmText = "Okay"
                        )
                    } else {
                        PopDialogController.show(
                            message = error,
                            confirmText = "Okay"
                        )
                    }

                }

                onFinished()
            }.onFailure { throwable ->
                val message = "Unexpected error occurred: " + throwable.message
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()

                PopDialogController.show(
                    message = message,
                    confirmText = "Okay"
                )

                onError()
                onFinished()
            }
        }
    }
}



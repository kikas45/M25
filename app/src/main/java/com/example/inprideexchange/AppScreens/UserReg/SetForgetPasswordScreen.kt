package com.example.inprideexchange.AppScreens.UserReg

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.buttons.SmartBlueButton
import com.example.inprideexchange.componets.customTexts.ErrorText
import com.example.inprideexchange.componets.customInputFields.NumericPasswordField
import com.example.inprideexchange.componets.layoutWrappers.BaseLongUIScreen
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel


@Composable
fun SetForgetPasswordScreen(themeViewModel: ThemeViewModel) {

    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    var confirmTouched by rememberSaveable { mutableStateOf(false) }

    // Password is valid if both are non-empty, match, and confirmPassword has 6 digits
    val isPasswordValid =
        password.length == 6 &&
                confirmPassword.length == 6 &&
                password == confirmPassword &&
                !hasRepeatedOrConsecutiveDigits(password)



    // Show error if user has touched confirm field and passwords do not match
    val passwordsMatch = password == confirmPassword
    val hasInvalidPattern = password.length == 6 && hasRepeatedOrConsecutiveDigits(password)

    val showMismatchError =
        confirmTouched && confirmPassword.length == 6 && !passwordsMatch

    val showPatternError =
        confirmTouched && password.length == 6 && passwordsMatch && hasInvalidPattern


    val colorScheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    BaseLongUIScreen(
        onBack = { themeViewModel.navigateTo(Constants.AutoLoginSettingsScreen) },
        helpText = "Secure account"
    ) {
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
                modifier = Modifier.fillMaxWidth().wrapContentHeight()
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

            SmartBlueButton(
                text = "Continue",
                isEnabled = isPasswordValid,
                onClick = { },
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

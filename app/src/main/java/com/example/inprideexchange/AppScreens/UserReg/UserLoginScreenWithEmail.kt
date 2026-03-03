package com.example.inprideexchange.AppScreens.UserReg

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.UserLoginComponets.CustomInputField
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_PHONE_16_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_TABLET_24_Dp
import com.example.inprideexchange.Utils.Utility
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.componets.customLogos.FourSureLogo
import com.example.inprideexchange.componets.buttons.SmartProgressBarButton
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.customTexts.ResponsiveTagline
import com.example.inprideexchange.componets.UpgradedToolBar.BaseHelperSmoothLayout
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.ui.theme.BrandText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun UserLoginWithEmailScreen(themeViewModel: ThemeViewModel) {
    val context = LocalContext.current
    var email by rememberSaveable { mutableStateOf("") }
    val isValidEmail = Utility.isValidEmail(email)
    val colorScheme = MaterialTheme.colorScheme
    val keyboardController = LocalSoftwareKeyboardController.current
    val lastSource by themeViewModel.lastSource.collectAsState()


    // ✅ Create your dataStore instance
    val dataStore = remember { NavigationPreferenceDataStore(context) }
    val scope = rememberCoroutineScope()


    // ---------- Loading state ----------
    var isLoading by rememberSaveable { mutableStateOf(false) }
    var isUiLocked by rememberSaveable { mutableStateOf(false) }



    BackHandler {
        funManageBackNavigation(themeViewModel, keyboardController, lastSource)
    }



    BaseHelperSmoothLayout(
        themeViewModel = themeViewModel,
        onBack = {
           funManageBackNavigation(themeViewModel, keyboardController, lastSource)
        },
        onHelp = {
            Toast.makeText(context, "Helper Clicked", Toast.LENGTH_SHORT).show()
        },
        helpText = "Need help?"
    ) {

        // Global Pop Dialog Host
        GlobalPopDialogHost()

        // Scrollable Column for nested scroll behavior
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = UtilityScreenSize.adaptiveWidth(
                        HORIZONTAL_PHONE_24_Dp.dp,
                        HORIZONTAL_TABLET_32_Dp.dp
                    ),
                    vertical = UtilityScreenSize.adaptiveHeight(
                        VERTICAL_PHONE_16_Dp.dp,
                        VERTICAL_TABLET_24_Dp.dp
                    )

                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            // 🔹 Top Section (Logo + Tagline + Input + Button)
            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(40.dp, 90.dp)))

/*
            FourSureLogo(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = 2.dp, x = 6.dp),
                verticalOffset = 3.dp,
                horizontalOffset = (-8).dp,
                height = 60.dp
            )
*/



            Text(
                text = buildAnnotatedString {

                    // Normal part
                    withStyle(
                        style = SpanStyle(
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium,
                        )
                    ) {
                        append("R")
                    }

                    // Primary colored part
                    withStyle(
                        style = SpanStyle(
                            color = BrandText.heroSecondary(),
                            fontWeight = FontWeight.Medium
                        )
                    ) {
                        append("30+")
                    }
                },
                style = typography.headlineSmall.copy(
                    fontSize = UtilityScreenSize.adaptiveFontSize(phoneSp = 40.sp, tabletSp = 100.sp),
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onBackground,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.fillMaxWidth()
            )






            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(8.dp, 15.dp)))

            ResponsiveTagline(
                text = "Simply The Best",
                phoneFontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                enableAnimation = false
            )

            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(50.dp, 120.dp)))

            CustomInputField(
                value = email,
                onValueChange = { email = it },
                placeholder = "Enter registered email",
                modifier = Modifier.fillMaxWidth(),
                isEmailField = true,
                autoFocus = true
            )

            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(24.dp, 32.dp)))

            SmartProgressBarButton(
                text = "Continue",
                isEnabled = isValidEmail,
                isLoading = isLoading,
                onClick = {
                    if (isUiLocked) return@SmartProgressBarButton

                    keyboardController?.hide()
                    isUiLocked = true
                    isLoading = true

                    // Save data and simulate network delay
                    scope.launch {
                        // Simulate API/network delay
                        delay(2000)

                        // Save form to DataStore
                        dataStore.putEncrypted(Constants.USER_EMAIL, email)

                        // Done loading
                        isLoading = false
                        isUiLocked = false

                        // Navigate to next screen
                        keyboardController?.hide()
                        themeViewModel.navigateForward(Constants.UserLoginWithPasswordScreen)
                        themeViewModel.saveSource(Constants.UserLoginWithEmailScreen)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            // Push bottom section to bottom if space allows
            Spacer(modifier = Modifier.weight(1f))

            // 🔹 Bottom Section (Join + Version)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(24.dp, 32.dp)))

                Text(
                    text = "I do not have an account yet?",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = colorScheme.onBackground.copy(alpha = 0.7f),
                        fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp),
                        fontWeight = FontWeight.Normal
                    )
                )

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(10.dp, 16.dp)))

                Text(
                    text = "Join R30+ World!",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = colorScheme.primary,
                        fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp),
                        fontWeight = FontWeight.SemiBold
                    ),
                    modifier = Modifier.clickable {
                        themeViewModel.navigateForward(Constants.RegisterUserEmail)
                        themeViewModel.saveSource(Constants.UserLoginWithEmailScreen)
                    }
                )

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(35.dp, 50.dp)))

                Text(
                    text = "Version 1.0.0 (C) 2024",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = colorScheme.onSurfaceVariant,
                        fontSize = UtilityScreenSize.adaptiveFontSize(12.sp, 16.sp),
                        fontWeight = FontWeight.Normal
                    )
                )

                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(16.dp, 24.dp)))
            }
        }
    }
}

private fun funManageBackNavigation(
    themeViewModel: ThemeViewModel,
    keyboardController: SoftwareKeyboardController?,
    lastSource: String
) {
    keyboardController?.hide()

    if (lastSource == Constants.RegisterUserEmail) {
        themeViewModel.navigateBack(Constants.RegisterUserEmail)
    } else if (lastSource == Constants.UserLoginWithPasswordScreen) {
        themeViewModel.navigateBack(Constants.WelcomePageScreen)
        themeViewModel.saveSource("")
    } else {
        themeViewModel.navigateBack(Constants.WelcomePageScreen)
        themeViewModel.saveSource("")
    }

}

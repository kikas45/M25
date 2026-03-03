package com.example.inprideexchange.AppScreens.UserReg

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.componets.buttons.SmartProgressBarButton
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen_No_Delay_Progress_State
import com.example.inprideexchange.componets.customInputFields.CustomInputFieldForInformationPage
import com.example.inprideexchange.componets.customTexts.ErrorText
import com.example.inprideexchange.componets.customTexts.ResponsiveTagline
import com.example.inprideexchange.componets.customTexts.SectionLabel
import com.example.inprideexchange.componets.UpgradedToolBar.PremiumProgressDialog
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun UserInformationScreen(
    themeViewModel: ThemeViewModel) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current
    val dataStore = remember { NavigationPreferenceDataStore(context) }
    val scope = rememberCoroutineScope()


    // ---------- Form state ----------
    var firstName by rememberSaveable { mutableStateOf("") }
    var middleName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var mobile by rememberSaveable { mutableStateOf("") }
    var referral by rememberSaveable { mutableStateOf("") }

    var firstNameTouched by rememberSaveable { mutableStateOf(false) }
    var middleNameTouched by rememberSaveable { mutableStateOf(false) }
    var lastNameTouched by rememberSaveable { mutableStateOf(false) }

    // ---------- Validation ----------
    val isPhoneValid = mobile.isBlank() || mobile.matches(Regex("^[0-9]{8,15}$"))
    val isFormValid = firstName.isNotBlank() && lastName.isNotBlank() && isPhoneValid


    // ---------- Loading state ----------
    var isLoading by rememberSaveable { mutableStateOf(false) }
    var isUiLocked by rememberSaveable { mutableStateOf(false) }


    // ---------- Back handlers ----------
    BackHandler {
        themeViewModel.navigateBack(Constants.PersonalDetailsScreen)
        themeViewModel.saveSource("")
        keyboardController?.hide()


    }


    BaseStandardSmoothScreen(
        themeViewModel = themeViewModel,
        onBack = {
            themeViewModel.navigateBack(Constants.PersonalDetailsScreen)
            themeViewModel.saveSource("")
            keyboardController?.hide()

        },
    ) {

        PremiumProgressDialog(
            visible = isLoading
        )



        Column(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth(
                    UtilityScreenSize.adaptiveWidthFraction()
                )
                .padding(
                    horizontal = UtilityScreenSize.adaptiveMargin(24.dp, 48.dp)
                ), horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(
                modifier = Modifier.height(
                    UtilityScreenSize.adaptiveHeight(16.dp, 32.dp)
                )
            )

            ResponsiveTagline(
                text = "Please fill form with correct information",
                phoneFontSize = UtilityScreenSize.adaptiveFontSize(14.sp, 20.sp),
                tabletFontSize = UtilityScreenSize.adaptiveFontSize(20.sp, 24.sp)
            )



            SectionLabel(
                text = "Name as per document", modifier = Modifier.padding(
                    bottom = UtilityScreenSize.adaptiveHeight(8.dp, 14.dp)
                )
            )


            // ---------- First Name (MANDATORY) ----------
            CustomInputFieldForInformationPage(
                value = firstName,
                onValueChange = { firstName = it },
                label = "First Name",
                modifier = Modifier.fillMaxWidth(),
                onInteracted = { firstNameTouched = true })

            ErrorText(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = UtilityScreenSize.adaptiveHeight(8.dp, 24.dp)),
                text = "First name cannot be empty",
                visible = firstNameTouched && firstName.isBlank()
            )


            // ---------- Middle Name (OPTIONAL) ----------
            CustomInputFieldForInformationPage(
                value = middleName,
                onValueChange = { middleName = it },
                label = "Middle Name",
                modifier = Modifier.fillMaxWidth(),
                onInteracted = { middleNameTouched = true }
            )

            ErrorText(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = UtilityScreenSize.adaptiveHeight(8.dp, 24.dp)),
                text = "Middle name",
                visible = false // still optional
            )


            // ---------- Last Name (MANDATORY) ----------
            CustomInputFieldForInformationPage(
                value = lastName,
                onValueChange = { lastName = it },
                label = "Last Name",
                onInteracted = { lastNameTouched = true },
                modifier = Modifier.fillMaxWidth()
            )

            ErrorText(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = UtilityScreenSize.adaptiveHeight(8.dp, 24.dp)),
                text = "Last name cannot be empty", visible = lastNameTouched && lastName.isBlank()
            )


            // ---------- Referral (OPTIONAL) ----------
            CustomInputFieldForInformationPage(
                value = referral,
                onValueChange = { referral = it },
                label = "Referral Id (Optional)",
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(32.dp, 48.dp)))
            // ---------- Continue Button with loading ----------
            SmartProgressBarButton(
                text = "Continue",
                isEnabled = isFormValid && !isUiLocked,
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
                        dataStore.putEncrypted(Constants.USER_FIRST_NAME, firstName)
                        dataStore.putEncrypted(Constants.USER_MIDDLE_NAME, middleName)
                        dataStore.putEncrypted(Constants.USER_LAST_NAME, lastName)
                        dataStore.putEncrypted(Constants.USER_PHONE, mobile)
                        dataStore.putEncrypted(Constants.USER_REFERRAL, referral)

                        // Done loading
                        isLoading = false
                        isUiLocked = false

                        // Navigate to next screen
                        themeViewModel.navigateForward(Constants.NewSetPasswordScreen)
                        themeViewModel.saveSource("")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(32.dp, 48.dp)))
        }
    }
}

package com.example.inprideexchange.AppScreens.UserReg

import CountryPhoneInput
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.inprideexchange.UserLoginComponets.CustomInputFieldUnderlined
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen_No_Delay_Progress_State
import com.example.inprideexchange.componets.buttons.ProceedButton
import com.example.inprideexchange.componets.customTexts.SectionLabel
import com.example.inprideexchange.componets.customTexts.SectionLabelStart
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.ui.theme.BrandText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun PersonalDetailsScreen(
    themeViewModel: ThemeViewModel) {

    val keyboardController = LocalSoftwareKeyboardController.current

    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp, HORIZONTAL_TABLET_32_Dp.dp
    )


    val marginEnd = UtilityScreenSize.adaptiveWidth(1.dp, 24.dp)
    val marginBottom = UtilityScreenSize.adaptiveHeight(16.dp, 24.dp)


    var mobile by rememberSaveable { mutableStateOf("") }

    val scope = rememberCoroutineScope()


    // ---------- Form state ----------
    var firstName by rememberSaveable { mutableStateOf("") }
    var firstNameTouched by rememberSaveable { mutableStateOf(false) }
    var lasttName by rememberSaveable { mutableStateOf("") }
    var lastNameTouched by rememberSaveable { mutableStateOf(false) }





    BackHandler {
        themeViewModel.navigateBack(Constants.PhoneNumberScreen)
        themeViewModel.saveSource("")
        keyboardController?.hide()


    }

    BaseStandardSmoothScreen_No_Delay_Progress_State(
        themeViewModel = themeViewModel,
        onBack = {
            themeViewModel.navigateBack(Constants.PhoneNumberScreen)
            themeViewModel.saveSource("")
            keyboardController?.hide()

        }
    ) {


        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal)
                .background(MaterialTheme.colorScheme.background)
        ) {

            // ✅ Proper unique references
            val (
                headerTitle,
                descriptionText,
                sectionHeadline,
                firstNameInput,
                lastNameInput,// 👈 add this
                proceedButton
            ) = createRefs()


            // ---------------- Header ----------------
            Text(
                text = "Personal details",
                modifier = Modifier.constrainAs(headerTitle) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = UtilityScreenSize.adaptiveFontSize(26.sp, 28.sp),
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Start
            )

            // ---------------- Description ----------------


            Text(
                text = "Provide accurate personal details exactly as they appear on any of your ID.",
                modifier = Modifier.constrainAs(descriptionText) {
                    top.linkTo(headerTitle.bottom, margin = 10.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
                color = BrandText.heroSecondary(),
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 20.sp),
                lineHeight = 24.sp, // 🔥 makes text breathe better
                textAlign = TextAlign.Justify
            )



            SectionLabelStart(
                text = "Name as per document",
                modifier = Modifier
                    .constrainAs(sectionHeadline) {
                        top.linkTo(descriptionText.bottom, margin = 25.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        width = Dimension.fillToConstraints
                    }

            )



            CustomInputFieldUnderlined(
                value = firstName,
                onValueChange = { firstName = it },
                label = "First name",
                onInteracted = { firstNameTouched = true },
                modifier = Modifier.constrainAs(firstNameInput) {
                    top.linkTo(sectionHeadline.bottom, margin = 15.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                }
            )





            CustomInputFieldUnderlined(
                value = lasttName,
                onValueChange = { lasttName = it },
                label = "Last name",
                onInteracted = { lastNameTouched = true },
                modifier = Modifier.constrainAs(lastNameInput) {
                    top.linkTo(firstNameInput.bottom, margin = 28.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                }
            )



            val isFormValid = firstName.isNotBlank() && lasttName.isNotBlank()

            ProceedButton(
                text = "Proceed",
                isEnabled = isFormValid,
                onClick = {
                    scope.launch {
                        keyboardController?.hide()
                        delay(300)
                        themeViewModel.navigateForward(Constants.NewSetPasswordScreen)
                        themeViewModel.saveSource("")


                    }


                },
                modifier = Modifier.constrainAs(proceedButton) {
                    top.linkTo(lastNameInput.bottom, margin = 40.dp)
                    end.linkTo(parent.end, margin = marginEnd)
                    bottom.linkTo(parent.bottom, margin = marginBottom)
                    verticalBias = 1f

                }
            )
        }
    }
}

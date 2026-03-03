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
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen_No_Delay_Progress_State
import com.example.inprideexchange.componets.buttons.ProceedButton
import com.example.inprideexchange.componets.customTexts.SectionLabelStart
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.ui.theme.BrandText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun PhoneNumberScreen(themeViewModel: ThemeViewModel) {

    val keyboardController = LocalSoftwareKeyboardController.current

    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp, HORIZONTAL_TABLET_32_Dp.dp
    )


    val marginEnd = UtilityScreenSize.adaptiveWidth(1.dp, 24.dp)
    val marginBottom = UtilityScreenSize.adaptiveHeight(16.dp, 24.dp)


    var mobile by rememberSaveable { mutableStateOf("") }
    val isPhoneValid = mobile.isBlank() || mobile.matches(Regex("^[0-9]{8,15}$"))
    val scope = rememberCoroutineScope()

    BackHandler {
        themeViewModel.navigateBack(Constants.VerifyFGCodeScreen)
        themeViewModel.saveSource("")
        keyboardController?.hide()

    }

    //  BaseStandardSmoothScreen
    //  BaseStandardSmoothScreen_No_Delay_Progress_State

    BaseStandardSmoothScreen(
        themeViewModel = themeViewModel,
        onBack = {
            themeViewModel.navigateBack(Constants.VerifyFGCodeScreen)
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
            val (headerTitle, descriptionText, sectionLabel, phoneNumberInput, errorText, proceedButton) = createRefs()


            // ---------------- Header ----------------
            Text(
                text = "Mobile Number",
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
                text = "Providing your mobile number is optional, but it helps us reach out for identity verification if needed.",
                modifier = Modifier.constrainAs(descriptionText) {
                    top.linkTo(headerTitle.bottom, margin = 20.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
                // color = MaterialTheme.colorScheme.onSurfaceVariant,
                color = BrandText.heroSecondary(),
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 18.sp),
                lineHeight = 24.sp, // 🔥 makes text breathe better
                textAlign = TextAlign.Justify
            )




            SectionLabelStart(
                text = "Mobile Number (Optional) ",
                modifier = Modifier
                    .constrainAs(sectionLabel) {
                        top.linkTo(descriptionText.bottom, margin = 20.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        width = Dimension.fillToConstraints
                    }

            )



            CountryPhoneInput(
                phoneNumber = mobile,
                onPhoneChange = { mobile = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(phoneNumberInput) {
                        top.linkTo(sectionLabel.bottom, margin = 10.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        width = Dimension.fillToConstraints
                    }
            )



            ProceedButton(
                text = "Proceed",
                isEnabled = isPhoneValid,
                onClick = {
                    scope.launch {
                        keyboardController?.hide()
                        delay(300)
                        themeViewModel.navigateForward(Constants.PersonalDetailsScreen)
                        themeViewModel.saveSource("")


                    }


                },
                modifier = Modifier.constrainAs(proceedButton) {
                    top.linkTo(phoneNumberInput.bottom, margin = 70.dp)
                    end.linkTo(parent.end, margin = marginEnd)
                    bottom.linkTo(parent.bottom, margin = marginBottom)
                    verticalBias = 1f


                }
            )


        }
    }
}

package com.example.inprideexchange.AppScreens.UserReg

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.Utility
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen
import com.example.inprideexchange.componets.UpgradedToolBar.PremiumProgressDialog
import com.example.inprideexchange.componets.customAmination.shake
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.customDailogs.PopDialogController
import com.example.inprideexchange.componets.customKeyBoard.CustomOutlinedNumericKeypad
import com.example.inprideexchange.componets.customKeyBoard.PinOutlinedDotsIndicator
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.ui.theme.BrandText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun NewSetPasswordScreen(themeViewModel: ThemeViewModel) {
    val context = LocalContext.current

    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    var password by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue("", TextRange(0)))
    }

    var isLoading by rememberSaveable { mutableStateOf(false) }
    var shakeTrigger by remember { mutableStateOf(0) }

    val scope = rememberCoroutineScope()

    // ADAPTIVE VALUES (clean and consistent)
    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp,
        HORIZONTAL_TABLET_32_Dp.dp
    )

    // ✅ Handle 6-digit entry
    LaunchedEffect(password.text.length) {

        if (password.text.length == 6) {

            keyboardController?.hide()

            val newPassword = password.text

            if (Utility.hasRepeatedOrConsecutiveDigits(newPassword)) {

                // 🔴 Shake animation
                shakeTrigger++




                delay(300)
                password = TextFieldValue("", TextRange(0))


                val message = "Password cannot contain repeated or consecutive digits. Please try again"

                PopDialogController.show(
                    message = message,
                    confirmText = "Okay"
                )


                return@LaunchedEffect
            }

            isLoading = true

            // ✅ Save temporarily in ViewModel
            scope.launch {
                // Simulate API/network delay
                    delay(2000)

                // Save form to DataStore
                themeViewModel.tempUserPassword = newPassword
                themeViewModel.navigateForward(Constants.ConfirmSetPasswordScreen)

                isLoading = false

                themeViewModel.navigateForward(Constants.ConfirmSetPasswordScreen)
                themeViewModel.saveSource("")
            }



        }
    }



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
        //   showCardProgress = isLoading
    ) {


        PremiumProgressDialog(
            visible = isLoading
        )


        // Global Pop Dialog Host
        GlobalPopDialogHost()


        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal, vertical = 0.dp)
                .background(MaterialTheme.colorScheme.background)
        ) {

            val (headerTitle, title, pinDots, keypad) = createRefs()



            Text(
                text = "Set new password",
                modifier = Modifier.constrainAs(headerTitle) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
                // color = MaterialTheme.colorScheme.onSurface,
                //  color = BrandText.heroAsh(),
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = UtilityScreenSize.adaptiveFontSize(32.sp, 28.sp),
                fontWeight = FontWeight.Normal,
                lineHeight = UtilityScreenSize.adaptiveFontSize(30.sp, 34.sp),
                letterSpacing = 0.2.sp,
                textAlign = TextAlign.Start
            )




            Text(
                text = "Please create a new 6-digit password that does not use consecutive numbers, repeating digits, your birthday or phone number.",
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 26.sp),
                lineHeight = UtilityScreenSize.adaptiveLineHeight(24.sp, 40.sp),
                textAlign = TextAlign.Justify,
                color = BrandText.heroSecondary(),
                modifier = Modifier
                    .constrainAs(title) {
                        top.linkTo(headerTitle.bottom, margin = 15.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        width = Dimension.fillToConstraints
                    },
            )




            PinOutlinedDotsIndicator(
                pinLength = password.text.length,
                modifier = Modifier
                    .constrainAs(pinDots) {
                        top.linkTo(title.bottom, margin = 50.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    } .shake(shakeTrigger)
            )




            CustomOutlinedNumericKeypad(
                modifier = Modifier
                    .constrainAs(keypad) {
                        start.linkTo(parent.start)
                        top.linkTo(pinDots.bottom, margin = 45.dp)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom, margin = 45.dp)
                        width = Dimension.fillToConstraints

                    },
                onNumber = { digit ->
                    if (password.text.length < 6) {
                        val currentText = password.text
                        val cursorPosition = password.selection.start

                        val newText =
                            currentText.substring(0, cursorPosition) +
                                    digit +
                                    currentText.substring(cursorPosition)

                        password = TextFieldValue(
                            text = newText,
                            selection = TextRange(cursorPosition + 1)
                        )

                        keyboardController?.hide()
                    }
                },
                onClear = {
                    if (password.text.isNotEmpty() && password.selection.start > 0) {
                        val cursor = password.selection.start
                        val newText =
                            password.text.substring(0, cursor - 1) +
                                    password.text.substring(cursor)

                        password = TextFieldValue(
                            text = newText,
                            selection = TextRange(cursor - 1)
                        )

                        keyboardController?.hide()
                    }
                },
                onClearAll = {
                    password = TextFieldValue("", TextRange(0))
                    keyboardController?.hide()
                },
                onFingerprint = {
                    keyboardController?.hide()

                },
                showFingerprint = false,
                showBackspace = password.text.isNotEmpty()
            )


        }

    }

}


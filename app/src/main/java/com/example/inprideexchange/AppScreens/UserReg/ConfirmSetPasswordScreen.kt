package com.example.inprideexchange.AppScreens.UserReg
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material3.rememberModalBottomSheetState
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
import com.example.inprideexchange.Utils.UtilityScreenSize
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
import androidx.compose.foundation.layout.*
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.*
import com.example.inprideexchange.componets.BottomDialogSheetsWraps.ExitConfirmationBottomSheet
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen_No_Delay_Progress_State


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmSetPasswordScreen(themeViewModel: ThemeViewModel) {

    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current

    var password by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue("", TextRange(0)))
    }

    var isLoading by rememberSaveable { mutableStateOf(false) }
    var shakeTrigger by remember { mutableStateOf(0) }
    val scope = rememberCoroutineScope()


    var showSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp,
        HORIZONTAL_TABLET_32_Dp.dp
    )


    LaunchedEffect(password.text.length) {

        if (password.text.length == 6) {

            keyboardController?.hide()

            val originalPassword = themeViewModel.tempUserPassword

            if (password.text == originalPassword) {

                isLoading = true

                scope.launch {

                    delay(2000)

                    // disable
                    isLoading = false

                    themeViewModel.navigateForward(Constants.AccountInitializationScreen)
                    themeViewModel.saveSource("")

                }

            } else {

                shakeTrigger++
                delay(300)

                password = TextFieldValue("", TextRange(0))

                PopDialogController.show(
                    message = "Passwords do not match. Please try again",
                    confirmText = "Try Again"
                )
            }
        }
    }

    BackHandler {
      //  showSheet = true
      //  keyboardController?.hide()
        themeViewModel.navigateBack(Constants.NewSetPasswordScreen)
        themeViewModel.saveSource("")

    }

    BaseStandardSmoothScreen_No_Delay_Progress_State(themeViewModel = themeViewModel,
        onBack = {
          //  showSheet = true
          //  keyboardController?.hide()
            themeViewModel.navigateBack(Constants.NewSetPasswordScreen)
            themeViewModel.saveSource("")
        }
    ) {


        PremiumProgressDialog(
            visible = isLoading
        )

        GlobalPopDialogHost()

        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal)
                .background(MaterialTheme.colorScheme.background)
        ) {

            val (headerTitle, title, pinDots, keypad) = createRefs()

            Text(
                text = "Confirm password",
                modifier = Modifier.constrainAs(headerTitle) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = UtilityScreenSize.adaptiveFontSize(32.sp, 28.sp),
                fontWeight = FontWeight.Normal
            )

            Text(
                text = "Please confirm your new password to finalize setup.",
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 26.sp),
                lineHeight = UtilityScreenSize.adaptiveLineHeight(24.sp, 40.sp),
                textAlign = TextAlign.Justify,
                color = BrandText.heroSecondary(),
                modifier = Modifier.constrainAs(title) {
                    top.linkTo(headerTitle.bottom, margin = 15.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                }
            )

            PinOutlinedDotsIndicator(
                pinLength = password.text.length,
                modifier = Modifier
                    .constrainAs(pinDots) {
                        top.linkTo(title.bottom, margin = 50.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
                    .shake(shakeTrigger)
            )

            CustomOutlinedNumericKeypad(
                modifier = Modifier.constrainAs(keypad) {
                    start.linkTo(parent.start)
                    top.linkTo(pinDots.bottom, margin = 45.dp)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom, margin = 45.dp)
                    width = Dimension.fillToConstraints
                },
                onNumber = { digit ->
                    if (password.text.length < 6) {
                        val newText = password.text + digit
                        password = TextFieldValue(
                            text = newText,
                            selection = TextRange(newText.length)
                        )
                        keyboardController?.hide()
                    }
                },
                onClear = {
                    if (password.text.isNotEmpty()) {
                        val newText = password.text.dropLast(1)
                        password = TextFieldValue(
                            text = newText,
                            selection = TextRange(newText.length)
                        )
                    }
                },
                onClearAll = {
                    password = TextFieldValue("", TextRange(0))
                },
                onFingerprint = {},
                showFingerprint = false,
                showBackspace = password.text.isNotEmpty()
            )
        }

        // 👇 PROFESSIONAL MODAL SHEET
        if (showSheet) {
            ModalBottomSheet(
                onDismissRequest = { showSheet = false },
                sheetState = sheetState,
                dragHandle = {
                    BottomSheetDefaults.DragHandle()
                },
                modifier = Modifier.fillMaxWidth()
            ) {


                ExitConfirmationBottomSheet(
                    onProceedYes = {
                        showSheet = false
                        themeViewModel.navigateBack(Constants.WelcomePageScreen)
                        themeViewModel.saveSource("")
                    },

                    onProceedStay = {
                        showSheet = false

                    }
                )


            }
        }

    }

}
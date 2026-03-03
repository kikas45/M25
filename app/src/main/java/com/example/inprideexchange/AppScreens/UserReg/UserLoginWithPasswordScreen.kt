package com.example.inprideexchange.AppScreens.UserReg

import CustomNumericKeypad
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.componets.customTexts.ResponsiveTagline
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.ui.text.style.TextAlign
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.componets.BottomDialogSheetsWraps.ExitConfirmationBottomSheet
import com.example.inprideexchange.componets.UpgradedToolBar.BaseNoToolBarSmoothLayout
import com.example.inprideexchange.componets.UpgradedToolBar.PremiumProgressDialog
import com.example.inprideexchange.componets.customKeyBoard.PinDotsIndicator
import kotlinx.coroutines.delay
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable







@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserLoginWithPasswordScreen(themeViewModel: ThemeViewModel) {
    val keyboardController = LocalSoftwareKeyboardController.current

    val context = LocalContext.current

    var password by rememberSaveable(stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue("", TextRange(0)))
    }

    val lastSource by themeViewModel.lastSource.collectAsState()

    var isLoading by rememberSaveable { mutableStateOf(false) }


    var showSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )




    LaunchedEffect(password.text.length) {
        if (password.text.length == 6) {

            // Show progress bar
            isLoading = true

            // Simulate some work (like API call)
            delay(8000)

            isLoading = false

            themeViewModel.navigateForward(Constants.IdentityVerificationConsentScreen)
            themeViewModel.saveSource("")
            keyboardController?.hide()

        }
    }




    BackHandler {
        showSheet = true
        keyboardController?.hide()

    }


    BaseNoToolBarSmoothLayout(
        themeViewModel = themeViewModel
    ) {

        PremiumProgressDialog(
            visible = isLoading
        )



        // Global Pop Dialog Host
        GlobalPopDialogHost()


        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 0.dp, vertical = 0.dp)
                .background(colorScheme.background)
        ) {

            val (titleName, forgetPassword, swtichAccount,enterPassword,  dots, keypad) = createRefs()


            ResponsiveTagline(
                text = "Welcome back, Pius",
                enableAnimation = false,
                phoneFontSize = 16.sp,
                tabletFontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .constrainAs(titleName) {
                        top.linkTo(parent.top, margin = 30.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )




            PinDotsIndicator(
                pinLength = password.text.length,
                modifier = Modifier
                    .constrainAs(dots) {
                        top.linkTo(titleName.bottom, margin = 45.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )



            ResponsiveTagline(
                text = "Enter password",
                enableAnimation = false,
                phoneFontSize = 14.sp,
                tabletFontSize = 17.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier
                    .constrainAs(enterPassword) {
                        top.linkTo(dots.bottom, margin = 30.dp)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )




            CustomNumericKeypad(
                modifier = Modifier
                    .constrainAs(keypad) {
                        start.linkTo(parent.start)
                        top.linkTo(enterPassword.bottom, margin = 30.dp)
                        end.linkTo(parent.end)
                        bottom.linkTo(forgetPassword.top,  margin = 35.dp)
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
                    Toast.makeText(context, "fingerPrint", Toast.LENGTH_SHORT).show()

                }
            )


            Text(
                text = "Forget password?",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = colorScheme.primary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.clickable{
                    themeViewModel.navigateForward(Constants.OnForgetPasswordDetailsScreen)
                    themeViewModel.saveSource(Constants.UserLoginWithPasswordScreen)
                }
                    .constrainAs(forgetPassword) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(swtichAccount.top, margin = 30.dp)

                    }
            )



            Text(
                text = "Sign out?",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = colorScheme.primary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.clickable{
                    themeViewModel.navigateBack(Constants.UserLoginWithPasswordScreen)
                    themeViewModel.saveSource("")
                }
                    .constrainAs(swtichAccount) {
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom, margin = 30.dp)

                    }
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


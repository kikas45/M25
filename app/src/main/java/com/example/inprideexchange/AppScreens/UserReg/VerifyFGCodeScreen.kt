package com.example.inprideexchange.AppScreens.UserReg

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.Utils.rememberShakeController
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.componets.BottomDialogSheetsWraps.ExitConfirmationBottomSheet
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen_No_Delay_Progress_State
import com.example.inprideexchange.componets.UpgradedToolBar.PremiumProgressDialog
import com.example.inprideexchange.componets.buttons.ProceedButton
import com.example.inprideexchange.componets.customAmination.shake
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.customInputFields.BoxLineOTP
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.networks.viewmodel.AuthViewModel
import com.example.inprideexchange.ui.theme.BrandText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerifyFGCodeScreen(themeViewModel: ThemeViewModel) {
    val authViewModel: AuthViewModel = viewModel()
    val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current

    val scope = rememberCoroutineScope()

    var otp by rememberSaveable { mutableStateOf("") }
    var otpResetKey by rememberSaveable { mutableIntStateOf(0) }

    var isLoading by rememberSaveable { mutableStateOf(false) }
    var isUiLocked by rememberSaveable { mutableStateOf(false) }
    var shakeOtp by rememberSaveable { mutableStateOf(0) }

    val dataStore = remember { NavigationPreferenceDataStore(context) }

    val email by dataStore.getEncrypted(Constants.USER_EMAIL).collectAsState(initial = "")

    // TIMER
    val formattedTime by authViewModel.formattedTime.collectAsState()
    val timerRunning by authViewModel.timerRunning.collectAsState()


    // Start timer once
    LaunchedEffect(Unit) {
        authViewModel.startOtpTimer()
    }


    var showSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )




    // 🫨 SHAKE CONTROLLER
    val (shakeOffset, shake) = rememberShakeController()

    // Adaptive spacing
    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp,
        HORIZONTAL_TABLET_32_Dp.dp
    )



    val redMarginTop = UtilityScreenSize.adaptiveHeight(55.dp, 85.dp)
    val sideMargin = UtilityScreenSize.adaptiveWidth(5.dp, 30.dp)
    val CddMarginTop = UtilityScreenSize.adaptiveHeight(20.dp, 110.dp)


    val   marginEnd = UtilityScreenSize.adaptiveWidth(1.dp, 24.dp)
   val  marginBottom = UtilityScreenSize.adaptiveHeight(16.dp, 24.dp)




    BackHandler {
        showSheet = true
        keyboardController?.hide()

    }
        //  BaseStandardSmoothScreen
        //  BaseStandardSmoothScreen_No_Delay_Progress_State

    BaseStandardSmoothScreen(
        themeViewModel = themeViewModel,
        onBack = {
            showSheet = true
            keyboardController?.hide()
        }
    ) {


        PremiumProgressDialog(
            visible = isLoading
        )


        GlobalPopDialogHost()

        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal, vertical = 0.dp)
                .background(MaterialTheme.colorScheme.background)
        ) {

            val (headerTitle, title, descType, otpField,  proceedButton, timerOrResend) = createRefs()


            Text(
                text = "5-digit code",
                modifier = Modifier.constrainAs(headerTitle) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
                color = MaterialTheme.colorScheme.onSurface,
              //  color = BrandText.hero(),
                fontSize = UtilityScreenSize.adaptiveFontSize(32.sp, 28.sp),
                fontWeight = FontWeight.Medium,
                lineHeight = UtilityScreenSize.adaptiveFontSize(30.sp, 34.sp),
                letterSpacing = 0.2.sp,
                textAlign = TextAlign.Start
            )



            Text(
                text = "Enter the 5-digit code we sent to",
                modifier = Modifier.constrainAs(title) {
                    top.linkTo(headerTitle.bottom, margin = 20.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
               // color = MaterialTheme.colorScheme.onSurfaceVariant,
                color = BrandText.heroSecondary(),
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 18.sp),
                fontWeight = FontWeight.Normal,
                lineHeight = UtilityScreenSize.adaptiveFontSize(22.sp, 26.sp),
                textAlign = TextAlign.Justify
            )




            Text(
                text = "er****99@gmail.com",
                modifier = Modifier.constrainAs(descType) {
                    top.linkTo(title.bottom, margin = 5.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
                // color = MaterialTheme.colorScheme.onSurfaceVariant,
                color = BrandText.heroSecondary(),
                fontSize = UtilityScreenSize.adaptiveFontSize(14.sp, 18.sp),
                fontWeight = FontWeight.Medium,
                lineHeight = UtilityScreenSize.adaptiveFontSize(22.sp, 26.sp),
                textAlign = TextAlign.Start
            )






            // 🔢 OTP FIELD (SHAKES on error)

            key(otpResetKey) {
                BoxLineOTP (
                    otpLength = 5,
                    autoFocus = false,
                    onOtpComplete = { otp = it },
                    modifier = Modifier
                        .shake(shakeOtp)
                        .fillMaxWidth()
                        .offset { IntOffset(shakeOffset.value.toInt(), 0) }
                        .constrainAs(otpField) {
                            top.linkTo(descType.bottom, redMarginTop)
                            start.linkTo(parent.start, sideMargin)
                            end.linkTo(parent.end, sideMargin)
                            width = Dimension.fillToConstraints
                            horizontalBias = 0f
                        },
                    onBack = {
                        // This is the one-step back , it controls the onBackPress Listener
                       themeViewModel.navigateBack(Constants.RegisterUserEmail)
                        themeViewModel.saveSource("")
                        keyboardController?.hide()
                    }
                )
            }



            ResendOtpText(
                timerRunning = timerRunning,
                formattedTime = formattedTime,
                onResendClick = {

                },
                modifier = Modifier.constrainAs(timerOrResend) {
                    top.linkTo(otpField.bottom, CddMarginTop)
                    start.linkTo(parent.start, margin = 8.dp)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                }
            )






            ProceedButton(
                text = "Proceed",
                isEnabled = otp.length == 5,
                onClick = {
                    scope.launch {
                        keyboardController?.hide()
                        isLoading = true
                        delay(4000)
                        isLoading = false
                        themeViewModel.navigateForward(Constants.PhoneNumberScreen)
                        themeViewModel.saveSource("")

                    }


                },
                modifier = Modifier.constrainAs(proceedButton) {
                    top.linkTo(timerOrResend.bottom, margin = 80.dp)
                    end.linkTo(parent.end, margin = marginEnd)
                    bottom.linkTo(parent.bottom, margin = marginBottom)
                    verticalBias = 1f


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

@Composable
fun ResendOtpText(
    timerRunning: Boolean,
    formattedTime: String,
    onResendClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val baseFontSize = UtilityScreenSize.adaptiveFontSize(
        13.sp,   // phone
        15.sp    // tablet
    )

    val annotatedText = buildAnnotatedString {

        // "Didn't get the code?"
        withStyle(
            SpanStyle(
                color = BrandText.heroSecondary(),
                fontSize = baseFontSize
            )
        ) {
            append("Didn't get the code? ")
        }

        if (timerRunning) {

            // "Resend in "
            withStyle(
                SpanStyle(
                    color = BrandText.heroSecondary(),
                    fontSize = baseFontSize
                )
            ) {
                append("Resend in ")
            }

            // ONLY the seconds
            withStyle(
                SpanStyle(
                    color = BrandText.hero(),
                    fontWeight = FontWeight.Medium,
                    fontSize = baseFontSize
                )
            ) {
                append(formattedTime)
            }

        } else {

            pushStringAnnotation(
                tag = "RESEND",
                annotation = "RESEND"
            )

            withStyle(
                SpanStyle(
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = baseFontSize
                )
            ) {
                append("Resend code")
            }

            pop()
        }
    }

    ClickableText(
        text = annotatedText,
        style = MaterialTheme.typography.bodySmall.copy(
            textAlign = TextAlign.Start,
            fontSize = baseFontSize
        ),
        modifier = modifier.fillMaxWidth(),
        onClick = { offset ->
            annotatedText
                .getStringAnnotations("RESEND", offset, offset)
                .firstOrNull()
                ?.let { onResendClick() }
        }




    )
}



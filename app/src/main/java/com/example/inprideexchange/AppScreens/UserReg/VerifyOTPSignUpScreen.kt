import android.os.Build
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_PHONE_16_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_TABLET_24_Dp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.MajorLayoutWrappers.BaseStandardScreen
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.IntOffset
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inprideexchange.Utils.RateLimiter
import com.example.inprideexchange.Utils.Utility
import com.example.inprideexchange.Utils.rememberShakeController
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.componets.buttons.SmartProgressBarButton
import com.example.inprideexchange.componets.customAmination.shake
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.customDailogs.PopDialogController
import com.example.inprideexchange.componets.customInputFields.DashLineOTP
import com.example.inprideexchange.networks.viewmodel.AuthViewModel


@Composable
fun VerifyOTPSignUpScreen(themeViewModel: ThemeViewModel) {
    val authViewModel: AuthViewModel = viewModel()
    val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current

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




    ObserveOtpCallbacks(
        authViewModel = authViewModel,
        onSuccess = {
            themeViewModel.navigateTo(Constants.UserInformationScreen)
            themeViewModel.saveSource(Constants.VerifyOTPSignUpScreen)
        },
        onError = {
            shakeOtp++
        },
        onFinished = {
            isLoading = false
            isUiLocked = false
        }
    )
    // 🫨 SHAKE CONTROLLER
    val (shakeOffset, shake) = rememberShakeController()
    val scope = rememberCoroutineScope()

    // Adaptive spacing
    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp,
        HORIZONTAL_TABLET_32_Dp.dp
    )
    val paddingVertical = UtilityScreenSize.adaptiveHeight(
        VERTICAL_PHONE_16_Dp.dp,
        VERTICAL_TABLET_24_Dp.dp
    )


    val descTop = UtilityScreenSize.adaptiveMargin(10.dp, 60.dp)
    val descSide = UtilityScreenSize.adaptiveWidth(1.dp, 30.dp)

    val redMarginTop = UtilityScreenSize.adaptiveHeight(55.dp, 85.dp)
    val buttonMarginTop = UtilityScreenSize.adaptiveMargin(40.dp, 60.dp)
    val sideMargin = UtilityScreenSize.adaptiveWidth(5.dp, 30.dp)
    val CddMarginTop = UtilityScreenSize.adaptiveHeight(45.dp, 110.dp)
    val clickHereMarginTop = UtilityScreenSize.adaptiveHeight(12.dp, 20.dp)


    val resendTextSize = UtilityScreenSize.adaptiveFontSize(15.sp, 21.sp)
    val resendTextSizeT3 = UtilityScreenSize.adaptiveFontSize(18.sp, 23.sp)


    BackHandler() {
        themeViewModel.navigateTo(Constants.RegisterUserEmail)
        keyboardController?.hide()
    }


    BaseStandardScreen(
        onBack = {
            themeViewModel.navigateTo(Constants.RegisterUserEmail)
            keyboardController?.hide()
        },
        helpText = "Verify OTP",
        showTopProgress = isLoading
    ) {

        // Global Pop Dialog Host
        GlobalPopDialogHost()

        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal, vertical = paddingVertical)
                .background(MaterialTheme.colorScheme.background)
        ) {

            val (description, otpField, timerOrResend, continueButton, didNot, clickHere) = createRefs()



            Text(
                text = Constants.Code_Description,
                fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 26.sp),
                lineHeight = UtilityScreenSize.adaptiveFontSize(25.sp, 40.sp),
                textAlign = TextAlign.Justify,
                modifier = Modifier.constrainAs(description) {
                    top.linkTo(parent.top, descTop)
                    start.linkTo(parent.start, descSide)
                    end.linkTo(parent.end, descSide)
                    width = Dimension.fillToConstraints
                }
            )

            // 🔢 OTP FIELD (SHAKES on error)

            key(otpResetKey) {
                DashLineOTP(
                    otpLength = 5,
                    onOtpComplete = { otp = it },
                    modifier = Modifier
                        .shake(shakeOtp)
                        .fillMaxWidth()
                        .offset { IntOffset(shakeOffset.value.toInt(), 0) }
                        .constrainAs(otpField) {
                            top.linkTo(description.bottom, redMarginTop)
                            start.linkTo(parent.start, sideMargin)
                            end.linkTo(parent.end, sideMargin)
                            width = Dimension.fillToConstraints
                        },
                    onBack = {
                        // This is the one-step back
                        keyboardController?.hide()
                        themeViewModel.navigateTo(Constants.RegisterUserEmail)
                    }
                )
            }




            /*            key(otpResetKey) {
                            DashLineOTP(
                                otpLength = 5,
                                onOtpComplete = { otp = it },
                                modifier = Modifier
                                    .shake(shakeOtp)
                                    .fillMaxWidth()
                                    .offset { IntOffset(shakeOffset.value.toInt(), 0) }
                                    .constrainAs(otpField) {
                                        top.linkTo(description.bottom, redMarginTop)
                                        start.linkTo(parent.start, sideMargin)
                                        end.linkTo(parent.end, sideMargin)
                                        width = Dimension.fillToConstraints
                                    }
                            )
                        }*/

            // ▶ Continue Button
            SmartProgressBarButton(
                text = "Continue",
                isEnabled = otp.length == 5 && !isUiLocked,
                isLoading = isLoading,
                onClick = {
                    keyboardController?.hide()

                    val isInterConnected = Utility.isNetworkAvailable(context)
                    if (!isInterConnected) {
                        val mgs = "No network connection. Please enable Wi-Fi or mobile data."
                        PopDialogController.show(
                            message = mgs,
                            confirmText = "Okay"
                        )
                        return@SmartProgressBarButton
                    }


                    isUiLocked = true
                    isLoading = true

                    val buildNumber = Build.ID + Build.DEVICE
                    authViewModel.verifyOtp(email, buildNumber, otp)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(continueButton) {
                        top.linkTo(otpField.bottom, buttonMarginTop)
                        start.linkTo(parent.start, sideMargin)
                        end.linkTo(parent.end, sideMargin)
                        width = Dimension.fillToConstraints
                    }
            )


            ////  --- i want this one to be push to the bottom
            // ⏱ Countdown / Resend (NOW BELOW OTP)

            if (timerRunning) {
                Text(
                    text = "Resend OTP in $formattedTime",
                    fontSize = resendTextSize,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.constrainAs(timerOrResend) {
                        top.linkTo(continueButton.bottom, CddMarginTop)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
                )
            } else {
                Text(
                    text = "Did not receive an OTP?",
                    fontSize = resendTextSize,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.constrainAs(didNot) {
                        top.linkTo(continueButton.bottom, CddMarginTop)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        verticalBias = 0f
                    }
                )

                Text(
                    text = "Click Here",
                    fontSize = resendTextSizeT3,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .constrainAs(clickHere) {
                            top.linkTo(didNot.bottom, clickHereMarginTop)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                        }
                        .clickable {

                            keyboardController?.hide()

                            val isInterConnected = Utility.isNetworkAvailable(context)
                            if (!isInterConnected) {
                                val mgs = "No network connection. Please enable Wi-Fi or mobile data."
                                PopDialogController.show(
                                    message = mgs,
                                    confirmText = "Okay"
                                )
                                return@clickable
                            }

                            val (allowed, retryAfter) = RateLimiter.runIfAllowed(context = context)
                            if (!allowed) {

                                val mgs = "Too many requests. Please try again in $retryAfter seconds."
                                PopDialogController.show(
                                    message = mgs,
                                    confirmText = "Okay"
                                )

                                return@clickable
                            }

                            isUiLocked = true
                            isLoading = true
                            otp = ""                 // clear state
                            otpResetKey++            // 🔥 force OTP UI reset
                            shakeOtp = 0             // optional: reset shake
                            val buildNumber = Build.ID + Build.DEVICE
                            authViewModel.resendOtp(email, buildNumber)
                        }
                )

            }

        }
    }
}


@Composable
private fun ObserveOtpCallbacks(
    authViewModel: AuthViewModel,
    onSuccess: () -> Unit,
    onError: () -> Unit,
    onFinished: () -> Unit,
) {
    val context = LocalContext.current
    // ✅ Create your dataStore instance
    val dataStore = remember { NavigationPreferenceDataStore(context) }


    // VERIFY OTP
    LaunchedEffect(authViewModel) {
        authViewModel.verifyOtpResult.collect { result ->
            result.onSuccess { response ->
                if (response.success == true) {

                    val token = response.token.toString()
                    if (token.isNotEmpty()) {
                        dataStore.putEncrypted(key = Constants.account_auth_creation_token, value = token)
                        Toast.makeText(context, "OTP verified successfully", Toast.LENGTH_SHORT).show()
                        onSuccess()
                    } else {
                        Toast.makeText(context, "OTP verified, but Token is empty ", Toast.LENGTH_SHORT).show()
                    }

                } else {
                    Toast.makeText(context, response.error.toString(), Toast.LENGTH_SHORT).show()
                    onError()

                    PopDialogController.show(
                        message = response.error.toString(),
                        confirmText = "Okay"
                    )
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

    // RESEND OTP
    LaunchedEffect(authViewModel) {
        authViewModel.sendOtpResult.collect { result ->
            result.onSuccess { response ->
                if (response.success == true) {
                    Toast.makeText(context, "OTP sent successfully", Toast.LENGTH_SHORT).show()
                    authViewModel.resetOtpTimer()
                } else {

                    Toast.makeText(context, response.error.toString(), Toast.LENGTH_SHORT).show()
                    PopDialogController.show(
                        message = response.error.toString(),
                        confirmText = "Okay"
                    )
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


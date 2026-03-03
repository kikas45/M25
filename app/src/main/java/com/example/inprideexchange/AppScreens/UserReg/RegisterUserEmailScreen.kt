import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inprideexchange.UserLoginComponets.CustomInputField
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_PHONE_16_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_TABLET_24_Dp
import com.example.inprideexchange.Utils.Utility
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.networks.viewmodel.AuthViewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import com.example.inprideexchange.AppScreens.UserReg.TermsAndConditionsText
import com.example.inprideexchange.Utils.RateLimiter
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.componets.UpgradedToolBar.BaseHelperSmoothLayout
import com.example.inprideexchange.componets.buttons.SmartProgressBarButton
import com.example.inprideexchange.componets.customAmination.shake
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.customDailogs.PopDialogController
import com.example.inprideexchange.ui.theme.BrandText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun RegisterUserEmail(themeViewModel: ThemeViewModel) {

    val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current
    val authViewModel: AuthViewModel = viewModel()

    var email by rememberSaveable { mutableStateOf("") }
    val isValidEmail = Utility.isValidEmail(email)
    var isChecked by rememberSaveable { mutableStateOf(false) }
    var shakeTerms by rememberSaveable { mutableStateOf(0) }
    var isLoading by rememberSaveable { mutableStateOf(false) }
    var isUiLocked by rememberSaveable { mutableStateOf(false) }
    var unlockUiTrigger by rememberSaveable { mutableStateOf(false) }
    val scope = rememberCoroutineScope()


    ObserveUserCallBack(
        authViewModel = authViewModel,
        themeViewModel = themeViewModel,
        emailState = remember { derivedStateOf { email } },
        onFinished = {
            isLoading = false
            unlockUiTrigger = true
        }
    )



    LaunchedEffect(unlockUiTrigger) {
        if (unlockUiTrigger) {
            delay(400) // ⏳ delay in milliseconds
            isUiLocked = false
            unlockUiTrigger = false
        }
    }


    // ADAPTIVE VALUES (clean and consistent)
    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp,
        HORIZONTAL_TABLET_32_Dp.dp
    )
    val paddingVertical = UtilityScreenSize.adaptiveHeight(
        VERTICAL_PHONE_16_Dp.dp,
        VERTICAL_TABLET_24_Dp.dp
    )

    val descTop = UtilityScreenSize.adaptiveMargin(10.dp, 40.dp)
    val descSide = UtilityScreenSize.adaptiveWidth(1.dp, 30.dp)

    val emailMarginTop = UtilityScreenSize.adaptiveHeight(40.dp, 70.dp)
    val continueMarginTop = UtilityScreenSize.adaptiveMargin(40.dp, 60.dp)

    val sideMargin = UtilityScreenSize.adaptiveWidth(5.dp, 30.dp)
    val termsMarginTop = UtilityScreenSize.adaptiveMargin(16.dp, 30.dp)

    val alreadyMarginTop = UtilityScreenSize.adaptiveMargin(36.dp, 70.dp)
    val loginMarginTop = UtilityScreenSize.adaptiveMargin(8.dp, 16.dp)
    val loginBottomMargin = UtilityScreenSize.adaptiveMargin(40.dp, 70.dp)

    // Checkbox + Row offsets
    val rowOffsetX = UtilityScreenSize.adaptiveWidth((-10).dp, (-10).dp)
    val checkboxScale = UtilityScreenSize.adaptiveScale(0.80f, 1.10f)
    val checkboxOffsetY = UtilityScreenSize.adaptiveHeight((-16).dp, (-10).dp)


    val lastSource by themeViewModel.lastSource.collectAsState()

    BackHandler(enabled = !isUiLocked) {
        handleBackNavigation(
            themeViewModel = themeViewModel,
            keyboardController = keyboardController,
            lastSource = lastSource
        )
    }


     //  BaseStandardSmoothScreen(

    BaseHelperSmoothLayout(
        themeViewModel = themeViewModel,
        onBack = {
            if (!isUiLocked) {
                handleBackNavigation(
                    themeViewModel = themeViewModel,
                    keyboardController = keyboardController,
                    lastSource = lastSource
                )
            }
        },
        helpText = "Need help?",
       // showTopProgress = isLoading // ✅ SAME FLAG
    ) {

        /* -------------------- DIALOG OVERLAY -------------------- */
        // Global Pop Dialog Host
        GlobalPopDialogHost()


        /* -------------------- MAIN UI -------------------- */
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal, vertical = 0.dp)
                .background(MaterialTheme.colorScheme.background)
        ) {

            val (
                headerTitle,
                description,
                emailField,
                continueButton,
                termsRow,
                alreadyText,
                loginText
            ) = createRefs()




            Text(
                text = "Hello!",
                modifier = Modifier.constrainAs(headerTitle) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
                color = MaterialTheme.colorScheme.onSurface,
              //  color = BrandText.hero(),
                fontSize = UtilityScreenSize.adaptiveFontSize(32.sp, 28.sp),
                fontWeight = FontWeight.SemiBold,
                lineHeight = UtilityScreenSize.adaptiveFontSize(30.sp, 34.sp),
                letterSpacing = 0.2.sp,
                textAlign = TextAlign.Start
            )






            // DESCRIPTION
            Text(
                text = "Welcome to R30+ World! Enter your email to get started.",
                fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 26.sp),
                lineHeight = UtilityScreenSize.adaptiveLineHeight(22.sp, 40.sp),
                textAlign = TextAlign.Justify,
              //  color = BrandText.heroSecondary(),
                modifier = Modifier.constrainAs(description) {
                    top.linkTo(headerTitle.bottom, descTop)
                    start.linkTo(parent.start, descSide)
                    end.linkTo(parent.end, descSide)
                    width = Dimension.fillToConstraints
                }
            )

            // EMAIL FIELD
            CustomInputField(
                value = email,
                onValueChange = { email = it },
                placeholder = "Enter email",
                isEmailField = true,
                autoFocus = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(emailField) {
                        top.linkTo(description.bottom, emailMarginTop)
                        start.linkTo(parent.start, sideMargin)
                        end.linkTo(parent.end, sideMargin)
                        width = Dimension.fillToConstraints
                    }
            )


            // CONTINUE BUTTON
            SmartProgressBarButton(
                text = "Continue",
                isEnabled = isValidEmail && !isUiLocked,
                isLoading = isLoading,
                onClick = {
                    keyboardController?.hide()

                    if (isUiLocked) {
                        return@SmartProgressBarButton
                    }

                    val isInterConnected = Utility.isNetworkAvailable(context)
                    if (!isInterConnected) {
                        val mgs = "No network connection. Please enable Wi-Fi or mobile data."
                        PopDialogController.show(
                            message = mgs,
                            confirmText = "Okay"
                        )
                        return@SmartProgressBarButton
                    }


                    if (!isChecked) {
                        shakeTerms++
                        return@SmartProgressBarButton
                    }


                    // Check rate limit
                    val (allowed, retryAfter) = RateLimiter.runIfAllowed(context = context)
                    if (!allowed) {

                        val mgs = "Too many requests. Please try again in $retryAfter seconds."
                        PopDialogController.show(
                            message = mgs,
                            confirmText = "Okay"
                        )

                        return@SmartProgressBarButton
                    }

                    // 🔒 LOCK UI
                    isUiLocked = true
                    isLoading = true

                   /// authViewModel.checkUserExistence(email)


                    ///  remove this later when viewmodel is to be used

                    scope.launch {
                        keyboardController?.hide()
                        delay(400)
                        themeViewModel.navigateForward(Constants.VerifyFGCodeScreen)
                        themeViewModel.saveSource(Constants.RegisterUserEmail)

                    }

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(continueButton) {
                        top.linkTo(emailField.bottom, continueMarginTop)
                        start.linkTo(parent.start, sideMargin)
                        end.linkTo(parent.end, sideMargin)
                        width = Dimension.fillToConstraints
                    }
            )


            // TERMS ROW
            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier
                    .constrainAs(termsRow) {
                        top.linkTo(continueButton.bottom, termsMarginTop)
                        start.linkTo(parent.start, sideMargin)
                        end.linkTo(parent.end, sideMargin)
                        width = Dimension.fillToConstraints
                    }
                    .offset(x = rowOffsetX)
                    .shake(shakeTerms) // 👈 here
            ) {
                Checkbox(
                    checked = isChecked,
                    onCheckedChange = { if (!isLoading) isChecked = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = MaterialTheme.colorScheme.primary,
                        uncheckedColor = BrandText.heroWhitewash(),
                        checkmarkColor = Color.White
                    ),
                    modifier = Modifier
                        .scale(checkboxScale)
                        .offset(y = checkboxOffsetY)
                )

                TermsAndConditionsText(
                    modifier = Modifier.padding(
                        start = UtilityScreenSize.adaptiveWidth(4.dp, 12.dp)
                    )
                )
            }

            // ALREADY HAVE ACCOUNT
            Text(
                text = "Already have R30+ account?",
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 20.sp),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Normal,
                color = BrandText.heroAsh(),
                modifier = Modifier.constrainAs(alreadyText) {
                    top.linkTo(termsRow.bottom, alreadyMarginTop)
                    start.linkTo(parent.start, sideMargin)
                    end.linkTo(parent.end, sideMargin)
                    width = Dimension.fillToConstraints
                }
            )

            // LOGIN LINK
            Text(
                text = "Click here to login",
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 20.sp),
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .clickable(enabled = !isUiLocked) {
                        themeViewModel.navigateForward(Constants.UserLoginWithEmailScreen)
                        themeViewModel.saveSource(Constants.RegisterUserEmail)

                    }
                    .constrainAs(loginText) {
                        top.linkTo(alreadyText.bottom, loginMarginTop)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom, loginBottomMargin)
                        verticalBias = 0f
                    }
            )
        }
    }
}


@Composable
private fun ObserveUserCallBack(
    authViewModel: AuthViewModel,
    themeViewModel: ThemeViewModel,
    emailState: State<String>,
    onFinished: () -> Unit
) {
    val context = LocalContext.current

    // pass the email
    val email by emailState

    // Device signature
    val buildNumber = android.os.Build.ID
    val deviceNumber = android.os.Build.DEVICE
    val uspBDP = "$buildNumber$deviceNumber"

    // ✅ Create your dataStore instance
    val dataStore = remember { NavigationPreferenceDataStore(context) }

    LaunchedEffect(authViewModel) {
        authViewModel.checkUserResult.collect { checkResult ->
            checkResult.onSuccess { response ->

                when {
                    !response.exists && response.status == Constants.NO_USER_FOUND -> {
                        // Send OTP
                        authViewModel.sendOtp(email = email, buildNumber = uspBDP)
                    }

                    response.exists && response.status == Constants.ACCOUNT_COMPLETED -> {
                        PopDialogController.show(
                            message = "An account already exists with this email. Please log in.",
                            confirmText = "Okay",
                            tryAgainText = "Cancel",
                            onConfirm = {},
                            onTryAgain = {},

                        )
                        onFinished()
                    }

                    else -> {

                        val err = response.error.toString()
                        val mess = response.message.toString()
                        var dmsg = ""

                        dmsg = if (err != "null") err else mess

                        PopDialogController.show(
                            message = dmsg,
                            confirmText = "Okay"
                        )

                        onFinished()
                    }
                }

            }.onFailure { throwable ->
                val message = "Unexpected error occurred: " + throwable.message
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()

                PopDialogController.show(
                    message = message,
                    confirmText = "Okay"
                )
                onFinished()
            }
        }
    }

    LaunchedEffect(authViewModel) {
        authViewModel.sendOtpResult.collect { otpResult ->
            otpResult.onSuccess { response ->

                val success = response.success
                val message = response.message
                val error = response.error

                if (success == true && (message == Constants.OTP_SENT_TO_EMAIL || message == Constants.OTP_SENT_FOR)) {

                    Toast.makeText(context, "OTP sent successfully!", Toast.LENGTH_SHORT).show()
                    themeViewModel.navigateForward(Constants.VerifyOTPSignUpScreen)
                    themeViewModel.saveSource(Constants.RegisterUserEmail)

                    // ✅ Directly call suspending functions
                    dataStore.putEncrypted(key = Constants.USER_EMAIL, value =  email)

                    onFinished()


                } else {
                    Toast.makeText(context, response.error.toString(), Toast.LENGTH_SHORT).show()
                    PopDialogController.show(
                        message = response.error.toString(),
                        confirmText = "Okay"
                    )
                    onFinished()
                }

            }.onFailure { throwable ->
                val message = "Unexpected error occurred: " + throwable.message
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()

                PopDialogController.show(
                    message = message,
                    confirmText = "Okay"
                )
                onFinished()
            }

        }
    }
}


private fun handleBackNavigation(
    themeViewModel: ThemeViewModel,
    keyboardController: SoftwareKeyboardController?,
    lastSource: String
) {
    keyboardController?.hide()

    if (lastSource == Constants.UserLoginWithEmailScreen) {
        themeViewModel.navigateBack(Constants.UserLoginWithEmailScreen)
    } else {
        themeViewModel.navigateBack(Constants.WelcomePageScreen)
    }
}







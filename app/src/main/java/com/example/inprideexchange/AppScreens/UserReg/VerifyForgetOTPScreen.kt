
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
import com.example.inprideexchange.componets.buttons.SmartBlueButton
import com.example.inprideexchange.componets.MajorLayoutWrappers.BaseStandardScreen
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import com.example.inprideexchange.componets.customInputFields.SingleOtpInputField
import com.example.inprideexchange.Utils.rememberShakeController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun VerifyForgetOTPScreen(themeViewModel: ThemeViewModel) {

    var otp by rememberSaveable { mutableStateOf("") }

    // ⏱ TIMER
   // val totalTime = 120
    val totalTime = 12
    var timeLeft by rememberSaveable { mutableIntStateOf(totalTime) }
    var timerRunning by rememberSaveable { mutableStateOf(true) }

    val keyboardController = LocalSoftwareKeyboardController.current

    // 🔁 Countdown logic
    LaunchedEffect(timerRunning) {
        if (timerRunning) {
            while (timeLeft > 0) {
                delay(1_000)
                timeLeft--
            }
            timerRunning = false
        }
    }

    val formattedTime = String.format("%02d:%02d", timeLeft / 60, timeLeft % 60)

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

    val descTop = UtilityScreenSize.adaptiveMargin(10.dp, 40.dp)
    val descSide = UtilityScreenSize.adaptiveWidth(1.dp, 30.dp)
    val redMarginTop = UtilityScreenSize.adaptiveHeight(40.dp, 70.dp)
    val buttonMarginTop = UtilityScreenSize.adaptiveMargin(40.dp, 60.dp)
    val sideMargin = UtilityScreenSize.adaptiveWidth(5.dp, 30.dp)
    val CddMarginTop = UtilityScreenSize.adaptiveHeight(20.dp, 70.dp)


    val resendTextSize = UtilityScreenSize.adaptiveFontSize(13.sp, 18.sp)
    val resendTextSizeT3 = UtilityScreenSize.adaptiveFontSize(16.sp, 22.sp)

    val resendTextSizeT2 = UtilityScreenSize.adaptiveFontSize(14.sp, 20.sp)


    BaseStandardScreen(
        onBack = {
            themeViewModel.navigateTo(Constants.RegisterUserEmail)
            keyboardController?.hide()
        },
        helpText = "Verify OTP",
    ) {

        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal, vertical = paddingVertical)
                .background(MaterialTheme.colorScheme.background)
        ) {

            val (description, otpField, timerOrResend, continueButton) = createRefs()

            // 📄 Description
            Text(
                text = "For your security, we’ve sent a verification code to your email. Enter it to continue updating your password",
                fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 26.sp),
                lineHeight = UtilityScreenSize.adaptiveFontSize(22.sp, 40.sp),
                textAlign = TextAlign.Justify,
                modifier = Modifier.constrainAs(description) {
                    top.linkTo(parent.top, descTop)
                    start.linkTo(parent.start, descSide)
                    end.linkTo(parent.end, descSide)
                    width = Dimension.fillToConstraints
                }
            )

            // 🔢 OTP FIELD (SHAKES on error)
            SingleOtpInputField(
                otpLength = 5,
                onOtpComplete = { otp = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .offset { IntOffset(shakeOffset.value.toInt(), 0) }
                    .constrainAs(otpField) {
                        top.linkTo(description.bottom, redMarginTop)
                        start.linkTo(parent.start, sideMargin)
                        end.linkTo(parent.end, sideMargin)
                        width = Dimension.fillToConstraints
                    }
            )


            // ▶ Continue Button
            SmartBlueButton(
                text = "Continue",
                isEnabled = otp.length == 5,
                onClick = {
                    keyboardController?.hide()

                    // ❌ Wrong OTP → shake only
                    if (otp != "12345") {
                        scope.launch { shake() }
                    }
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
            Box(
                modifier = Modifier.constrainAs(timerOrResend) {
                   top.linkTo(continueButton.bottom, CddMarginTop)
                   bottom.linkTo(parent.bottom, CddMarginTop)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    verticalBias = 0.2f

                }
            ) {
                if (timerRunning) {
                    Text(
                        text = "Resend OTP in $formattedTime",
                        fontSize = resendTextSize,
                        textAlign = TextAlign.Center
                    )
                } else {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Did not receive an OTP?", fontSize = resendTextSizeT2)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Click Here",
                            fontSize = resendTextSizeT3,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.clickable {
                                timeLeft = totalTime
                                timerRunning = true
                                otp = ""
                            }
                        )
                    }
                }
            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun VerifyForgetOTPScreenPreview() {
    MaterialTheme {
        VerifyForgetOTPScreen(
            themeViewModel = TODO()
        )
    }
}

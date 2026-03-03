
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.UserLoginComponets.CustomInputField
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_PHONE_16_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_TABLET_24_Dp
import com.example.inprideexchange.Utils.Utility
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.buttons.SmartBlueButton
import com.example.inprideexchange.componets.MajorLayoutWrappers.BaseStandardScreen
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel


@Composable
fun ForgetPasswordEmailVerify(themeViewModel: ThemeViewModel) {

    var email by rememberSaveable { mutableStateOf("") }
    val isValidEmail = Utility.isValidEmail(email)

    val keyboardController = LocalSoftwareKeyboardController.current

    // ADAPTIVE VALUES (clean and consistent)
    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp,
        HORIZONTAL_TABLET_32_Dp.dp
    )
    val paddingVertical = UtilityScreenSize.adaptiveHeight(
        VERTICAL_PHONE_16_Dp.dp,
        VERTICAL_TABLET_24_Dp.dp
    )

    val descTop = UtilityScreenSize.adaptiveMargin(1.dp, 40.dp)
    val descSide = UtilityScreenSize.adaptiveWidth(1.dp, 30.dp)

    val emailMarginTop = UtilityScreenSize.adaptiveHeight(50.dp, 70.dp)
    val continueMarginTop = UtilityScreenSize.adaptiveMargin(40.dp, 60.dp)

    val sideMargin = UtilityScreenSize.adaptiveWidth(5.dp, 30.dp)


    BaseStandardScreen(
        onBack = {
            themeViewModel.navigateBack(Constants.AutoLoginSettingsScreen)
            keyboardController?.hide()
        },
        helpText ="Verify email",
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal, vertical = paddingVertical)
                .background(MaterialTheme.colorScheme.background)
        ) {
            val (
                description,
                emailField,
                continueButton
            ) = createRefs()

            // DESCRIPTION
            Text(
                text = "Kindly enter registered email, an OTP will be sent to you, make sure you can access your email address.",
                fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 26.sp),
                lineHeight = UtilityScreenSize.adaptiveLineHeight(22.sp, 40.sp),
                textAlign = TextAlign.Justify,
                modifier = Modifier.constrainAs(description) {
                    top.linkTo(parent.top, descTop)
                    start.linkTo(parent.start, descSide)
                    end.linkTo(parent.end, descSide)
                    width = Dimension.fillToConstraints
                }
            )

            // EMAIL FIELD
            CustomInputField(
                value = email,
                onValueChange = { email = it },
                placeholder = "Enter registered email",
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
            SmartBlueButton(
                text = "Continue",
                isEnabled = isValidEmail,
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(continueButton) {
                        top.linkTo(emailField.bottom, continueMarginTop)
                        start.linkTo(parent.start, sideMargin)
                        end.linkTo(parent.end, sideMargin)
                        width = Dimension.fillToConstraints
                    }
            )

        }
    }
}


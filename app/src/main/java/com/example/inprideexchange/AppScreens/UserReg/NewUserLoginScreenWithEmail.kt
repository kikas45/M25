package com.example.inprideexchange.AppScreens.UserReg

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.UserLoginComponets.CustomInputFieldBoxType
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_PHONE_16_Dp
import com.example.inprideexchange.Utils.Constants.VERTICAL_TABLET_24_Dp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.appThemeScreen.NavigationPreferenceDataStore
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.UpgradedToolBar.BaseHelperSmoothLayout
import com.example.inprideexchange.componets.buttons.ProceedButton
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.ui.theme.BrandText



@Composable
fun NewUserLoginScreenWithEmail(themeViewModel: ThemeViewModel) {
    val context = LocalContext.current
    var email by rememberSaveable { mutableStateOf("") }

    var isChecked by rememberSaveable { mutableStateOf(false) }
    var shakeTerms by rememberSaveable { mutableStateOf(0) }

    // ✅ Create your dataStore instance
    val dataStore = remember { NavigationPreferenceDataStore(context) }
    val scope = rememberCoroutineScope()



    val   marginEnd = UtilityScreenSize.adaptiveWidth(1.dp, 24.dp)
    val  marginBottom = UtilityScreenSize.adaptiveHeight(16.dp, 24.dp)

    val keyboardController = LocalSoftwareKeyboardController.current
    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp, HORIZONTAL_TABLET_32_Dp.dp
    )
    val paddingVertical = UtilityScreenSize.adaptiveHeight(
        VERTICAL_PHONE_16_Dp.dp, VERTICAL_TABLET_24_Dp.dp
    )

    val emailMarginTop = UtilityScreenSize.adaptiveHeight(25.dp, 70.dp)
    val termsMarginTop = UtilityScreenSize.adaptiveMargin(16.dp, 30.dp)


    BackHandler {
        themeViewModel.navigateBack(Constants.WelcomePageScreen)

    }



    BaseHelperSmoothLayout(
        themeViewModel = themeViewModel,
        onBack = {
            themeViewModel.navigateBack(Constants.SCREEN_THEME)
            keyboardController?.hide()
        },
        onHelp = {
            Toast.makeText(context, "Helper Clicked", Toast.LENGTH_SHORT).show()
        },
        helpText = "Need help?"
    ) {

        // Global Pop Dialog Host
        GlobalPopDialogHost()

        // Scrollable Column for nested scroll behavior
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal, vertical = 0.dp)
        ) {

            val (headerTitle, title, emailField,termsRow, proceedButton) = createRefs()



            Text(
                text = "Hello!",
                modifier = Modifier.constrainAs(headerTitle) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
               // color = MaterialTheme.colorScheme.onSurface,
                color = BrandText.hero(),
                fontSize = UtilityScreenSize.adaptiveFontSize(32.sp, 28.sp),
                fontWeight = FontWeight.SemiBold,
                lineHeight = UtilityScreenSize.adaptiveFontSize(30.sp, 34.sp),
                letterSpacing = 0.2.sp,
                textAlign = TextAlign.Start
            )



            Text(
                text = "Welcome to M25 World! Enter your email to login or sign up.",
                modifier = Modifier.constrainAs(title) {
                    top.linkTo(headerTitle.bottom, margin = 20.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
              //  color = MaterialTheme.colorScheme.onSurfaceVariant,
                color = BrandText.hero(),
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 18.sp),
                fontWeight = FontWeight.Normal,
                lineHeight = UtilityScreenSize.adaptiveFontSize(22.sp, 26.sp),
                textAlign = TextAlign.Start
            )

            // EMAIL FIELD
            CustomInputFieldBoxType(
                value = email,
                onValueChange = { email = it },
                placeholder = "Enter email",
                isEmailField = true,
                autoFocus = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(emailField) {
                        top.linkTo(title.bottom, emailMarginTop)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        width = Dimension.fillToConstraints
                    }
            )


            TermsAndConditionsTextV2(
                modifier = Modifier.constrainAs(termsRow) {
                    top.linkTo(emailField.bottom, termsMarginTop)
                    start.linkTo(parent.start, 6.dp)
                    end.linkTo(parent.end, 8.dp)
                    width = Dimension.fillToConstraints
                }
            )




            ProceedButton(
                text = "Proceed",
                isEnabled = true,
                onClick = {

                    if (!isChecked) {
                        shakeTerms++
                        return@ProceedButton
                    }

                },
                modifier = Modifier.constrainAs(proceedButton) {
                    top.linkTo(termsRow.bottom, margin = 50.dp)
                    end.linkTo(parent.end, margin = marginEnd)
                    bottom.linkTo(parent.bottom, margin = marginBottom)
                    verticalBias = 1f


                }
            )



        }
    }
}



@Composable
private fun TermsAndConditionsTextV2(isEnabled: Boolean = true, modifier: Modifier = Modifier) {

    val context = LocalContext.current
    val fontSize = UtilityScreenSize.adaptiveFontSize(13.sp, 20.sp)
    val lineHeight = UtilityScreenSize.adaptiveLineHeight(20.sp, 30.sp)
    val linkColor = MaterialTheme.colorScheme.primary
   // val normalColor = MaterialTheme.colorScheme.onBackground
    val normalColor = BrandText.hero()


    val annotatedText = buildAnnotatedString {

        withStyle(
            style = ParagraphStyle(
                lineHeight = lineHeight
            )
        ) {

            // Normal text
            withStyle(
                SpanStyle(
                    color = normalColor,
                    fontSize = fontSize
                )
            ) {
                append("By providing your email, you agree to our ")
            }

            // Privacy
            pushStringAnnotation("PRIVACY", "privacy")
            withStyle(
                SpanStyle(
                    color = linkColor,
                    fontSize = fontSize,
                    fontWeight = FontWeight.Medium
                )
            ) {
                append("Privacy Policy")
            }



            pop()

            // Ampersand
            withStyle(
                SpanStyle(
                    color = normalColor,
                    fontSize = fontSize,
                    fontWeight = FontWeight.Normal
                )
            ) {
                append(" and ")
            }
            // Terms
            pushStringAnnotation("TERMS", "terms")
            withStyle(
                SpanStyle(
                    color = linkColor,
                    fontSize = fontSize,
                    fontWeight = FontWeight.Medium
                )
            ) {
                append("Terms of Use.")
            }

            pop()
        }
    }

    ClickableText(
        text = annotatedText,
        modifier = modifier.fillMaxWidth(),
        style = TextStyle(
            fontSize = fontSize,
            lineHeight = lineHeight,
            textAlign = TextAlign.Justify
        ),
        onClick = { offset ->
            if (!isEnabled) return@ClickableText
            annotatedText.getStringAnnotations("TERMS", offset, offset)
                .firstOrNull()?.let {
                    Toast.makeText(context, "Clicked on Terms and Conditions", Toast.LENGTH_SHORT)
                        .show()
                }
            annotatedText.getStringAnnotations("PRIVACY", offset, offset)
                .firstOrNull()?.let {
                    Toast.makeText(context, "Clicked on Privacy Policy", Toast.LENGTH_SHORT).show()
                }
        }
    )
}

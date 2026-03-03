package com.example.inprideexchange.AppScreens.UserReg

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.example.inprideexchange.R
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_PHONE_24_Dp
import com.example.inprideexchange.Utils.Constants.HORIZONTAL_TABLET_32_Dp
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen_No_Delay_Progress_State
import com.example.inprideexchange.componets.buttons.ProceedButton
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.ui.theme.BrandText

@Composable
fun IdentityVerificationConsentScreen(themeViewModel: ThemeViewModel) {

    val keyboardController = LocalSoftwareKeyboardController.current

    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp,
        HORIZONTAL_TABLET_32_Dp.dp
    )

    val marginEnd = UtilityScreenSize.adaptiveWidth(1.dp, 24.dp)
    val marginBottom = UtilityScreenSize.adaptiveHeight(16.dp, 24.dp)

    BackHandler {
        themeViewModel.navigateBack(Constants.WelcomePageScreen)
        themeViewModel.saveSource("")
        keyboardController?.hide()
    }
   /// BaseStandardSmoothScreen
      BaseStandardSmoothScreen_No_Delay_Progress_State(
        themeViewModel = themeViewModel,
        onBack = {
            themeViewModel.navigateBack(Constants.WelcomePageScreen)
            themeViewModel.saveSource("")
            keyboardController?.hide()
        }
    ) {



        GlobalPopDialogHost()

        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = paddingHorizontal)
                .background(MaterialTheme.colorScheme.background)
        ) {

            // ✅ Proper unique references
            val (
                headerTitle,
                descriptionText,
                imageCamera,
                consentText,
                proceedButton
            ) = createRefs()

            // ---------------- Header ----------------
            Text(
                text = "Identity Verification",
                modifier = Modifier.constrainAs(headerTitle) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
              //  color = MaterialTheme.colorScheme.onSurface,
              //  color = BrandText.hero(),
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = UtilityScreenSize.adaptiveFontSize(32.sp, 28.sp),
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Start
            )

            // ---------------- Description ----------------


            Text(
                text = "Now, find a well-lit spot and take a photo of your face so we know it's really you. To proceed, ''Click Start''.",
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




            // ---------------- Camera Image ----------------

            Box(
                modifier = Modifier.constrainAs(imageCamera) {
                    top.linkTo(descriptionText.bottom, margin = 30.dp)
                    bottom.linkTo(consentText.top, margin = 30.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                },
                contentAlignment = Alignment.Center
            ) {

                // 🔹 Shadow layer
                Image(
                    painter = painterResource(id = R.drawable.camera_image),
                    contentDescription = null,
                    modifier = Modifier
                        .size(200.dp)
                        .graphicsLayer {
                            rotationZ = 4f
                            alpha = 0.4f
                        }
                        .blur(8.dp)
                        .graphicsLayer {
                            translationY = 20f   // moves shadow downward
                        }
                )

                // 🔹 Real Image
                Image(
                    painter = painterResource(id = R.drawable.camera_image),
                    contentDescription = "Camera Image",
                    modifier = Modifier
                        .size(200.dp)
                        .graphicsLayer {
                            rotationZ = 4f
                        }
                )
            }



            // ---------------- Consent Text ----------------

            Text(
                text = buildAnnotatedString {

                    // Normal part
                    withStyle(
                        style = SpanStyle(
                          //  color = MaterialTheme.colorScheme.onSurfaceVariant,
                            color = BrandText.heroSecondary(),
                            fontWeight = FontWeight.Normal
                        )
                    ) {
                        append("By pressing start, I give my ")
                    }

                    // Primary colored part
                    withStyle(
                        style = SpanStyle(
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium
                        )
                    ) {
                        append("consent to the collection and processing of my personal data.")
                    }
                },
                modifier = Modifier.constrainAs(consentText) {
                    bottom.linkTo(proceedButton.top, margin = 20.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
                fontSize = UtilityScreenSize.adaptiveFontSize(14.sp, 18.sp),
                textAlign = TextAlign.Justify,
                lineHeight = 24.sp, // 🔥 makes text breathe better
            )





            // ---------------- Proceed Button ----------------
            ProceedButton(
                text = "Start",
                isEnabled = true,
                onClick = {
                    themeViewModel.navigateForward(Constants.FaceVerification)
                    themeViewModel.saveSource("")
                },
                modifier = Modifier.constrainAs(proceedButton) {
                    end.linkTo(parent.end, margin = marginEnd)
                    bottom.linkTo(parent.bottom, margin = marginBottom)
                }
            )
        }
    }
}

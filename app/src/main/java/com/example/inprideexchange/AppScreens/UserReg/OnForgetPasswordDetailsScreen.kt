package com.example.inprideexchange.AppScreens.UserReg

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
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
import com.example.inprideexchange.componets.UpgradedToolBar.BaseStandardSmoothScreen
import com.example.inprideexchange.componets.buttons.ProceedButton
import com.example.inprideexchange.componets.customDailogs.GlobalPopDialogHost
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.ui.theme.BrandText

@Composable
fun OnForgetPasswordDetailsScreen(themeViewModel: ThemeViewModel) {

    val keyboardController = LocalSoftwareKeyboardController.current
    val paddingHorizontal = UtilityScreenSize.adaptiveWidth(
        HORIZONTAL_PHONE_24_Dp.dp, HORIZONTAL_TABLET_32_Dp.dp
    )
    val paddingVertical = UtilityScreenSize.adaptiveHeight(
        VERTICAL_PHONE_16_Dp.dp, VERTICAL_TABLET_24_Dp.dp
    )

  val   marginEnd = UtilityScreenSize.adaptiveWidth(1.dp, 24.dp)
   val  marginBottom = UtilityScreenSize.adaptiveHeight(16.dp, 24.dp)

    BackHandler {
        themeViewModel.navigateBack(Constants.WelcomePageScreen)
        themeViewModel.saveSource("")
        keyboardController?.hide()
    }

    BaseStandardSmoothScreen(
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
                .padding(horizontal = paddingHorizontal, vertical = 0.dp)
                .background(MaterialTheme.colorScheme.background)
        ) {

            val (headerTitle, title, stepsCard, proceedButton) = createRefs()



            Text(
                text = "Forget password",
                modifier = Modifier.constrainAs(headerTitle) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
               // color = MaterialTheme.colorScheme.onSurface,
              //  color = BrandText.hero(),
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = UtilityScreenSize.adaptiveFontSize(32.sp, 28.sp),
                fontWeight = FontWeight.Medium,
                lineHeight = UtilityScreenSize.adaptiveFontSize(30.sp, 34.sp),
                letterSpacing = 0.2.sp,
                textAlign = TextAlign.Start
            )



            Text(
                text = "Follow these steps to recover your password:",
                modifier = Modifier.constrainAs(title) {
                    top.linkTo(headerTitle.bottom, margin = 20.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                },
               // color = MaterialTheme.colorScheme.onSurfaceVariant,
                color = BrandText.heroSecondary(),
                fontSize = UtilityScreenSize.adaptiveFontSize(14.sp, 18.sp),
                fontWeight = FontWeight.Normal,
                lineHeight = UtilityScreenSize.adaptiveFontSize(22.sp, 26.sp),
                textAlign = TextAlign.Start
            )


            InstructionStepsCard(
                steps = listOf(
                    "Enter the 5-digit code",
                    "Get verified.",
                    "Change your password."
                ),
                modifier = Modifier.constrainAs(stepsCard) {
                    top.linkTo(title.bottom, margin = 34.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
            )




            ProceedButton(
                text = "Proceed",
                isEnabled = true,
                onClick = {
                    themeViewModel.navigateForward(Constants.VerifyFGCodeScreen)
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

@Composable
private fun InstructionStepsCard(
    steps: List<String>,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surface.copy(alpha = 0.96f)
        ),
        border = BorderStroke(
            width = UtilityScreenSize.adaptiveBorder(1.dp, 1.5.dp),
            color = colors.outline.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = UtilityScreenSize.adaptiveWidth(16.dp, 24.dp),
                    vertical = UtilityScreenSize.adaptiveHeight(16.dp, 20.dp)
                ),
            verticalArrangement = Arrangement.spacedBy(
                UtilityScreenSize.adaptiveHeight(14.dp, 18.dp)
            )
        ) {
            steps.forEachIndexed { index, text ->
                InstructionStepItem(
                    stepNumber = index + 1,
                    text = text
                )
            }
        }
    }
}

@Composable
private fun InstructionStepItem(
    stepNumber: Int,
    text: String,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically // 👈 FIX
    ) {

        Box(
            modifier = Modifier
                .size(UtilityScreenSize.adaptiveWidth(28.dp, 32.dp))
                .clip(CircleShape)
                .background(colors.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stepNumber.toString(),
                color = colors.onPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = text,
           color = colors.onSurface,
            fontSize = UtilityScreenSize.adaptiveFontSize(14.sp, 16.sp),
            lineHeight = UtilityScreenSize.adaptiveFontSize(20.sp, 22.sp)
        )
    }
}



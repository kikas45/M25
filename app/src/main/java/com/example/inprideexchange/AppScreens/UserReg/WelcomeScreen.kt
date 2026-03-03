package com.example.inprideexchange.AppScreens.UserReg

import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.componets.buttons.DeepOrangeButton
import com.example.inprideexchange.componets.customLogos.FourSureLogo
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.ui.theme.BrandText

@Composable
fun WelcomePageScreen(themeViewModel: ThemeViewModel) {
    val colorScheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    val context = LocalContext.current

    BackHandler {
        if (context is ComponentActivity) {
            context.finish()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = UtilityScreenSize.adaptiveWidth(24.dp, 32.dp),
                vertical = UtilityScreenSize.adaptiveHeight(16.dp, 24.dp)
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(10.dp, 20.dp)))


        Box(
            modifier = Modifier
                .wrapContentSize()
                .padding(top = UtilityScreenSize.adaptiveHeight(100.dp, 250.dp))
        ) {



            Text(
                text = buildAnnotatedString {

                    // Normal part
                    withStyle(
                        style = SpanStyle(
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium,
                        )
                    ) {
                        append("R")
                    }

                    // Primary colored part
                    withStyle(
                        style = SpanStyle(
                            color = BrandText.heroSecondary(),
                            fontWeight = FontWeight.Medium
                        )
                    ) {
                        append("30+")
                    }
                },
                style = typography.headlineSmall.copy(
                    fontSize = UtilityScreenSize.adaptiveFontSize(
                        phoneSp = 60.sp,
                        tabletSp = 100.sp
                    ),
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onBackground,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.fillMaxWidth()
            )


        }





        Spacer(
            modifier = Modifier.height(
                UtilityScreenSize.adaptiveHeight(
                    phoneDp = 10.dp,
                    tabletDp = 24.dp
                )
            )
        )


        Text(
            text = buildAnnotatedString {

                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Normal,
                        color = colorScheme.onBackground,
                    )
                ) {
                    append("We build wealth, the")
                }

                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.primary
                    )
                ) {
                    append(" smart")
                }

                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Normal,
                        color = colorScheme.onBackground,
                    )
                ) {
                    append(" way.")
                }
            },
            style = typography.headlineMedium.copy(
                fontSize = UtilityScreenSize.adaptiveFontSize(30.sp, 40.sp),
                letterSpacing = 1.sp,
                textAlign = TextAlign.Center,
                lineHeight = UtilityScreenSize.adaptiveFontSize(34.sp, 48.sp)
            ),
            modifier = Modifier.fillMaxWidth()
        )


/*
        Text(
            text = buildAnnotatedString {

                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Normal,
                        color = colorScheme.onBackground,
                    )
                ) {
                    append("Find your space, ")
                }

                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.primary
                    )
                ) {
                    append("connect")
                }

                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Normal,
                        color = colorScheme.onBackground,
                    )
                ) {
                    append(" & thrive.")
                }
            },
            style = typography.headlineMedium.copy(
                fontSize = UtilityScreenSize.adaptiveFontSize(30.sp, 40.sp),
                letterSpacing = 1.sp,
                textAlign = TextAlign.Center,
                lineHeight = UtilityScreenSize.adaptiveFontSize(34.sp, 48.sp)
            ),
            modifier = Modifier.fillMaxWidth()
        )

*/



        Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(16.dp, 22.dp)))

        Text(
            //  text = "Join a community of over 1000+ to discover the best hostels, roommates, and campus services near you.",
            text = "Join 1,000+ members learning smarter strategies to manage retirement plans, grow wealth, and take control of their financial future.",
            style = typography.bodyLarge.copy(
                fontSize = UtilityScreenSize.adaptiveFontSize(phoneSp = 16.sp, tabletSp = 22f.sp),
                color = colorScheme.onSurface,
                textAlign = TextAlign.Center, // ✅ JUSTIFIED
                lineHeight = UtilityScreenSize.adaptiveFontSize(22.sp, 28.sp)
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(60.dp, 70.dp)))

        Spacer(modifier = Modifier.weight(1f))

        DeepOrangeButton(
            text = "Login",
            filled = false,
            onClick = {

                themeViewModel.navigateForward(Constants.UserLoginWithEmailScreen)
                themeViewModel.saveSource(Constants.WelcomePageScreen)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = UtilityScreenSize.adaptiveWidth(10.dp, 40.dp))
        )

        Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(30.dp, 60.dp)))


        DeepOrangeButton(
            text = "Sign up",
            filled = true,
            onClick = {


                themeViewModel.navigateForward(Constants.RegisterUserEmail)
                themeViewModel.saveSource(Constants.WelcomePageScreen)

            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = UtilityScreenSize.adaptiveWidth(10.dp, 40.dp))
        )


        Text(
            text = "Version 1.0.0 (C) 2024",
            style = typography.labelSmall.copy(
                fontSize = UtilityScreenSize.adaptiveFontSize(12.sp, 16.sp),
                color = colorScheme.onSurfaceVariant
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(
                    bottom = UtilityScreenSize.adaptiveHeight(30.dp, 40.dp),
                    top = UtilityScreenSize.adaptiveHeight(50.dp, 80.dp)
                )
        )


    }

}




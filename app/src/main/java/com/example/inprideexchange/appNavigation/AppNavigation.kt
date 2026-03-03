package com.example.inprideexchange.appNavigation

import ForgetPasswordEmailVerify
import RegisterUserEmail
import VerifyOTPSignUpScreen
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.navigation.NavHostController
import com.example.inprideexchange.AppScreens.UserReg.AccountInitializationScreen
import com.example.inprideexchange.AppScreens.UserReg.AutoLoginSettingsScreen
import com.example.inprideexchange.AppScreens.UserReg.ConfirmSetPasswordScreen
import com.example.inprideexchange.AppScreens.UserReg.FaceVerification
import com.example.inprideexchange.AppScreens.UserReg.IdentityVerificationConsentScreen
import com.example.inprideexchange.AppScreens.UserReg.NewSetPasswordScreen
import com.example.inprideexchange.AppScreens.UserReg.NewUserLoginScreenWithEmail
import com.example.inprideexchange.AppScreens.UserReg.OnForgetPasswordDetailsScreen
import com.example.inprideexchange.AppScreens.UserReg.PersonalDetailsScreen
import com.example.inprideexchange.AppScreens.UserReg.PhoneNumberScreen
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import com.example.inprideexchange.AppScreens.UserReg.UserLoginWithEmailScreen
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import com.example.inprideexchange.AppScreens.appThemeScreen.SetAppThemeScreen
import com.example.inprideexchange.AppScreens.UserReg.UserLoginWithPasswordScreen
import com.example.inprideexchange.AppScreens.UserReg.WelcomePageScreen
import com.example.inprideexchange.AppScreens.UserReg.UserInformationScreen
import com.example.inprideexchange.AppScreens.UserReg.SetPasswordScreen
import com.example.inprideexchange.AppScreens.UserReg.SplashScreen
import com.example.inprideexchange.AppScreens.UserReg.VerifyFGCodeScreen


@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppNavigation(
    navController: NavHostController,
    themeViewModel: ThemeViewModel
) {
    val currentTheme by themeViewModel.currentTheme.collectAsState()
    val currentColorScheme by themeViewModel.currentColorScheme.collectAsState()

    // Reactive navigation
    LaunchedEffect(Unit) {
        themeViewModel.navigationEvent.collect { screen ->
            navController.navigate(screen) {
                launchSingleTop = true
                popUpTo(navController.graph.startDestinationId) { inclusive = true }
                restoreState = false
            }
        }
    }




    AnimatedNavHost(
        navController = navController,
        startDestination = Constants.SplashScreen,

        modifier = Modifier
            .fillMaxSize()
            .clipToBounds()
            .background(MaterialTheme.colorScheme.background),


        enterTransition = ProtonNavAnimation.enter,
        exitTransition = ProtonNavAnimation.exit,
        popEnterTransition = ProtonNavAnimation.popEnter,
        popExitTransition = ProtonNavAnimation.popExit

    ) {


        composable(Constants.SplashScreen) {
            SplashScreen(themeViewModel)
        }


        composable(Constants.NewSetPasswordScreen) {
            NewSetPasswordScreen(themeViewModel)
        }


        composable(Constants.AccountInitializationScreen) {
            AccountInitializationScreen(themeViewModel)
        }



        composable(Constants.ConfirmSetPasswordScreen) {
            ConfirmSetPasswordScreen(themeViewModel)
        }



        composable(Constants.FaceVerification) {
            FaceVerification(themeViewModel)
        }


        composable(Constants.WelcomePageScreen) {
            WelcomePageScreen(themeViewModel)
        }


        composable(Constants.RegisterUserEmail) {
            RegisterUserEmail(themeViewModel)
        }


        composable(Constants.VerifyFGCodeScreen
        ) {
            VerifyFGCodeScreen(themeViewModel)
        }


        composable(Constants.PhoneNumberScreen) {
            PhoneNumberScreen(themeViewModel)
        }


        composable(Constants.PersonalDetailsScreen
        ) {
            PersonalDetailsScreen(themeViewModel)
        }



        composable(Constants.UserInformationScreen) {
            UserInformationScreen(themeViewModel)
        }


        composable(Constants.ForgetPasswordEmailVerify) {
            ForgetPasswordEmailVerify(themeViewModel)
        }


        composable(Constants.OnForgetPasswordDetailsScreen) {
            OnForgetPasswordDetailsScreen(themeViewModel)
        }


        composable(Constants.SetPasswordScreen) {
            SetPasswordScreen(themeViewModel)
        }


        composable(Constants.UserLoginWithPasswordScreen) {
            UserLoginWithPasswordScreen(themeViewModel)
        }


        composable(Constants.VerifyOTPSignUpScreen) {
            VerifyOTPSignUpScreen(themeViewModel)
        }


        composable(Constants.AutoLoginSettingsScreen) {
            AutoLoginSettingsScreen(themeViewModel)
        }


        composable(Constants.UserLoginWithEmailScreen) {
            UserLoginWithEmailScreen(themeViewModel)
        }




        composable(Constants.IdentityVerificationConsentScreen) {
            IdentityVerificationConsentScreen(themeViewModel)
        }


        composable(Constants.NewUserLoginScreenWithEmail) {
            NewUserLoginScreenWithEmail(themeViewModel)
        }




        composable(Constants.SCREEN_THEME) {
            SetAppThemeScreen(
                currentTheme = currentTheme,
                currentColorScheme = currentColorScheme,
                themeViewModel = themeViewModel
            )
        }
    }
}


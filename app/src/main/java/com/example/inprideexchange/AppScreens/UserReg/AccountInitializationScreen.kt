package com.example.inprideexchange.AppScreens.UserReg

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.Constants
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import kotlinx.coroutines.delay

@Composable
fun AccountInitializationScreen(themeViewModel: ThemeViewModel) {

    // 🔄 Simulate API call
    LaunchedEffect(Unit) {
        delay(2500) // simulate network call

        themeViewModel.navigateForward(Constants.AutoLoginSettingsScreen)
        themeViewModel.saveSource("")

    }


    BackHandler {

    }



    val infiniteTransition = rememberInfiniteTransition(label = "")

    val scale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    val colorScheme = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.background),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 🌟 Animated Circle Loader
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .scale(scale)
                    .background(
                        color = colorScheme.primaryContainer,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator(
                    strokeWidth = 4.dp,
                    color = colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Creating your account",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Please wait a moment...",
                fontSize = 14.sp,
                color = colorScheme.onSurfaceVariant
            )
        }
    }
}
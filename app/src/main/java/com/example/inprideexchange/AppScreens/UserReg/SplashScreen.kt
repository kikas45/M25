package com.example.inprideexchange.AppScreens.UserReg

import androidx.compose.animation.animateColor
import com.example.inprideexchange.componets.viewmodel.ThemeViewModel
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.inprideexchange.Utils.Constants
import kotlinx.coroutines.delay
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import com.example.inprideexchange.ui.theme.BrandText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SplashScreen(themeViewModel: ThemeViewModel) {

    val density = LocalDensity.current

    // Store measured text width
    var textWidthPx by remember { mutableStateOf(0) }

    // 🔁 Infinite color animation
    val infiniteTransition = rememberInfiniteTransition(label = "")

    val animatedColor by infiniteTransition.animateColor(
        initialValue = MaterialTheme.colorScheme.primary,
        targetValue = MaterialTheme.colorScheme.secondary,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    // 📊 Progress animation
    var startAnimation by remember { mutableStateOf(false) }

    val progress by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(
            durationMillis = 1500,
            easing = LinearEasing
        ),
        label = ""
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(1500)
        themeViewModel.navigateForward(Constants.WelcomePageScreen)
        themeViewModel.saveSource("")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ✨ Animated Text (Measure Width)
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
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = animatedColor,
                modifier = Modifier.onGloballyPositioned { coordinates ->
                    textWidthPx = coordinates.size.width
                }
            )





            Spacer(modifier = Modifier.height(4.dp))

            // 📊 Progress Bar matches text width
            if (textWidthPx > 0) {
                LinearProgressIndicator(
                    progress = progress,
                    modifier = Modifier
                        .width(with(density) { textWidthPx.toDp() + 30.dp })
                        .height(4.dp)
                        .clip(RoundedCornerShape(50)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }
    }
}



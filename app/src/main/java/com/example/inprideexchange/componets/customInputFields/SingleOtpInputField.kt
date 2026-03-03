package com.example.inprideexchange.componets.customInputFields

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityImagesSeize
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes
import kotlinx.coroutines.delay

@Composable
fun SingleOtpInputField(
    otpLength: Int = 5,
    onOtpComplete: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Enter 5-digit OTP",
    autoFocus: Boolean = true,
) {
    var otpText by remember { mutableStateOf("") }
    var isFocused by remember { mutableStateOf(false) }

    val colorScheme = MaterialTheme.colorScheme
    val isValidOtp = otpText.length == otpLength
    val focusManager = LocalFocusManager.current
    var hasCompleted by remember { mutableStateOf(false) }

    // -------------------------
    // Animated border color
    // -------------------------
    val borderColor by animateColorAsState(
        targetValue = when {
            isValidOtp -> colorScheme.primary
            isFocused -> colorScheme.primary.copy(alpha = 0.7f)
            else -> colorScheme.surfaceVariant
        },
        animationSpec = tween(250)
    )

    // Animated background fade
    val backgroundAlpha by animateFloatAsState(
        targetValue = if (isValidOtp) 0.12f else 0f,
        animationSpec = tween(350, easing = LinearOutSlowInEasing)
    )

    val backgroundColor = colorScheme.surface
        .copy(alpha = 1f)
        .compositeOver(colorScheme.primary.copy(alpha = backgroundAlpha))

    val clearIconBg by animateColorAsState(
        targetValue = if (otpText.isNotEmpty())
            colorScheme.primary.copy(alpha = 0.2f)
        else colorScheme.surfaceVariant,
        animationSpec = tween(250)
    )

    val startPadding = UtilityScreenSize.adaptiveWidth(20.dp, 24.dp)

    // Autofocus
    LaunchedEffect(Unit) {
        if (autoFocus) delay(200)
    }

    Box(
        modifier = modifier
            .height(UtilityScreenSize.adaptiveHeight(55.dp, 70.dp))
            .background(backgroundColor, AppShapes.Rounded12)
            .border(
                width = UtilityScreenSize.adaptiveBorder(),
                color = borderColor,
                shape = AppShapes.Rounded12
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxSize()
        ) {
            // -------------------------
            // TEXT FIELD
            // -------------------------
            BasicTextField(
                value = otpText,
                onValueChange = {
                    val filtered = it.filter(Char::isDigit).take(otpLength)
                    otpText = filtered

                    // ✅ Enable/disable logic for the button
                    if (filtered.length == otpLength) {
                        onOtpComplete(filtered) // OTP complete
                        hasCompleted = true
                    } else {
                        onOtpComplete("") // Incomplete OTP disables button
                        hasCompleted = false
                    }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                textStyle = TextStyle(
                    fontSize = UtilityScreenSize.adaptiveFontSize(18.sp, 22.sp),
                    color = colorScheme.onSurface,
                    letterSpacing = UtilityScreenSize.adaptiveFontSize(1.sp, 1.4.sp)
                ),
                cursorBrush = SolidColor(colorScheme.primary),
                modifier = Modifier
                    .weight(1f)
                    .padding(start = startPadding)
                    .onFocusChanged { isFocused = it.isFocused },
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (otpText.isEmpty()) {
                            Text(
                                text = placeholder,
                                fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp),
                                color = colorScheme.onSurfaceVariant
                            )
                        }
                        innerTextField()
                    }
                }
            )

            // -------------------------
            // CLEAR ICON
            // -------------------------
            if (otpText.isNotEmpty()) {
                UtilityImagesSeize.ResponsiveCircularVectorIcon(
                    imageVector = Icons.Default.Close,
                    targetSize = 18f,
                    minSize = 10f,
                    maxSize = 20f,
                    backgroundColor = clearIconBg,
                    tint = colorScheme.onSurface,
                    modifier = Modifier
                        .padding(end = UtilityScreenSize.adaptiveWidth(12.dp, 16.dp))
                        .clickable {
                            otpText = ""
                            onOtpComplete("") // Reset button
                        }
                )
            }
        }
    }
}


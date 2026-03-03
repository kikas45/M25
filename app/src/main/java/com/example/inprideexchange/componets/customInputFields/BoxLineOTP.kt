package com.example.inprideexchange.componets.customInputFields

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.ui.input.key.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize
import kotlinx.coroutines.delay

@Composable
fun BoxLineOTP(
    otpLength: Int = 5,
    onOtpComplete: (String) -> Unit,
    modifier: Modifier = Modifier,
    autoFocus: Boolean = true,
    onBack: () -> Unit
) {
    var otpState by remember { mutableStateOf(TextFieldValue("")) }
    var isFocused by remember { mutableStateOf(false) }

    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current


    LaunchedEffect(Unit) {
        if (autoFocus) {
            delay(1000)
            focusRequester.requestFocus()
            keyboardController?.show()
        }
    }


    LaunchedEffect(otpState.text.length) {
        if (otpState.text.length == otpLength) {
            delay(1500)
            keyboardController?.hide()
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .onPreviewKeyEvent { event ->
                if (event.key == Key.Back && event.type == KeyEventType.KeyUp) {
                    onBack()
                    true // 🔥 consume BACK, IME never sees it
                } else {
                    false
                }
            }
            .clickable {
                focusRequester.requestFocus()
                keyboardController?.show()
            },
        contentAlignment = Alignment.Center
    ) {
        BasicTextField(
            value = otpState,
            onValueChange = { input ->
                val filtered = input.text.filter { it.isDigit() }.take(otpLength)
                otpState = TextFieldValue(
                    text = filtered,
                    selection = TextRange(filtered.length) // cursor logically at end
                )
                onOtpComplete(if (filtered.length == otpLength) filtered else "")
            },

            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            textStyle = TextStyle(color = Color.Transparent), // fully invisible
            cursorBrush = SolidColor(Color.Transparent), // invisible cursor
            visualTransformation = VisualTransformation.None,
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
                .onFocusChanged { isFocused = it.isFocused },
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    repeat(otpLength) { index ->
                        OtpDashItem(
                            digit = otpState.text.getOrNull(index),
                            focused = isFocused && index == otpState.text.length
                        )
                    }
                }

                // call innerTextField to handle selection & paste internally
                innerTextField()
            }
        )
    }
}



@Composable
private fun OtpDashItem(
    digit: Char?,
    focused: Boolean
) {
    val colors = MaterialTheme.colorScheme
    val boxColor by animateColorAsState(
        targetValue = when {
            digit != null -> colors.primary
            focused -> colors.primary.copy(alpha = 0.7f)
            else -> colors.surfaceTint.copy(alpha = 0.3f)
        },
        animationSpec = tween(180)
    )

    Box(
        modifier = Modifier
            .width(UtilityScreenSize.adaptiveWidth(phoneDp = 50.dp, tabletDp = 60.dp)) // bigger
            .height(UtilityScreenSize.adaptiveHeight(phoneDp = 50.dp, tabletDp = 60.dp)) // bigger
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(4.dp) // slightly rounded corners
            )
            .border(
                width = 1.5.dp,
                color = boxColor,
                shape = RoundedCornerShape(6.dp)
            ),
        contentAlignment = Alignment.Center

    ) {
        digit?.let {
            Text(
                text = it.toString(),
                fontSize = UtilityScreenSize.adaptiveFontSize(
                    phoneSp = 22.sp,
                    tabletSp = 28.sp
                ),
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}


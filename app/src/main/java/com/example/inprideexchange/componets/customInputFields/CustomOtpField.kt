package com.example.inprideexchange.componets.customInputFields

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay


@Composable
fun CustomOtpField(
    otpLength: Int = 6,
    onOtpComplete: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var otpText by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    val colorScheme = MaterialTheme.colorScheme

    LaunchedEffect(Unit) {
        delay(200)
        focusRequester.requestFocus()
        keyboardController?.show()
    }

    Box(modifier = modifier.fillMaxWidth()) {
        // Invisible text field, but cursor is visible
        BasicTextField(
            value = otpText,
            onValueChange = { newValue ->
                val filtered = newValue.filter { it.isDigit() }.take(otpLength)
                otpText = filtered
                if (filtered.length == otpLength) {
                    onOtpComplete(filtered)
                }
            },
            textStyle = TextStyle(fontSize = 1.sp, color = colorScheme.onSurface.copy(alpha = 0f)),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            cursorBrush = SolidColor(colorScheme.primary), // cursor visible
            singleLine = true,
            maxLines = 1,
            modifier = Modifier
                .width(50.dp)
                .height(50.dp) // match box height for paste
                .focusRequester(focusRequester)
        )

        // Visual OTP boxes
        val otpChars = otpText.toCharArray().map { it.toString() }
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.align(Alignment.Center)
        ) {
            repeat(otpLength) { index ->
                val char = otpChars.getOrNull(index) ?: ""
                OtpBox(
                    char = char,
                    isFilled = char.isNotEmpty(),
                    isActive = index == otpText.length.coerceAtMost(otpLength - 1),
                    onClick = { focusRequester.requestFocus() }
                )
            }
        }
    }
}


@Composable
private fun OtpBox(
    char: String,
    isFilled: Boolean,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme

    val borderColor by animateColorAsState(
        targetValue = when {
            isActive -> colorScheme.primary
            isFilled -> colorScheme.primary.copy(alpha = 0.8f)
            else -> colorScheme.outline.copy(alpha = 0.3f)
        }
    )

    val backgroundColor by animateColorAsState(
        targetValue = if (isActive) colorScheme.primary.copy(alpha = 0.05f)
        else colorScheme.surface
    )

    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(backgroundColor)
            .border(
                width = if (isActive) 2.dp else 1.dp,
                color = borderColor,
                shape = MaterialTheme.shapes.medium
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (isFilled) char else "",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }

}


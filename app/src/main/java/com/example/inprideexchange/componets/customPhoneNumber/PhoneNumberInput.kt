package com.example.inprideexchange.componets.customPhoneNumber

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.R
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.AppShapes


@Composable
fun PhoneNumberInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    countryCode: String = "+234",
    maxLength: Int = 10,
    onInteracted: (() -> Unit)? = null // optional callback
) {
    val colorScheme = MaterialTheme.colorScheme
    var isFocused by remember { mutableStateOf(false) }

    val isValid = value.length == maxLength

    val borderColor by animateColorAsState(
        targetValue = when {
            isFocused -> colorScheme.primary
            isValid -> colorScheme.primary.copy(alpha = 0.7f)
            else -> colorScheme.outline
        },
        animationSpec = tween(250),
        label = "phoneBorderColor"
    )

    val borderWidth by animateDpAsState(
        targetValue = if (isFocused) 1.5.dp else UtilityScreenSize.adaptiveBorder(),
        animationSpec = tween(200),
        label = "phoneBorderWidth"
    )

    val bgAlpha by animateFloatAsState(
        targetValue = if (isFocused) 0.06f else 0f,
        animationSpec = tween(250),
        label = "phoneBgAlpha"
    )

    val bgColor = colorScheme.surface
        .compositeOver(colorScheme.primary.copy(alpha = bgAlpha))

    val placeholderAlpha by animateFloatAsState(
        targetValue = if (value.isEmpty()) {
            if (isFocused) 0.6f else 1f
        } else 0f,
        animationSpec = tween(150),
        label = "phonePlaceholderAlpha"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(UtilityScreenSize.adaptiveHeight(55.dp, 70.dp))
            .background(bgColor, AppShapes.Rounded12)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = AppShapes.Rounded12
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // 🌍 Flag / Logo icon
            Icon(
                painter = painterResource(R.drawable.ic_email_read_24),
                contentDescription = null,
                modifier = Modifier.size(26.dp),
                tint = Color.Unspecified
            )

            Spacer(Modifier.width(10.dp))

            Divider(
                modifier = Modifier
                    .height(28.dp)
                    .width(1.dp),
                color = colorScheme.outline.copy(alpha = 0.6f)
            )

            Spacer(Modifier.width(10.dp))

            // Country code
            Text(
                text = countryCode,
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 20.sp),
                fontWeight = FontWeight.SemiBold,
                color = colorScheme.onSurface
            )

            Spacer(Modifier.width(12.dp))

            // Phone number input
            BasicTextField(
                value = value,
                singleLine = true,
                onValueChange = { newText ->
                    val digitsOnly = newText.filter(Char::isDigit)
                    if (digitsOnly.length <= maxLength) {
                        onValueChange(digitsOnly)
                        onInteracted?.invoke() // <-- this triggers when user types
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .onFocusChanged { isFocused = it.isFocused },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone
                ),
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 20.sp),
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurface,
                    letterSpacing = 0.sp
                ),
                cursorBrush = SolidColor(colorScheme.primary),
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (value.isEmpty()) {
                            Text(
                                text = "7xxxxxxxx",
                                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 19.sp),
                                color = colorScheme.onSurfaceVariant,
                                modifier = Modifier.alpha(placeholderAlpha)
                            )
                        }
                        innerTextField()
                    }
                }
            )
        }
    }
}



/*
@Composable
fun PhoneNumberInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    countryCode: String = "+234",
    maxLength: Int = 10
) {
    val colorScheme = MaterialTheme.colorScheme
    var isFocused by remember { mutableStateOf(false) }

    val isValid = value.length == maxLength

    */
/* -------------------------
     * OUTLINE — visible in light theme
     * ------------------------- *//*

    val borderColor by animateColorAsState(
        targetValue = when {
            isFocused -> colorScheme.primary
            isValid -> colorScheme.primary.copy(alpha = 0.7f)
            else -> colorScheme.outline   // ✅ FIX
        },
        animationSpec = tween(250),
        label = "phoneBorderColor"
    )

    val borderWidth by animateDpAsState(
        targetValue = if (isFocused) 1.5.dp else UtilityScreenSize.adaptiveBorder(),
        animationSpec = tween(200),
        label = "phoneBorderWidth"
    )

    */
/* -------------------------
     * Background feedback
     * ------------------------- *//*

    val bgAlpha by animateFloatAsState(
        targetValue = if (isFocused) 0.06f else 0f,
        animationSpec = tween(250),
        label = "phoneBgAlpha"
    )

    val bgColor = colorScheme.surface
        .compositeOver(colorScheme.primary.copy(alpha = bgAlpha))

    */
/* -------------------------
     * Placeholder visibility
     * ------------------------- *//*

    val placeholderAlpha by animateFloatAsState(
        targetValue = if (value.isEmpty()) {
            if (isFocused) 0.6f else 1f
        } else 0f,
        animationSpec = tween(150),
        label = "phonePlaceholderAlpha"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(UtilityScreenSize.adaptiveHeight(55.dp, 70.dp))
            .background(bgColor, AppShapes.Rounded12)
            .border(
                width = borderWidth,
                color = borderColor,
                shape = AppShapes.Rounded12
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // 🌍 Flag icon
            Icon(
                painter = painterResource(R.drawable.ic_email_read_24),
                contentDescription = null,
                modifier = Modifier.size(26.dp),
                tint = Color.Unspecified
            )

            Spacer(Modifier.width(10.dp))

            Divider(
                modifier = Modifier
                    .height(28.dp)
                    .width(1.dp),
                color = colorScheme.outline.copy(alpha = 0.6f)
            )

            Spacer(Modifier.width(10.dp))

            // Country code
            Text(
                text = countryCode,
                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 20.sp),
                fontWeight = FontWeight.SemiBold,
                color = colorScheme.onSurface
            )

            Spacer(Modifier.width(12.dp))

            */
/* -------------------------
             * Phone number input
             * ------------------------- *//*

            BasicTextField(
                value = value,
                singleLine = true,
                onValueChange = { newText ->
                    val digitsOnly = newText.filter(Char::isDigit)
                    if (digitsOnly.length <= maxLength) {
                        onValueChange(digitsOnly)
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .onFocusChanged { isFocused = it.isFocused },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone
                ),
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 20.sp),
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurface,
                    letterSpacing = 0.sp // ❌ no character spacing
                ),
                cursorBrush = SolidColor(colorScheme.primary),
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (value.isEmpty()) {
                            Text(
                                text = "7xxxxxxxx",
                                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 19.sp),
                                color = colorScheme.onSurfaceVariant,
                                modifier = Modifier.alpha(placeholderAlpha)
                            )
                        }
                        innerTextField()
                    }
                }
            )
        }
    }
}
*/

package com.example.inprideexchange.componets.customInputFields
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun DashedOtpField(
    otpLength: Int = 5,
    onOtpComplete: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var otpText by remember { mutableStateOf("") }

    val isValidOtp = otpText.length == otpLength
    val borderColor = if (isValidOtp) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)

    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .height(55.dp)
                .fillMaxWidth()
                .border(
                    width = 2.dp,
                    color = borderColor, // <-- remove `brush = null`
                    shape = MaterialTheme.shapes.medium
                )
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            BasicTextField(
                value = otpText,
                onValueChange = { input ->
                    otpText = input.filter { it.isDigit() }.take(otpLength)
                    if (otpText.length == otpLength) {
                        onOtpComplete(otpText)
                    }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                textStyle = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                ),
                decorationBox = { innerTextField ->
                    if (otpText.isEmpty()) {
                        Text(
                            text = "Enter OTP",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                            fontSize = 20.sp
                        )
                    }
                    innerTextField()
                }
            )
        }


        Spacer(modifier = Modifier.height(12.dp))

        // Continue Button
        val buttonEnabled by remember { derivedStateOf { otpText.length == otpLength } }
        Button(
            onClick = { /* handle OTP submit */ },
            enabled = buttonEnabled,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Continue")
        }
    }
}

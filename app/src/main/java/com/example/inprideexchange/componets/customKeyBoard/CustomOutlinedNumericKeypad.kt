package com.example.inprideexchange.componets.customKeyBoard


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Backspace
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.inprideexchange.Utils.UtilityScreenSize



@Composable
fun CustomOutlinedNumericKeypad(
    modifier: Modifier = Modifier,
    onNumber: (String) -> Unit,
    onClear: () -> Unit,
    onClearAll: () -> Unit,
    onFingerprint: () -> Unit = {},
    showFingerprint: Boolean = true,
    showBackspace: Boolean = true,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(UtilityScreenSize.adaptiveWidth(phoneDp = 20.dp, tabletDp = 30.dp))
    ) {

        listOf(
            listOf("1", "2", "3"),
            listOf("4", "5", "6"),
            listOf("7", "8", "9")
        ).forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(UtilityScreenSize.adaptiveWidth(phoneDp = 45.dp, tabletDp = 60.dp))
            ) {
                row.forEach { number ->
                    KeypadOutlinedButton(
                        value = number,
                        onClick = onNumber
                    )
                }
            }
        }

        // Bottom row
        Row(
            horizontalArrangement = Arrangement.spacedBy(UtilityScreenSize.adaptiveWidth(phoneDp = 45.dp, tabletDp = 60.dp))
        ) {

            if (showFingerprint) {
                KeypadOutlinedIconButton(
                    icon = Icons.Outlined.Fingerprint,
                    contentDescription = "Fingerprint",
                    onClick = onFingerprint
                )
            } else {
                // keeps layout aligned when fingerprint is hidden
                Spacer(
                    modifier = Modifier.size(
                        UtilityScreenSize.adaptiveMargin(
                            phoneDp = 72.dp,
                            tabletDp = 88.dp
                        )
                    )
                )
            }
            KeypadOutlinedButton(
                value = "0",
                onClick = onNumber
            )


            if (showBackspace) { // Only show if input is not empty
                KeypadOutlinedIconButton(
                    icon = Icons.Outlined.Backspace,
                    contentDescription = "Backspace",
                    onClick = onClear,
                    onLongClick = onClearAll
                )
            } else {
                // keep layout aligned when backspace is hidden
                Spacer(
                    modifier = Modifier.size(
                        UtilityScreenSize.adaptiveMargin(
                            phoneDp = 72.dp,
                            tabletDp = 88.dp
                        )
                    )
                )
            }

        }
    }
}

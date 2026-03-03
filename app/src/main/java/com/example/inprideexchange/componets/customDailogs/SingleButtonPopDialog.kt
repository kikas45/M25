package com.example.inprideexchange.componets.customDailogs

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.inprideexchange.Utils.UtilityScreenSize




@Composable
fun SingleButtonPopDialog(
    message: String,
    confirmText: String = "OK",
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    var visible by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    Dialog(onDismissRequest = onDismiss) {
        AnimatedVisibility(
            visible = visible,
            enter = scaleIn(initialScale = 0.9f, animationSpec = tween(140)) +
                    fadeIn(animationSpec = tween(140)),
            exit = scaleOut(targetScale = 0.95f, animationSpec = tween(180)) +
                    fadeOut(animationSpec = tween(180))
        ) {
            Box(
                modifier = Modifier
                    .wrapContentSize()
                    .background(Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(
                        UtilityScreenSize.adaptiveMargin(9.dp, 14.dp)
                    ),
                    tonalElevation = UtilityScreenSize.adaptiveMargin(4.dp, 8.dp),
                    modifier = Modifier
                        .fillMaxWidth(
                            UtilityScreenSize.adaptiveWidthFraction(1f, 0.75f)
                        )
                        .padding(
                            UtilityScreenSize.adaptiveMargin(16.dp, 28.dp)
                        )
                ) {
                    Column(
                        modifier = Modifier.padding(
                            horizontal = UtilityScreenSize.adaptiveMargin(20.dp, 38.dp),
                            vertical = UtilityScreenSize.adaptiveMargin(16.dp, 25.dp)
                        )
                    ) {

                        Spacer(
                            modifier = Modifier.height(
                                UtilityScreenSize.adaptiveMargin(4.dp, 8.dp)
                            )
                        )


                        // MESSAGE
                        Text(
                            text = message,
                            textAlign = TextAlign.Start,
                            fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp),
                            lineHeight = UtilityScreenSize.adaptiveLineHeight(
                                phoneSp = 22.sp,
                                tabletSp = 28.sp
                            ),
                            style = MaterialTheme.typography.bodyMedium
                        )


                        Spacer(
                            modifier = Modifier.height(
                                UtilityScreenSize.adaptiveMargin(30.dp, 38.dp)
                            )
                        )

                        // BUTTON ROW (RIGHT-ALIGNED)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            if (confirmText.isNotBlank()) {
                                Text(
                                    text = confirmText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                                    fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 18.sp),
                                    letterSpacing = UtilityScreenSize.adaptiveLineSpacing(2.sp, 5.sp),
                                    modifier = Modifier
                                        .clickable {
                                            onConfirm()
                                            onDismiss()
                                        }
                                        .padding(
                                            horizontal = UtilityScreenSize.adaptiveMargin(2.dp, 2.dp),
                                            vertical = UtilityScreenSize.adaptiveMargin(2.dp, 2.dp)
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

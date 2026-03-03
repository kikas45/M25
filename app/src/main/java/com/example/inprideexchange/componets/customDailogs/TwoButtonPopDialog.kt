package com.example.inprideexchange.componets.customDailogs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize


@Composable
fun TwoButtonPopDialog(
    message: String,
    tryAgainText: String = "Okay",
    confirmText: String = "Try again",
    onTryAgain: () -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    var visible by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    Dialog(onDismissRequest = onDismiss) {
        AnimatedVisibility(
            visible = visible,
            enter = scaleIn(
                initialScale = 0.85f,
                animationSpec = tween(150)
            ) + fadeIn(animationSpec = tween(150)),
            exit = scaleOut(
                targetScale = 0.9f,
                animationSpec = tween(200)
            ) + fadeOut(animationSpec = tween(200))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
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
                        ),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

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

                        // ACTIONS
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                        ) {


                            // TRY AGAIN
                            Text(
                                text = tryAgainText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 18.sp),
                                letterSpacing = UtilityScreenSize.adaptiveLineSpacing(2.sp, 2.sp),
                                modifier = Modifier
                                    .clickable {
                                        onTryAgain()
                                    }.padding(
                                        horizontal = UtilityScreenSize.adaptiveMargin(2.dp, 2.dp),
                                        vertical = UtilityScreenSize.adaptiveMargin(2.dp, 2.dp)
                                    )

                            )


                            Spacer(
                                modifier = Modifier.width(
                                    UtilityScreenSize.adaptiveMargin(22.dp, 35.dp)
                                )
                            )

                            // CONFIRM
                            Text(
                                text = confirmText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                                fontSize = UtilityScreenSize.adaptiveFontSize(15.sp, 18.sp),
                                letterSpacing = UtilityScreenSize.adaptiveLineSpacing(2.sp, 2.sp),
                                modifier = Modifier
                                    .clickable {
                                        onConfirm()
                                    }.padding(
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





/*
@Composable
fun TwoButtonPopDialog(
    message: String,
    tryAgainText: String = "Okay",
    confirmText: String = "Try again",
    onTryAgain: () -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    var visible by rememberSaveable { mutableStateOf(false) }

    // Trigger the animation on composition
    LaunchedEffect(Unit) { visible = true }

    Dialog(onDismissRequest = onDismiss) {
        AnimatedVisibility(
            visible = visible,
            enter = scaleIn(
                initialScale = 0.2f,
                animationSpec = tween(100)
            ) + fadeIn(animationSpec = tween(100, delayMillis = 0)),
            exit = scaleOut(
                targetScale = 0f,
                animationSpec = tween(300)
            ) + fadeOut(animationSpec = tween(300))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    tonalElevation = 8.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = message,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = tryAgainText,
                                style = MaterialTheme.typography.labelLarge,
                                modifier = Modifier
                                    .clickable { onTryAgain() }
                                    .padding(horizontal = 15.dp, vertical = 10.dp)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = confirmText,
                                style = MaterialTheme.typography.labelLarge,
                                modifier = Modifier
                                    .clickable { onConfirm() }
                                    .padding(horizontal = 15.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

*/




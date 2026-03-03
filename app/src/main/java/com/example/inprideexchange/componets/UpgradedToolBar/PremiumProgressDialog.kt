package com.example.inprideexchange.componets.UpgradedToolBar

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.inprideexchange.ui.theme.BrandText
import kotlinx.coroutines.delay


@Composable
fun PremiumProgressDialog(
    visible: Boolean
) {
    var message by remember { mutableStateOf("") }

    val cardShape = RoundedCornerShape(8.dp)


    LaunchedEffect(visible) {
        delay(4000)
        if (visible) {
            message = "Please hold on, it may take a moment"
        }
    }


    if (!visible) return


    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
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
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    // 🔳 Card with PRIMARY outline + WHITE interior
                    Surface(
                        shape = cardShape,
                        tonalElevation = 6.dp,
                        color = BrandText.heroInverted(), // 👈 force white interior
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = BrandText.heroAsh().copy(alpha = 0.3f),
                                shape = cardShape
                            )
                            .clip(cardShape) //
                    ) {
                        Box(
                            modifier = Modifier.padding(26.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = MaterialTheme.colorScheme.primary, // spinning arc
                                trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.25f),
                                strokeWidth = 2.4.dp,
                                modifier = Modifier.size(31.dp)
                            )
                        }
                    }

                    // 📝 Text BELOW the card
                    Text(
                        text = message,
                        fontSize = 15.sp,
                        style = MaterialTheme.typography.bodyMedium,
                        color = BrandText.heroCustomTextColor()
                        // color = MaterialTheme.colorScheme.primary
                    )
                }
            }

        }
    }


}


/*
@Composable
fun PremiumProgressDialog(
    visible: Boolean
) {

    if (!visible) return


    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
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

                        CircularProgressIndicator(
                            strokeWidth = 3.dp,
                            modifier = Modifier.size(44.dp),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }


}
*/


/*
@Composable
fun PremiumProgressDialog(
    visible: Boolean
) {

    if (!visible) return

    var message by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        delay(3500)
        message = "Please hold on, it may take a moment"
    }


    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {

        // Soft dimmed background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center
        ) {

            AnimatedVisibility(
                visible = true,
                enter = fadeIn() + scaleIn(initialScale = 0.85f),
                exit = fadeOut() + scaleOut(targetScale = 0.85f)
            ) {

                Surface(
                    shape = RoundedCornerShape(24.dp),
                    tonalElevation = 8.dp,
                    shadowElevation = 18.dp,
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)
                ) {

                    Column(
                        modifier = Modifier
                            .padding(horizontal = 40.dp, vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {

                        CircularProgressIndicator(
                            strokeWidth = 3.dp,
                            modifier = Modifier.size(44.dp),
                            color = MaterialTheme.colorScheme.primary
                        )

                        if (message.isNotEmpty()) {
                            Text(
                                text = message,
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}
*/

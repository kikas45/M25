package com.example.inprideexchange.componets.UpgradedToolBar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.ui.theme.BrandText
import kotlinx.coroutines.delay


@Composable
fun CardProgressOverlay(
    modifier: Modifier = Modifier
) {
    var message by remember { mutableStateOf("") }

    val cardShape = RoundedCornerShape(8.dp)


    LaunchedEffect(Unit) {
        delay(3_500)
        message = "Please hold on, it may take a moment"
    }



    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BrandText.heroInvertedBackground().copy(alpha = 0.8f)),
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
                modifier = Modifier.border(
                    width = 1.dp,
                    color = BrandText.heroAsh().copy(alpha = 0.3f),
                    shape = cardShape
                ).clip(cardShape) //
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
                fontSize = 13.sp,
                style = MaterialTheme.typography.bodyMedium,
                color = BrandText.heroAsh()
            )
        }
    }
}


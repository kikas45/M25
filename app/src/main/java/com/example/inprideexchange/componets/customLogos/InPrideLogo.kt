package com.example.inprideexchange.componets.customLogos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize

@Composable
fun InPrideLogo(modifier: Modifier = Modifier) {
    val colorScheme = MaterialTheme.colorScheme

    // ✅ Responsive text size using your Utility class
    val fontSize = UtilityScreenSize.adaptiveFontSize(
        phoneSp = 28.sp,
        tabletSp = 36.sp
    )

    val capsuleBg = colorScheme.primary
    val textOnCapsule = colorScheme.onPrimary
    val textColorRight = colorScheme.primary

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 🔵 Capsule “In”
        Box(
            modifier = Modifier
                .background(capsuleBg, RoundedCornerShape(14))
                .padding(horizontal = 12.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "In",
                color = textOnCapsule,
                fontSize = fontSize,
                fontWeight = FontWeight.Bold
            )
        }

        // 💙 “Pride” text
        Text(
            text = "Pride",
            color = textColorRight,
            fontSize = fontSize,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 6.dp)
        )
    }
}

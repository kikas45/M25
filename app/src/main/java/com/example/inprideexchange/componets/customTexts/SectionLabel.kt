package com.example.inprideexchange.componets.customTexts

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize


@Composable
fun SectionLabel(
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        Divider(
            modifier = Modifier.weight(1f),
            thickness = UtilityScreenSize.adaptiveBorder(
                phoneDp = 1.dp,
                tabletDp = 1.1.dp
            )
        )

        Text(
            text = text,
            modifier = Modifier.padding(
                horizontal = UtilityScreenSize.adaptiveMargin(
                    phoneDp = 8.dp,
                    tabletDp = 16.dp
                )
            ),
            fontSize = UtilityScreenSize.adaptiveFontSize(
                phoneSp = 13.sp,
                tabletSp = 16.sp
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Divider(
            modifier = Modifier.weight(1f),
            thickness = UtilityScreenSize.adaptiveBorder(
                phoneDp = 1.dp,
                tabletDp = 1.1.dp
            )
        )
    }
}



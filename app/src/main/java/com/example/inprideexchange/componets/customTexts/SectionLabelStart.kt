package com.example.inprideexchange.componets.customTexts

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
fun SectionLabelStart(
text: String,
modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {

        Text(
            text = text,
            fontSize = UtilityScreenSize.adaptiveFontSize(
                phoneSp = 13.sp,
                tabletSp = 16.sp
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.width(
            UtilityScreenSize.adaptiveMargin(
                phoneDp = 8.dp,
                tabletDp = 16.dp
            )
        ))

        Divider(
            modifier = Modifier.weight(1f),
            thickness = UtilityScreenSize.adaptiveBorder(
                phoneDp = 1.dp,
                tabletDp = 1.1.dp
            ),
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
        )
    }
}
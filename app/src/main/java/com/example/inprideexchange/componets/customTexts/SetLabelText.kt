package com.example.inprideexchange.componets.customTexts


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.Utils.UtilityScreenSize

@Composable
fun SetLabelText(
    text: String,
    phoneFontSize: Int = 13,
    tabletFontSize: Int = 18
) {
    Box(
        modifier = Modifier
            .wrapContentSize()
            .padding(
                horizontal = UtilityScreenSize.adaptiveWidth(5.dp, 10.dp),
                vertical = UtilityScreenSize.adaptiveHeight(0.dp, 0.dp)
            )
            .offset(x = (-6).dp),  // align removed
        contentAlignment = Alignment.CenterStart
    ) {
        ResponsiveTagline(
            text = text,
            modifier = Modifier
                .wrapContentSize()
                .clickable { /* optional */ },
            enableAnimation = false,
            phoneFontSize = phoneFontSize.sp,
            tabletFontSize = tabletFontSize.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Normal
        )
    }
}

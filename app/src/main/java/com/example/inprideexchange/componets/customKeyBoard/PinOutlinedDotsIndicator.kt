package com.example.inprideexchange.componets.customKeyBoard

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import com.example.inprideexchange.Utils.UtilityScreenSize



@Composable
fun PinOutlinedDotsIndicator(
    pinLength: Int,
    maxLength: Int = 6,
    modifier: Modifier = Modifier
) {
    val primaryColor = MaterialTheme.colorScheme.primary

    val  trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(UtilityScreenSize.adaptiveMargin(phoneDp = 22.dp, tabletDp = 30.dp)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(maxLength) { index ->
            val filled = index < pinLength

            val scale by animateFloatAsState(
              //  targetValue = if (filled) 1f else 0.85f,
                targetValue = if (filled) 0.85f else 0.85f,
                label = "DotScale"
            )

            Box(
                modifier = Modifier
                    .size(UtilityScreenSize.adaptiveMargin(phoneDp = 17.dp, tabletDp = 25.dp))
                    .scale(scale)
                    .then(
                        if (filled) {
                            Modifier.background(
                                color = primaryColor,
                                shape = CircleShape
                            )
                        } else {
                     /*       Modifier.background(
                                color = trackColor,
                                shape = CircleShape
                            )
*/

                            Modifier
                                .border(
                                    width = UtilityScreenSize.adaptiveMargin(phoneDp = 2.dp, tabletDp = 2.dp),
                                    color = trackColor,
                                    shape = CircleShape
                                )
                        }
                    )
            )
        }
    }
}


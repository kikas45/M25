package com.example.inprideexchange.componets.customInputFields

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.inprideexchange.componets.customPhoneNumber.PhoneNumberInput


@Composable
fun PhoneNumberInputWithCountry(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    maxLength: Int = 10
) {
    var countryCode by remember { mutableStateOf("+234") } // Default Nigeria
    var showCountryPicker by remember { mutableStateOf(false) }

    val countries = listOf(
        "+234" to "🇳🇬 Nigeria",
        "+1" to "🇺🇸 USA",
        "+44" to "🇬🇧 UK",
        "+91" to "🇮🇳 India"
    )

    Column(modifier = modifier) {
        Box {
            PhoneNumberInput(
                value = value,
                onValueChange = onValueChange,
                countryCode = countryCode,
                maxLength = maxLength,
                modifier = Modifier.fillMaxWidth()
            )

            // Overlay a clickable area on the country code to open picker
            Row(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(start = 14.dp)
                    .wrapContentWidth()
                    .clickable { showCountryPicker = true },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = countryCode)
            }
        }

        if (showCountryPicker) {
            // Simple dropdown-like list
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .border(1.dp, Color.Gray)
            ) {
                countries.forEach { (code, name) ->
                    Text(
                        text = name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                countryCode = code
                                showCountryPicker = false
                            }
                            .padding(12.dp)
                    )
                }
            }
        }
    }
}


import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.componets.customPhoneNumber.countryList
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import com.example.inprideexchange.Utils.UtilityImagesSeize
import com.example.inprideexchange.Utils.UtilityScreenSize
import com.example.inprideexchange.ui.theme.BrandText


@Composable
fun CountryPhoneInput(
    phoneNumber: String,
    onPhoneChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedCountry by remember { mutableStateOf(countryList.first()) }

    val keyboardController = LocalSoftwareKeyboardController.current



    val clearIconBg = if (phoneNumber.isNotEmpty()) {
        colorScheme.primary.copy(alpha = 0.15f)
    } else {
        colorScheme.surfaceVariant
    }





    Column(modifier = modifier) {

        // -------------------
        // Country Row (Flag + Name close on left, Icon Right)
        // -------------------
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    keyboardController?.hide()
                    expanded = true
                }
                .padding(vertical = UtilityScreenSize.adaptiveHeight(12.dp, 16.dp))
        ) {
            // Left: Flag + Country Name
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Text(
                    text = selectedCountry.flag,
                    fontSize = UtilityScreenSize.adaptiveFontSize(22.sp, 26.sp)
                )
                Spacer(modifier = Modifier.width(UtilityScreenSize.adaptiveWidth(24.dp, 34.dp)))
                Text(
                    text = selectedCountry.name,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp),
                        fontWeight = FontWeight.Normal
                    )
                )
            }

            // Right: Dropdown Icon
            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = "Select Country",
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }

        Divider(
            color = BrandText.heroAsh(),
            thickness = UtilityScreenSize.adaptiveHeight(0.5.dp, 1.dp)
        )
        Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(25.dp, 30.dp)))

        // -------------------
        // Dial Code + Phone Input (Aligned)
        // -------------------


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom
        ) {
            // -------------------
            // Dial Code
            // -------------------
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    text = selectedCountry.dialCode,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = UtilityScreenSize.adaptiveFontSize(18.sp, 22.sp),
                        fontWeight = FontWeight.Normal
                    )
                )
                Spacer(modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(7.dp, 6.dp)))
                Divider(
                    modifier = Modifier.width(UtilityScreenSize.adaptiveWidth(40.dp, 60.dp)),
                    thickness = UtilityScreenSize.adaptiveHeight(0.5.dp, 2.dp),
                    color = BrandText.heroAsh()
                )
            }

            Spacer(modifier = Modifier.width(UtilityScreenSize.adaptiveWidth(12.dp, 18.dp)))

            // -------------------
            // Phone input + Clear Button (horizontal)
            // -------------------
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BasicTextField(
                        value = phoneNumber,
                        onValueChange = { newValue ->
                            val filtered = newValue.filter { it.isDigit() }
                                .take(15)

                            onPhoneChange(filtered)
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        ),
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            color = colorScheme.onSurface,
                            fontSize = UtilityScreenSize.adaptiveFontSize(18.sp, 22.sp),
                            fontWeight = FontWeight.Normal
                        ),
                        cursorBrush = SolidColor(colorScheme.primary),
                        decorationBox = { innerTextField ->
                            if (phoneNumber.isEmpty()) {
                                Text(
                                    "Mobile number",
                                    fontSize = UtilityScreenSize.adaptiveFontSize(18.sp, 22.sp),
                                    color = colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                                    fontWeight = FontWeight.Normal
                                )
                            } else {
                                Text(
                                    "", fontSize = UtilityScreenSize.adaptiveFontSize(18.sp, 22.sp),
                                    color = colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                                    fontWeight = FontWeight.Normal
                                )
                            }

                            innerTextField()
                        },
                        modifier = Modifier.weight(1f)
                    )

                    // Clear button (end aligned in the same row)
                    if (phoneNumber.isNotEmpty()) {
                        UtilityImagesSeize.ResponsiveCircularVectorIcon(
                            imageVector = Icons.Default.Close,
                            targetSize = 18f,
                            minSize = 10f,
                            maxSize = 20f,
                            backgroundColor = clearIconBg,
                            tint = colorScheme.onSurface,
                            modifier = Modifier
                                .offset(y = -(6).dp, x = 9.dp)
                                .padding(
                                    start = UtilityScreenSize.adaptiveWidth(
                                        phoneDp = 8.dp,
                                        tabletDp = 12.dp
                                    ),
                                    end = UtilityScreenSize.adaptiveWidth(
                                        phoneDp = 12.dp,
                                        tabletDp = 16.dp
                                    )
                                )
                                .clickable { onPhoneChange("") }
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(UtilityScreenSize.adaptiveHeight(4.dp, 6.dp))
                )
                Divider(
                    thickness = UtilityScreenSize.adaptiveHeight(0.5.dp, 2.dp),
                    color = BrandText.heroAsh()
                )
            }
        }

        // -------------------
        // Dropdown Menu
        // -------------------
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            countryList.forEach { country ->
                DropdownMenuItem(
                    text = {
                        Text(
                            "${country.flag}  ${country.name}",
                            fontSize = UtilityScreenSize.adaptiveFontSize(16.sp, 20.sp)
                        )
                    },
                    onClick = {
                        selectedCountry = country
                        expanded = false
                    }
                )
            }
        }
    }
}


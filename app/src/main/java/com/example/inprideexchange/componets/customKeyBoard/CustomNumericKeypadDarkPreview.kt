package com.example.inprideexchange.componets.customKeyBoard

import CustomNumericKeypad
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.inprideexchange.ui.theme.InPrideExchangeTheme
import com.example.inprideexchange.appThemeScreen.ThemePreferenceDataStore.AppTheme
import com.example.inprideexchange.appThemeScreen.ThemePreferenceDataStore.AppColorScheme

@Preview(
    name = "Keypad – Dark",
    showBackground = true,
    backgroundColor = 0xFF000000
)
@Composable
private fun CustomNumericKeypadDarkPreview() {
    InPrideExchangeTheme(
        appTheme = AppTheme.DARK,
        colorSchemeChoice = AppColorScheme.BLACK
    ) {
        CustomNumericKeypad(
            modifier = Modifier.padding(24.dp),
            onNumber = {},
            onClear = {},
            onClearAll = {}
        )
    }
}

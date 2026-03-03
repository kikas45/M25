package com.example.inprideexchange.componets.BottomDialogSheetsWraps

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inprideexchange.componets.buttons.ProceedButton
import com.example.inprideexchange.componets.buttons.ProceedOutlinedButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExitConfirmationBottomSheet(
    onProceedYes: () -> Unit,
    onProceedStay: () -> Unit
) {


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 2.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Text(
                text = "Are you sure?",
                style = MaterialTheme.typography.titleMedium,
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Pressing Exit will restart the flow and erase your progress. Do you want to proceed?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                ProceedOutlinedButton(
                    text = "Yes",
                    isEnabled = true,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        onProceedYes()
                    }
                )

                ProceedButton(
                    text = "No, Stay",
                    isEnabled = true,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        onProceedStay()
                    }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
        }

    }



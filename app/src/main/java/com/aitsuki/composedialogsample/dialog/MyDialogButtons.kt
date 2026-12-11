package com.aitsuki.composedialogsample.dialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class MyDialogAction(
    val text: String,
    val enabled: Boolean = true,
    val onClick: (() -> Unit)? = null,
)

@Composable
fun MyDialogButtons(
    modifier: Modifier,
    cancelAction: MyDialogAction?,
    confirmAction: MyDialogAction?,
    onDismissRequest: () -> Unit,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        if (cancelAction != null) {
            OutlinedButton(
                onClick = cancelAction.onClick ?: onDismissRequest,
                modifier = Modifier.weight(1f),
                enabled = cancelAction.enabled,
            ) {
                Text(text = cancelAction.text)
            }
        }
        if (confirmAction != null) {
            Button(
                onClick = confirmAction.onClick ?: onDismissRequest,
                modifier = Modifier.weight(1f),
                enabled = confirmAction.enabled,
            ) {
                Text(text = confirmAction.text)
            }
        }
    }
}
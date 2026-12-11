package com.aitsuki.composedialogsample.dialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aitsuki.composedialogsample.R


@Composable
fun MyDialogHeader(
    title: String?,
    showCloseButton: Boolean,
    onCloseClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 58.dp)
            .padding(
                top = 4.dp,
                bottom = 4.dp,
                start = 16.dp,
                end = if (showCloseButton) 4.dp else 16.dp
            ),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (title != null) {
            Text(
                text = title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 3,
                autoSize = TextAutoSize.StepBased(maxFontSize = 22.sp),
                modifier = Modifier.weight(1f),
            )
        }
        if (showCloseButton) {
            IconButton(onClick = { onCloseClick() }) {
                Icon(
                    painter = painterResource(R.drawable.close),
                    contentDescription = stringResource(android.R.string.cancel),
                    modifier = Modifier.size(24.dp),
                )
            }
        }
    }
}
package com.aitsuki.composedialogsample.dialog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
fun MyDialog(
    onDismissRequest: () -> Unit,
    dismissOnBackPress: Boolean = true,
    dismissOnClickOutside: Boolean = true,
    content: @Composable () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            dismissOnBackPress = dismissOnBackPress,
            dismissOnClickOutside = dismissOnClickOutside,
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        )
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {
                        if (dismissOnClickOutside) {
                            onDismissRequest()
                        }
                    }
                )
                .safeDrawingPadding(), contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .widthIn(min = 280.dp, max = 400.dp)
                    .fillMaxWidth(0.86f)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { /* 阻止点击事件向上传播 */ }
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    content = content,
                )
            }
        }
    }
}

@Composable
fun MyAlertDialog(
    onDismissRequest: () -> Unit,
    title: String? = null,
    confirmAction: MyDialogAction? = null,
    cancelAction: MyDialogAction? = null,
    showCloseButton: Boolean = title != null,
    dismissOnBackPress: Boolean = true,
    dismissOnClickOutside: Boolean = true,
    content: @Composable () -> Unit,
) {
    MyDialog(
        onDismissRequest = onDismissRequest,
        dismissOnBackPress = dismissOnBackPress,
        dismissOnClickOutside = dismissOnClickOutside,
    ) {
        val isImeVisible = WindowInsets.ime.getBottom(LocalDensity.current) > 0
        val dialogScrollState = rememberScrollState()
        val contentScrollState = rememberScrollState()

        Column(
            Modifier
                .fillMaxWidth()
                .imePadding()
                .then(
                    if (isImeVisible) Modifier.verticalScroll(dialogScrollState)
                    else Modifier
                )
        ) {
            if (title != null || showCloseButton) {
                MyDialogHeader(title, showCloseButton, onDismissRequest)
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (isImeVisible) Modifier
                        else Modifier
                            .weight(1f, false)
                            .verticalScroll(contentScrollState)
                    )
                    .padding(vertical = 12.dp, horizontal = 16.dp),
            ) {
                ProvideTextStyle(
                    value = TextStyle(fontSize = 14.sp, lineHeight = 16.sp),
                    content = content,
                )
            }
            if (cancelAction != null || confirmAction != null) {
                MyDialogButtons(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    cancelAction = cancelAction,
                    confirmAction = confirmAction,
                    onDismissRequest = onDismissRequest
                )
            }
        }
    }
}

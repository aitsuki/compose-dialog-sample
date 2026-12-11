package com.aitsuki.composedialogsample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aitsuki.composedialogsample.dialog.MyAlertDialog
import com.aitsuki.composedialogsample.dialog.MyBottomDialog
import com.aitsuki.composedialogsample.dialog.MyBottomSheetDialog
import com.aitsuki.composedialogsample.dialog.MyDialog
import com.aitsuki.composedialogsample.dialog.MyDialogAction
import com.aitsuki.composedialogsample.ui.theme.ComposeDialogSampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeDialogSampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SampleContent(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(innerPadding)
                            .padding(20.dp)
                    )
                }
            }
        }
    }
}

private enum class DialogCase(val label: String) {
    ShortMessage("短消息 + 单按钮"),
    TwoActions("双按钮确认"),
    ContentOnly("无标题、无按钮"),
    TitleWithoutClose("标题但无关闭按钮"),
    DisabledAction("禁用确认按钮"),
    LongTitle("超长标题自动缩小"),
    LongContent("长内容滚动"),
    Form("输入框、校验与键盘"),
    Locked("禁止返回键和点击外部关闭"),
    Custom("底层 MyDialog 自定义布局"),
    BottomShort("底部弹窗：短消息"),
    BottomTwoActions("底部弹窗：双按钮"),
    BottomContentOnly("底部弹窗：无标题、无按钮"),
    BottomLongContent("底部弹窗：长内容滚动"),
    BottomForm("底部弹窗：输入框与键盘"),
    BottomLocked("底部弹窗：不可外部关闭"),
    BottomCustom("底层 MyBottomDialog 自定义布局"),
}

@Composable
fun SampleContent(modifier: Modifier = Modifier) {
    var selected by remember { mutableStateOf<DialogCase?>(null) }

    Column(modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Compose Dialog 示例", style = MaterialTheme.typography.headlineSmall)
        Text(
            "覆盖标题、按钮、滚动、输入法、禁用状态、不可取消和自定义内容等情况。",
            style = MaterialTheme.typography.bodyMedium,
        )

        DialogSection(
            title = "居中 Dialog",
            cases = DialogCase.entries.takeWhile { it != DialogCase.BottomShort },
            onSelect = { selected = it },
        )
        DialogSection(
            title = "底部 Dialog",
            cases = DialogCase.entries.dropWhile { it != DialogCase.BottomShort },
            onSelect = { selected = it },
        )
    }

    DialogCaseHost(
        selected = selected,
        onDismiss = { selected = null },
        onEvent = { selected = null },
    )
}

@Composable
private fun DialogSection(
    title: String,
    cases: List<DialogCase>,
    onSelect: (DialogCase) -> Unit,
) {
    Text(title, style = MaterialTheme.typography.titleLarge)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        cases.chunked(2).forEach { rowCases ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                rowCases.forEach { dialogCase ->
                    OutlinedButton(
                        onClick = { onSelect(dialogCase) },
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(dialogCase.label, textAlign = TextAlign.Center)
                    }
                }
                if (rowCases.size == 1) {
                    androidx.compose.foundation.layout.Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun DialogCaseHost(
    selected: DialogCase?,
    onDismiss: () -> Unit,
    onEvent: (String) -> Unit,
) {
    when (selected) {
        DialogCase.ShortMessage -> MyAlertDialog(
            title = "保存成功",
            confirmAction = MyDialogAction("知道了"),
            onDismissRequest = onDismiss,
        ) {
            Text("你的修改已经保存。")
        }

        DialogCase.TwoActions -> MyAlertDialog(
            title = "删除记录？",
            cancelAction = MyDialogAction("取消"),
            confirmAction = MyDialogAction("删除") { onEvent("已确认删除") },
            onDismissRequest = onDismiss,
        ) {
            Text("删除后无法恢复，请确认是否继续。")
        }

        DialogCase.ContentOnly -> MyAlertDialog(onDismissRequest = onDismiss) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("这是完全由调用方控制的内容区域。")
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.align(Alignment.End),
                ) {
                    Text("关闭")
                }
            }
        }

        DialogCase.TitleWithoutClose -> MyAlertDialog(
            title = "没有右上角关闭按钮",
            showCloseButton = false,
            confirmAction = MyDialogAction("完成"),
            onDismissRequest = onDismiss,
        ) {
            Text("仍然可以通过按钮、返回键或点击弹窗外部关闭。")
        }

        DialogCase.DisabledAction -> MyAlertDialog(
            title = "操作暂不可用",
            cancelAction = MyDialogAction("取消"),
            confirmAction = MyDialogAction("提交", enabled = false),
            onDismissRequest = onDismiss,
        ) {
            Text("确认按钮处于 disabled 状态。")
        }

        DialogCase.LongTitle -> MyAlertDialog(
            title = "这是一个非常非常长的弹窗标题，用来观察标题在空间不足时自动缩小字号和换行的效果",
            confirmAction = MyDialogAction("好的"),
            onDismissRequest = onDismiss,
        ) {
            Text("标题最多显示三行。")
        }

        DialogCase.LongContent -> MyAlertDialog(
            title = "使用须知",
            cancelAction = MyDialogAction("暂不继续"),
            confirmAction = MyDialogAction("同意并继续") { onEvent("已阅读长内容") },
            onDismissRequest = onDismiss,
        ) {
            Text(longMessage)
        }

        DialogCase.Form -> FormDialog(
            bottom = false,
            onDismiss = onDismiss,
            onSaved = { onEvent("已保存：$it") },
        )

        DialogCase.Locked -> MyAlertDialog(
            title = "必须明确选择",
            cancelAction = MyDialogAction("拒绝") { onEvent("已拒绝") },
            confirmAction = MyDialogAction("接受") { onEvent("已接受") },
            showCloseButton = false,
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            onDismissRequest = onDismiss,
        ) {
            Text("返回键和点击外部均不会关闭此弹窗，请选择下方操作。")
        }

        DialogCase.Custom -> MyDialog(onDismissRequest = onDismiss) {
            CustomDialogContent(onEvent = onEvent)
        }

        DialogCase.BottomShort -> MyBottomSheetDialog(
            title = "操作完成",
            confirmAction = MyDialogAction("知道了"),
            onDismissRequest = onDismiss,
        ) {
            Text("内容从屏幕底部展示。")
        }

        DialogCase.BottomTwoActions -> MyBottomSheetDialog(
            title = "提交申请？",
            cancelAction = MyDialogAction("返回检查"),
            confirmAction = MyDialogAction("确认提交") { onEvent("已提交申请") },
            onDismissRequest = onDismiss,
        ) {
            Text("请确认填写的信息准确无误。")
        }

        DialogCase.BottomContentOnly -> MyBottomSheetDialog(onDismissRequest = onDismiss) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("没有标题和底部按钮时，内容区域会自行避开导航栏。")
                TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) {
                    Text("关闭")
                }
            }
        }

        DialogCase.BottomLongContent -> MyBottomSheetDialog(
            title = "隐私说明",
            cancelAction = MyDialogAction("取消"),
            confirmAction = MyDialogAction("我已了解") { onEvent("已了解隐私说明") },
            onDismissRequest = onDismiss,
        ) {
            Text(longMessage)
        }

        DialogCase.BottomForm -> FormDialog(
            bottom = true,
            onDismiss = onDismiss,
            onSaved = { onEvent("已保存：$it") },
        )

        DialogCase.BottomLocked -> MyBottomSheetDialog(
            title = "请完成当前操作",
            confirmAction = MyDialogAction("完成") { onEvent("底部弹窗操作完成") },
            showCloseButton = false,
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            onDismissRequest = onDismiss,
        ) {
            Text("该弹窗不能通过返回键或点击遮罩关闭。")
        }

        DialogCase.BottomCustom -> MyBottomDialog(onDismissRequest = onDismiss) {
            CustomDialogContent(
                onEvent = onEvent,
                modifier = Modifier.navigationBarsPadding(),
            )
        }

        null -> Unit
    }
}

@Composable
private fun CustomDialogContent(
    onEvent: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("🎉", style = MaterialTheme.typography.displayMedium)
        Text("自定义布局", style = MaterialTheme.typography.headlineSmall)
        Text("底层 Dialog 只负责窗口、宽度、圆角和外部点击，内部可自由布局。")
        Button(onClick = { onEvent("完成自定义操作") }) {
            Text("立即体验")
        }
    }
}

@Composable
private fun FormDialog(
    bottom: Boolean,
    onDismiss: () -> Unit,
    onSaved: (String) -> Unit,
) {
    var name by remember(bottom) { mutableStateOf("") }
    var phone by remember(bottom) { mutableStateOf("") }
    var showError by remember(bottom) { mutableStateOf(false) }

    val save = {
        if (name.isBlank() || phone.length < 6) {
            showError = true
        } else {
            onSaved("$name / $phone")
        }
    }
    val content: @Composable () -> Unit = {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("点击输入框可观察弹窗与软键盘的避让效果。")
            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    showError = false
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("姓名") },
                singleLine = true,
                isError = showError && name.isBlank(),
                supportingText = if (showError && name.isBlank()) {
                    { Text("请输入姓名") }
                } else null,
            )
            OutlinedTextField(
                value = phone,
                onValueChange = {
                    phone = it
                    showError = false
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("手机号") },
                singleLine = true,
                isError = showError && phone.length < 6,
                supportingText = if (showError && phone.length < 6) {
                    { Text("请输入至少 6 位号码") }
                } else null,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            )
        }
    }

    val confirm = MyDialogAction("保存", onClick = save)
    if (bottom) {
        MyBottomSheetDialog(
            title = "编辑联系人",
            cancelAction = MyDialogAction("取消"),
            confirmAction = confirm,
            onDismissRequest = onDismiss,
            content = content,
        )
    } else {
        MyAlertDialog(
            title = "编辑联系人",
            cancelAction = MyDialogAction("取消"),
            confirmAction = confirm,
            onDismissRequest = onDismiss,
            content = content,
        )
    }
}

private val longMessage = """
    请在继续之前认真阅读以下内容。本示例用于验证内容较长时，弹窗主体可以滚动，而标题和底部操作按钮保持在可见区域。

    第一部分：请检查姓名、手机号和邮箱地址是否正确。如果联系方式已经变化，请先返回修改，以免错过重要通知。

    第二部分：我们只会在完成当前操作所必需的范围内使用这些信息。你可以稍后在设置页面中调整通知偏好。

    第三部分：网络不稳定时请勿重复提交。提交按钮点击后，可以在实际项目中增加 loading 状态并暂时禁用按钮。

    第四部分：如果设备正在使用手势导航或三键导航，弹窗内容和按钮都应避开系统导航栏。

    第五部分：横屏、小屏幕、大字体以及软键盘弹出时，内容仍应保持可访问，必要时可通过滚动查看。

    第六部分：点击弹窗外部或系统返回键通常会触发 onDismissRequest；业务要求用户必须选择时，可以分别禁用这两种关闭方式。

    你已经阅读到内容末尾。确认无误后，可以点击下方按钮继续。
""".trimIndent()

@Preview(showBackground = true, heightDp = 900)
@Composable
fun SampleContentPreview() {
    ComposeDialogSampleTheme(dynamicColor = false) {
        SampleContent(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        )
    }
}

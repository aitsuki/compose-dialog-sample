# ComposeDialogSample

一个 Jetpack Compose 自定义 Dialog 示例，包含居中弹窗和底部弹窗，并演示常见的实际使用场景。

## 效果预览

<p>
  <img src="docs/screenshots/alert-dialog.png" width="32%" alt="居中确认弹窗" />
  <img src="docs/screenshots/bottom-dialog.png" width="32%" alt="底部确认弹窗" />
</p>

## 示例内容

- 单按钮、双按钮及禁用状态
- 可选标题和关闭按钮
- 长标题自动缩小、长内容滚动
- 输入框校验及软键盘避让
- 软键盘弹出时支持整体滚动，保证输入框和操作按钮可访问
- 控制返回键、点击外部是否关闭
- 完全自定义的居中和底部布局
- 横竖屏及系统安全区域适配

## 基本使用

不传 `MyDialogAction.onClick` 时，点击按钮会默认调用 `onDismissRequest`。

### 居中弹窗

```kotlin
MyAlertDialog(
    title = "删除记录？",
    cancelAction = MyDialogAction("取消"),
    confirmAction = MyDialogAction("删除") {
        // 执行删除
    },
    onDismissRequest = { showDialog = false },
) {
    Text("删除后无法恢复，请确认是否继续。")
}
```

### 底部弹窗

```kotlin
MyBottomSheetDialog(
    title = "提交申请？",
    cancelAction = MyDialogAction("返回检查"),
    confirmAction = MyDialogAction("确认提交") {
        // 执行提交
    },
    onDismissRequest = { showDialog = false },
) {
    Text("请确认填写的信息准确无误。")
}
```

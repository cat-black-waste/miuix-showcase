package top.yukonga.miuixdemo.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.HorizontalDivider
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.Slider
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Switch
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.basic.ArrowRight
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun HomeScreen(
    padding: PaddingValues,
    onShowDialog: () -> Unit,
    onShowPlainSheet: () -> Unit,
    onShowGlassSheet: () -> Unit,
) {
    var switchOn by rememberSaveable { mutableStateOf(true) }
    var sliderValue by remember { mutableStateOf(0.35f) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = padding,
    ) {
        item { SmallTitle("基础组件") }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                BasicComponent(
                    title = "开关",
                    summary = "Switch 自带拖拽手势与弹簧回弹",
                    endActions = {
                        Switch(
                            checked = switchOn,
                            onCheckedChange = { switchOn = it },
                        )
                    },
                )
                HorizontalDivider(modifier = Modifier.padding(start = 16.dp))
                BasicComponent(
                    title = "滑块",
                    summary = "当前值 ${(sliderValue * 100).toInt()}%",
                )
                Slider(
                    value = sliderValue,
                    onValueChange = { sliderValue = it },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
        item { SmallTitle("按钮") }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Button(
                        onClick = onShowDialog,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColorsPrimary(),
                    ) {
                        Text(text = "打开对话框", style = MiuixTheme.textStyles.button)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onShowPlainSheet,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(text = "打开底部面板", style = MiuixTheme.textStyles.button)
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
        item { SmallTitle("玻璃") }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                BasicComponent(
                    title = "玻璃底部面板",
                    summary = "采样下方内容并做实时模糊",
                    onClick = onShowGlassSheet,
                    endActions = {
                        Icon(
                            imageVector = MiuixIcons.Basic.ArrowRight,
                            contentDescription = null,
                        )
                    },
                )
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

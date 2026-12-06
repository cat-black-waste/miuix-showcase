package top.yukonga.miuixdemo.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.glass.GlassCard
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun GlassScreen(
    padding: PaddingValues,
    onShowGlassSheet: () -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = padding,
    ) {
        item { SmallTitle("玻璃材质") }

        item {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "GlassCard", style = MiuixTheme.textStyles.title4)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "玻璃面板内部的分组容器。它只负责半透明填充和描边，本身不采样背景。",
                        style = MiuixTheme.textStyles.body2,
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
        item { SmallTitle("采样规则") }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "1. 内容层用 rememberLayerBackdrop + Modifier.layerBackdrop 录制。",
                        style = MiuixTheme.textStyles.body2,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "2. 玻璃组件作为录制层的兄弟节点放置，避免采样到自己。",
                        style = MiuixTheme.textStyles.body2,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "3. 模糊依赖 API 33 以上的 RuntimeShader，低版本自动退回实色。",
                        style = MiuixTheme.textStyles.body2,
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }

        item {
            Column(modifier = Modifier.padding(horizontal = 12.dp)) {
                Button(
                    onClick = onShowGlassSheet,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColorsPrimary(),
                ) {
                    Text(text = "查看玻璃面板", style = MiuixTheme.textStyles.button)
                }
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

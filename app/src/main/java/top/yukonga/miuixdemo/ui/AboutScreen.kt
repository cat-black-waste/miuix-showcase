package top.yukonga.miuixdemo.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.HorizontalDivider
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.basic.Check
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeController

@Composable
fun AboutScreen(
    padding: PaddingValues,
    controller: ThemeController,
) {
    val mode = controller.colorSchemeMode

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState()),
    ) {
        SmallTitle("外观")

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
        ) {
            BasicComponent(
                title = "跟随系统",
                summary = "随系统的深浅色设置切换",
                onClick = { controller.colorSchemeMode = ColorSchemeMode.System },
                endActions = {
                    if (mode == ColorSchemeMode.System) {
                        Icon(imageVector = MiuixIcons.Check, contentDescription = null)
                    }
                },
            )
            HorizontalDivider(modifier = Modifier.padding(start = 16.dp))
            BasicComponent(
                title = "浅色",
                onClick = { controller.colorSchemeMode = ColorSchemeMode.Light },
                endActions = {
                    if (mode == ColorSchemeMode.Light) {
                        Icon(imageVector = MiuixIcons.Check, contentDescription = null)
                    }
                },
            )
            HorizontalDivider(modifier = Modifier.padding(start = 16.dp))
            BasicComponent(
                title = "深色",
                onClick = { controller.colorSchemeMode = ColorSchemeMode.Dark },
                endActions = {
                    if (mode == ColorSchemeMode.Dark) {
                        Icon(imageVector = MiuixIcons.Check, contentDescription = null)
                    }
                },
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        SmallTitle("技术栈")

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
        ) {
            BasicComponent(title = "界面库", summary = "Miuix 0.9.5-rc02")
            HorizontalDivider(modifier = Modifier.padding(start = 16.dp))
            BasicComponent(title = "构建工具", summary = "AGP 9.5.3 / Kotlin 2.4.21 / Gradle 9.9.2")
            HorizontalDivider(modifier = Modifier.padding(start = 16.dp))
            BasicComponent(title = "SDK", summary = "compileSdk 37.2 / targetSdk 37 / minSdk 33")
        }

        Spacer(modifier = Modifier.height(12.dp))
        SmallTitle("构建方式")

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "代码托管在 GitHub，APK 由 GitHub Actions 的 ubuntu-latest 运行器产出。每次推送 main 分支都会重新构建，产物在 Actions 页面的 Artifacts 里下载。",
                    style = MiuixTheme.textStyles.body2,
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

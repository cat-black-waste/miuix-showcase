package top.yukonga.miuixdemo

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.NavigationBar
import top.yukonga.miuix.kmp.basic.NavigationBarItem
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TopAppBar
import top.yukonga.miuix.kmp.blur.layerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop
import top.yukonga.miuix.kmp.glass.GlassBottomSheet
import top.yukonga.miuix.kmp.glass.GlassCard
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.basic.Sidebar
import top.yukonga.miuix.kmp.icon.extended.Home
import top.yukonga.miuix.kmp.icon.extended.Info
import top.yukonga.miuix.kmp.overlay.OverlayBottomSheet
import top.yukonga.miuix.kmp.overlay.OverlayDialog
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuixdemo.ui.AboutScreen
import top.yukonga.miuixdemo.ui.GlassScreen
import top.yukonga.miuixdemo.ui.HomeScreen

private val tabTitles = listOf("组件", "玻璃", "关于")

@Composable
fun MiuixShowcaseApp(
    mode: ColorSchemeMode,
    onModeChange: (ColorSchemeMode) -> Unit,
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var showPlainSheet by rememberSaveable { mutableStateOf(false) }
    var showGlassSheet by rememberSaveable { mutableStateOf(false) }

    // 录制内容层，玻璃组件采样这一层
    val backdrop = rememberLayerBackdrop(backgroundColor = MiuixTheme.colorScheme.surface)

    Scaffold(
        topBar = {
            TopAppBar(title = tabTitles[selectedTab], expandable = false)
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = MiuixIcons.Home,
                    label = "组件",
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = MiuixIcons.Basic.Sidebar,
                    label = "玻璃",
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = MiuixIcons.Info,
                    label = "关于",
                )
            }
        },
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .layerBackdrop(backdrop),
            ) {
                when (selectedTab) {
                    0 -> HomeScreen(
                        padding = innerPadding,
                        onShowDialog = { showDialog = true },
                        onShowPlainSheet = { showPlainSheet = true },
                        onShowGlassSheet = { showGlassSheet = true },
                    )

                    1 -> GlassScreen(
                        padding = innerPadding,
                        onShowGlassSheet = { showGlassSheet = true },
                    )

                    else -> AboutScreen(
                        padding = innerPadding,
                        mode = mode,
                        onModeChange = onModeChange,
                    )
                }
            }

            // 玻璃面板放在录制层之外，避免自采样
            GlassBottomSheet(
                onDismissRequest = { showGlassSheet = false },
                show = showGlassSheet,
                backdrop = backdrop,
                title = "玻璃底部面板",
                progressiveBlur = true,
            ) { sheetPadding ->
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(sheetPadding)
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                ) {
                    GlassCard {
                        Text(
                            text = "面板背景实时采样下面的内容并做模糊处理。",
                            modifier = Modifier.padding(16.dp),
                            style = MiuixTheme.textStyles.body1,
                        )
                    }
                    Button(
                        onClick = { showGlassSheet = false },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp),
                    ) {
                        Text("关闭", style = MiuixTheme.textStyles.button)
                    }
                }
            }

            OverlayDialog(
                show = showDialog,
                title = "Miuix 对话框",
                summary = "由 OverlayDialog 提供，自带弹簧进出场与背景压暗。",
                onDismissRequest = { showDialog = false },
            ) {
                TextButton(
                    text = "知道了",
                    onClick = { showDialog = false },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                )
            }

            OverlayBottomSheet(
                show = showPlainSheet,
                title = "底部面板",
                onDismissRequest = { showPlainSheet = false },
            ) {
                Box(modifier = Modifier.padding(PaddingValues(16.dp))) {
                    Text(
                        text = "OverlayBottomSheet 是普通（非玻璃）版本，背景为实色。",
                        style = MiuixTheme.textStyles.paragraph,
                    )
                }
            }
        }
    }
}

# Miuix Showcase

一个用 [Miuix](https://github.com/compose-miuix-ui/miuix) 0.9.5-rc02 写的 Android 小应用，用来演示 HyperOS 设计语言在 Compose 里的落地方式。APK 由 GitHub Actions 在 `ubuntu-latest` 上构建。

## 界面内容

- **组件页**：`Card` + `BasicComponent` 分组行、`Switch`、`Slider`、`Button`、`OverlayDialog`、`OverlayBottomSheet`
- **玻璃页**：`rememberLayerBackdrop` + `Modifier.layerBackdrop` 录制内容层，`GlassCard` 分组，`GlassBottomSheet` 模糊面板
- **关于页**：`ColorSchemeMode` 深浅色切换、`SmallTitle` 分组、技术栈信息

底部导航使用 `NavigationBar` + `NavigationBarItem`，图标来自 `miuix-icons` 扩展图标集。

## 技术栈

| 项 | 版本 |
| --- | --- |
| Miuix | 0.9.5-rc02 |
| AGP | 9.5.3 |
| Kotlin | 2.4.21 |
| Gradle | 9.9.2 |
| JDK | 21 |
| compileSdk | 37（minorApiLevel 2） |
| minSdk | 33 |
| targetSdk | 37 |

`minSdk` 取 33，因为 `miuix-blur` 的 AAR 声明了 `minSdk = 33`（玻璃模糊依赖 API 33+ 的 RuntimeShader）。低于 33 的设备会在运行时退回实色填充。

## 构建

### 本地

需要 JDK 21 和 Android SDK Platform 37.2：

```bash
./gradlew :app:assembleDebug
# 产物：app/build/outputs/apk/debug/app-debug.apk
```

### CI

推送到 `main` 分支、开 PR 或在 Actions 页面手动触发都会跑：

```bash
./gradlew :app:assembleDebug --stacktrace
```

构建完成后在 Actions run 页面的 **Artifacts** 里下载 `miuix-showcase-debug`。

工作流文件：[.github/workflows/android.yml](.github/workflows/android.yml)

## 代码结构

```
app/src/main/java/top/yukonga/miuixdemo/
├── MainActivity.kt          # ThemeController + MiuixTheme 根节点
├── MiuixShowcaseApp.kt      # Scaffold / 顶部栏 / 底部导航 / 背景录制 / 弹层宿主
└── ui/
    ├── HomeScreen.kt        # 基础组件
    ├── GlassScreen.kt       # 玻璃材质
    └── AboutScreen.kt       # 外观切换与信息
```

## 玻璃层的两个要点

1. 内容层用 `rememberLayerBackdrop(backgroundColor = ...)` 创建并挂 `Modifier.layerBackdrop(backdrop)`。
2. 玻璃组件（`GlassBottomSheet` 等）必须放在录制层的**兄弟位置**，否则会采样到自己，产生黑块或递归采样。

本项目的 `MiuixShowcaseApp.kt` 就是按这个结构写的：`Box` 里先放录制层，再放玻璃面板。

## 许可证

Apache License 2.0，见 [LICENSE](LICENSE)。第三方组件见 [THIRD-PARTY-NOTICES.md](THIRD-PARTY-NOTICES.md)。

# 桌面时钟 (Desktop Clock) ⏰

> 静美时光，专注时钟，见证你分分秒秒的努力

一款专为平板横屏设计的桌面数字时钟应用，适合学习时作为桌面时钟使用，并提供番茄钟专注模式。

[![Android](https://img.shields.io/badge/Android-7.0%2B-green.svg)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-blue.svg)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Latest-orange.svg)](https://developer.android.com/jetpack/compose)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## ✨ 功能特性

### 🕐 实时时钟显示

- ⏰ 精确到秒的时间显示
- 📅 完整的日期显示（年月日）
- 📆 星期显示
- 🔄 每秒自动更新

### 🎨 多种表盘样式

- **经典大屏** - 大字体时间，简约风格
- **优雅分栏** - 时间、日期分栏显示
- **紧凑模式** - 信息密集展示

### 🌈 背景主题

- 🌑 深色背景
- ☀️ 浅色背景
- 💙 蓝色背景
- 💚 绿色背景
- 💜 紫色背景
- 🖼️ **自定义图片背景**（新功能！）
  - 从相册选择图片
  - 可调节明暗度（0-80%）
  - 图片持久化存储

### 🍅 专注模式

- ⏱️ 25 分钟番茄钟倒计时
- ▶️ 开始/暂停/重置功能
- 🔔 完成提醒
- 📊 自动记录专注时长

### 📈 专注数据统计

- 📊 今日专注时长
- 📉 总专注时长统计
- 📝 历史专注记录（最近 10 条）
- ✅ 完成状态标识

### 📱 用户体验

- 🖥️ 完全横屏适配
- 📺 全屏沉浸式显示
- 🔆 屏幕保持常亮
- 🎬 流畅动画效果
- 💾 数据持久化保存

## 🚀 技术栈

- **开发语言**: Kotlin 2.0.21
- **UI 框架**: Jetpack Compose + Material Design 3
- **架构模式**: MVVM (Model-View-ViewModel)
- **导航**: Navigation Compose
- **图片加载**: Coil
- **数据持久化**: SharedPreferences
- **构建工具**: Gradle 8.13.0
- **最低支持**: Android 7.0 (API 24)
- **目标版本**: Android 14 (API 36)

## 📦 项目结构

```
app/src/main/java/net/micode/desktopclock/
├── data/
│   ├── model/              # 数据模型
│   │   ├── ClockStyle.kt
│   │   ├── BackgroundTheme.kt
│   │   └── FocusRecord.kt
│   └── repository/         # 数据仓库
│       ├── SettingsRepository.kt
│       └── FocusRepository.kt
├── viewmodel/              # 业务逻辑层
│   ├── ClockViewModel.kt
│   ├── SettingsViewModel.kt
│   └── FocusViewModel.kt
├── ui/
│   ├── screens/            # 界面
│   │   ├── MainScreen.kt
│   │   ├── SettingsScreen.kt
│   │   ├── FocusScreen.kt
│   │   └── StatsScreen.kt
│   ├── components/         # UI组件
│   │   ├── ClockDisplay.kt
│   │   ├── BackgroundContainer.kt
│   │   ├── FocusTimer.kt
│   │   └── ...
│   ├── navigation/         # 导航
│   │   └── NavGraph.kt
│   └── theme/              # 主题
│       ├── Color.kt
│       └── Theme.kt
├── utils/                  # 工具类
│   ├── TimeFormatter.kt
│   ├── PreferencesManager.kt
│   └── ImageUtils.kt
└── MainActivity.kt         # 主Activity
```

## 🛠️ 构建项目

### 环境要求

- Android Studio Hedgehog (2023.1.1) 或更高版本
- JDK 11 或更高版本
- Android SDK 36
- Kotlin 2.0.21

### 构建步骤

1. **克隆仓库**

   ```bash
   git clone https://github.com/huzer-art/Desktopclock
   cd Desktopclock
   ```

2. **打开项目**

   - 在 Android Studio 中打开项目
   - 等待 Gradle 同步完成

3. **运行应用**

   - 连接 Android 设备或启动模拟器
   - 点击 Run 按钮 ▶️
   - 或使用命令: `./gradlew installDebug`

4. **构建 APK**
   ```bash
   ./gradlew assembleDebug
   ```
   生成的 APK 位于: `app/build/outputs/apk/debug/`

## 📝 使用说明

### 主界面

1. 应用启动后自动显示当前时间、日期和星期
2. 点击右上角 ⚙️ 图标进入设置
3. 点击底部"专注模式"按钮开始番茄钟
4. 点击"统计"按钮查看专注数据

### 设置界面

1. **表盘样式** - 选择三种时钟显示样式之一
2. **背景主题** - 选择五种颜色主题或自定义图片
3. **自定义背景图片**:
   - 点击"选择图片"从相册选择
   - 使用滑块调整图片明暗度
   - 点击"清除图片"恢复纯色背景

### 专注模式

1. 点击 ▶️ 开始 25 分钟倒计时
2. 可随时 ⏸️ 暂停或 🔄 重置
3. 完成后自动保存记录
4. 点击返回按钮退出（未完成也会保存）

### 统计界面

- 查看今日累计专注时长
- 查看总计专注时长
- 浏览最近 10 条专注记录

## 🎯 核心功能

### 时间显示

```kotlin
// 每秒自动更新
viewModelScope.launch {
    while (true) {
        updateTime()
        delay(1000)
    }
}
```

### 自定义背景

- 图片复制到应用私有目录，确保重启后可用
- 支持明暗度调整，不影响时间可读性
- 使用 Coil 异步加载，性能优化

### 专注记录

- 使用 SharedPreferences + Gson 存储
- 记录日期、时间、时长、完成状态
- 支持今日统计和历史记录

## 🔧 配置说明

### 横屏显示

在`AndroidManifest.xml`中配置：

```xml
<activity
    android:screenOrientation="landscape"
    android:configChanges="orientation|screenSize">
```

### 屏幕常亮

在`MainActivity`中设置：

```kotlin
window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
```

### 全屏沉浸

```kotlin
WindowCompat.setDecorFitsSystemWindows(window, false)
controller.hide(WindowInsetsCompat.Type.systemBars())
```

## 📄 依赖库

```gradle
// Jetpack Compose
implementation libs.androidx.compose.ui
implementation libs.androidx.compose.material3

// Navigation
implementation 'androidx.navigation:navigation-compose:2.7.5'

// ViewModel
implementation 'androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2'

// Coil - 图片加载
implementation 'io.coil-kt:coil-compose:2.5.0'

// Gson - JSON序列化
implementation 'com.google.code.gson:gson:2.10.1'
```

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 📋 待办事项

- [ ] 添加更多表盘样式
- [ ] 支持自定义专注时长
- [ ] 添加提醒音效
- [ ] 支持图片轮播
- [ ] 数据导出功能
- [ ] 深色模式优化
- [ ] 多语言支持

## 📜 更新日志

### Version 1.0.0 (2024-10-28)

- ✨ 初始版本发布
- ✅ 实时时钟显示功能
- ✅ 3 种表盘样式
- ✅ 5 种背景主题
- ✅ 自定义背景图片
- ✅ 25 分钟番茄钟
- ✅ 专注数据统计
- ✅ 横屏全屏适配

## 🐛 已知问题

目前暂无已知严重问题。

如发现 Bug，请在[Issues](https://github.com/huzer-art/Desktopclock/issues)中报告。

## 📧 联系方式

- **项目主页**: https://github.com/huzer-art/Desktopclock
- **问题反馈**: https://github.com/huzer-art/Desktopclock/issues
- **邮箱**: your.email@example.com

## 📝 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 🙏 致谢

- 感谢 [Jetpack Compose](https://developer.android.com/jetpack/compose) 提供的现代化 UI 框架
- 感谢 [Coil](https://coil-kt.github.io/coil/) 提供的图片加载库
- 感谢所有贡献者的支持

---

**如果这个项目对你有帮助，请给个 ⭐️ Star 支持一下！**

Made with ❤️ by [胡泽涛]

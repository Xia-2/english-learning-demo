# 英语学习演示

基于 Java 和 AndroidX 的 Android 课程项目演示版。打开应用后选择「以访客身份开始」，可以浏览示例词汇、打开离线翻译、保存生词、阅读短文并试听原创合成音频。应用无需账号和网络权限。

## 构建

需要 JDK 17、Android SDK Platform 34 和 Android SDK Build Tools 34.0.0。可在 Android Studio 打开工程根目录，也可在 PowerShell 运行以下命令。

```powershell
.\gradlew.bat :app:assembleDebug
```

首次构建需要下载 Gradle 和依赖。生成的 APK 位于 `app/build/outputs/apk/debug/app-debug.apk`。若旧版 Android Gradle 插件提示路径包含非 ASCII 字符，可以把项目解压到英文目录重新构建。演示版的应用 ID 为 `com.example.englishapp1.demo`。

## 演示步骤

1. 在「单词学习」里选一个词汇分类，查看随附的示例词。
2. 在「翻译」选择英语 → 中文，输入 `apple` 或 `Good morning`。翻译结果可以复制或保存到生词本。切换到中文 → 英语后可试「苹果」。
3. 进入「个人中心」打开生词本，查看保存的词条。
4. 在阅读页面打开一篇示例短文，在音频页面选择一条示例音轨。

离线翻译使用随应用提供的小词表，只支持收录的词汇和短句。遇到未收录内容会显示提示。源文件中的翻译单测可以用 `.\gradlew.bat :app:testDebugUnitTest` 运行。

## 素材来源

演示词表、6 篇英文短文、音轨和新绘制的图片均为此演示版制作。音轨为原创合成音频，用于展示播放功能。生词本、写作练习和阅读位置保存在设备本地。

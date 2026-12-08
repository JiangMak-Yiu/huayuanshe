# 依赖清单

版本来源：APK 内 `META-INF/*.version`（Gradle 写入的依赖版本文件）+ 自有代码的 import 语句。缺少版本文件的项目标为「未知」。

## 可直接确定的版本

| 依赖 | 版本 |
|---|---|
| androidx.appcompat:appcompat | 1.6.1 |
| androidx.appcompat:appcompat-resources | 1.6.1 |
| androidx.core:core / core-ktx | 1.12.0 |
| androidx.activity:activity | 1.8.0 |
| androidx.fragment:fragment | 1.3.6 |
| androidx.recyclerview:recyclerview | 1.3.2 |
| androidx.viewpager2:viewpager2 | 1.1.0-beta02 |
| androidx.viewpager:viewpager | 1.0.0 |
| androidx.lifecycle（runtime / viewmodel / livedata / process / service） | 未知（版本文件写入失败，只能按 1.8.0 / 2.6.x 时代推断） |
| androidx.savedstate | 1.2.1 |
| androidx.emoji2 | 1.2.0 |
| androidx.exifinterface | 1.3.6 |
| androidx.media:media | 1.7.0 |
| androidx.room:room-runtime / room-ktx | 2.5.0 |
| androidx.sqlite:sqlite / sqlite-framework | 2.3.0 |
| androidx.work:work-runtime / work-runtime-ktx | 2.9.0 |
| androidx.startup:startup-runtime | 1.1.1 |
| androidx.swiperefreshlayout | 1.1.0 |
| androidx.transition | 1.2.0 |
| androidx.drawerlayout | 未知（版本文件写入失败；按 appcompat 1.6.1 推断 1.1.1） |
| androidx.coordinatorlayout | 1.1.0 |
| androidx.cardview | 1.0.0 |
| androidx.dynamicanimation | 1.0.0 |
| androidx.documentfile | 1.0.0 |
| androidx.print | 1.0.0 |
| androidx.localbroadcastmanager | 1.0.0 |
| androidx.loader | 1.0.0 |
| androidx.interpolator | 1.0.0 |
| androidx.vectordrawable / vectordrawable-animated | 1.1.0 |
| androidx.versionedparcelable | 1.1.1 |
| androidx.legacy:legacy-support-core-utils | 1.0.0 |
| androidx.cursoradapter | 1.0.0 |
| androidx.customview / customview-poolingcontainer | 1.1.0 / 1.0.0 |
| androidx.databinding:viewbinding（含编译插件） | 8.1.4（对应 AGP 8.1.4） |
| androidx.profileinstaller | 1.3.0 |
| androidx.tracing | 1.0.0 |
| androidx.arch.core:core-runtime | 未知（版本文件写入失败） |
| com.google.android.material:material | 1.11.0 |
| org.jetbrains.kotlinx:kotlinx-coroutines-android / core | 1.7.1 |

## 由 import 与类结构推断、无版本文件

| 依赖 | 判据 |
|---|---|
| androidx.media3（exo + session + ui） | `PlaybackService` 继承 `MediaSessionService`、`PlayerActivity` 用 `androidx.media3.ui`；APK 未写 media3 的 version 文件，版本未知 |
| org.jetbrains.kotlinx:kotlinx-serialization-json / core | 大量 `kotlinx.serialization.*` import 与 `$$serializer` 合成类 |
| org.luaj:luaj-jse（LuaJ 3.0.1，Lua 5.2 语法） | dex 内 `org.luaj.vm2.*` 共 344 个类；脚本头注释自述引擎版本 |
| com.squareup.okhttp3 | dex 内 `okhttp3.internal.*` |
| com.nlf:calendar（农历/节气库） | `com.nlf.calendar.*` 共 60 个类 |
| Kotlin 标准库 | R8 混淆后的 `t5` / `c7` / `i3` 等短包名 |

## 编译工具链

- `META-INF/com/android/build/gradle/app-metadata.properties` 与 `platformBuildVersionCode=34` 表明由 AGP 8.x + compileSdk 34 构建。
- `DebugProbesKt.bin`（kotlinx-coroutines 调试探针）随包存在，说明协程版本未做特殊裁剪。

## 未被收录的部分

第三方库的源码没有放进仓库：它们被 R8 混淆成两字符包名（`t5`、`c7`、`i3`、`m7`……），反编译结果不可读，作为源码归档没有意义。需要时按上表引入官方依赖即可。

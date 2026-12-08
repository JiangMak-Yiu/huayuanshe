# 华缘社 Android 客户端 · 反编译复原源码

本仓库是对 `华缘社 4.9.71（焕界Nexus V3.0 版）` Android 安装包做静态复原后的源码归档，用于阅读、审计与二次开发参考。

仓库里没有任何一行是作者原始工程代码 —— 全部由 dex 与资源表反编译/解码得到，**不是可直接编译的工程**，详见 [docs/decompile-notes.md](docs/decompile-notes.md)。

## 样本信息

| 项 | 值 |
|---|---|
| 应用名 | 华缘社 |
| 包名 | `com.huayuanshe.app` |
| versionName | 4.9.71 |
| versionCode | 561 |
| minSdk / targetSdk / compileSdk | 26 / 34 / 34 |
| APK 体积 | 4,816,610 字节 |
| APK SHA-256 | `4bf8ffd01b0499ebbac2f626a01a1efb98b4d6942120b0f0b7a6ae32518cf022` |
| 签名证书 | `CN=HuayuanShe, OU=App, O=HuayuanShe, L=Shanghai, ST=Shanghai, C=CN` |
| 证书 SHA-256 | `26afbec9a500ce622010dcfffcfab7e87100af23a14b2ef680c0418848f4f825` |
| dex 数量 | 1（classes.dex，4,858,656 字节） |
| 原生库 | 无 `lib/` 目录，纯 Java/Kotlin |
| DEX 类总数 | 4474 |
| 自有代码 | 53 个类，约 21,000 行（`com.huayuanshe.app.*`） |

## 技术形态

这是一个 Kotlin 写的 WebView 外壳型聚合客户端，不是原生渲染的独立应用：

- 主界面是一个 WebView 容器 + 内置站点列表，站点数据放在 `assets/sites_builtin.json`（schema 1，version 20261211，37 个内置站点）
- 站点可来自内置 JSON、用户自定义、远程下发三种来源，合并逻辑在 `data/SiteMerge` 与 `data/SiteRepository`
- 内嵌 LuaJ（`org.luaj.vm2`）解释器，用 `assets/lua/push_service.lua` 做远程通知轮询，脚本里暴露 `hy.http_get` 等宿主能力
- 支持用户脚本（Userscript）、内置阅读器、媒体播放（androidx.media3）、音乐库、书签、历史、WebDAV 备份还原
- 数据持久化用 kotlinx.serialization 写 JSON，另有 Room/SQLite 依赖

## 目录结构

```
app/src/main/java/com/huayuanshe/app/   # 复原的应用自有代码（53 个类）
  App.java                     Application 入口
  data/                        数据层：站点仓库、书架、书签、音乐库、历史、偏好
    model/Site.java            站点数据模型（kotlinx.serialization）
    model/SiteConfig.java      站点配置模型
    SiteRepository.java        站点增删改查 + 远程下拉 + 版本校验
    SiteMerge.java             内置/用户/远程三类站点的合并与排序
    Bookshelf.java             书架（阅读进度、封面缓存）
    BookmarkStore.java         书签
    BookSourceStore.java       书源
    MusicLibrary.java          歌单与歌曲
    VideoHistory.java          播放历史
    Prefs.java                 偏好设置读写
  ui/                          20 个 Activity + 1 个自定义 FrameLayout
  playback/PlaybackService.java  media3 前台播放服务
  push/NotifyWorker.java      WorkManager 定时通知任务
app/src/main/res/              资源（apktool 解码，资源名被混淆成短名）
app/src/main/assets/           内置站点 JSON、Lua 脚本、教程页、抽屉图标
docs/                          结构、依赖、接口、反编译说明
tools/                         复现脚本与 apktool 配置
```

## 界面清单

`AndroidManifest.xml` 里注册的页面（除启动页外均 `exported=false`）：

`MainActivity`（启动页，WebView 主体）、`ReaderActivity`、`OnlineReaderActivity`、`OnlineBookActivity`、`OnlineSearchActivity`、`BookSearchActivity`、`HistoryActivity`、`BookmarkActivity`、`BookSourceManageActivity`、`UserscriptActivity`、`VideoDetailActivity`、`PlayerActivity`（支持画中画）、`SettingsActivity`、`SettingsHomeActivity`、`MusicNotifyActivity`、`WebDavActivity`、`PersonalizeActivity`、`PermissionActivity`、`TutorialActivity`。

服务与后台：`PlaybackService`（mediaPlayback 前台服务，media3 session）、`NotifyWorker`（WorkManager 轮询远程通知）。

## 权限

`INTERNET`、`POST_NOTIFICATIONS`、`FOREGROUND_SERVICE`、`FOREGROUND_SERVICE_MEDIA_PLAYBACK`、`WAKE_LOCK`、`WRITE_EXTERNAL_STORAGE`（maxSdk 28）、`ACCESS_NETWORK_STATE`、`RECEIVE_BOOT_COMPLETED`。网络配置开启明文流量（`usesCleartextTraffic=true`）。

## 已做的改动（mods/）

| 目录 | 内容 |
|---|---|
| `mods/ui-scale/` | 界面缩放：设置→外观新增四档（90 / 100 / 110 / 125%），改写 Activity 的 `densityDpi`，原生界面与网页内容一起缩放。含三个新 smali 类、布局补丁与统一 diff |

改动做在 smali 层（反编译的 Java 源码不可编译），复现方式见各目录下的 `README.md`。

## 复现方法

```bash
# 1) 反编译 dex 成 Java
jadx -d out/java --show-bad-code --no-res classes.dex

# 2) 解码资源与清单（不反编译 smali）
java -jar apktool.jar d -s -f app.apk -o out/apktool

# 3) 合并本仓库布局
cp -r out/java/sources/com/huayuanshe/app app/src/main/java/com/huayuanshe/
cp out/apktool/AndroidManifest.xml app/src/main/
cp -r out/apktool/res app/src/main/res
cp -r out/apktool/assets app/src/main/assets
```

一键脚本见 `tools/decompile.sh`（需要 `jadx`、`apktool`、apktool 2.11+）。

## 局限

- **不可直接编译**。`app/build.gradle` 只是按 `META-INF/*.version` 与 import 推断出来的参考骨架，依赖版本大致对得上，但反编译产物里的同名类、内部类被摊平成独立文件、`--show-bad-code` 的寄存器级回退都需要人工修。
- **第三方库不在仓库内**。androidx、Kotlin 标准库、okhttp、LuaJ 等都被 R8 混淆成了 `t5`、`c7`、`i3` 这类两字符包名，反编译出来人类不可读，因此没有收录；直接当依赖引入即可。
- **资源名被混淆**（如 `res/BW.xml`），但 `resources.arsc` 里的字符串键名与中文文案是可读的。
- 本仓库不包含原 APK 与 smali。

## 免责声明

仅用于技术研究与互操作分析。应用与其中内容的权利归原权利人所有，仓库不提供任何授权；请勿用于分发或商业用途。

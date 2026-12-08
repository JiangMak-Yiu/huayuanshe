# 代码结构与类职责

## 启动链路

```
MainActivity.onCreate
  └─ App（Application）
       ├─ Prefs          → SharedPreferences 读写封装
       ├─ SiteRepository → 加载内置+用户+远程站点，产出 Site 列表
       │    ├─ assets/sites_builtin.json
       │    ├─ SiteMerge（合并、排序、去重、slot 归类）
       │    └─ RemoteResult（Ok / TooOld / Invalid 三态）
       └─ MainActivity 用 WebView 承载站点，NavSwipeFrame 处理侧滑
```

## 数据层（com.huayuanshe.app.data）

| 类 | 职责 |
|---|---|
| `SiteRepository` | 站点仓库。读内置 JSON、读用户站点、拉远程站点、增删改、版本校验（`TooOld` 表示远端 schema/version 落后于本地要求） |
| `SiteMerge` | 三类站点合并：`bottom`（底栏）、`drawer`（抽屉）、`channel`（频道）、`hidden` / `resource` / `dynamic` 等 slot 与 tab 归类、排序、去重 |
| `model/Site` | 站点模型，kotlinx.serialization 序列化。字段：id / name / url / icon / slot / tab / order / builtin / desc / group / openMode / ua / allowJs / needLogin |
| `model/SiteConfig` | 站点级配置（UA、JS 开关、登录要求、打开方式等） |
| `Bookshelf` | 书架与阅读进度，含封面落盘（`saveCover`）、改名、删除、追加文本 |
| `BookmarkStore` | 书签，按时间倒序 + 次级排序 |
| `BookSourceStore` | 书源（阅读源的搜索/详情规则） |
| `MusicLibrary` | 歌单与歌曲模型，宿主音乐播放列表 |
| `VideoHistory` | 播放历史 |
| `Prefs` | 偏好设置读写（首页 tab、UA、主题、通道、端点、Token、轮询间隔等） |

`$json$1` / `$$serializer` / `$xxx$1` 这类类名都是 kotlinx.serialization 编译器插件与协程 `suspend` 函数生成的合成类，不是业务代码。

## 界面层（com.huayuanshe.app.ui）

| 类 | 职责 |
|---|---|
| `MainActivity` | 主体，约 7000 行。WebView 容器 + 底栏 + 抽屉 + 站点切换 + JS 桥（`hy.*` 系列宿主能力） |
| `NavSwipeFrame` | 自定义 FrameLayout，处理 WebView 边缘侧滑返回/手势 |
| `ReaderActivity` / `OnlineReaderActivity` | 本地/在线阅读器，翻页、字号、主题、进度落盘 |
| `OnlineBookActivity` / `OnlineSearchActivity` / `BookSearchActivity` | 在线书城、搜索、书籍详情 |
| `VideoDetailActivity` / `PlayerActivity` | 影视详情与播放器，`PlayerActivity` 声明 `supportsPictureInPicture` |
| `MusicNotifyActivity` | 音乐通知/播放控制页 |
| `BookmarkActivity` / `HistoryActivity` | 书签页、历史页 |
| `BookSourceManageActivity` | 书源管理（导入/编辑/删除） |
| `UserscriptActivity` | 用户脚本注入管理 |
| `SettingsActivity` / `SettingsHomeActivity` | 设置项与设置首页 |
| `PersonalizeActivity` | 个性装扮（图标/主题） |
| `PermissionActivity` | 权限说明与申请 |
| `TutorialActivity` | 内置教程页（`assets/tutorial.html`） |
| `WebDavActivity` | WebDAV 备份还原（代码里连的是坚果云 Dav 端点） |

## 服务与后台

| 类 | 职责 |
|---|---|
| `playback/PlaybackService` | media3 `MediaSessionService` 前台服务，`foregroundServiceType=mediaPlayback` |
| `push/NotifyWorker` | WorkManager 任务，按设置里的间隔拉远程 JSON，发现 version 增长就弹通知 |

## 与 WebView / Lua 的关系

- WebView 侧通过 JS 桥调用宿主能力，Lua 侧通过 `hy.*` 同族接口（`hy.http_get` 等）调用宿主网络能力。两套桥接都定义在 `MainActivity` 里，是本仓库体量最大、也最难读的一处（`--show-bad-code` 回退最多）。
- `assets/lua/push_service.lua` 是唯一随包分发的 Lua 脚本，用 LuaJ 3.0.1（Lua 5.2 语法）解释执行，支持 `provider = weiyun_direct | http_json | weiyun_api` 三种取数方式，默认间隔 900 秒。

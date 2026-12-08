# assets 与网络端点

## assets 目录

| 文件 | 用途 |
|---|---|
| `sites_builtin.json` | 内置站点表，schema 1，version 20261211，共 37 个站点 |
| `lua/push_service.lua` | 远程通知轮询脚本，LuaJ 执行，暴露 `hy.*` 宿主接口 |
| `tutorial.html` | 内置教程页（`TutorialActivity` 加载），含新旧版对比与使用攻略 |
| `drawer_icons/*.png` | 抽屉站点的本地图标缓存 |
| `wp_default_home.jpg` | 首页默认背景 |
| `dexopt/baseline.prof(.profm)` | Baseline Profile |

## sites_builtin.json 字段

```
schema   1
version  20261211        // 远端站点表低于该版本会被判为 TooOld
sites[]  { id, name, url, icon, slot, order, builtin, tab, desc, group, openMode?, ua?, allowJs?, needLogin? }
```

`slot` 决定渲染位置：`bottom`（底栏，2 个）、`drawer`（抽屉，19 个）、`channel`（频道页，13 个）、`hidden`（隐藏，3 个）。
`tab` 决定归类：`channel` / `resource` / `dynamic` / `nav` / `drawer`。
`icon` 形如 `vec:nav_home` 表示引用内置矢量图标，`png 文件名` 表示引用 `drawer_icons/` 里的位图。

## 内置站点表

| id | 名称 | 地址 | slot | tab |
|---|---|---|---|---|
| h1 | 炫猿导航 | https://xydh.fun/hysdh | bottom | nav |
| h5 | 生活服务 | https://kurl04.cn/tuEQGk | bottom | nav |
| d01 | 蓝奏云 | https://up.woozooo.com/account.php?action=login&ref=/mydisk.php | drawer | channel |
| d02 | AI聚合 | https://vlink.cc/hysai | drawer | resource |
| d03 | QQ频道 | https://pd.qq.com/s/cgqa9iyk9 | drawer | channel |
| d04 | 急救指南 | https://m.youlai.cn/jijiu/?ref=xikestore.ysepan.com | drawer | channel |
| d05 | 音乐聚合 | https://pub.vlinkx.cn/hysyy | drawer | resource |
| d06 | 小说聚合 | https://pub.vlinkx.cn/hysxs | drawer | resource |
| d07 | 吾爱学习 | https://pub.vlinkx.cn/hysxxjh | drawer | resource |
| d08 | 最右社区 | https://www.izuiyou.com/ | drawer | channel |
| d09 | 论坛聚合 | https://pub.vlinkx.cn/hyslt | drawer | channel |
| d10 | 壁纸聚合 | https://pub.vlinkx.cn/hysbz | drawer | resource |
| d11 | 工具聚合 | https://pub.vlinkx.cn/hysgj | drawer | resource |
| d12 | 掌上游戏 | https://muselink.cc/dfyh | drawer | resource |
| d13 | 网搜聚合 | https://pub.vlinkx.cn/hysws | drawer | resource |
| d14 | 特惠线报 | https://pub.vlinkx.cn/faxnyh0t | drawer | resource |
| d15 | 使用攻略 | https://docs.qq.com/aio/p/scnodbbqaxtxuw2 | drawer | dynamic |
| d17 | 友情提示 | https://docs.qq.com/doc/p/bae6eefa95b8280a10bfe85b6ace23993ff047a9 | drawer | - |
| d18 | 打赏支持 | https://docs.qq.com/doc/DWFVVbmNSTFdqS1JC | drawer | dynamic |
| d19 | 法律声明 | https://acn4a7bf40el.feishu.cn/wiki/AlDWwGGI7iQX1KkjXOvcx6X7nGg | drawer | - |
| d30 | 影视聚合 | https://pub.vlinkx.cn/hysys | drawer | drawer |
| c1 | 炫猿首页 | https://xydh.fun | channel | channel |
| c2 | 书签储物间 | https://xiaoshuai.site | channel | channel |
| c3 | 日常聊天室 | https://nichijou.cn/intro | channel | channel |
| c4 | 江江个人主页 | https://江江.com/ | channel | channel |
| c5 | 站长软件库 | https://dyszy.lanzouu.com/s/tjyy | channel | channel |
| c6 | 华缘社APP | https://dyszy.lanzouu.com/s/hysyy | channel | channel |
| c7 | 海量接口搬运 | https://9.wudaozhe.net/ | channel | channel |
| c8 | QQ千人群 | https://qm.qq.com/q/5Cn5if1Vni | channel | channel |
| d25 | 博客 | https://xiaoshuai.site/hys/note_1750648959290_28298 | channel | dynamic |
| d26 | 影视聚合 | https://pub.vlinkx.cn/hysys | channel | resource |
| d27 | 电台聚合 | https://pub.vlinkx.cn/hysdt | channel | resource |
| d28 | 精选网站推荐 | https://open.vlinkx.cn/hysxx | channel | resource |
| d29 | 精选网站聚合2 | https://vlink.cc/hysjx | channel | resource |
| h2 | 站长推荐 | https://pub.vlinkx.cn/dfyh | hidden | nav |
| h3 | 缘聚日常 | https://nichijou.cn/hall | hidden | nav |
| h4 | 全网热搜 | https://h5.mse.360.cn/24thresou.html#/ | hidden | nav |

## push_service.lua

```
CFG = {
  provider = "weiyun_direct",   -- weiyun_direct | http_json | weiyun_api
  endpoint = "",                -- 微云分享直链或任意静态 JSON
  token    = "",                -- 仅 weiyun_api 模式需要
  interval = 900,               -- 秒，最小 900
  channel  = "remote_notify",
}
```

设置页把「通道 / 端点 / Token / 间隔」以 `CFG_OVERRIDE` 表注入，覆盖默认值。判定逻辑：拉取远端 JSON 里的 `version` 字段，与本地 `notice_version` 比较，增长则本地弹通知。

## 代码里出现的其它端点

| 端点 | 出现位置/用途 |
|---|---|
| `https://music-api.gdstudio.xyz/api.php?types=url\|lyric&source=netease&id=` | 音乐库取播放地址与歌词（网易源中转） |
| `https://dav.jianguoyun.com/dav/` | `WebDavActivity` 默认 Dav 备份端点（坚果云） |
| `https://api.ip.sb/geoip` | 取出口 IP/地区（判断网络环境） |
| `https://book.qq.com/`、`https://weread.qq.com/`、`https://fanqienovel.com`、`https://www.qidian.com`、`https://www.jjwxc.net`、`https://www.17k.com`、`https://www.tadu.com`、`https://www.shuqi.com`、`https://www.qimao.com`、`https://www.zongheng.com`、`https://yuewen.qq.com`、`https://www.zhangyue.com`、`https://read.douban.com/`、`https://www.nlc.cn/`、`https://www.chinawriter.com.cn/` | 在线书城/阅读源的预置入口 |
| `https://v.qq.com/`、`https://www.mgtv.com/`、`https://tv.cctv.com/`、`https://www.bilibili.com/` | 影视源预置入口 |
| `https://music.163.com/`、`https://y.qq.com/`、`https://www.kugou.com/`、`https://music.migu.cn/`、`https://www.qqmp3.vip/` | 音乐源预置入口 |
| `https://bdnb.cn/scripts` | 用户脚本库地址 |
| `https://default.url`、`https://example.com`、`https://xx.com/api.php/provide/vod` | 占位符与示例（苹果 CMS 接口模板） |

## 说明

以上端点均来自 `sites_builtin.json` 与反编译代码中的字符串常量，仅作静态记录，仓库不发起任何请求。

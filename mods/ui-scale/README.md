# 界面缩放（mods/ui-scale）

给 4.9.71 加一个「界面缩放」设置：在「设置 → 外观」里新增四档（小 90% / 标准 100% / 大 110% / 特大 125%），切换后整个 App 的原生界面与 WebView 网页内容一起缩放。

由于反编译产物不能编译，这个改动直接做在 smali 层，并用 apktool 重新打包。

## 实现原理

不是给 WebView 单独调字号，而是改写 Activity 的 `Configuration.densityDpi`：

1. 所有 Activity 的公共基类是 `Lf/n;`（androidx FragmentActivity 的子类），它重写了 `attachBaseContext`。
2. 在该方法的 `invoke-super` 之前插入一次 `Lf/HysScale;->wrap(Context)Context`，它按偏好里的百分比算出新的 `densityDpi`，用 `Context.createConfigurationContext()` 包一层返回。
3. Activity 的 `Resources` 来自这个 base context，于是 dp / sp / 图片尺寸 / WebView 的 CSS 像素全部按同一比例变化 —— 一个点改动，全 App 生效。

四档映射：`90 → 0x5a`、`100 → 0x64`（默认，等于不缩放）、`110 → 0x6e`、`125 → 0x7d`。偏好键 `ui_scale` 存在原有 `hy_prefs` 里，读写时把值限制在 70~150 之间，任何异常都退回 100（不缩放）。

## 界面接线

`res/layout/activity_settings.xml` 的「外观」卡片里，在主题模式下方新增：

- `TextView` 标题「界面缩放」
- `MaterialButtonToggleGroup#toggleScale`，四个 `MaterialButton`：`btnScaleS / btnScaleM / btnScaleL / btnScaleXL`
- 一行灰色说明文案

`SettingsActivity.onCreate` 末尾插入 `Lf/HysScaleUi;->bind(Activity)`：

- 用 `getIdentifier` 按名字取 id（**不写死资源 id**，重打包后 id 会变）
- 遍历 `toggleScale` 的子按钮，给每个按钮设 `OnClickListener`，并按当前 `ui_scale` 把对应按钮 `setChecked(true)`
- 点击回调 `Lf/HysScaleListener.onClick` 按 `getResourceEntryName` 反查是哪个档位，写偏好、Toast 提示、`Activity.recreate()` 立即应用

## 为什么不直接用 ToggleGroup 的监听 API

这份 APK 里的 Material Components 被 R8 混淆过，`MaterialButtonToggleGroup` 只剩
`getCheckedButtonId / getCheckedButtonIds / setSingleSelection / setSelectionRequired` 等少数公开方法，
`addOnButtonCheckedListener` 与该监听接口已被整类裁剪。所以改走「子按钮 `View.OnClickListener` + `MaterialButton.setChecked`」，
只用框架 API 与保留下来的 `isChecked/setChecked`，不依赖被裁剪的方法。

## 复现

```bash
# 1) 全量反编译（需要 smali 才能改代码）
java -jar apktool.jar d -f sample.apk -o work

# 2) 打补丁
cp HysScale.smali HysScaleUi.smali HysScaleListener.smali work/smali/f/
patch -p1 -d work < patches.diff

# 3) 重打包 + 签名（签名 key 必须固定，否则无法覆盖安装）
java -jar apktool.jar b -f work -o out-unsigned.apk
zipalign -f -p 4 out-unsigned.apk out-aligned.apk
apksigner sign --ks my.jks --out out.apk out-aligned.apk
```

## 验证要点

- `dexdump -f classes.dex | grep HysScale` 应出现三个新类
- `aapt2 dump resources app.apk | grep toggleScale` 应有 `id/toggleScale` 与四个 `btnScale*`
- 装到机器上：设置 → 外观 → 界面缩放，切档后当前页会重建，其他页面在下次打开时生效

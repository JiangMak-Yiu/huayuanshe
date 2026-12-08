# 反编译说明与局限

## 使用的工具与参数

```bash
# dex → Java
jadx -d out/java --show-bad-code --no-res classes.dex
# 输出目录是 out/java/sources/...
#   统计：2327 个类被处理，最终落盘 4042 个 .java，报 finished with errors, count: 6

# APK → 资源 + 清单（跳过 smali）
java -jar apktool.jar d -s -f sample.apk -o out/apktool
#   统计：res 1409 个文件（7.8 MB），assets 原样拷出
```

`--show-bad-code` 的作用：jadx 默认模式下反编译不了的方法会只留 `Method not decompiled`，加这个参数会退回寄存器级伪代码。`com.huayuanshe.app` 下 53 个类全部有产物，其中体量最大的 `ui/MainActivity.java`（约 7000 行）含有较多寄存器级回退片段。

## 样本的混淆情况

| 维度 | 结论 | 判据 |
|---|---|---|
| 加壳 | 无 | `lib/` 目录不存在，dc 里无 `jiagu`/`dexhelper`/`shell`/`protect` 特征，`classes.dex` 单文件即全部逻辑 |
| 字符串加密 | 无 | dex 里中文文案、URL、资源键名全是明文 |
| 类名混淆 | 只混淆了第三方库 | 自有包 `com.huayuanshe.app.*` 类名、方法名完整保留；androidx/Kotlin/okhttp 等被压成 `t5`、`c7`、`i3` 这类两字符包名 |
| 资源名混淆 | 有 | `res/BW.xml` 这种短名；但 `resources.arsc` 内键名与中文文案可读，apktool 解码后 `res/values/strings.xml` 正常 |

所以本仓库收录 `com.huayuanshe.app` 全部代码 + 全部资源，不收录被混淆的第三方库源码。

## 已知失真

1. **内部类被摊平成独立文件**：`Bookshelf$Book$$serializer.java`、`SiteRepository$RemoteResult$Ok.java` 这类是 jadx 拆出来的，原始 Kotlin 源码里它们是嵌套类，直接放进工程会编译不过。
2. **Kotlin 语法特征丢失**：`suspend` 函数被还原成带 `Continuation` 参数的方法；`$inlined$sortedBy$1` 这类是 inline 函数展开留下的合成类；属性访问变成 getter 调用。
3. **`--show-bad-code` 片段不可信**：寄存器级回退会摊平异常分支、把复用的槽位统一成同一个变量名，读到这类代码要回 `dexdump -d` 核指令。
4. **被 R8 优化的常量与内联**：部分原本独立的常量被折叠进调用点，字面量可能与作者源码写法不同。
5. **资源 ID 与资源名对不上**：`R.layout` 等在 dex 里是整数常量，jadx 还原出的符号名来自 `res` 表，与 apktool 解码出来的 `res/` 目录文件名一致，但**不能**直接当 ID 用。
6. **链接器产物缺失**：`proguard-rules.pro`、`gradle.properties` 里的作者配置都是推断的，不是原始内容。

## 不可直接编译

`app/build.gradle` 是按 `META-INF/*.version` 和 import 语句反推的参考骨架。要真的跑起来，至少需要：

1. 把摊平的 `Outer$Inner.java` 合并回嵌套类，或接受同名类冲突后逐个改名；
2. 修 `--show-bad-code` 片段里的类型错误（`javac` 会报出一批）；
3. 用 Kotlin 重写而不是用 Java 复原（原始工程必然是 Kotlin + kotlinx-serialization 插件，`$$serializer` 类没法手写成 Java）；
4. 补回 `res` 的原始文件名（当前是混淆短名，`R` 字段名与资源目录名一致性需要人工核对）。

结论：这是一份**可阅读、可检索、可审计**的源码归档，不是可构建工程。

## 复现脚本

见 `tools/decompile.sh`。apktool 配置随仓库保存为 `tools/apktool.yml`（由本次解码产出），便于比对下次解码是否一致。

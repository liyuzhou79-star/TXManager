# TX管理器 v0.1.52

## 改了什么

- **引用页里的注解行现在点得动了**：上版注解组里只有方法上的那行能跳 smali，类注解、字段注解、静态值那几行点不了。这版点开能跳回 dex 查看页——那个类自动展开，那条注解抹黄：类注解落在类自己的「注解」组里，字段注解落在那个字段展开后的注解里，静态值落在字段区下面新加的「静态值」组里（`字段名 = 值`，只有真有静态值的类才显示这一组）。方法上的注解照旧跳 smali，没变。
- **call_site 那行还是点不了**：没有页面能看 call_site，行里照旧写着 `call-site #i`，点着没反应——不是漏了，是没地方可落。

## 老实话

合成测试全过（跳转 9 例：类注解、字段注解、静态值、call_site、方法注解有代码、方法注解没代码、代码行各一例；注解类型从渲染行里取、包名算法各一例；finder 的行逐个对上跳转目标一例。另有字段序号记录 1 例、静态值解析 3 例）。

真包回归（拿 v0.1.51 的包实测，独立 Python 探针逐条对过）：七个字符串目标里五个和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处，说明找引用的那套逻辑这版一个字没动。`Landroidx/compose/ui/node/ModifierNodeElement;` 还是 57 处，全是类注解，排第一条是 `Landroidx/compose/foundation/BackgroundElement;`，点开回 dex 查看页、这个类展开、@Signature 那行抹黄。字段注解行真包上也有 24 行，全是 @Signature（8 个 CREATOR 字段的泛型签名＋一个数组字段），比如 `Landroidx/activity/result/ActivityResult;` 这个字符串就落在 `ActivityResult` 那个 CREATOR 字段的注解里，点开回那个类、CREATOR 字段展开、那行抹黄。`)` 从 155 处变成 157 处——多出来的 2 处是这版新加的两个数据类（DexJumpTarget、DexStaticValue）自动生成的 toString 里各加载了一次 `)`，注解还是 4 行、照旧跳 smali；`(` 还是 42 处没变（它的 `(` 藏在更长的字面串里，不单独计数）。

静态值那一跳真包上验不到：全 dex 只有 3 个类带静态值数组（OffsetKt 7 个值、LineBreak 1 个、WindowInsetsCompat$Impl20 5 个），里面的值全是数字、null、布尔，没有字符串、没有类型、没有方法、没有字段——所以真包里任何目标都产不出静态值行，静态值那一跳只在合成测试里验过。类里同种注解有两条时两条都抹黄（出现次数不区分）；字段特别多的类，跳过去后字段那行可能还要自己再滑一下。

引用查看和静态值显示都是纯只读，dex 文件一个字没动。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.52.apk`：Android 9 及以上，约 3.5 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

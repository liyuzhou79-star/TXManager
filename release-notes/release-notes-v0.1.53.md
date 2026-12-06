# TX管理器 v0.1.53

## 改了什么

- **dex 查看页里多了 call_site 一组**：在「字符串」组下面，点开能看这个 dex 里的 call_site 表——每条一行：序号（`#0`、`#1`……）、编码数组（引导句柄、名字、方法类型、还有别的参数），引用的字符串、类型、方法、句柄都解成能看懂的字。点一行没反应，只是看。
- **引用页里的 call_site 行现在点得动了**：上版 call_site 行点不了，是因为没有页面能看它。这版点开跳到 dex 查看页里的 call_site 组、对应那条抹黄。行里照旧写着 `call-site #i`，样子没变。

## 老实话

合成测试全过（跳转目标 4 例：`call-site #0` 跳第 0 条、`call-site #12` 跳第 12 条、没序号和序号不是数字的两条不跳；另有 finder 的行逐个对上跳转目标一例：类注解、字段注解、静态值、call-site、方法注解各一例。call_site 本身的解析单测以前就有了：引导句柄、名字、方法类型三段全对、越界会报错）。

真包回归（拿 v0.1.52 的包实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`)` 157 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处，说明找引用的那套逻辑这版一个字没动。

call_site 这一跳真包上验不到：这个包的 dex 里 call_site 表是空的（map 表里没有 call_site 那一项），组里永远显示「没有 call_site」，引用页里 call_site 行一个都没有——这一跳只在合成测试里验过。组里有 call_site 的 dex（用了 invokedynamic 的包）才能真点到那条、看到它抹黄。

引用查看和 call_site 显示都是纯只读，dex 文件一个字没动。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.53.apk`：Android 9 及以上，约 3.5 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

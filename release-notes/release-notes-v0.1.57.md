# TX管理器 v0.1.57

## 改了什么

- **dex 查看页搜字段时，现在输类型里的词也能搜到了**：以前字段组只看字段名，输 `String`、`int` 这种类型里的东西一个都搜不到。这版字段名或字段类型（含查询词）就算命中——类型就是行上显示的那个类型，比如输 `String` 能找到类型是 `java.lang.String` 的字段，输 `int` 能找到类型是 `int` 的字段，输 `boolean` 能找到类型是 `boolean` 的字段。结果行还是类型＋字段名＋类，点一行跳到那个类、展开、那行字段抹黄。搜类名、搜方法名照旧能用。
- **搜到的还是这个 dex 里真有类的字段**：有些字段只在 dex 里被提到、类本身不在这个包里，点过去没有类页可落，这版不列出来，不摆死按钮。`id`、`int` 这种大词只显示前 200 个，下面会写「结果太多，只显示前 200 个」。

## 老实话

合成测试全过（类型命中、大小写不敏感、名字和类型都命中的字段只出现一次、limit 截断、只返回本 dex 有类的命中）。

真包回归（拿 v0.1.56 的包实测，独立 Python 探针逐条对过）：六个字符串目标和上版基本没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 159 处——这版没加新的搜索结果类型，探针逐行对过。

字段搜索真包数对上普查：`Companion` 75 条、`INSTANCE` 504 条、`name` 103 条、`value` 322 条、`id` 5157 条、`mValue` 4 条、`TAG` 12 条、`String` 407 条、`int` 2887 条、`boolean` 660 条、`float` 529 条、`long` 759 条、`double` 26 条、`byte` 41 条、`short` 4 条、`char` 21 条（都是过滤掉只引用没定义的类之后剩下的），`id`、`int`、`boolean`、`float`、`long`、`String` 只显示前 200 个，大写 `COMPANION` 和小写 `Companion` 搜出来一样多。点一条跳过去，那个类里真有这行字段、能抹黄。

方法签名搜索照旧对上普查：`toString` 560 条、`equals` 531 条、`hashCode` 488 条、`onCreate` 12 条、`get` 1490 条、`Bundle` 43 条、`int` 4201 条、`void` 5668 条、`String` 1343 条、`boolean` 2060 条、`float` 782 条、`long` 963 条。

引用查看和搜索都是纯只读，dex 文件一个字没动。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.57.apk`：Android 9 及以上，约 3.5 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

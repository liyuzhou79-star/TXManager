# TX管理器 v0.1.58

## 改了什么

- **dex 查看页搜索框现在也能搜注解了**：以前搜索框只搜类名、方法名、字段名，输 `Deprecated`、`Signature` 这种注解名一个都搜不到。这版搜索框下面多了「注解」一组——输注解名，能找到带那个注解的类、方法、字段（参数上的注解也找得到）。结果行上面是注解类型、下面是带它的那个成员和类，点一行跳到那个类、展开、带注解的那行抹黄。搜类名、搜方法名、搜字段名照旧能用。
- **点过去的落点和以前一样**：类上的注解跳过去、类页里那条注解行抹黄；字段上的注解跳过去、那个字段展开、那条注解行抹黄；方法上的注解跳过去、那行方法抹黄（方法注解在类页里没有单独的一行，点方法行进 smali 能看到注解）。`Signature` 这种大词只显示前 200 个，下面会写「结果太多，只显示前 200 个」。

## 老实话

合成测试全过（类／字段／方法／参数四处都能命中、大小写不敏感、同种注解在一个成员上只出现一次、limit 截断、只返回本 dex 有类的命中）。

真包回归（拿 v0.1.57 的包实测，独立 Python 探针逐条对过）：六个字符串目标和上版基本没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处，说明找引用的那套逻辑这版一个字没动；`)` 从 159 处变 160 处——多出来的那一条是新加的注解搜索结果类型自带的 `toString`，探针逐行对过。

注解搜索真包数对上普查：`Signature` 103 条（类 60 条、字段 8 条、方法 35 条）、`Deprecated` 1 条（方法）、`FastNative` 5 条（方法）、`Retention` 4 条（类）、`AnnotationDefault` 2 条（类）、`Target` 1 条（类），大写 `DEPRECATED` 和小写 `Deprecated` 搜出来一样多。点一条跳过去，那个类里真有这行、能抹黄。

真机上 `Nullable` 这类注解搜不到是正常的：打包时 R8 把它们去掉了，这个包里本来就没有，不是搜坏了。

方法签名搜索照旧对上普查：`toString` 560 条、`equals` 531 条、`hashCode` 488 条、`onCreate` 12 条、`get` 1490 条、`Bundle` 43 条、`int` 4201 条、`void` 5668 条、`String` 1343 条、`boolean` 2060 条、`float` 782 条、`long` 963 条。

字段搜索照旧对上普查：`Companion` 75 条、`INSTANCE` 504 条、`name` 103 条、`value` 322 条、`id` 5157 条、`mValue` 4 条、`TAG` 12 条、`String` 407 条、`int` 2887 条、`boolean` 660 条、`float` 529 条、`long` 759 条、`double` 26 条、`byte` 41 条、`short` 4 条、`char` 21 条。

引用查看和搜索都是纯只读，dex 文件一个字没动。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.58.apk`：Android 9 及以上，约 3.5 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

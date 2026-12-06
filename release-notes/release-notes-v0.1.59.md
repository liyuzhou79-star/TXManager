# TX管理器 v0.1.59

## 改了什么

- **dex 查看页搜索框支持 `类名.成员名` 的写法了**：以前输 `onCreate` 是全局搜，12 个类里的同名方法全出来，想只看 MainActivity 里那个得一个个点开对。这版输 `MainActivity.onCreate`，只搜 MainActivity 里的方法，别的类里同名的方法不出来。字段也一样，输 `MainActivity.lastBackPressMs` 只搜那个类里的字段。点一行跳到那个类、展开、那行方法／字段抹黄，和以前一样。
- **类名可以只写短名，也可以写全名**：`MainActivity.onCreate`、`com.tuxunmanager.android.MainActivity.onCreate`、`android.MainActivity.onCreate` 都认，大小写也不敏感，`MAINACTIVITY.ONCREATE` 一样找得到。成员那部分照旧按名搜，也按签名搜——`MainActivity.Bundle` 能找到 onCreate，因为它的参数是 Bundle。
- **同名类在两个包里都有时，两边的结果都列出来**：比如 `SimpleArrayMap.equals`，两个 SimpleArrayMap 各有一条，都出来，不猜、不只取第一个。嵌套类两种写法都认：`Outer$Inner.方法` 或 `Inner.方法`；`Outer.Inner.方法` 认不出来（真名里是 `$` 不是 `.`），输了会搜不到。没点号的搜索照旧是全局搜，一个没变。

## 老实话

合成测试全过（解析：按最后一个点切分、没点号／点在开头／点在结尾都不算限定搜索；短名／全名／后缀都能认到类、子串认不到；歧义时两个类都出；签名命中、limit 截断、类不存在搜不到；内部类 `$` 写法认得到、点号写法认不到）。

真包回归（拿 v0.1.58 的包实测，独立 Python 探针逐条对过）：六个字符串目标和上版基本没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 160 处——这版没加新的结果类型，探针逐行对过。

限定搜索真包数对上普查：`MainActivity.onCreate` 方法 1 条、`MainActivity.on` 方法 3 条＋字段 1 条、`MainActivity.Bundle` 方法 1 条、`MainActivity.<init>` 方法 1 条、大写 `MAINACTIVITY.ONCREATE` 方法 1 条、全名 `com.tuxunmanager.android.MainActivity.onCreate` 方法 1 条、`SimpleArrayMap.equals` 方法 2 条（两个 SimpleArrayMap 各一条）、`SimpleArrayMap.toString` 方法 2 条、`SegmentFinder.Boundary` 方法 4 条、`MutatorMutex.mutate` 方法 1 条；`MainActivity.String`、`MainActivity.zzz`、`zzz.onCreate` 都是 0 条——类里本来就没有，不是搜坏了；`SegmentFinder.<init>` 也是 0 条，两个 SegmentFinder 都没声明 `<init>`。点一条跳过去，那个类里真有这行、能抹黄。

方法签名搜索、字段搜索、注解搜索照旧对上普查（新包的方法 `String`／`int` 各多几条，是新加的限定搜索函数自身签名里带这两个词，普查和 App 两边在新包上重算、对得上）。

引用查看和搜索都是纯只读，dex 文件一个字没动。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.59.apk`：Android 9 及以上，约 3.5 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

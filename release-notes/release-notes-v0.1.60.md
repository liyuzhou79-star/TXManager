# TX管理器 v0.1.60

## 改了什么

- **dex 查看页搜索框支持 `类名.注解名` 的写法了**：上版 `MainActivity.onCreate` 只框方法组和字段组，注解组是空的。这版输 `MainActivity.Signature`，只搜 MainActivity 里带 Signature 注解的成员，别的类里带同样注解的不出来。类注解、字段注解、方法注解都算，点一行跳过去、带注解的那行抹黄，和以前一样。
- **类名可以只写短名，也可以写全名**：`BackgroundElement.Signature`、`androidx.compose.foundation.BackgroundElement.Signature`、`foundation.BackgroundElement.Signature` 都认，大小写也不敏感，`BACKGROUNDELEMENT.SIGNATURE` 一样找得到。
- **同名类在两个包里都有时，两边的结果都列出来**：比如 `Api33Impl.Signature`，两个叫 Api33Impl 的类各有一条，都出来，不猜、不只取第一个。嵌套类两种写法都认：`Outer$Inner.方法` 或 `Inner.方法`；`Outer.Inner.方法` 认不出来（真名里是 `$` 不是 `.`），输了会搜不到。没点号的注解搜索、限定方法／字段搜索照旧能用，一个没变。

## 老实话

合成测试全过（类注解／字段注解／方法注解／参数注解四处命中；短名／全名／后缀都能认到类、子串认不到；歧义时两个类都出；大小写不敏感、limit 截断、类不存在搜不到；内部类 `$` 写法认得到、点号写法认不到；成员名不算命中——`Foo.run` 搜不到，因为 run 是方法名、不是注解类型）。

真包回归（拿 v0.1.59 的包实测，独立 Python 探针逐条对过）：六个字符串目标和上版基本没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 160 处——这版没加新的结果类型，探针逐行对过。

限定注解搜索真包数对上普查：`BackgroundElement.Signature` 1 条（类上的注解）、`ActivityResult.Signature` 1 条（字段 CREATOR 上的注解）、`HandwritingGestureApi34.Signature` 12 条（都是方法上的注解）、`Keep.Retention` 1 条、`Keep.Target` 1 条（都是 Keep 这个类自己身上的注解）、`Api33Impl.Signature` 2 条（两个叫 Api33Impl 的类各一条）、`OnBackPressedDispatcher$Api33Impl.Signature` 1 条、`AndroidComposeView.Deprecated` 1 条（方法上的 kotlin.Deprecated）、`AndroidComposeView.Signature` 3 条；`MainActivity.Signature`、`MainActivity.Deprecated` 都是 0 条——MainActivity 这个类本身就没有注解，不是搜坏了；`BackgroundElement.Deprecated`、`BackgroundElement.zzz`、`zzz.Signature`、`Foo.Signature` 也都是 0 条。点一条跳过去，那个类里真有这行注解、能抹黄。

方法签名搜索、字段搜索、注解搜索照旧对上普查（新包的方法 `String`／`int` 各多几条，是新加的限定注解搜索函数自身签名里带这两个词，普查和 App 两边在新包上重算、对得上）。

引用查看和搜索都是纯只读，dex 文件一个字没动。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.60.apk`：Android 9 及以上，约 3.5 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

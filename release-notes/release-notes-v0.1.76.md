# TX管理器 v0.1.76

## 改了什么

- **搜注解也能按注解里的值搜了**：以前 dex 查看页搜注解只能搜注解名，输 `Signature`、`Deprecated` 这种才找得到。这版输注解成员值里的词也能找到——输 `Function1` 能找到成员值里带 `Function1` 的注解（17 条，全是方法上的 @Signature），输 `String` 能找到值里带 `String` 的（6 条），输 `Landroidx/compose` 能找到值里带这个包名的（80 条）。字符串、数字、布尔、类型、数组、嵌套注解里的值都算；点一行跳过去、带注解的那行抹黄，和以前搜注解名一个样子。
- **限定搜索也一样**：搜 `类名.注解名` 现在也能按值框——输 `HandwritingGestureApi34.String`，只搜那个类里值带 `String` 的注解（6 条），别的类里值带 `String` 的不出来；输 `HandwritingGestureApi34.Function1` 是 12 条，那个类里 12 条 @Signature 全中。

## 老实话

这件是 v0.1.58／59／60 设计卡「不做」里都明写的那件（「按注解成员值搜」），v0.1.61–75 没有任何一版做过，是真没做过的旧账，不是旧尾巴。成员名本身还是不算——`value` 是 @Signature 的成员名，搜 `value` 是 0 条；`message` 是 @Deprecated 的成员名，搜 `message` 也是 0 条；嵌套注解里的成员名也不算。`level` 是 1 条，但那不是成员名命中的，是值里 `DeprecationLevel->WARNING` 这个枚举值本身带 level。数组只算前 8 个——第 9 个起的元素页面上看不到，搜也搜不到，和显示一个口径。

真包回归（拿 v0.1.75 的包和新包两遍实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处、`Landroidx/activity/result/ActivityResult;` 1 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 164——这版没新加 data class，多的一个都没有。

注解搜索真包数（独立 Python 普查 census76.py，类型名或成员值命中）：`Signature` 103、`Deprecated` 2（多出来那条是类 `kotlin.Deprecated` 自己身上的 @AnnotationDefault，值就是一整个嵌套的 @Deprecated 默认值）、`Target` 2（多出来那条是 ScrollCapture 方法的 @Signature，值里有 `ScrollCaptureTarget`）、`FastNative` 5、`Retention` 4、`AnnotationDefault` 2、`Nullable` 0；只靠值命中的：`Function1` 17、`Landroidx/compose` 80、`String` 6、`Compose` 80、`WARNING` 1、`RUNTIME` 8、`ReplaceWith` 1、`ElementType` 1、`CLASS` 1、`0x2` 1、`ModifierNodeElement` 57、`CoroutineContext` 1、`kotlin` 27；成员名不算：`value` 0、`message` 0、`d1` 0。限定注解搜索：`HandwritingGestureApi34.String` 6、`HandwritingGestureApi34.Function1` 12、`AndroidComposeView.String` 0、`MainActivity.Signature` 0、`BackgroundElement.Signature` 1、`Api33Impl.Signature` 2。

方法签名搜索、字段搜索、注解类型名搜索、限定方法／字段搜索照旧对上普查——Kotlin 和 Python 两边在新包上重算完全一致；和上版比，数有小动，全是新代码自己的引用：方法 boolean 2120→2122（多 2 个：decodeEncodedValue／decodeEncodedAnnotation 各多了一个 stripNames 布尔参数），其余 void 5766、get 1524、int 4303、String 1398、float 784、long 966、toString 565、equals 536、hashCode 493、onCreate 12、Bundle 43 一个没变；字段 value 338→339（多 1 个：DexAnnotation 新加的 values 字段，名字里带 value），其余 id 5326、String 452、Companion 75、INSTANCE 504、name 107、mValue 4、TAG 12、int 2976、boolean 693、float 531、long 760、double 26、byte 45、short 4、char 21 一个没变；注解普查和上版逐字节相同，限定搜索每条查询的数不变（只挪了方法／字段序号，整体平移）。dex 池子总数：字符串 18861→18862（净多 1 个：新加 "decodeAnnotationMemberValues"、"0.1.76"、": 0.1.76" 和新 R8 标记，减掉 "0.1.75"、": 0.1.75" 和旧 R8 标记）、类型 3974 不变、签名 4464→4465（净多 1 个：新加 (ByteCursor, boolean)→String 和 (ByteCursor)→ArrayList 两个签名，减掉旧 (ByteCursor)→String）、字段 12046→12047（多 1 个：就是 DexAnnotation 新加的 values 字段）、方法 16370→16371（净多 1 个：新加 decodeAnnotationMemberValues、两个解码函数的布尔参数版和 DexAnnotation 三参构造，减掉旧的两个一参解码函数和两参构造）、类 3279 不变；找引用的逻辑一个字没动。

## 真机验什么

- dex 查看页搜 `Function1`，出来 17 条，全是方法上的 @Signature，点一条跳过去、方法行抹黄，点方法行进 smali 能看到那条注解。
- 搜 `value`，0 条；搜 `message`，0 条——成员名不算命中。
- 搜 `HandwritingGestureApi34.String`，出来 6 条，全是那个类里的方法；搜 `MainActivity.Signature`，0 条——MainActivity 这个类本身就没有注解，是正常的。
- 搜 `Signature`、`Deprecated` 照旧能用，`Deprecated` 现在是 2 条（多出来那条是嵌套值命中的）。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、调换 intent-filter 里孩子的顺序、调换组件下面 meta-data 的顺序、调换同一个组件里多个 intent-filter 的顺序、调换 application 层和 manifest 层 meta-data 的顺序、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

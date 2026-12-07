# TX管理器 v0.1.78

## 改了什么

- **meta-data 的名字能单条改了**：清单页里 meta-data 那行一直是「名字 = 值」一行，点哪里都是改值。这版把名字和值拆成了两个点按目标——点名字进改名页，只改名字、值不动；点「= 值」那半还是进原来的改值页。长名字、长值照旧自然换行，排版一个字没变；多选时整行还是点一下就选中，不受影响。
- **改名页和批量改名字记的是一回事**：保存前自动备份原文件，右上角「恢复原文件」一次全撤销；改动记录里记 `pool:<池下标>`、「meta-data 名字」，和 v0.1.77 批量改名字记的 meta 名字那支同一个口径，重新打包时清单里照样看得到。
- **重名拦得住**：改到同父列表里已有的名字，保存按钮直接置灰、下面红字写「这个名字已经有了，换一个」，文件一个字不动。

## 老实话

这件是 v0.1.77「不做」原话里那件（「meta-data 名字单条 UI 入口（写回路子已立，入口以后再说）」），写回路子 v0.1.77 已经立好、单测已过，这版只加了 UI 入口。三层都有：组件下面那几条能改，application 层和 manifest 层那几条也能改；值是资源引用的那条（FileProvider 的 `android.support.FILE_PROVIDER_PATHS`），值改不了，但名字能改。

没做的：data 孩子整组属性批量改（`<data>` 没有 `android:name`，7 个属性要整组重写，是另一件）；文本编辑器语法高亮（仍等他发 MT 代码文件截图）；池子删字符串（明确不做）。

真包回归（拿 v0.1.77 的包和新包两遍实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处、`Landroidx/activity/result/ActivityResult;` 1 处，说明找引用的那套逻辑这版一个字没动；`)` 从 164 涨到 165——这版新加一个 data class（`ManifestMetaDataNameEditTarget`，改名页的目标），它的 toString 里带一个 `)`，逐行对出来、不是 bug。

注解搜索真包数（独立 Python 普查 census76.py，类型名或成员值命中）和上版逐字节相同：`Signature` 103、`Deprecated` 2、`Target` 2、`FastNative` 5、`Retention` 4、`AnnotationDefault` 2、`Nullable` 0；只靠值命中的：`Function1` 17、`Landroidx/compose` 80、`String` 6、`Compose` 80、`WARNING` 1、`RUNTIME` 8、`ReplaceWith` 1、`ElementType` 1、`CLASS` 1、`0x2` 1、`ModifierNodeElement` 57、`CoroutineContext` 1、`kotlin` 27；成员名不算：`value` 0、`message` 0、`d1` 0。限定注解搜索：`HandwritingGestureApi34.String` 6、`HandwritingGestureApi34.Function1` 12、`AndroidComposeView.String` 0、`MainActivity.Signature` 0、`BackgroundElement.Signature` 1、`Api33Impl.Signature` 2。

方法签名搜索、字段搜索、限定方法／字段搜索照旧对上普查——Kotlin 和 Python 两边在新包上重算完全一致；和上版比，数有小动，全是新代码自己的引用：方法普查里 `toString`／`equals`／`hashCode` 各涨 1（新 data class `ManifestMetaDataNameEditTarget` 自带的三个方法）、`get` 涨 11（新页和新目标的属性 getter）、返回类型 `int` 涨 13、`void` 涨 19、`String` 涨 18、`boolean` 涨 6（新页的保存／校验／对话框回调和新行里多出来的组合方法）；字段普查里 `INSTANCE` 涨 1、`name` 涨 4、`id` 涨 31、类型 `String` 涨 17、`int` 涨 20、`boolean` 涨 3（新 data class 的 5 个字段、新页记的状态字段、行里多出来的组合 lambda 字段）；限定搜索 77 行、限定注解搜索 24 行，行数和上版一样、只动了池子下标（池子长了，下标跟着挪）。dex 池子总数：字符串 18923（上版 18886，涨 37）、类型 3987（涨 12）、方法原型 4482（涨 15）、字段 12184（涨 98）、方法 16424（涨 45）、类 3292（涨 12）——新页一个文件加新 data class 一个，Compose 的 lambda 类和方法跟着长出来；找引用的逻辑一个字没动。

## 真机验什么

- 清单页展开 InitializationProvider，点一条 meta 的名字（比如 `androidx.lifecycle.ProcessLifecycleInitializer` 前半截），进改名页改个名字、保存，重进确认名字变了、值还是 `androidx.startup`、另外两条一个没动。
- 点同一条「= androidx.startup」那半，还是进改值页（改值那套没变）。
- 改到已有的同名（比如把一条改成另一条的名字），保存按钮是灰的、下面红字写「这个名字已经有了，换一个」，文件没变。
- 右上角「恢复原文件」，一次全撤销，名字全回来。
- 批量改名字照旧能用（选两条、点「批量改名字」、一次保存）。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、批量改 intent-filter 孩子名字、meta-data 名字、改 intent-filter／meta-data 的显示、调换 intent-filter 里孩子的顺序、调换组件下面 meta-data 的顺序、调换同一个组件里多个 intent-filter 的顺序、调换 application 层和 manifest 层 meta-data 的顺序、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

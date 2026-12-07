# TX管理器 v0.1.79

## 改了什么

- **intent-filter 里 data 那几条能批量改整组属性了**：`data` 没有名字、以前没法批量改。这版给 data 行也加了行首圆圈——点一下选中，再点取消；底栏多了一个「批量改 data」，选好几条 data 一起进去，一页里每条 data 七个属性（scheme／host／port／path／pathPrefix／pathPattern／mimeType）都能改，一次保存整组重写。空着的属性就是没有那个属性，不写不留。
- **一条不对整批不写**：有条属性空了、太长了、端口不是数字、或者改完撞上同 filter 里另一条已有的 data，整批一个字不动，红字写清楚是哪条、什么问题；互换两条 data 的写法也拦得住（两条会撞成一条，写一半就找不着另一条了，所以直接不让换）。
- **改完照旧能全撤销**：保存前自动备份原文件，右上角「恢复原文件」一次全撤销；改动记录里按 `intent-filter:<组件名>:<filter 序号>:data:<旧值>` 记、标「data」，和单条改 data 的口径一样，重新打包时清单里照样看得到。

## 老实话

这件是 v0.1.77 和 v0.1.78「不做」原话里那件（「data 整组属性的批量改是另一件，不在这版」），`data` 没有 `android:name`、改名那套指针改写用不上，这版是按单条改 data 的整组重写路子（v0.1.24 就立好的 `RewriteData`）一条一条重写的：写每条之前都按它在 filter 里的位置重新定位、重新算它是第几个 data，类型也按现读的来。

本 App 自己包里一个 `data` 元素都没有，所以真机验这功能得拿一个带 `data` 的包来改——比如一个带 intent-filter data 的应用；真包回归是用 aapt2 现编的带 3 个 data 的测试包跑的（3 条一次改、重读全对、恢复字节全等、重新打包后 apksigner 和 aapt2 全过、新值看得见）。

没做的：data 孩子批量增删（只改已有的 data，增删还是走 v0.1.24 单条那路）；文本编辑器语法高亮（仍等他发 MT 代码文件截图）；池子删字符串（明确不做）。

真包回归（拿 v0.1.78 的包和新包两遍实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处、`Landroidx/activity/result/ActivityResult;` 1 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 165——这版没加新 data class，批量改复用现有的 `ManifestBatchEdit` 加一个 `dataAttrs` 列表。

注解搜索真包数（独立 Python 普查 census76.py，类型名或成员值命中）和上版逐字节相同：`Signature` 103、`Deprecated` 2、`Target` 2、`FastNative` 5、`Retention` 4、`AnnotationDefault` 2、`Nullable` 0；只靠值命中的：`Function1` 17、`Landroidx/compose` 80、`String` 6、`Compose` 80、`WARNING` 1、`RUNTIME` 8、`ReplaceWith` 1、`ElementType` 1、`CLASS` 1、`0x2` 1、`ModifierNodeElement` 57、`CoroutineContext` 1、`kotlin` 27；成员名不算：`value` 0、`message` 0、`d1` 0。限定注解搜索：`HandwritingGestureApi34.String` 6、`HandwritingGestureApi34.Function1` 12、`AndroidComposeView.String` 0、`MainActivity.Signature` 0、`BackgroundElement.Signature` 1、`Api33Impl.Signature` 2。

方法签名搜索、字段搜索、限定方法／字段搜索照旧对上普查——Kotlin 和 Python 两边在新包上重算完全一致；和上版比，数有小动，全是新代码自己的引用：方法普查里 `get` 涨 4（批量页 7 个属性的取值）、返回类型 `int` 涨 6、`void` 涨 3、`String` 涨 5、`boolean` 涨 2（新行、新分支、新校验里多出来的组合方法），`toString`／`equals`／`hashCode` 一个没动（没加新 data class）；字段普查里 `id` 涨 1（新行里多出来的组合 lambda 字段），其余一个没动；限定搜索 77 行、限定注解搜索 24 行，行数和上版一样、只动了池子下标（池子长了，下标跟着挪）。dex 池子总数：字符串 18939（上版 18923，涨 16）、类型 3987（没变）、方法原型 4489（涨 7）、字段 12186（涨 2）、方法 16440（涨 16）、类 3292（没变）——新行、新分支、新校验加两个新字符串，Compose 的 lambda 方法跟着长出来；找引用的逻辑一个字没动。

## 真机验什么

- 拿一个带 `data` 的包（本 App 自己包里没有 `data`，拿别的包验）：清单页展开一个带 intent-filter data 的组件，data 行行首有圆圈，点一下选中、再点取消。
- 选两三条 data，点底栏「批量改 data」，一页里每条 7 个属性都能改，改完一次保存，重进确认都变了、没选的那条一个没动。
- 改一条让它撞上另一条已有的 data（比如两条改成一模一样），保存不写、红字提示，文件没变；两条互换也一样拦得住。
- 端口那格写个非数字，整批不写、红字提示。
- 右上角「恢复原文件」，一次全撤销，全回来。
- 批量改名字、批量改 meta-data、单条改 data 照旧能用。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、批量改 intent-filter 孩子名字、meta-data 名字、改 intent-filter／meta-data 的显示、调换 intent-filter 里孩子的顺序、调换组件下面 meta-data 的顺序、调换同一个组件里多个 intent-filter 的顺序、调换 application 层和 manifest 层 meta-data 的顺序、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

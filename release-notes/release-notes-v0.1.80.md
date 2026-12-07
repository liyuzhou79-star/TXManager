# TX管理器 v0.1.80

## 改了什么

- **data 能批量加了**：intent-filter 组头多了行首圆圈——点一下选中这个 filter，再点取消；底栏多了一个「批量加 data」，选好几个 filter 一起进去，7 个属性（scheme／host／port／path／pathPrefix／pathPattern／mimeType）一次填，一次保存给每个选中的 filter 各加一条新 data。没有 data 的 filter 也能选（以前 data 行选圈选的是已有的 data，没 data 的 filter 根本没有行可圈，所以加是组头选圈、不是复用 data 行的圈）。空着的属性就是没有那个属性，不写不留。
- **data 能批量删了**：data 行首的圆圈照旧选几条，底栏多了一个「批量删 data」，点后确认框先说要删几条，点了才删，一次删掉。删之前按 data 序号从大到小删，删一个不影响下一个的定位。
- **一条不对整批不写**：批量加时有条属性太长了、或者新 data 撞上那个 filter 里已有的 data，整批一个字不动，红字写清楚是哪个 filter、什么问题；两个 filter 各加同一组 data 不算撞（不同 filter 各有一条一样的 data 是合法的，只在同一个 filter 里比）。批量删时有条定位不到（比如选完文件变了），整批一个字不动、连备份都不留。
- **改完照旧能全撤销**：保存前自动备份原文件，右上角「恢复原文件」一次全撤销；改动记录里按单条增删的口径记——加是 `intent-filter:<组件名>:<filter 序号>:data:（无）`、删是 `intent-filter:<组件名>:<filter 序号>:data:<旧值>`，标「data」，重新打包时清单里照样看得到。

## 老实话

这件是 v0.1.79「不做」原话里那件（「data 孩子批量增删（只改已有的 data 孩子整组属性；批量加一个新 data、批量删 data 不在这版，增删还是走 v0.1.24 的单条入口）」），增删走 v0.1.24 单条入口那句旧口径作废，这版批量增删就是新入口。批量加调的是 v0.1.24 就立好的 `AddData`（新元素插 filter 结束块前面，7 个属性全按字符串写，port 也不例外）、批量删调的是同一版的 `Delete`，写回前都全验一遍、写每条之前都按它在 filter 里的位置重新定位。同一 filter 先后两次加 data 会共用 `…:data:（无）` 这个记录 key，清单里只留一条——这是 v0.1.11 的合并规矩、单条加两次也一样，文件本身两次加的东西都在，重新打包不受影响。

本 App 自己包里一个 `data` 元素都没有，但 5 个 intent-filter 全是空 filter，正好是批量加的靶子；批量删还是用 aapt2 现编的带 3 个 data 的测试包跑的（删两条留一条、重读全对、恢复字节全等、重新打包后 apksigner 和 aapt2 全过）。

没做的：文本编辑器语法高亮（仍等他发 MT 代码文件截图）；池子删字符串（明确不做）。

真包回归（拿 v0.1.79 的包和新包两遍实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处、`Landroidx/activity/result/ActivityResult;` 1 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 165——这版没加新 data class，批量增删复用现有的 `ManifestFilterTarget` 和 `ManifestBatchEdit`。

注解搜索真包数（独立 Python 普查 census76.py，类型名或成员值命中）和上版逐字节相同：`Signature` 103、`Deprecated` 2、`Target` 2、`FastNative` 5、`Retention` 4、`AnnotationDefault` 2、`Nullable` 0；只靠值命中的：`Function1` 17、`Landroidx/compose` 80、`String` 6、`Compose` 80、`WARNING` 1、`RUNTIME` 8、`ReplaceWith` 1、`ElementType` 1、`CLASS` 1、`0x2` 1、`ModifierNodeElement` 57、`CoroutineContext` 1、`kotlin` 27；成员名不算：`value` 0、`message` 0、`d1` 0。限定注解搜索：`HandwritingGestureApi34.String` 6、`HandwritingGestureApi34.Function1` 12、`AndroidComposeView.String` 0、`MainActivity.Signature` 0、`BackgroundElement.Signature` 1、`Api33Impl.Signature` 2。

方法签名搜索、字段搜索、限定方法／字段搜索照旧对上普查——Kotlin 和 Python 两边在新包上重算完全一致；和上版比，数有小动，全是新代码自己的引用：方法普查里 `get` 涨 27（批量加页 7 个属性和 filter 目标列表的取值）、返回类型 `int` 涨 16、`void` 涨 19、`String` 涨 17、`boolean` 涨 3、`long` 涨 1，`toString`／`equals`／`hashCode` 一个没动（没加新 data class）；字段普查里 `id` 涨 32（新页、新按钮、新确认框里多出来的组合 lambda 字段）、类型 `int` 涨 13、`boolean` 涨 1，其余一个没动；限定搜索 77 行、限定注解搜索 24 行，行数和上版一样、只动了池子下标（池子长了，下标跟着挪）。dex 池子总数：字符串 18989（上版 18939，涨 50）、类型 3999（上版 3987，涨 12）、方法原型 4508（上版 4489，涨 19）、字段 12264（上版 12186，涨 78）、方法 16521（上版 16440，涨 81）、类 3304（上版 3292，涨 12）——三个新函数、新批量加页、组头选圈和两个新底栏按钮加三个新字符串，Compose 的 lambda 类／方法跟着长出来；找引用的逻辑一个字没动。

## 真机验什么

- 本 App 自己的包就能验批量加：清单页展开 MainActivity 的 filter，组头行首有圆圈，点一下选中、再点取消；再选 ProfileInstallReceiver 的一个 filter，点底栏「批量加 data」，7 个属性填一组（比如 scheme=https、host=example.com），一次保存，重进确认两个 filter 里都有新 data。
- 其中一个 filter 里已经有同样的一组，点保存整批不保存、那行下面红字指出是哪个 filter。
- 拿一个带 `data` 的包验批量删（本 App 自己包里没有 `data`，拿别的包验）：data 行行首有圆圈，选两条点底栏「批量删 data」，确认框里显示要删的条数，点了删完、重进确认剩下的那条是对的。
- 右上角「恢复原文件」，一次全撤销，全回来。
- 批量改 data、批量改名字、单条改 data 照旧能用。

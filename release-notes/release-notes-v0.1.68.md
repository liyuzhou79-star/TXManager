# TX管理器 v0.1.68

## 改了什么

- **同一个组件里多个 intent-filter 的顺序现在能调了**：清单页点开一个组件的详情块，每个 intent-filter 组头旁多了「上移」「下移」两个蓝字按钮，点一下这个 filter 就往上／往下挪一位。移到最顶上那个 filter 的「上移」是灰的、点不了，移到最底下那个 filter 的「下移」也是灰的，只有一个 filter 的组件两个都是灰的。
- **改完直接写回 Manifest**：不用进编辑页、不用确认框，点一下就保存；改之前自动备份原文件，右上角「恢复原文件」能一键撤销；改动会记进重新打包的改动清单里，重新打包安装后 aapt2 看到的就是调完后的顺序。

## 老实话

这版是把 v0.1.66／v0.1.67 那两版「不做」里留的尾巴收掉——一个组件里多个 filter 之间一直换不了位，现在能换了。换位是把相邻两个 filter 的字节整段对调，文件大小一个字不变、字符串池一个字不动；两个 filter 中间要是夹着别的元素（比如一条 meta-data），中间那段原样不动、只换两块的位置。顺序按组件下面 filter 的先后算——这版只做组件内多个 filter 之间换位，application 层和 manifest 层的 meta-data 顺序还是以后一版的事。

真包回归（拿 v0.1.67 的包实测，独立 Python 探针逐条对过）：六个字符串目标和上版基本没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 160 处——这版没加新的结果类型，探针逐行对过。

方法签名搜索、字段搜索、注解搜索、限定方法／字段／注解搜索照旧对上普查——Kotlin 和 Python 两边在新包上重算完全一致；和上版比数有小动：方法 get 1508→1506、int 4232→4236、void 5698→5703、String 1370→1367、boolean 2080→2082，字段 id 5208→5220、String 421→425、int 2908→2910、boolean 664→665——都是新回调穿过清单页时编译器把合成 lambda 的编号重排了一遍（新添的 onMoveFilter 协程 lambda 和它抓的那几个字段是真的新增），找引用的逻辑一个字没动；注解普查和上版逐字节相同。拿自己包实测：ProfileInstallReceiver 下面把第 1 个 filter 下移一位，重读确认 SKIP_FILE 跑到了 INSTALL_PROFILE 前面，再上移回来、文件和原来逐字节一样；改完跑一遍重新打包，apksigner 验过、aapt2 dump 出来的就是调完后的顺序。

dex 字符串池里 `editManifestMoveFilter` 在，说明新接线进了包。

引用查看和搜索都是纯只读，dex 文件一个字没动。

## 真机验什么

- 打开一个 APK 的清单，点 ProfileInstallReceiver 行尾的箭头展开详情块，它下面有 4 个 intent-filter。
- 点第 1 个 filter 组头旁的「下移」，SKIP_FILE 跑到 INSTALL_PROFILE 前面；再点「上移」，它又回去了。
- 移到最顶上的那个 filter，「上移」是灰的、点不了；移到最底下的那个 filter，「下移」是灰的、点不了。
- MainActivity 下面只有一个 filter，那组的两个按钮都是灰的。
- 右上角「恢复原文件」能把顺序恢复成原来的样子；重新打包安装后，用 aapt2 看新包的清单，顺序就是调完后的样子。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、调换 intent-filter 里孩子的顺序、调换组件下面 meta-data 的顺序、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

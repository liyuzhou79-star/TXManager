# TX管理器 v0.1.66

## 改了什么

- **intent-filter 里孩子的顺序现在能调了**：清单页点开一个组件的详情块，每个 action／category／data 行尾多了「上移」「下移」两个蓝字按钮，点一下这行就往上／往下挪一位。移到最顶上那行的「上移」是灰的、点不了，移到最底下那行的「下移」也是灰的，只有一个孩子的 filter 两个都是灰的。
- **改完直接写回 Manifest**：不用进编辑页、不用确认框，点一下就保存；改之前自动备份原文件，右上角「恢复原文件」能一键撤销；改动会记进重新打包的改动清单里，重新打包安装后 aapt2 看到的就是调完后的顺序。

## 老实话

这版是把 v0.1.24／v0.1.25／v0.1.26 那几版「不做」里留的尾巴收掉——filter 里孩子的顺序一直动不了，现在能动了。换位是把相邻两个孩子的字节整段对调，文件大小一个字不变、字符串池一个字不动，所以比那几版的增删更轻；顺序按 filter 里全部孩子的先后算、不分 action／category／data——MainActivity 的 filter 里只有 1 个 action 和 1 个 category，按 kind 分组移就谁也移不动了。

真包回归（拿 v0.1.65 的包实测，独立 Python 探针逐条对过）：六个字符串目标和上版基本没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 160 处——这版没加新的结果类型，探针逐行对过。

方法签名搜索、字段搜索、注解搜索、限定方法／字段／注解搜索照旧对上普查，数和上版的包完全相同（这版只加了两个顶层函数、不加 data class、不改签名）。拿自己包实测：MainActivity 的 filter 里把 category 上移一位，重读确认 category 跑到 action 前面，再下移回来、文件和原来逐字节一样；改完跑一遍重新打包，apksigner 验过、aapt2 dump 出来的就是调完后的顺序。

dex 字符串池里 `editManifestMoveFilterChild` 在，说明新接线进了包（四条新资源名 `manifest_filter_move_up`／`manifest_filter_move_down`／`manifest_filter_moved`／`manifest_filter_position` 不在 dex 字符串池里——代码里只引用它们的 int id，值在 resources.arsc 里，那四条在 aapt2 dump resources 里查）。

引用查看和搜索都是纯只读，dex 文件一个字没动。

## 真机验什么

- 打开一个 APK 的清单，点 MainActivity 行尾的箭头展开详情块，它的 intent-filter 里有 action MAIN 和 category LAUNCHER 两行。
- 点 category 那行的「上移」，category 跑到 action 前面；再点「下移」，它又回去了。
- 移到最顶上的那行，「上移」是灰的、点不了；移到最底下的那行，「下移」是灰的、点不了。
- ProfileInstallReceiver 的 filter 里只有一个 action，那行的两个按钮都是灰的。
- 右上角「恢复原文件」能把顺序恢复成原来的样子；重新打包安装后，用 aapt2 看新包的清单，顺序就是调完后的样子。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.66.apk`：Android 9 及以上，约 3.5 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

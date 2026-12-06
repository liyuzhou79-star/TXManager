# TX管理器 v0.1.69

## 改了什么

- **application 层和 manifest 层的 meta-data 顺序现在能调了**：清单页点开一个 APK，「基本信息」下面 application 层和 manifest 层那两组，每条行尾多了「上移」「下移」两个蓝字按钮，点一下这条就往上／往下挪一位。移到最顶上那条的「上移」是灰的、点不了，移到最底下那条的「下移」也是灰的，只有一条 meta-data 的层两个都是灰的。
- **改完直接写回 Manifest**：不用进编辑页、不用确认框，点一下就保存；改之前自动备份原文件，右上角「恢复原文件」能一键撤销；改动会记进重新打包的改动清单里，重新打包安装后 aapt2 看到的就是调完后的顺序。
- **顺手修了一个小毛病**：以前点顶层 meta-data 的「上移」／「下移」，改动清单里那条的归属会写成 `metaData:null:名字`（顶层没有组件名）；现在按层记，写成 `metaData:application:名字`／`metaData:manifest:名字`，组件层那条还是原来的写法，一个字没变。

## 老实话

这版是把 v0.1.66／v0.1.67／v0.1.68 那几版「不做」里留的最后一件收掉——顶层两块 meta-data 的顺序一直换不了位，现在能换了。换位是把相邻两条的字节整段对调，文件大小一个字不变、字符串池一个字不动；两条中间要是夹着别的元素（比如一个组件、一个 uses-sdk），中间那段原样不动、只换两块的位置。顺序按那一层里 meta-data 的先后算。值是资源引用的那条（比如 `@0x…`）点不进去改值，但调顺序照样能点——换位只看块的位置，不看值能不能改。

这版没写新的换位逻辑：`moveManifestMetaData` 在 v0.1.67 写的时候就把 application、manifest、组件三层都接上了，顶层这两支一直能走，只是从来没人调过、也没测过。这版是把清单页上那两组接上按钮，再把三层的换位都测了一遍（合成清单、同名不串层、topmeta.apk 真包、重新打包端到端）。

真包回归（拿 v0.1.69 的包实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 160 处——这版没加新的结果类型，探针逐行对过。

方法签名搜索、字段搜索、注解搜索、限定方法／字段／注解搜索照旧对上普查——Kotlin 和 Python 两边在新包上重算完全一致；和上版比数有小动：方法 get 1506 不动、int 4236→4237、void 5703→5704、String 1367 不动、boolean 2082→2084，字段 id 5220→5224、String 425→426、int 2910→2914、boolean 665→667、name 103 不动——都是新回调穿过清单页时编译器把合成 lambda 的编号重排了一遍（新添的顶层 onMoveMetaData 回调 lambda 和它抓的那几个字段是真的新增；method_ids 总数 16183→16186、field_ids 11718→11735），找引用的逻辑一个字没动；注解普查和上版逐字节相同，限定搜索每条查询的数不变（只挪了池子下标）。

拿 topmeta.apk 实测：application 层把第 1 条（APP_STR）下移一位，APP_INT 跑到了前面；manifest 层把第 1 条（MANIFEST_STR）下移一位，MANIFEST_INT 跑到了前面；再移回来、文件和原来逐字节一样；改完跑一遍重新打包，apksigner 验过、aapt2 dump 出来的就是调完后的顺序。

dex 字符串池里 `editManifestMoveMetaData` 在，说明换位的接线进了包。

引用查看和搜索都是纯只读，dex 文件一个字没动。

## 真机验什么

- 本 App 自己的包 application 层和 manifest 层都是 0 条，真机上没有现成的顶层 meta-data 可点——真机只验清单页这两组照常显示「没有 meta-data」、点别的行不闪退；顺序调换在 topmeta.apk 上本地验过（aapt2 看到新顺序、移回字节全等、重新打包端到端 apksigner 过）。
- 找一个 application 层有 meta-data 的 APK（比如带推送的 App）打开清单，点一条的「下移」，它跑到下一条后面；再点「上移」，它又回去了；移到顶的那条「上移」是灰的点不了。
- 右上角「恢复原文件」能把顺序恢复成原来的样子；重新打包安装后，用 aapt2 看新包的清单，顺序就是调完后的样子。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、调换 intent-filter 里孩子的顺序、调换组件下面 meta-data 的顺序、调换同一个组件里多个 intent-filter 的顺序、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

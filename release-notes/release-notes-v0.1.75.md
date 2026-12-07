# TX管理器 v0.1.75

## 改了什么

- **基本信息也能批量改了**：以前清单页「基本信息」下面包名、版本名、应用名这几行字符串只能一条一条点进去改。这版每行行首多了个小圆圈，选上几条、点底栏「批量编辑」，一次改完、一次保存全写回去；其中一条新值留空、或者写得太长，整批一个字都不保存，那行下面红字指出是哪条、哪里不对。应用名是资源引用（写着 @0x… 的那行）还是改不了、没有圆圈，和单条改一个口径。
- **改动记录和单条改是一套**：批量改完的每一行，在重新打包的改动清单里都和单条改记成同一个 key（`pool:<池子编号>`），右上角「恢复原文件」一次全撤销。

## 老实话

这件是 v0.1.72 设计卡「不做」里明写的那件（「权限行以外的清单行：基本信息字符串行、intent-filter、meta-data 名字本身不在批量范围」），批量改系列 v0.1.70→71→72 一路按队列排下来，meta-data 值、数字属性、组件名、权限名都盖到了，只剩基本信息字符串行没做过，不是旧尾巴；这版把它做完了。写回还是 saveManifestBatch 那套老路子：按池子下标定位（前面一条改了名，后面那条不会串到改过的那条上）、共用一个池子的两条新值不一样就整批拦下、写完重读验证，备份还是第一次改之前那份，恢复一次全撤销。intent-filter 和 meta-data 名字本身还是不在批量范围，这版没动。

真包回归（拿 v0.1.74 的包和新包两遍实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处、`Landroidx/activity/result/ActivityResult;` 1 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 164——这版没新加 data class，多的一个都没有。

方法签名搜索、字段搜索、注解搜索、限定方法／字段／注解搜索照旧对上普查——Kotlin 和 Python 两边在新包上重算完全一致；和上版比，数有小动，全是新代码自己的引用：方法 void 5765→5766（多 1 个：批量栏新接的选圈回调 lambda 的 invoke，返回 Unit），其余 get 1524、int 4303、String 1398、boolean 2120、float 784、long 966、toString 565、equals 536、hashCode 493、onCreate 12、Bundle 43 一个没变；字段 id 5322→5326（多 4 个：新字段里类型是 app 自身类的多了 4 个——基本信息行的选圈回调、ManifestBasicRowData 捕获这些）、String 451→452（多 1 个：基本信息行新加的 stringField 字段），其余 Companion 75、INSTANCE 504、name 107、value 338、mValue 4、TAG 12、int 2976、boolean 693、float 531、long 760、double 26、byte 45、short 4、char 21 一个没变；注解普查和上版逐字节相同，限定搜索每条查询的数不变（只挪了方法／字段序号，整体平移）。dex 池子总数：字符串 18857→18861（多 4 个新字面量——"0.1.75"、": 0.1.75"、"basicString"、"stringField"）、类型 3974 不变、签名 4463→4464（多 1 个：新加的 manifestBasicStringBatchItems 函数自己的签名）、字段 12036→12046（多 10 个：新字段＋新合成 lambda 的捕获字段）、方法 16369→16370（多 1 个：就是 manifestBasicStringBatchItems 自己）、类 3279 不变；找引用的逻辑一个字没动。

## 真机验什么

- 清单页「基本信息」里选包名＋版本名，点批量编辑，改完一次保存，重进确认值都变了；应用名那行是 @0x… 引用，没有圆圈、点不进去，照旧。
- 其中一条新值留空点保存，整批不保存、那行下面红字指出是哪条；右上角「恢复原文件」一次全撤销。
- 批量改完去重新打包，apksigner 能验过，新包里的包名和版本名就是改过的那些。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、调换 intent-filter 里孩子的顺序、调换组件下面 meta-data 的顺序、调换同一个组件里多个 intent-filter 的顺序、调换 application 层和 manifest 层 meta-data 的顺序、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

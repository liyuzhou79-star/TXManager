# TX管理器 v0.1.77

## 改了什么

- **intent-filter 孩子名字、meta-data 名字也能批量改了**：清单页里行首的圆圈又多了两种——meta-data 行（三层都有，只要名字是池子里的字符串就有圈，值是资源引用的那条也能改名字）和 intent-filter 里 action／category 行（data 行没有名字，本来就没有圈）。选好几条，底栏上除了原来的「批量改」又多了一个「批量改名字」，一次保存全改完；改之前自动备份原文件，右上角「恢复原文件」一次全撤销。
- **规矩和批量改值那套一样**：一条不对整批一个字不写，那行下面红字指出是哪条；新值留空不让保存；同一个 filter 同 kind 里、或同一个 meta 父列表里，两条新值填成同一个不让保存（这个名字已经有了，换一个）；新值撞上同范围里没被这批改掉的现有名字也不让保存；换位那笔账（A→B、B→C）一批里直接拦，要分两批改。两条改前就是同名、共用一个池子位置的（比如三条都叫 `com.example.SHARED`），填同一个新值可以一起改，各自的指针都改过去。
- **改动记录和单条同一个口径**：meta-data 名字记 `pool:<池下标>`、「meta-data 名字」；intent-filter 孩子记 `intentFilter:<组件名>:<filter序号>:<kind>:<旧值>`，和单条改名记的一样。

## 老实话

这件是 v0.1.72「不做」原话里最后一块没盖到的清单可改行（「权限行以外的清单行：基本信息字符串行、intent-filter、meta-data 名字本身不在批量范围」），v0.1.75「不做」又写了一遍，v0.1.61–76 没有任何一版做过，是真没做过的旧账。基本信息字符串行已在 v0.1.75 做完，这版是批量改系列最后一块。

没做的：data 孩子没有 `android:name`，改它等于重写整组属性，是另一件功能，不在这版；meta-data 名字没有单条改的页面——批量页就是改名字的入口，一行上名字和值分不开点。

真包回归（拿 v0.1.76 的包和新包两遍实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处、`Landroidx/activity/result/ActivityResult;` 1 处，说明找引用的那套逻辑这版一个字没动；`)` 还是 164——这版没新加 data class，多的一个都没有。

注解搜索真包数（独立 Python 普查 census76.py，类型名或成员值命中）和上版逐字节相同：`Signature` 103、`Deprecated` 2、`Target` 2、`FastNative` 5、`Retention` 4、`AnnotationDefault` 2、`Nullable` 0；只靠值命中的：`Function1` 17、`Landroidx/compose` 80、`String` 6、`Compose` 80、`WARNING` 1、`RUNTIME` 8、`ReplaceWith` 1、`ElementType` 1、`CLASS` 1、`0x2` 1、`ModifierNodeElement` 57、`CoroutineContext` 1、`kotlin` 27；成员名不算：`value` 0、`message` 0、`d1` 0。限定注解搜索：`HandwritingGestureApi34.String` 6、`HandwritingGestureApi34.Function1` 12、`AndroidComposeView.String` 0、`MainActivity.Signature` 0、`BackgroundElement.Signature` 1、`Api33Impl.Signature` 2。

方法签名搜索、字段搜索、限定方法／字段搜索照旧对上普查——Kotlin 和 Python 两边在新包上重算完全一致；和上版比，数有小动，全是新代码自己的引用：方法 String 1398→1399（多 1 个：新加的 manifestBatchNameScope 返回 String）、long 966→965（少 1 个：ManifestFilterChild 的 getNameDataPos 被 R8 内联删了，返回 Long 的那个没了），其余 void 5766、get 1524、int 4303、boolean 2122、float 784、toString 565、equals 536、hashCode 493、onCreate 12、Bundle 43 一个没变；字段 name 107→110（多 3 个：ManifestBatchKind.NAME、ManifestMetaData.namePoolIndex、nameDataPos）、value 339→340（多 1 个：BatchValueError.DUPLICATE，类型 BatchValueError 名字里带 value）、long 760→761（多 1 个：nameDataPos，类型 Long）、String 452→456（多 4 个：ManifestBatchEdit 新加的 groupType／childKind／recordLabel 三个 String 字段，剩下一个是 Compose 合成 lambda 类里多出来的 String 捕获字段）、int 2976→2978（多 2 个：ManifestBatchEdit.filterIndex、ManifestMetaData.namePoolIndex）、boolean 693→696（多 3 个：全是 Compose 合成 lambda 类重排多出来的布尔捕获字段）、id 5326→5335（多 9 个：两个新枚举值 DUPLICATE／NAME 的类型都带 android，其余是 Compose 合成 lambda 类重排、捕获字段换了位置），其余 Companion 75、INSTANCE 504、mValue 4、TAG 12、float 531、double 26、byte 45、short 4、char 21 一个没变；限定搜索每条查询的数不变（只挪了方法／字段序号，整体平移）。dex 池子总数：字符串 18862→18886（净多 24 个：新串 97 个、旧串 73 个——新串里有名字的 30 个：「 0.1.77」「: 0.1.77」、NAME、childKind、filterChild、manifestBatchNameScope、manifestFilterChildBatchItems、manifestMetaDataNameBatchItems、stMetaDataList、两个新构造的 toString 片段「, childKind=」「, recordLabel=」、三条新报错文案、新 R8 标记，剩下 67 个是合成 lambda 类名和 shorty 串；旧串里没了「 0.1.76」「: 0.1.76」、getNameDataPos、getNamePoolIndex、旧 R8 标记和 64 个旧合成串）、类型 3974→3975（净多 1 个：全是 Compose 合成 lambda 类重排，新类 38 个、旧类 37 个）、签名 4465→4467（净多 2 个：新签名 24 个、旧签名 22 个——新加的有名字的是 manifestBatchNameScope 的 (ManifestBatchEdit)→String、两个新构造的签名和两个新 builder 的签名，其余是清单页传参变了带来的 Compose 签名换位）、字段 12047→12086（多 39 个：有名字的 8 个——BatchValueError.DUPLICATE、ManifestBatchKind.NAME、ManifestMetaData.namePoolIndex／nameDataPos、ManifestBatchEdit.groupType／filterIndex／childKind／recordLabel，其余 31 个是 Compose 合成 lambda 类和嵌套类重排多出来的捕获字段）、方法 16371→16379（净多 8 个：新加 7 个 BatchOpsKt 方法——manifestFilterChildBatchItems、manifestMetaDataNameBatchItems、manifestBatchNameScope 是真新加的，manifestBasicBatchItems、manifestBatchItems、manifestComponentBatchItems、manifestPermissionBatchItems 是上版被 R8 内联掉的、这版留下来了——加上 stMetaDataList 和 ManifestLoadState$Ready.getFile，减掉被内联掉的两个 ManifestFilterChild getter，构造器新旧抵掉，再加合成 lambda 方法净多 1 个）、类 3279→3280（净多 1 个：合成 lambda 类净多一个）；找引用的逻辑一个字没动。

## 真机验什么

- 清单页展开 InitializationProvider，选两条 meta-data 名字，点「批量改名字」，改完一次保存，重进确认名字都变了、值一个没动（三个值还是 `androidx.startup`）。
- 展开 ProfileInstallReceiver，选两条 action 名字（SKIP_FILE、SAVE_PROFILE），批量改、保存、重进确认名字变了；MAIN／LAUNCHER 别动——改了入口就没了。
- 其中一条新值留空点保存，整批不保存、那行下面红字指出是哪条；两条新值填成同一个点保存，整批不保存、后一条下面红字指出是哪条。
- 右上角「恢复原文件」，一次全撤销，名字全回来。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、批量改 intent-filter 孩子名字、meta-data 名字、改 intent-filter／meta-data 的显示、调换 intent-filter 里孩子的顺序、调换组件下面 meta-data 的顺序、调换同一个组件里多个 intent-filter 的顺序、调换 application 层和 manifest 层 meta-data 的顺序、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

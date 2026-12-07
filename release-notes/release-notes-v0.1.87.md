# TX管理器 v0.1.87

## 改了什么

- **关于页按定好的样子重做了**：大标题下面是一张大卡，里面是图标＋「TX管理器」＋版本号＋介绍；下面分两组列表，每行左边图标、中间标题加一行小字、右边箭头，整行都能点。
- **「關於」组三行**：查看原始碼（开 GitHub 仓库页）、開放原始碼許可（应用里直接看 GPLv3 全文）、取得更新（开 GitHub 发布页）。
- **「偵錯」组三行**：儲存日誌开关（开着时闪退后照旧留一条记录，关掉就不存新记录，旧记录还在）；匯出日誌（把上次崩溃记录那个文件分享出去，没有记录时只提示一句）；上次崩溃记录（原来在设置页的那一项搬过来了，还是同一份记录，点开看全文、复制、分享——设置页里不再重复放一份）。
- **设置页只剩语言和主题**：崩溃记录那组整个搬到关于页了，功能一个没少。

## 老实话

这版没动浏览、dex、arsc、清单、重新打包这些功能，改的只是关于页和它接的那点日志开关。许可证页看的是仓库里那份 GPLv3 原文，一个字没改。取得更新没有联网查版本，就是开个发布页链接。

真包回归（拿 v0.1.86 的包和新包两遍实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处、`Landroidx/activity/result/ActivityResult;` 1 处；`)` 还是 165——这版没加新 data class。

方法普查／字段普查涨的几行逐项对出来了，都是新代码自己的：方法 +14（按返回类型：get +1、int +3、void +8、String +1、boolean +1）——CrashLog 新加的 dir／exportFile／writeTo／recordIfEnabled、Prefs 的 saveCrashLog 取／存、AboutRow／LicenseScreen 两个新 composable（R8 把它们并进了 CrashLog 类，dexdump 已核实）、新图标的 getter（BugReport／Share／Description／SystemUpdate）；字段 +15——新合成类的捕获字段为主；类 +4——11 个新 $$ExternalSyntheticLambda 进、7 个旧的出（R8 重编号）。其余普查文件只动下标、内容一个没变。字符串池 +18（33 新 −15 旧：新的是版本号、AboutRow／LicenseScreen、gplv3.txt、发布页链接、save_crash_log、11 个合成类名；旧的是 0.1.86 字样、复制按钮的 repo／getContentCopy、8 个旧合成类名）。

方法签名搜索、字段搜索、限定方法／字段搜索照旧对上普查——Kotlin 和 Python 两边在新包上重算完全一致。dex 池子总数实测（新包）：字符串 18998、类型 4007、方法原型 4518、字段 12274、方法 16542、类 3312。dexdump 重排全验 266200 行，重新打包后复验池子总数一字不差。

## 真机验什么

- 关于页三行都能点，点行边缘也能点开；许可证页全文能滑到底。
- 儲存日誌关掉后造一次闪退，不留新记录（旧记录还在）；再打开，闪退后又有新记录。
- 匯出日誌能把文件分享出去；没有记录时点它只提示一句，不弹分享框。
- 设置页里不再有崩溃记录那一项，语言、主题照旧能用。
- 浏览、搜索、排序、收藏、长按菜单、文本编辑照旧能用。

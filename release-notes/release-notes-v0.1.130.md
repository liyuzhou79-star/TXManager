# TX管理器 v0.1.130

## 改了什么

- **打开 .diff／.patch 文件有 Diff 语法高亮了**：文件头整行蓝绿（`diff --git a/x b/y`、`--- a/x`、`+++ b/y`，含 `/dev/null` 和 classic `diff -u` 那种带时间戳的文件头），块头 `@@ -1,3 +1,4 @@` 整行蓝绿（含第二对 `@@` 后面的函数上下文），加行 `+` 整行绿，删行 `-` 整行红，`index`／`new file mode`／`rename from`／`Binary files … differ` 这些元数据行整行灰，上下文行和空行黑字。
- **⋮ 菜单「语法」里多了一行 Diff**：现在十八行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／纯文本。一个 .txt 里贴了一份 diff，手动选「Diff」就能着色看一眼；一个 .diff 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开 .patch 也能看**：.diff 打开就有颜色，`.patch` 后缀也认；大写 `.DIFF`／`.PATCH` 也认；`.diff.bak` 还是纯文本，不会误认。

## 老实话

- **Diff 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Diff 在 MT 里文件头／块头／加行／删行／元数据行到底是什么颜色，我手头没有截图——这版分词是照 unified diff 格式、拿真 git diff 样例逐条验过的，颜色先沿用 Python 那套（文件头和块头蓝绿、加行绿、元数据行灰），删行红是新加的、用的 Material Red 800 #C62828（深红、白底上能看清）。觉得不对味就发一张 MT 打开 .diff 的截图来，下版按截图调色。
- **分词是照真 git diff 样例验的**：内容行本身就能以 `---`／`+++`／`@@` 开头——删掉内容行 `--- dashes` 在 diff 里是 `---- dashes`、删掉 `-- x`（SQL 注释那种）是 `--- x`、加上 `++ y` 是 `+++ y`、加上 `++` 是 `+++`。只看前缀会把这些内容行错当文件头，所以这版分词带一个「在不在块里」的状态：没进块之前 `--- `／`+++ ` 才是文件头，进了块（`@@` 行之后）行首 `+`／`-` 一律是内容行，`--- x` 是删行、`+++ y` 是加行；下一份 `diff --git` 行回到块外，其后 `---` 又是文件头。
- **元数据行都染灰了**：`index`、`new file mode`／`deleted file mode`／`old mode`／`new mode`、`similarity index`／`dissimilarity index`、`rename from`／`rename to`、`copy from`／`copy to`、`Binary files a/x and b/y differ`、`GIT binary patch`／`literal`／`delta`、`Index:`；纯改名那份 diff（只有 `similarity index`＋`rename from`＋`rename to`、没有 `---`／`+++`／`@@`）整份只有文件头和元数据行。
- **`\ No newline at end of file` 染灰**：块里块外都认；空加行（只有一个 `+`）绿、空删行（只有一个 `-`）红；`@@ -1 +0,0 @@` 这种行数省略的块头也认；classic `diff -u` 的 `--- 路径 时间戳` 文件头也认。
- **数字这版不染**：`@@` 块头里的行号也是黑字。等 MT 截图再定数字染不染。
- **几个写明的局限**：合并 diff（`diff --cc`）的 `@@@` 三方块头只染整行蓝绿，体里的 `++`／`--` 标记按普通加行／删行走（近似，不精确）；`===` 分隔线（SVN 风格）和普通 `diff` 的 `1c1` 行号行不染；`GIT binary patch` 后面的 base85 数据行不染；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个 .diff 文件（比如一次提交的 git diff 存出来）：文件头和块头蓝绿，加行绿，删行红，元数据行灰，上下文行黑字；内容行里 `--- x`／`+++ y` 是删行红／加行绿，不是文件头蓝绿。
- 点右上角 ⋮ → 语法：十八行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／纯文本，当前选中的是「自动」。
- 打开一个 .txt（里面贴几行 diff），选「Diff」点确定：文件头蓝绿、加行绿、删行红；保存后文件内容还是原文。
- 一个 .diff 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个 .kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个 .java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个 .js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个 .ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。
- 打开一个 .cpp：颜色照旧（#include 蓝绿、<stdio.h> 绿、int、return 蓝绿，字符串绿，注释灰）。
- 打开一个 .json：颜色照旧（键和值字符串绿、true／false／null 蓝绿，数字黑字）。
- 打开一个 .xml：颜色照旧（标签和属性名蓝绿、属性值绿、注释灰、文本黑字）。
- 打开一个 .html：颜色照旧（标签和属性名蓝绿、属性值绿、注释灰、文本黑字，`<script>` 里面一片黑字）。
- 打开一个 .css：颜色照旧（选择器和属性名蓝绿、属性值里的字符串绿、注释灰，数字和颜色词黑字）。
- 打开一个 .yaml：颜色照旧（键蓝绿、值里的引号字符串绿、`#` 注释灰、true／false／null 蓝绿，数字和普通标量值黑字）。
- 打开一个 .sh：颜色照旧（命令和关键字蓝绿，字符串绿，`#` 注释灰，变量绿整段，数字和参数黑字）。
- 打开一个 .toml：颜色照旧（表头和键蓝绿，字符串绿，`#` 注释灰，true／false 蓝绿，日期时间和数字黑字）。
- 打开一个 .ini：颜色照旧（节和键蓝绿，值里的引号字符串绿，行首 `;`／`#` 注释灰，整值 true／false 蓝绿，数字黑字）。
- 打开一个 .md：颜色照旧（标题行和粗体／斜体／列表标记／水平线蓝绿，围栏里和行内代码绿，链接 `[文字]` 绿、`(地址)` 灰，引用行和围栏行灰，表格和数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 909 例全过（v0.1.129 的 896 例＋新加 13 例 Diff）。
- 新旧 dex 逐字节对表：strings 19378→19401（进来的只有 `+++`／`.diff`／`.patch`／`: 0.1.130`／`@@`／`Binary files `／`DIFF`／`GIT binary patch`／`Removed`／`copy from `／`copy to `／`deleted file mode `／`delta `／`diff --`／`dissimilarity index `／`editorRemovedRed`／`highlightCss`／`index `／`literal `／`new file mode `／`new mode `／`old mode `／`rename from `／`rename to `／`similarity index `／新 R8 标记；出去的只有旧版本串 `: 0.1.129`／`highlightCPlusPlus`／旧 R8 标记）、types 4028→4028、protos 4559→4559、fields 12516→12519（DIFF 枚举成员、Removed 枚举成员、editorRemovedRed）、methods 16655→16655（新加的 highlightDiff 和两个助手函数都被 R8 内联进唯一调用方，池里没留新方法名；`highlightCss` 这回没被内联掉、`highlightCPlusPlus` 这回被内联掉了，都是 R8 内联轮换，功能照旧——E2E 纯逻辑和单测全过）、classes 3331→3331；dexdump 268755→268767 行。
- 打回包（Repack130）：主包 4,043,355 B、数据包 4,465 B，apksigner v2 真、aapt2 数据值在、删掉的两个没了；打回包 dexdump 268767 行，和新包一致。

# TX管理器 v0.1.124

## 改了什么

- **打开 .css 文件有 CSS 语法高亮了**：选择器和属性名蓝绿，属性值里的字符串绿，注释灰，数字和颜色词黑字。`div { color: "red"; margin: 10px; }` 里 `div`、`color`、`margin` 蓝绿，`"red"` 绿，`10px` 黑字；`.box`、`#main`、`a:hover`、`::before` 这些选择器都蓝绿；`/* 注释 */` 灰；`@media` 蓝绿，前奏里的 `screen`、`and` 黑字。
- **⋮ 菜单「语法」里多了一行 CSS**：现在十二行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／纯文本。一个 .txt 里写了 CSS，手动选「CSS」就能着色看一眼；一个 .css 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **和 HTML 配一套，前端三件套齐了**：HTML 是标签和属性着色，CSS 是选择器和属性着色，JS 早就有了。

## 老实话

- **CSS 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，CSS 在 MT 里选择器／属性／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 CSS 语法实打实做的，颜色先沿用 Python 那套（选择器和属性名蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .css 的截图来，下版按截图调色。
- **属性值里只有三样染颜色**：字符串绿、`url(...)` 里面的东西绿、`!important` 蓝绿。`10px`、`1.5em` 这些数字、`#fff`、`red` 这些颜色词、`solid`、`flex`、`calc(...)` 里的函数名都留黑字——数字不单独着色，等 MT 的 .css 截图再定。
- **`url(...)` 里的东西整段绿**：`url(bg.png)` 不带引号的内容绿，`url("http://x/y.png")` 带引号的内容也绿，里面的 `://` 不会提前断开。
- **`/* */` 注释没闭合会一直灰到文件尾**；`//` 在 CSS 里不是注释，不染；`*` 通配选择器留黑字；`@media` 前奏里的词（`screen`、`and`、`(max-width: 600px)` 里的词）都留黑字，等截图再定要不要分开染。
- **值里的字符串没闭合跑到行尾**：这行剩下的声明作废，下一行重新开始；字符串里 `}` 不会把块提前关掉；`--my-var` 这种自定义属性照常蓝绿；嵌套规则 `.a { .b { ... } }`、`@keyframes` 里的 `from`／`to` 都照常染；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个 .css 文件：选择器和属性名蓝绿，属性值里的字符串绿，注释灰，数字和颜色词黑字；`@media` 蓝绿，前奏里的词黑字；`url(bg.png)` 里面的东西绿。
- 点右上角 ⋮ → 语法：十二行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／纯文本，当前选中的是「自动」。
- 打开一个 .txt（里面写几行 CSS），选「CSS」点确定：选择器蓝绿、属性值里的字符串绿；保存后文件内容还是原文。
- 一个 .css 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 836 例全过（v0.1.123 的 825 例＋新加 11 例 CSS）。
- 新旧 dex 逐字节对表：strings 19319→19330（进来的只有 `.css`／`: 0.1.124`／`CSS`／`important`／`isCssNameChar`／`isCssNameStart`／`scanCssString`／`tryScanCssUrl`／`buildHighlightedText`／`highlightJava`／`highlightPython`／`ILIIL`（R8 混淆名，同类旧池里已有 24 个）／新 R8 标记；出去的只有旧版本串 `: 0.1.123`／旧 R8 标记）、types 4028→4028、protos 4550→4552（`tryScanCssUrl`、`buildHighlightedText` 各一支新签名）、fields 12509→12510（CSS 枚举成员）、methods 16628→16635（4 个 CSS 新函数 `isCssNameChar`／`isCssNameStart`／`scanCssString`／`tryScanCssUrl` 留下来了＋`highlightJava`／`highlightPython`／`buildHighlightedText` 这回没被 R8 内联掉；`highlightCss`／`scanCssUrl`／`isPropertyColon` 名字不在池里，被 R8 内联进唯一调用方）、classes 3331→3331；dexdump 268391→268479 行。
- 打回包（Repack124）：主包 4,026,460 B、数据包 4,465 B，apksigner v2 真、aapt2 数据值在、删掉的两个没了；打回包 dexdump 268479 行、order 数和新包一致。

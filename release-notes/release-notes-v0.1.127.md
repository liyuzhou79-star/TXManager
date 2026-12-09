# TX管理器 v0.1.127

## 改了什么

- **打开 .toml 文件有 TOML 语法高亮了**：表头和键蓝绿，字符串绿，`#` 注释灰，true／false 蓝绿，日期时间和数字黑字。`[server]` 整段蓝绿，`title = "TOML"` 里 `title` 蓝绿、`"TOML"` 绿；`# 注释` 灰；`enabled = true` 里 `true` 蓝绿；`date = 1979-05-27T07:32:00Z` 里日期黑字；`[a.b.c]` 点分表头整段蓝绿；`[[products]]` 数组表头整段蓝绿。
- **⋮ 菜单「语法」里多了一行 TOML**：现在十五行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／纯文本。一个 .txt 里写了 TOML 配置，手动选「TOML」就能着色看一眼；一个 .toml 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **配置文件三种格式齐了**：JSON、YAML、TOML——`.json`、`.yaml`／`.yml`、`.toml` 打开都有着色；前面一版一版做的 Python／Kotlin／Java／JavaScript／TypeScript／C／C++／XML／HTML／CSS／Shell 都还在。

## 老实话

- **TOML 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，TOML 在 MT 里表头／键／字符串／注释／true／false 到底是什么颜色，我手头没有截图——这版分词是照 TOML 语法实打实做的，颜色先沿用 Python 那套（表头和键蓝绿、字符串绿、注释灰、true／false 蓝绿）。觉得不对味就发一张 MT 打开 .toml 的截图来，下版按截图调色。
- **表头整段蓝绿**：行首 `[server]`、`[[products]]`、`[a.b.c]`、`[ x.y ]`，从 `[` 到 `]`（`]]` 算上）整个一个蓝绿 span；值里的 `[1, 2]` 是数组，不是表头，不染。
- **键就是 `=` 前面那段**：裸键、带引号的键（`"my key"`、`'lit key'`，引号串是键就染蓝绿、不染绿）、点分键（`a.b.c = 1` 三段都蓝绿）；没有 `=` 的行没有键，不染。
- **字符串四种，全绿**：基本字符串 `"..."`（反斜杠转义，`\"` 不提前结束）、字面量字符串 `'...'`（没有转义）、多行基本字符串 `"""..."""`、多行字面量字符串 `'''...'''`。多行两种可以跨行，里面的 `#`、`[`、`=` 都不当真；单行两种没闭合只染到行尾，多行两种没闭合跑到文件尾。
- **`#` 不用前面是空白**：字符串外面出现就是注释，到行尾都是灰——`a=1# comment` 里 `#` 后面照样是注释（拿真解析器验过，TOML 就是这么读的）；字符串里的 `#`（`"a#b"`）不是注释；多行字符串里的 `#` 也不是。
- **true／false 只有全小写才染**：`True`／`FALSE` 在 TOML 里根本不合法（真解析器直接报错），留黑字，不染。
- **日期时间和数字这版不染**：`1979-05-27T07:32:00Z`、`42`、`3.14` 都是黑字；`inf`／`nan` 也是黑字。等 MT 截图再定它们染不染。
- **数组和内联表里颜色照常**：`key = [1, "two", true]` 里 `"two"` 绿、`true` 蓝绿；多行数组里元素行只染字符串、不认键、不认表头；`key = { a = 1, b = "x" }` 里 `a`、`b` 蓝绿、`"x"` 绿；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个 .toml 文件：表头和键蓝绿，字符串绿，`#` 注释灰，true／false 蓝绿，日期时间和数字黑字；多行字符串跨行一片绿，数组和内联表里颜色照常。
- 点右上角 ⋮ → 语法：十五行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／纯文本，当前选中的是「自动」。
- 打开一个 .txt（里面写几行 TOML），选「TOML」点确定：表头蓝绿、键蓝绿、字符串绿；保存后文件内容还是原文。
- 一个 .toml 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 872 例全过（v0.1.126 的 863 例＋新加 9 例 TOML）。
- 新旧 dex 逐字节对表：strings 19359→19361（进来的只有 `.toml`／`: 0.1.127`／`TOML`／`highlightHtml`／`highlightYaml`／新 R8 标记；出去的只有旧版本串 `: 0.1.126`／`highlightJavaScript`／`highlightTypeScript`／旧 R8 标记）、types 4028→4028、protos 4555→4556（新一支是 `CharSequence.last(): Char`——TOML 里括号栈 `stack.last()` 的签名，旧池里没有）、fields 12513→12514（TOML 枚举成员）、methods 16647→16647（`highlightHtml`／`highlightYaml` 这回没被 R8 内联掉，`highlightJavaScript`／`highlightTypeScript` 这回被内联掉了，一进一出抵平；`highlightToml`／`scanTomlString`／`skipTomlString`／`tryScanTomlKey`／`isTomlBareKeyChar` 名字不在池里，被 R8 内联进唯一调用方）、classes 3331→3331；dexdump 268635→268651 行。
- 打回包（Repack127）：主包 4,026,713 B、数据包 4,465 B，apksigner v2 真、aapt2 数据值在、删掉的两个没了；打回包 dexdump 268651 行、order 数和新包一致。

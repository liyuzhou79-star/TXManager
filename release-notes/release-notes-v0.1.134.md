# TX管理器 v0.1.134

## 改了什么

- **打开.php 文件有 PHP 语法高亮了**：`<?php` 开标签和 `?>` 闭标签蓝绿，echo、function、class、interface、if、else、foreach、return、try、catch、namespace、use 这些关键字蓝绿（PHP 的关键字不分大小写，`ECHO`、`Function` 也染），`$name`、`$_GET`、`$this` 这些 `$变量` 蓝绿，字符串 `"hi"` 和 `'hi'` 绿，Heredoc `<<<EOT ... EOT` 整段绿，`//` 行注释、`#` 行注释和 `/* */` 块注释灰，标签外面的 HTML 是黑字、不染。
- **⋮ 菜单「语法」里多了一行 PHP**：现在二十二行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／纯文本。一个.txt 里贴了一段 PHP，手动选「PHP」就能着色看一眼；一个.php 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.php 也能看**：.php 打开就有颜色；大写 `.PHP` 也认；`.php.bak` 还是纯文本，不会误认。

## 老实话

- **PHP 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，PHP 在 MT 里关键字／字符串／注释／`$变量` 到底是什么颜色，我手头没有截图——这版分词是照 PHP 语法、拿真.php 样例（php 8.3.6 真 lint，php -l 0 错误）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.php 的截图来，下版按截图调色。
- **分词是照真.php 样例验的**：关键字只认整词，`echoing` 里的 echo、`format` 里的 for 都不染；`$echo` 是变量不是关键字；`$$var` 只染后面那个 `$var`，前面那个 `$` 不染；字符串 `"it\"s"` 里的 `\"` 是转义、不提前断，字符串里的 echo、`//`、`$var` 都不当真；双引号和单引号字符串都能跨行（和 Go 不一样）；单引号里只有 `\\` 和 `\'` 是转义，`'C:\temp'` 里的 `\t` 就是反斜杠加 t，不提前断；Heredoc `<<<EOT ... EOT` 整段一个绿 span，可以跨行，结束标识在行首（行首可缩进），后面的 `;` 不进串；Nowdoc `<<<'EOT'` 整段绿；`//` 注释和 `#` 注释里的关键字和引号不当真；`/* */` 块注释不嵌套——`/* a /* b */` 到第一个 `*/` 就结束，后面的代码重新着色，和 Rust 不一样，没闭合跑到文件尾；开标签只认 `<?php`（大小写不敏感，`<?PHP` 也认）和 `<?=`，短标签 `<?` 不认（默认就是关的，`<?xml` 不能误伤）；闭标签 `?>` 染蓝绿，标签外面是 HTML、黑字。
- **数字这版不染**：`$a = 42` 里的 42、`1_000`、`0xFF`、`1.5`、`1.5e10` 都是黑字。等 MT 截图再定数字染不染。
- **几个写明的局限**：关键字查表不分大小写——自己写的函数名正好撞上关键字大小写时会一起染上色（PHP 里本来就不能这么起名），漏染只是黑字、错染才是真错，这个取舍和 Python 内建函数一样；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.php 文件（比如本仓库 hidden/ci-0.1.134/test-highlight.php）：`<?php` 蓝绿，echo、function、class、if、foreach、return 蓝绿，`$变量` 蓝绿，字符串绿，Heredoc 整段绿，`//`、`#` 与 `/* */` 注释灰（块注释不嵌套），数字黑字，标签外面 HTML 黑字。
- 点右上角 ⋮ → 语法：二十二行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 PHP），选「PHP」点确定：echo 蓝绿、`$变量` 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.php 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。
- 打开一个.cpp：颜色照旧（#include 蓝绿、<stdio.h> 绿、int、return 蓝绿，字符串绿，注释灰）。
- 打开一个.json：颜色照旧（键和值字符串绿、true／false／null 蓝绿，数字黑字）。
- 打开一个.xml：颜色照旧（标签和属性名蓝绿、属性值绿、注释灰、文本黑字）。
- 打开一个.html：颜色照旧（标签和属性名蓝绿、属性值绿、注释灰、文本黑字，`<script>` 里面一片黑字）。
- 打开一个.css：颜色照旧（选择器和属性名蓝绿、属性值里的字符串绿、注释灰，数字和颜色词黑字）。
- 打开一个.yaml：颜色照旧（键蓝绿、值里的引号字符串绿、`#` 注释灰、true／false／null 蓝绿，数字和普通标量值黑字）。
- 打开一个.sh：颜色照旧（命令和关键字蓝绿，字符串绿，`#` 注释灰，变量绿整段，数字和参数黑字）。
- 打开一个.toml：颜色照旧（表头和键蓝绿，字符串绿，`#` 注释灰，true／false 蓝绿，日期时间和数字黑字）。
- 打开一个.ini：颜色照旧（节和键蓝绿，值里的引号字符串绿，行首 `;`／`#` 注释灰，整值 true／false 蓝绿，数字黑字）。
- 打开一个.md：颜色照旧（标题行和粗体／斜体／列表标记／水平线蓝绿，围栏里和行内代码绿，链接 `[文字]` 绿、`(地址)` 灰，引用行和围栏行灰，表格和数字黑字）。
- 打开一个.diff：颜色照旧（文件头和块头蓝绿，加行绿，删行红，元数据行灰，上下文行黑字）。
- 打开一个.sql：颜色照旧（SELECT、FROM、WHERE、JOIN 蓝绿，字符串绿，`--`／`/* */` 注释灰，反引号和双引号里的标识符黑字，数字黑字）。
- 打开一个.rs：颜色照旧（fn、let、mut、impl、trait、match 蓝绿，i32、String、Vec 蓝绿，println! 蓝绿，#[derive(Debug)] 蓝绿，'a 生命周期蓝绿，字符串绿，字符绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.go：颜色照旧（func、package、import、var、const、type、struct、interface、if、for、range、return、defer、go、chan、map 蓝绿，string、int、bool、error 蓝绿，len、make、append 蓝绿，字符串绿，反引号 raw 字符串绿，字符绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 951 例全过（v0.1.133 的 941 例＋新加 PHP 的 10 例）。
- 新旧 dex 逐字节对表：字符串 19626→19646（+20：新增 23 条、去掉 3 条——新增是 `.php`、`: 0.1.134`、`<?php`、`PHP`、`PHP_KEYWORDS`、14 条 PHP 关键字词（die、echo、elseif、enddeclare、endforeach、endswitch、endwhile、eval、foreach、include_once、isset、require、require_once、unset——别的语言里没有这些词）、`isPhpIdentifierChar`、`highlightMarkdown`、`highlightTypeScript`（R8 内联轮换）、新 R8 指纹串；去掉是 `: 0.1.133`、`highlightJavaScript`（R8 内联轮换）、旧 R8 指纹串），类型 4028 不变，方法原型 4560→4561（+1：新助手函数的签名），字段 12525→12527（+2：PHP 枚举成员＋PHP_KEYWORDS 表），方法 16662→16665（+3：highlightPhp 等新函数在 R8 内联轮换里留下来了），类 3331 不变；dexdump 268872→268904 行（+32）。
- 打回包（Repack134）全过：打回包 4,043,688 B、apksigner v2 真、1 个签名者、datatest 数据增删查全对、打回包 dexdump 268904 行与新包完全一致；apksigner＋aapt2 全过。

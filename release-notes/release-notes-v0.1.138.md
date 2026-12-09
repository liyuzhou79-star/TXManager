# TX管理器 v0.1.138

## 改了什么

- **打开.cs 文件有 C# 语法高亮了**：using、namespace、class、public、private、void、int、string、bool、var、if、else、for、foreach、while、do、return、new、this、null、true、false、async、await、get、set 这些关键字蓝绿（C# 的关键字分大小写，`String` 是类型名、不是 `string` 关键字，不染），字符串 `"hi"` 绿，逐字字符串 `@"C:\path"` 整段绿（里面 `""` 是转义的引号、反斜杠就是普通字符、能跨行），内插字符串 `$"Hello {name}"` 整段绿（花括号里是表达式、`{{`／`}}` 是转义的花括号、格式 `{v:N2}` 和对齐 `{v,5}` 都在里面、里面还能再嵌一个 `$"..."`），原始字符串 `"""..."""` 整段绿（开头几个引号、结尾就要几个引号，`""""...""""` 四个开、里面能放 `"""`），字符字面量 `'x'`、`'\n'`、`'\u0041'` 绿，`//` 行注释和 `/* */` 块注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 C#**：现在二十六行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／纯文本。一个.txt 里贴了一段 C#，手动选「C#」就能着色看一眼；一个.cs 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.cs 也能看**：.cs 打开就有颜色；大写 `.CS` 也认；`.cs.bak` 还是纯文本，不会误认。

## 老实话

- **C# 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，C# 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 C# 语法、拿真.cs 样例（dotnet 8.0.428 Roslyn 真编译器，dotnet run 0 错误、跑起来输出对）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.cs 的截图来，下版按截图调色。
- **分词是照真.cs 样例验的**：关键字只认整词，`using1` 里的 using、`format` 里的 for、`className` 里的 class、`go1` 里的 go 都不染；关键字分大小写，`String` 是类型名、不是 `string` 关键字（`string String = ...` 编得过）；双引号字符串不能跨行——`"abc<换行>def"` 真编译器报 CS1010 Newline in constant，没闭合只染到行尾，下一行重新着色（和 Swift／Go／Lua 一样）；逐字字符串 `@"..."` 能跨行，里面 `""` 是转义的引号、反斜杠就是普通字符；内插字符串 `$"..."` 里 `{{`／`}}` 是转义的花括号，`{v:N2}` 格式、`{v,5}` 对齐、`$"outer {$"inner {name}"} end"` 嵌套内插都合法，花括号计数、嵌套串里的引号和花括号不当真；`$@"..."` 与 `@$"..."` 两种顺序都合法（dotnet 认，mono-mcs 6.8 不认 `@$`、报 CS1646——那是 mono 老，分词器两种顺序都认）；原始字符串 `"""..."""` 开头的引号个数决定闭合（4 个开、里面能放 `"""`），单行原始串不能跨行（报 CS8997 Unterminated raw string literal），`$"""..."""` 内插原始、`$$"""..."""` 双美元原始（`{{name}}` 是插值、`{name}` 是字面量）都合法，没闭合跑到文件尾；字符字面量 `'x'`、`'\n'`、`'\u0041'`、`'\x41'`、`'\0'` 绿，`'ab'` 报 CS1012、不是字符字面量；`//` 行注释到行尾，`/* */` 块注释不嵌套（`/* outer /* inner */` 后面的代码照常编，第一个 `*/` 就关，和 Go 一样、和 Rust／Swift 不一样），注释里的引号、关键字不当真，没闭合跑到文件尾；`@class`、`@event`、`@int` 都是合法标识符（`@` 后面跟关键字不染）；`=>`、`?.`、`??`、`==`、`!=`、`&&`、`||`、`++`、`--` 这版都只当标点、不单独染。
- **数字和类型名这版不染**：`a = 42` 里的 42、`0xFF`、`0b101`、`1_000`、`1e10`、`.5`、`1.5f`、`2.5m`、`7u`、`1L`、`1ul` 都是黑字；`5.` 在 C# 里根本不合法（真编译器报 CS1001，和 Lua 不一样——Lua 的 `5.` 合法），分词器不用认它；`String`、`List`、`Console`、`DateTime` 这些大写开头的类型名也是黑字。等 MT 截图再定染不染。
- **几个写明的局限**：光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.cs 文件（比如本仓库 hidden/ci-0.1.138/test-highlight.cs）：using、namespace、class、public、void、int、string、if、else、for、foreach、return、new、var 蓝绿，字符串绿（双引号／逐字／内插／原始），`//` 与 `/* */` 注释灰，数字黑字。
- 点右上角 ⋮ → 语法：二十六行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 C#），选「C#」点确定：using 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.cs 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 打开一个.php：颜色照旧（`<?php` 蓝绿，echo、function、class、if、foreach、return 蓝绿，`$变量` 蓝绿，字符串绿，Heredoc 整段绿，`//`、`#` 与 `/* */` 注释灰，数字黑字，标签外面 HTML 黑字）。
- 打开一个.swift：颜色照旧（func、var、let、class、struct、enum、if、guard、switch、return 蓝绿，`@属性` 与 `#指令` 蓝绿，字符串绿，插值整段绿，多行字符串整段绿，`//` 与 `/* */` 注释灰，`?`／`!` 黑字，数字黑字）。
- 打开一个.rb：颜色照旧（def、class、module、if、else、end、require 蓝绿，字符串绿，`#` 与 `=begin`／`=end` 注释灰，符号 `:sym` 与 `@var`／`@@var`／`$var` 蓝绿，数字黑字）。
- 打开一个.lua：颜色照旧（local、function、if、then、else、elseif、end、for、while、do、return、require 蓝绿，字符串绿，长字符串整段绿，`--` 与 `--[[...]]` 注释灰，数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 999 例全过（v0.1.137 的 985 例＋新加 C# 的 14 例）。
- 新旧 dex 逐字节对表：字符串 19729→19746（＋17：新串全是 C# 带来的——`.cs`、CSHARP、CSHARP_KEYWORDS、9 个 C# 关键字、5 个新助手函数名，另加 R8 把 highlightSql 换成独立方法、把 highlightJavaScript 内联进调用处，以及版本号串）；类型 4028 不变，方法 16678→16683（＋5），字段 12535→12537（＋2），类 3331 不变，dexdump 269083→269151 行（＋68）；六个基线逐条对上（nativeCanvas 105、`(` 42、ModifierNodeElement 57、Invalid icon 1、AnimatorListener 0、ActivityResult 1），`)` 165 行不变。
- 打回包（Repack138）全过：dexdump 行数与新包一致；datatest.apk 打回后 apksigner＋aapt2 过，改过的 data 值在、删掉的两个不在。
- 包本身：APK 4,042,407 B，SHA-256 b32bde5695380a71492690fccfa24ee604cae4367390791c208e881be88e571a，v2 签名（测试签名 CN=TuxunQR Test），zipalign 过，targetSdk 35，versionCode 139。

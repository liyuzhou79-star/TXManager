# TX管理器 v0.1.140

## 改了什么

- **打开.dart 文件有 Dart 语法高亮了**：class、void、int、String、final、var、if、else、for、return、import、const、extends、implements、static、late、required 这些关键字和 @override、@deprecated 这些注解蓝绿（Dart 的关键字分大小写，`Class` 是普通标识符、不是 `class` 关键字，不染；`type` 和 `of` 根本不是 Dart 的词，也不染），字符串 `"hi"`、`'hi'` 绿，三引号字符串 `'''...'''`／`"""..."""` 整段绿（能跨行），原始字符串 `r'C:\path'` 整段绿（里面 `\n` 就是普通字符、`r'${name}'` 不插值、跑出来就是字面量 `${name}`），插值字符串 `"Hello $name"`、`"You have ${1 + 2} messages"` 整段绿（花括号里是表达式、里面还能再嵌一个 `'...'`），`//` 行注释和 `/* */` 块注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 Dart**：现在二十七行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／纯文本。一个.txt 里贴了一段 Dart，手动选「Dart」就能着色看一眼；一个.dart 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.dart 也能看**：.dart 打开就有颜色；大写 `.DART` 也认；`.dart.bak` 还是纯文本，不会误认。

## 老实话

- **Dart 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Dart 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 Dart 语法、拿真.dart 样例（Dart SDK 3.14.3 真编译器，dart analyze 0 问题、跑起来输出对）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.dart 的截图来，下版按截图调色。
- **分词是照真.dart 样例验的**：关键字只认整词，`classic` 里的 class、`format` 里的 for、`variable` 里的 var、`imported` 里的 import 都不染；关键字分大小写，`Class`、`Final` 都是普通标识符；`type` 和 `of` 不是 Dart 的词（`type` 还是常见变量名），不染；`$` 能进标识符，`$foo`、`$class` 都是合法标识符（`$` 后面跟关键字不染）；单行字符串不能跨行——`"abc<换行>def"` 真编译器报 Unterminated string literal，没闭合只染到行尾，下一行重新着色（和 C#／Swift／Go／Lua 一样）；三引号字符串 `'''...'''`／`"""..."""` 能跨行；原始字符串 `r'...'` 里反斜杠就是普通字符、不插值，`r'''...'''` 多行原始串能跨行；插值字符串里 `${...}` 花括号计数、`'outer ${'inner $name'} end'` 嵌套串不提前结束外层串、`$name` 变量插值、`\$` 才是字面量美元符；**裸 `$` 是编译错**——`'a $ b'`、`'cost is $5'`、`'a $'`、`'a $-x'` 真编译器全报 "A '$' has special meaning"，不是字面量；单引号串也是字符串，`'ab'` 合法（Dart 没有字符字面量，和 C# 不一样——C# 报 CS1012）；`//` 行注释到行尾，`/* */` 块注释**会嵌套**（`/* outer /* inner */ still comment */` 后面的代码才照常编，只写一个 `*/` 报 "Comment starting with '/*' must end with '*/'"，和 Rust／Swift 一样、和 C#／Go／Java 不一样），注释里的引号、关键字不当真，没闭合跑到文件尾；`@override`、`@deprecated` 是注解，整段蓝绿；`=>`、`?.`、`??`、`..`、`...` 这版都只当标点、不单独染。
- **数字和类型名这版不染**：`a = 42` 里的 42、`0xFF`、`1_000`、`1e10`、`1.5` 都是黑字；Dart **没有二进制字面量**（`0b101` 真编译器报 "Expected to find ';'"，和 C# 不一样）；`.5` 和 `5.` 也都不合法（真编译器都报 Expected an identifier，和 C# 一样、和 Lua 不一样——Lua 的 `.5`／`5.` 合法），分词器不用认它们；`Widget`、`BuildContext`、`State` 这些大写开头的类型名也是黑字（`String` 例外，派单点名要染）。等 MT 截图再定染不染。
- **几个写明的局限**：光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.dart 文件（比如本仓库 hidden/ci-0.1.140/test-highlight.dart）：class、void、int、String、final、var、if、else、for、return、import 蓝绿，字符串绿（单引号／双引号绿、三引号串整段绿、原始串绿、插值整段绿），`//` 与 `/* */` 注释灰，数字黑字。
- 点右上角 ⋮ → 语法：二十七行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 Dart），选「Dart」点确定：class 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.dart 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 打开一个.cs：颜色照旧（using、namespace、class、public、void、int、string、if、else、for、foreach、return、new、var 蓝绿，字符串绿，逐字字符串绿，内插字符串整段绿，原始字符串整段绿，字符字面量绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 1013 例全过（v0.1.139 的 999 例＋新加 Dart 的 14 例）。
- 新旧 dex 逐字节对表：classes.dex 3,280,344 B（比 v0.1.139 多 2,184 B）；字符串 19766（+20：新增 23 条——`: 0.1.140`、`.dart`、`DART`、`DART_KEYWORDS`、4 个新助手函数名 isDartIdentifierChar／scanDartBlockComment／scanDartStringAt／skipDartHole、covariant／deferred／late／library／mixin／num／on／part／rethrow、Function／Future／Object、highlightJavaScript／highlightSwift、新的 R8 标记；去掉 3 条——`: 0.1.139`、highlightSql、旧 R8 标记）、类型 4028 不变、proto 4560 不变、字段 12539（+2）、方法 16688（+5：4 个 Dart 助手函数名在方法表里，highlightJavaScript／highlightSwift 这轮没被 R8 内联、highlightSql 这轮被内联了；highlightDart／scanDartQuotedString／scanDartTripleString 被 R8 内联进调用方、名不在表里）、类 3331 不变、dexdump 269,219 行（+68）；六基线与 `)` 165 行 E2E140 逐条对上。
- 打回包（Repack140）全过：dexdump 行数与新包一致；datatest.apk 打回后 apksigner＋aapt2 过，改过的 data 值在、删掉的两个不在。
- 包本身：APK 3,774,667 B，SHA-256 12de952c42156609f1d4832ae68caf497e34b7a535fa731580523a58ebfeea0c；aapt2：com.tuxunmanager.android、versionCode 141、versionName 0.1.140、targetSdk 35、MainActivity 可启动；apksigner：v2 true、v1 false，证书 SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5（测试钥 tuxuntest，没变）；zipalign 过。

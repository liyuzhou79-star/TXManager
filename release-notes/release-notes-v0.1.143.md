# TX管理器 v0.1.143

## 改了什么

- **打开.hs 文件有 Haskell 语法高亮了**：module、import、where、let、in、if、then、else、case、of、do、data、type、class、instance、deriving、newtype、foreign、default、infix、infixl、infixr 这些关键字和 Int、Integer、String、Bool、Char、Double、Float、Maybe、Either、IO、Ordering、True、False 这些内建类型与布尔字面量蓝绿（Haskell 的关键字分大小写，`Module` 是普通标识符、不是 `module` 关键字，不染；`as`、`qualified`、`hiding`、`forall`、`mdo`、`proc`、`rec` 都是合法变量名、根本不是关键字，也不染——`as = 1`、`forall = 1` 都是合法代码），字符串 `"hi"` 绿，字符字面量 `'x'`、`'\n'` 绿，`--` 行注释和 `{- -}` 块注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 Haskell**：现在三十行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／纯文本。一个.txt 里贴了一段 Haskell，手动选「Haskell」就能着色看一眼；一个.hs 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.hs 也能看**：.hs 打开就有颜色；大写 `.HS` 也认；`.hs.bak` 还是纯文本，不会误认；`.lhs`（literate Haskell）这版不认，还是纯文本。

## 老实话

- **Haskell 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Haskell 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 Haskell 语法、拿真.hs 样例（GHC 9.8.2 真编译器，ghc 通过、跑起来输出对）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.hs 的截图来，下版按截图调色。
- **分词是照真.hs 样例验的**：关键字只认整词，`wherever` 里的 where、`imported` 里的 import、`letter` 里的 let 都不染；关键字分大小写，`Module`、`Where` 都是普通标识符；`as`、`qualified`、`hiding` 都不是 Haskell 的词（全是合法变量名），不染；`forall`、`mdo`、`proc`、`rec` 不开扩展也不是保留字（全是合法变量名），不染；`case`、`class`、`data`、`default`、`deriving`、`do`、`else`、`foreign`、`if`、`import`、`in`、`infix`、`infixl`、`infixr`、`instance`、`let`、`module`、`newtype`、`of`、`then`、`type`、`where` 是真关键字（当变量名编不过），染；`'` 能进标识符，`foo'`、`don't`、`where'` 都是一个名字，`'` 后面跟关键字不染；`$` 不是标识符字符（和 Scala 相反：`let $foo = 1` 编不过），`$class` 是运算符 `$` 后面跟关键字 `class`，class 要染；反引号 `` `div` `` 是中缀函数调用，反引号只是标点，里面的词正常读；`@` 是 as-pattern 运算符（`xs@(y:_)`），不是注解，直接当标点跳过；单行字符串不能跨行——`"abc<换行>def"` 真编译器编不过，没闭合只染到行尾，下一行重新着色（和 Dart／C#／Groovy 一样）；字符串**没有插值**——`"Hello $name"` 跑出来就是字面量 `$name`，整段绿；反斜杠 gap 可以跨行——`"first \` 换行 `\second"` 编过、跑出来是 "first second"；字符字面量只能一个字符，`'ab'` 编不过（和 C#／Scala 一样）、`'\x41'`、`'\65'`、`'\o101'` 合法，`'\u0041'` 编不过（Haskell 没有 `\u` 转义，和 Scala 不一样）；`--` 行注释的规矩最容易错：只有全是减号的一串（`--`、`---`、`----`）才是行注释，整段符号里只要含一个非减号符号（`-->`、`--+`、`--=`、`--$`、`--:`、`--.`、`--->`）就是运算符、不是注释——`a---b` 里的 b 在注释里、`x = a`，`a--->b` 里的 `--->` 是运算符；`{- -}` 块注释**会嵌套**（`{- outer {- inner -} module X where -}` 后面的代码还在注释里、只写一个 `-}` 关不掉，和 Scala／Dart／Rust／Swift 一样），`{-# LANGUAGE OverloadedStrings #-}` 这种 pragma 也是块注释一种，整段灰，注释里的引号、关键字不当真，没闭合跑到文件尾。
- **数字和类型名这版不染**：`a = 42` 里的 42、`0xFF`、`0o17`、`0b101`、`1_000`、`1e10`、`1.5` 都是黑字（Haskell 里这些数字写法都合法；0b101、1_000 在 GHC 9.8.2 默认 GHC2021 下也合法）；`.5`、`5.` 编不过；`Widget`、`Circle` 这些大写开头的类型名也是黑字（`Int`、`String`、`Maybe`、`Either`、`IO`、`True`、`False` 这些例外，放在内建类型表里）。等 MT 截图再定染不染。
- **几个写明的局限**：光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.hs 文件（比如本仓库 hidden/ci-0.1.143/test-highlight.hs）：module、import、where、let、in、if、then、else、case、of、do、data、type、class、instance、deriving、newtype 蓝绿，字符串绿（双引号／字符绿），`--` 与 `{- -}` 注释灰，数字黑字。
- 点右上角 ⋮ → 语法：三十行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 Haskell），选「Haskell」点确定：module 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.hs 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 打开一个.dart：颜色照旧（class、void、int、String、final、var、if、else、for、return、import 蓝绿，字符串绿，三引号字符串整段绿，原始字符串绿，插值整段绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.gradle：颜色照旧（def、class、import、if、else、for、return、trait、in、as 蓝绿，字符串绿，三引号字符串整段绿，GString 插值整段绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.scala：颜色照旧（def、val、var、class、object、trait、if、else、for、match、case、return、import、given、then、enum、export 蓝绿，字符串绿，插值整段绿，三引号字符串整段绿，字符字面量绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测：全量 1061 例 0 失败（v0.1.142 的 1044 例＋新加 Haskell 的 17 例；SyntaxLanguageTest 308 例）。
- 新旧 dex 逐字节对表：classes.dex 3,284,096 → 3,284,288 B（+192）；字符串 19785 → 19801（+16：进 18 出 2——进的是 '.hs'、'HASKELL'、'HASKELL_KEYWORDS'、符号字符集、Bool／Either／Integer／Maybe／Ordering／deriving／foreign／infixl／infixr／newtype 这 14 条 Haskell 相关＋': 0.1.143'＋新 R8 标记，出的是 ': 0.1.142'＋旧 R8 标记）；类型 4028 不变；方法原型 4560 → 4562（+2：两个 ArscViewerKt outline 桥接的新签名）；字段 12543 → 12545（+2：SyntaxLanguage.HASKELL、HASKELL_KEYWORDS）；方法 16695 → 16699（+4：highlightGo、highlightJavaScript 这轮没被 R8 内联、回表里了＋2 个 outline 桥接；highlightHaskell 和 7 个 Haskell 助手函数全被 R8 内联进调用方，和 Scala 那轮一样）；类 3331 不变；dexdump 269,319 → 269,387 行（+68）；toString 566 不变（没加新 data class）；六基线全对上（nativeCanvas 105／`(` 42／ModifierNodeElement 57／Invalid icon 1／AnimatorListener 0／ActivityResult 1），`)` 165 行不变。
- 打回包（Repack143）全过：exit=0，REPACK90_OK 3,792,943 B、REPACK90_DATA_OK 4,465 B；打回包 dexdump 269,387 行与新包一致；datatest.apk 打回后 apksigner＋aapt2 过，改过的数据值在、删掉的两个不在。
- 包本身：APK 3,774,931 B，sha256 1d8bd342dc9688d4515dfaccfbca32ac7a6d2fcf853033987fdc72daec6918e1；aapt2：com.tuxunmanager.android、144／0.1.143、targetSdk 35、MainActivity 可启动；apksigner：v2 true、v1 false、证书 SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5（测试钥没变）；zipalign 过；E2E143 新包 exit=0、E2E143 DONE（haskell 串在 resources 里）；CI run 48348704890 第一轮就绿。

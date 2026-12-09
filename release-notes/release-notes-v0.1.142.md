# TX管理器 v0.1.142

## 改了什么

- **打开.scala 文件有 Scala 语法高亮了**：def、val、var、class、object、trait、if、else、for、match、case、return、import、given、then、enum、export 这些关键字和 @main、@deprecated、@targetName 这些注解蓝绿（Scala 的关键字分大小写，`Class` 是普通标识符、不是 `class` 关键字，不染；`end`、`using`、`extension`、`inline`、`opaque`、`open`、`transparent`、`as`、`infix`、`derives` 都是合法变量名、根本不是关键字，也不染——`val end = 1`、`val using = 1` 都是合法代码），字符串 `"hi"` 绿，插值字符串 `s"Hello $name"`、`s"You have ${count + 1} items"`、`f"pi is ${math.Pi}%.2f"` 整段绿，三引号字符串 `"""..."""` 整段绿（能跨行），字符字面量 `'x'`、`'\n'` 绿，`//` 行注释和 `/* */` 块注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 Scala**：现在二十九行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／纯文本。一个.txt 里贴了一段 Scala，手动选「Scala」就能着色看一眼；一个.scala 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.scala 也能看**：.scala 打开就有颜色；大写 `.SCALA` 也认；`.scala.bak` 还是纯文本，不会误认。

## 老实话

- **Scala 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Scala 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 Scala 语法、拿真.scala 样例（Scala 3.10.1 真编译器，scalac 通过、跑起来输出对）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.scala 的截图来，下版按截图调色。
- **分词是照真.scala 样例验的**：关键字只认整词，`default` 里的 def、`format` 里的 for、`imported` 里的 import 都不染；关键字分大小写，`Class`、`Def` 都是普通标识符；软关键字 `end`、`using`、`extension`、`inline`、`opaque`、`open`、`transparent`、`as`、`infix`、`derives` 都不是 Scala 的词（全是合法变量名），不染；`given`、`then`、`enum`、`export` 是真关键字（当变量名编不过），染；`var` 是关键字（`val var = 1` 编不过，和 Groovy 不一样）；`$` 能进标识符，`$foo`、`$class` 都是合法标识符（只报一个警告说 `$` 是编译器内部保留的，`$` 后面跟关键字不染）；反引号里的关键字不当真（`` `class` ``、`` `type` `` 是合法名字）；单行字符串不能跨行——`"abc<换行>def"` 真编译器编不过，没闭合只染到行尾，下一行重新着色（和 Dart／C#／Groovy 一样）；普通双引号串**不插值**——`"Hello $name"` 跑出来就是字面量 `$name`，只有紧贴着引号的插值器才插值（`s"..."`、`f"..."`、`raw"..."`，连自定义的 `json"..."` 都合法）；三引号字符串 `"""..."""` 能跨行，里面的单个双引号是内容，`s"""..."""` 插值；插值字符串里 `${...}` 花括号计数、`s"outer ${"inner"} end"` 嵌套串不提前结束外层串、`$name` 变量插值、`$$` 才是字面量美元符（`s"price $$5"` 编过）；`\$` **不是**合法转义（`s"price \$5"` 编不过，和 Groovy／Dart 不一样）；raw 字符串会插值（`raw"a $name b"` 编过），反斜杠在词法层照样转义引号（`raw"a\"b"` 编过）；字符字面量只能一个字符，`'ab'` 编不过（和 C# 一样、和 Groovy／Dart 不一样：Groovy／Dart 的 `'ab'` 是字符串，Scala 的单引号只认字符）、`'\u0041'` 合法；符号字面量 `'foo` 在 Scala 3 里已删掉（编不过）；`//` 行注释到行尾，`/* */` 块注释**会嵌套**（`/* outer /* inner */ val x = 1` 后面的代码还在注释里、只写一个 `*/` 关不掉，和 Dart／Rust／Swift 一样、和 Java／C#／Go／Groovy 不一样），注释里的引号、关键字不当真，没闭合跑到文件尾；`@main`、`@deprecated`、`@targetName` 是注解，整段蓝绿。
- **数字和类型名这版不染**：`a = 42` 里的 42、`0xFF`、`0b101`、`1_000`、`1e10`、`1.5`、`.5`、`5L`、`2.5f` 都是黑字（Scala 里这些数字写法都合法；0b101 二进制字面量 Scala 有、和 Groovy 一样、和 Dart 不一样；`.5` 合法、跑出来就是 0.5，和 Lua 一样、和 Dart／C# 不一样；`5.` 编不过，和 C# 一样、和 Lua 不一样）；`Widget`、`Circle` 这些大写开头的类型名也是黑字（`String`、`Int`、`List` 这些例外，放在内建类型表里）。等 MT 截图再定染不染。
- **几个写明的局限**：光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.scala 文件（比如本仓库 hidden/ci-0.1.142/test-highlight.scala）：def、val、var、class、object、trait、if、else、for、match、case、return、import 蓝绿，字符串绿（双引号／插值整段绿、三引号串整段绿、字符绿），`//` 与 `/* */` 注释灰，数字黑字。
- 点右上角 ⋮ → 语法：二十九行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 Scala），选「Scala」点确定：def 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.scala 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 1044 例全过（v0.1.141 的 1027 例＋新加 Scala 的 17 例）。
- 新旧 dex 逐字节对表：classes.dex 3,284,096 B（比 v0.1.141 多 3,320 B）；字符串 19785（+12：新增 18 条——`.scala`、`: 0.1.142`、`SCALA`、`SCALA_KEYWORDS`、`given`、`AnyRef`／`AnyVal`／`Nothing`／`Seq`／`Unit`、isScalaIdentifierChar／scanScalaBlockComment／scanScalaChar／scanScalaStringAt／skipScalaHole、`highlightRuby`、`highlightTypeScript`、新 R8 标记；去掉 6 条——`: 0.1.141`、`highlightGo`、`highlightJavaScript`、`highlightSql`、`highlightSwift`、旧 R8 标记）、类型 4028 不变、proto 4560（−2：两个 ArscViewerKt outline 桥接方法没了）、字段 12543（+2：SCALA 枚举成员＋SCALA_KEYWORDS 字段）、方法 16695（+1 净：5 个 Scala 助手函数名在方法表里＋highlightRuby／highlightTypeScript 这轮没被 R8 内联、没了 4 个被内联的 highlightGo／highlightJavaScript／highlightSql／highlightSwift 和 2 个 ArscViewerKt outline 桥接方法；highlightScala／scanScalaQuotedString／scanScalaTripleString 被 R8 内联进调用方、名不在表里）、类 3331 不变、dexdump 269,319 行（+8）；toString 方法数 546 不变（无新 data class）；六基线与 `)` 165 行（code 161＋annotation 4）E2E142 逐条对上。
- 打回包（Repack142）全过：dexdump 行数与新包一致；datatest.apk 打回后 apksigner＋aapt2 过，改过的 data 值在、删掉的两个不在。
- 包本身：APK 3,774,843 B，SHA-256 609167188bd87e68d9dbe1c281f2103d8e6829c053e4e9943abd2af3c6abe315；aapt2：com.tuxunmanager.android、versionCode 143、versionName 0.1.142、targetSdk 35、MainActivity 可启动；apksigner：v2 true、v1 false，证书 SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5（测试钥 tuxuntest，没变）；zipalign 过。

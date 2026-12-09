# TX管理器 v0.1.141

## 改了什么

- **打开.gradle 文件有 Groovy 语法高亮了**：def、class、import、if、else、for、return、while、trait、in、as、instanceof、static、void、int、String 这些关键字和 @Deprecated、@CompileStatic 这些注解蓝绿（Groovy 的关键字分大小写，`Class` 是普通标识符、不是 `class` 关键字，不染；`it`、`var`、`record` 根本不是 Groovy 的词，也不染——`def it = 1`、`def var = 1`、`def record = 1` 都是合法代码），字符串 `"hi"`、`'hi'` 绿，三引号字符串 `'''...'''`／`"""..."""` 整段绿（能跨行），GString 插值 `"Hello $name"`、`"You have ${count + 1} items"` 整段绿（花括号里是表达式、里面还能再嵌一个 `'...'`），`//` 行注释和 `/* */` 块注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 Groovy**：现在二十八行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／纯文本。一个.txt 里贴了一段 Groovy，手动选「Groovy」就能着色看一眼；一个.gradle 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.gradle 也能看**：.gradle 打开就有颜色；大写 `.GRADLE` 也认；`.gradle.bak` 还是纯文本，不会误认。

## 老实话

- **Groovy 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Groovy 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 Groovy 语法、拿真.gradle 样例（Groovy 4.0.28 真编译器，GroovyShell.parse 通过、探针跑起来输出对）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.gradle 的截图来，下版按截图调色。
- **分词是照真.gradle 样例验的**：关键字只认整词，`default` 里的 def、`format` 里的 for、`imported` 里的 import 都不染；关键字分大小写，`Class`、`Def` 都是普通标识符；`it`、`var`、`record` 不是 Groovy 的词（`it` 是闭包隐式参数名、`var` 在 Groovy 里不存在、只有 def，`record` 是上下文关键字），不染；`$` 能进标识符，`$foo`、`$class` 都是合法标识符（`$` 后面跟关键字不染）；单引号字符串**不插值**——`'Hello $name'` 跑出来就是字面量 `$name`，`\$` 只是转义后的 `$`（和 Dart 不一样，Dart 的单引号串也不插值、但 Dart 没有这个说法）；单行字符串不能跨行——`'abc<换行>def'`、`"abc<换行>def"` 真编译器都报 Unexpected character，没闭合只染到行尾，下一行重新着色（和 Dart／C#／Swift／Go／Lua 一样）；三引号字符串 `'''...'''`／`"""..."""` 能跨行，`'''...'''` 不插值（`'''two ${name} here'''` 里的 `${name}` 就是字面量）、`"""..."""` 插值；插值字符串里 `${...}` 花括号计数、`"outer ${'inner $name'} end"` 嵌套串不提前结束外层串（内层是单引号串、不插值，跑出来就是 `outer inner $name end`）、`$name` 变量插值、`\$` 才是字面量美元符；**裸 `$` 是编译错**——`"cost is $5"` 真编译器报 token recognition error at: '5'，`"a $ b"`、`"a $"` 报 LexerNoViableAltException（和 Dart 一样），不是字面量；单引号串也是字符串，`'ab'` 合法（Groovy 没有字符字面量，和 C# 不一样——C# 报 CS1012）；`//` 行注释到行尾，`/* */` 块注释**不嵌套**（`/* outer /* inner */ int y = 1` 后面的代码照常编，只写一个 `*/` 的反例编不过，和 Java／C#／Go 一样、和 Dart／Rust／Swift 不一样），注释里的引号、关键字不当真，没闭合跑到文件尾；`@Deprecated`、`@CompileStatic` 是注解，整段蓝绿；`?.`、`*.`、`?:`、`==~`、`..` 这版都只当标点、不单独染。
- **数字和类型名这版不染**：`a = 42` 里的 42、`0xFF`、`0b101`、`1_000`、`1e10`、`1.5` 都是黑字（Groovy 里这些数字写法都合法，和 Dart 不一样——Dart 没有二进制字面量）；`Widget`、`BuildContext` 这些大写开头的类型名也是黑字（`String` 例外，放在内建类型表里）。等 MT 截图再定染不染。
- **几个写明的局限**：slashy 字符串这版不单独处理——`/[a-z]+/`、`$/.../$` 在 Groovy 里是存在的（探针验过），但这版按普通文本走，`/` 当除号，正则里的关键字可能误染（比如 `/for/` 里的 for 会染上蓝绿），已知缺口、不是闪退，以后再单开一版；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.gradle 文件（比如本仓库 hidden/ci-0.1.141/test-highlight.gradle）：def、class、import、if、else、for、return 蓝绿，字符串绿（单引号／双引号绿、三引号串整段绿、插值整段绿），`//` 与 `/* */` 注释灰，数字黑字。
- 点右上角 ⋮ → 语法：二十八行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 Groovy），选「Groovy」点确定：def 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.gradle 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 1027 例全过（v0.1.140 的 1013 例＋新加 Groovy 的 14 例）。
- 新旧 dex 逐字节对表：classes.dex 3,280,776 B（比 v0.1.140 多 432 B）；字符串 19773（+7：新增 10 条——`.gradle`、`: 0.1.141`、`GROOVY`、`GROOVY_KEYWORDS`、`highlightSql`、isGroovyIdentifierChar／scanGroovyBlockComment／scanGroovyStringAt／skipGroovyHole、新 R8 标记；去掉 3 条——`: 0.1.140`、`highlightTypeScript`、旧 R8 标记）、类型 4028 不变、proto 4562（+2：两个 R8 outline 桥接新签名形）、字段 12541（+2：GROOVY 枚举成员＋GROOVY_KEYWORDS 字段）、方法 16694（+6 净：4 个 Groovy 助手函数名在方法表里＋highlightSql 这轮没被 R8 内联＋2 个 ArscViewerKt outline 桥接方法、没了 highlightTypeScript（这轮被内联了）；highlightGroovy／scanGroovyQuotedString／scanGroovyTripleString 被 R8 内联进调用方、名不在表里）、类 3331 不变、dexdump 269,311 行（+92）；toString 方法数 546 不变（无新 data class）；六基线与 `)` 165 行（code 161＋annotation 4）E2E141 逐条对上。
- 打回包（Repack141）全过：dexdump 行数与新包一致；datatest.apk 打回后 apksigner＋aapt2 过，改过的 data 值在、删掉的两个不在。
- 包本身：APK 3,774,755 B，SHA-256 dd224d911d1f8657434d3badb6ab2b07653ca478aa0fa5b6b485779df602d8d9；aapt2：com.tuxunmanager.android、versionCode 142、versionName 0.1.141、targetSdk 35、MainActivity 可启动；apksigner：v2 true、v1 false，证书 SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5（测试钥 tuxuntest，没变）；zipalign 过。

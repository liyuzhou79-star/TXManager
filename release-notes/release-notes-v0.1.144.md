# TX管理器 v0.1.144

## 改了什么

- **打开.ex／.exs 文件有 Elixir 语法高亮了**：defmodule、def、defp、defmacro、do、end、if、unless、case、cond、for、with、import、alias、require、use、fn、try、rescue、after、receive、quote、raise、throw、super、when、and、or、not、in、true、false、nil、else、__MODULE__ 这些关键字蓝绿（Elixir 的关键字分大小写，`Def` 是普通标识符、不是 `def` 关键字，不染；`module`、`data`、`type`、`class`、`let`、`where`、`send` 都是合法变量名、根本不是关键字，也不染——`module = 1`、`send = 1` 都是合法代码），字符串 `"hi"` 绿，单引号字符列表 `'ab'` 绿，字符字面量 `?a`、`?\n` 绿，sigil `~s/.../`、`~w[...]a`、`~r/.../i`、`~c"..."` 绿，`:atom` 与 `@attribute` 蓝绿，`#` 行注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 Elixir**：现在三十一行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／纯文本。一个.txt 里贴了一段 Elixir，手动选「Elixir」就能着色看一眼；一个.ex 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.ex／.exs 也能看**：.ex、.exs 打开就有颜色；大写 `.EX` 也认；`.ex.bak` 还是纯文本，不会误认；`.eex`（Elixir 模板）这版不认，还是纯文本。

## 老实话

- **Elixir 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Elixir 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 Elixir 语法、拿真.ex 样例（Elixir 1.14.0 真编译器，elixirc 通过、跑起来输出对）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.ex 的截图来，下版按截图调色。
- **分词是照真.ex 样例验的**：关键字只认整词，`endless` 里的 end、`inform` 里的 in、`format` 里的 for 都不染；关键字分大小写，`Def`、`Module` 都是普通标识符；真保留字只有 19 个（do、end、fn、and、or、not、in、when、true、false、nil、else、after、catch、rescue、__MODULE__、__DIR__、__ENV__、__CALLER__，当变量名编不过），defmodule、def、defp、if、case、cond、for、with、import、alias、require 这些宏名都能当变量名（`defmodule = 1`、`def = 1` 全编得过），但派单点名要染、照染（Ruby 的 require 也是方法名、照样染，同款先例）；`?`／`!` 能进标识符尾，`empty?`、`save!` 都是一个名字，`?` 后面跟关键字不染；`$` 不是标识符字符（`$foo` 编不过），`$name` 在字符串里是字面量（没有 `$` 插值，和 Dart／Groovy 不一样）；双引号串与单引号字符列表**都能跨行**（串里裸换行编得过，和 Dart／C#／Groovy／Haskell 不一样）；插值 `#{...}` 整段绿（花括号计数、嵌套串不提前结束外层串、`"outer #{"inner #{x}"} end"` 编得过、插值里可以有 `#` 注释、插值里 `empty?` 后面的 `}` 不会被吞）；三引号 heredoc `"""..."""`／`'''...'''` 整段绿（能跨行、能插值）；单引号是字符列表不是单个字符，`'ab'` 编得过（和 Haskell／C#／Scala 不一样）；sigil 界符**不嵌套**（`~s(a (b) c)` 编不过，第一个 `)` 就关，里面括号要转义才编得过）、小写插值大写不插值（`~s/a #{1}/` 的值是 `a 1`，`~S/a #{1}/` 的值是字面量 `a #{1}`）、反斜杠只转义界符本身（`~S/a\/b/` 的值是 `a/b`，`~S/a\nb/` 的值是字面量 `a\nb`）；字符字面量 `?a`、`?\n`、`?\\`、`?\"`、`? `（空格也是字符）绿，`?` 后跟换行就是换行符字面量，文件尾单个 `?` 编不过；原子 `:foo`、`:foo?`、`:foo!`、`:"foo bar"`、`:'foo bar'` 蓝绿，引号原子会插值（`:"a#{1}b"` 的值是 `:a1b`），`foo: 1` 关键字列表里的 `foo:` 是原子、连冒号整段蓝绿，`::` 不是原子（`<<1::8>>` 里的 `::` 是位串操作符）；`@attribute` 蓝绿，`@` 后面跟空格照样是属性读（`x = @ foo` 编得过）；`#` 行注释灰，Elixir 没有块注释；`don't` 编不过（单引号开字符列表）。
- **数字和模块名这版不染**：`a = 42` 里的 42、`0xFF`、`0o17`、`0b101`、`1_000`、`1.5`、`1.0e10` 都是黑字（Elixir 里这些数字写法都合法；`1e10` 编不过——浮点指数前面必须有小数点；`.5`、`5.` 编不过）；`Enum`、`String`、`Greeter`、`MyApp.User` 这些大写开头的模块名也是黑字。等 MT 截图再定染不染。
- **几个写明的局限**：光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.ex 文件（比如本仓库 hidden/ci-0.1.144/test-highlight.ex）：defmodule、def、defp、do、end、if、case、cond、for、with、import、alias、require 蓝绿，字符串绿（双引号插值／三引号 heredoc／单引号字符列表绿），`:atom`／`@attribute` 蓝绿，`#` 注释灰，数字黑字。
- 点右上角 ⋮ → 语法：三十一行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 Elixir），选「Elixir」点确定：defmodule 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.ex 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 打开一个.hs：颜色照旧（module、import、where、let、in、if、then、else、case、of、do、data、type、class、instance、deriving、newtype 蓝绿，字符串绿，字符绿，`--` 与 `{- -}` 注释灰，数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测：全量 1080 例 0 失败（v0.1.143 的 1061 例＋新加 Elixir 的 19 例；SyntaxLanguageTest 327 例）。
- 新旧 dex 逐字节对表：classes.dex 3,284,288 → 3,287,480 B（+3,192）；字符串 19801 → 19833（+32：进 35 出 3——进的是 '.ex'、'.exs'、'ELIXIR'、'ELIXIR_KEYWORDS'、关键字（defmodule／def／defp／defmacro／defprotocol／defimpl／defrecord／defstruct／defcallback／defdelegate／defexception／defguard／defguardp／defoverridable／quote／unquote）、__MODULE__／__DIR__／__ENV__／__CALLER__、助手函数名（isElixirIdentifierChar／scanElixirQuotedString／scanElixirSigil／scanElixirStringAt／skipElixirHole）、': 0.1.144'＋新 R8 标记，出的是 ': 0.1.143'＋旧 R8 标记＋highlightGo（这轮被 R8 内联）；另 highlightSql／highlightSwift 回表里了，是 R8 轮次差异）；类型 4028 不变；方法原型 4562 → 4563（+1：Elixir 助手函数的新签名）；字段 12545 → 12547（+2：SyntaxLanguage.ELIXIR、ELIXIR_KEYWORDS）；方法 16699 → 16706（+7：进 8 出 1——进的是 5 个 Elixir 助手函数（isElixirIdentifierChar／scanElixirQuotedString／scanElixirSigil／scanElixirStringAt／skipElixirHole）＋highlightSql／highlightSwift 回表＋Character.isLowerCase，出的是 highlightGo 被内联；highlightElixir 和其余助手全被 R8 内联进调用方，和 Haskell 那轮一样）；类 3331 不变；dexdump 269,387 → 269,467 行（+80）；toString 按 dexdump 文本数 564，和 143 同法重数也是 564，不变（没加新 data class；143 笔记里的 566 是另一种数法）；六基线全对上（nativeCanvas 105／`(` 42／ModifierNodeElement 57／Invalid icon 1／AnimatorListener 0／ActivityResult 1），`)` 165 行不变（code 161＋annotation 4）。
- 打回包（Repack144）全过：exit=0（三个参数传全），打回包 dexdump 269,467 行、和新包逐行一致；apksigner＋aapt2 验过，删掉的数据值没了、留下的还在。
- 包本身：TXManager-v0.1.144.apk，3,775,023 B，sha256 a01f5673cd69e6a55b6b0d0099c67f3d62ad3d51797b9ff86749139c5a566d00，证书还是测试钥（SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5）；CI run 48362983387 第一轮就绿，job 148514283689。

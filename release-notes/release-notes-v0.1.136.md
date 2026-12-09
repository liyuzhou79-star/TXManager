# TX管理器 v0.1.136

## 改了什么

- **打开.rb 文件有 Ruby 语法高亮了**：def、class、module、if、else、elsif、end、require、return、begin、rescue、ensure、when、case、unless、while、until、for、yield、self、super、nil、true、false、BEGIN、END 这些关键字蓝绿（Ruby 的关键字分大小写，`Def`、`Class` 不染），require、require_relative、include、extend、puts、raise、lambda、proc 这些内建方法蓝绿，字符串 `"hi"` 绿，插值 `"Hello, #{name}!"` 整段绿，单引号字符串 `'hi'` 绿，`%w`／`%W`／`%q`／`%Q` 绿，`%i`／`%s` 蓝绿，Heredoc `<<~SQL ... SQL` 整段绿，反引号命令串 `` `echo hi` `` 绿，符号 `:sym`、`:sym?`、`:sym!`、`:sym=` 蓝绿，`@实例变量`、`@@类变量`、`$全局变量` 蓝绿，`#` 行注释和 `=begin`／`=end` 块注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 Ruby**：现在二十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／纯文本。一个.txt 里贴了一段 Ruby，手动选「Ruby」就能着色看一眼；一个.rb 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.rb 也能看**：.rb 打开就有颜色；大写 `.RB` 也认；`.rb.bak` 还是纯文本，不会误认。

## 老实话

- **Ruby 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Ruby 在 MT 里关键字／字符串／注释／符号／`@变量`／`$变量` 到底是什么颜色，我手头没有截图——这版分词是照 Ruby 语法、拿真.rb 样例（ruby 3.2.3 真解释器，ruby -c 0 错误、跑 0 退出）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。符号 `:sym` 和 `@var`／`@@var`／`$var` 这版先染关键字蓝绿，觉得不对味就发一张 MT 打开.rb 的截图来，下版按截图调色。
- **分词是照真.rb 样例验的**：关键字只认整词，`define` 里的 def、`endif` 里的 end、`functional` 里的 func、`variable` 里的 var、`classify` 里的 class、`guardian` 里的 guard 都不染；关键字分大小写，`Def`、`Class`、`DEF` 都不染（`Def`／`Class` 是常量名，方法里给它们赋值真解释器会报 dynamic constant assignment）；双引号字符串可以跨行——没闭合跑到文件尾，下一行还是绿（和 PHP 一样，和 Swift／Go 不一样）；字符串里的 def、`#` 都不当真；插值 `#{name}`、`#{a + b}`、`#{foo(bar)}` 整段留在绿 span 里不拆，插值里的花括号数对了才算完，插值里嵌套字符串 `"}"` 里的 `}` 不当真；单引号字符串也可以跨行，里面的 `#{}` 是字面量不插值，只有 `\\` 和 `\'` 两种转义；`%w[#{x}]` 不插值（值就是字面量 `"#{x}"`）、`%W[#{x}]` 插值，`%q` 单引号语义、`%Q` 双引号语义，`%i` 符号数组、`%s` 符号，分隔符 `(`／`[`／`{`／`<` 成对嵌套计数（`%w[a [b] c]` 里 `[b]` 是一项）、其他标点自配对，`%` 不带字母就是 `%Q`（`%(hello)`），`%` 后面跟空格或运算符时是取模不当字面量（`a % b`、`10 % 3`、`x %= 2`）；符号 `:sym`、`:sym?`、`:sym!`、`:sym=`、`:"quoted"`、`:'single'` 整段一档蓝绿，`::` 是作用域符不当符号，三元 `cond ? a : b` 里的 `:` 不当符号，hash 标签 `name: "x"` 里的 `name:` 不染（`:` 在名字后面），`:2` 不是符号（`cond ? 1 :2` 是三元、2 是 else 分支）；`@var`、`@@var`（先判 `@@` 再判 `@`，不然会拆成 `@` + `@var`）、`$var`、`$1`、`$$`、`$!`、`$@`、`$?`、`$~`、`$-w` 都染，`$` 后面不是这些时不当变量；`#` 注释里的关键字和引号不当真；`=begin`／`=end` 块注释只认行首第 0 列（缩进的 `=begin` 真解释器会报 syntax error），到 `=end` 行结束，没闭合跑到文件尾；Heredoc `<<~SQL`／`<<-EOS`／`<<'NOINTERP'` 整段绿（ opener 一个 span、内容加结束标识行又一个 span， opener 那行后面的代码还照常着色），`<<` 的结束标识必须在行首（缩进的报 can't find string），`<<-`／`<<~` 的可以缩进；`arr << 4`、`1 << 2` 是位移不当 Heredoc；反引号命令串整段绿、可跨行。
- **数字和类型名这版不染**：`a = 42` 里的 42、`1_000`、`0xFF`、`1.5`、`1e10`、`3.14r`、`2i` 都是黑字；`String`、`Greeter`、`JSON` 这些大写类型名／常量名也是黑字。等 MT 截图再定染不染。
- **几个写明的局限**：正则 `/…/` 这版不染（和除法 `10 / 2` 分不清，误染更糟）；字符字面量 `?a` 这版不染（三元 `cond ? a : b` 里的 `?` 会误伤）；`__END__` 之后的数据这版不染（当普通代码走）；一行里写两个 Heredoc 时（`foo(<<~A, <<~B)`）第二个染不上（当普通代码走）；`%=` 是取模赋值、不当百分号字面量的分隔符；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.rb 文件（比如本仓库 hidden/ci-0.1.136/test-highlight.rb）：def、class、module、if、else、end、require 蓝绿，字符串绿（双引号插值整段绿、单引号绿、%w 绿、Heredoc 整段绿），符号 `:sym` 蓝绿，`@var`／`@@var`／`$var` 蓝绿，`#` 与 `=begin`／`=end` 注释灰，数字黑字。
- 点右上角 ⋮ → 语法：二十四行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 Ruby），选「Ruby」点确定：def 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.rb 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 973 例全过（v0.1.135 的 961 例＋新加 Ruby 的 12 例）。
- 新旧 dex 逐字节对表：字符串 19678 → 19707（+29：新进 32——Ruby 关键字／内建／助手名／`.rb`／`=begin`／`=end`／`RUBY`／`RUBY_KEYWORDS`／`RUBY_BUILTINS`／版本号 0.1.136／R8 新 map id／R8 本轮改外联的 highlightJavaScript／highlightPhp／highlightRust 三个名字；出去 3——旧版本号、旧 R8 map id、highlightTypeScript（本轮被 R8 内联）；类型 4028 不变、方法原型 4560 不变、类 3331 不变；字段 12529 → 12532（+3：SyntaxLanguage.RUBY、RUBY_KEYWORDS、RUBY_BUILTINS）；方法 16668 → 16675（+7：新进 8——isRubyIdentifierChar／scanRubyBacktick／scanRubyDoubleString／scanRubyInterpolation／scanRubySingleString 五个 Ruby 助手＋本轮 R8 改外联的 highlightJavaScript／highlightPhp／highlightRust；出去 1——highlightTypeScript 被 R8 内联；highlightRuby 本身和 scanRubyPercentLiteral／scanRubyHeredoc／scanRubyBeginEndComment／isRubySymbolColon 也被 R8 内联了，不占方法数）；dexdump 行数 268939 → 269035（+96）；`)` 基线 165 不动；六目标逐条对上基线：nativeCanvas 105／`(` 42／ModifierNodeElement 57／Invalid icon 1／AnimatorListener 0／ActivityResult 1。
- 打回包（Repack136）全过：dexdump 行数 269035 与新包一致；datatest.apk 打回后 apksigner＋aapt2 过，改过的 data 值在、删掉的两个不在。
- 包本身：APK 4,042,235 B，sha256 2befca16476e02a6b4ef542f7fbaa59954e5d585f14ef60b878367ff667fc919，v2 签名（测试签名 CN=TuxunQR Test），zipalign 过，targetSdk 35，versionCode 137。

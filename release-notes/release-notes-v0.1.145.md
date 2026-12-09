# TX管理器 v0.1.145

## 改了什么

- **打开.c／.h 文件有纯 C 语法高亮了**：int、char、void、if、else、for、while、return、struct、typedef、sizeof、static、const、enum、union、extern、volatile、signed、unsigned、long、short、float、double、_Bool、restrict、inline 这些关键字蓝绿（C 的关键字分大小写，`Int` 是普通标识符、不是 `int` 关键字，不染；`bool`、`true`、`false`、`class`、`template`、`namespace`、`new`、`delete`、`nullptr`、`and`、`or`、`not` 在 C17 里全是普通标识符、根本不是关键字，也不染——`int bool = 1`、`int and = 1` 都是合法 C 代码），`#include`、`#define`、`#ifdef`、`#ifndef`、`#endif`、`#pragma`、`#if`、`#else`、`#elif`、`#undef` 这些预处理指令词蓝绿，头文件名 `<stdio.h>` 和字符串 `"hi"` 绿，字符字面量 `'a'`、`'\n'`、`'ab'` 绿，`//` 与 `/* */` 注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 C**：现在三十二行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／纯文本。一个.txt 里贴了一段 C，手动选「C」就能着色看一眼；一个.c 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.c／.h 也能看**：.c、.h 打开就有颜色；大写 `.C`、`.H` 也认；`.c.bak` 还是纯文本，不会误认；`.cs` 还是 C#，不会被 .c 抢走。**注意：.h 以前归 C/C++，这版起归纯 C**——.h 头文件 C 和 C++ 共用，纯 C 的关键字表更贴 .h 的常见写法；打开一个.cpp、.cc、.cxx、.hpp 还是 C/C++ 着色（class、template、namespace、nullptr、bool、true、false 蓝绿），一个.c 手动切「C/C++」也能看回 C++ 的颜色。

## 老实话

- **C 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，C 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 C 语法、拿真.c 样例（gcc 13.3.0 真编译器，-std=c17，编过、跑起来输出对）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.c 的截图来，下版按截图调色。
- **分词是照真.c 样例验的**：关键字只认整词，`integer` 里的 int、`character` 里的 char、`returning` 里的 return 都不染；关键字分大小写，`Int`、`Return`、`VOID` 都是普通标识符；C11 关键字一共 44 个（auto、break、case、char、const、continue、default、do、double、else、enum、extern、float、for、goto、if、inline、int、long、register、restrict、return、short、signed、sizeof、static、struct、switch、typedef、union、unsigned、void、volatile、while、_Bool、_Complex、_Imaginary、_Alignas、_Alignof、_Atomic、_Generic、_Noreturn、_Static_assert、_Thread_local，当变量名全编不过）；bool、true、false、class、template、namespace、new、delete、private、public、typename、virtual、friend、mutable、explicit、operator、this、try、catch、throw、nullptr、and、or、not、bitand、bitor、xor、compl 当变量名全编得过，全是普通标识符、不染（C++ 里它们是关键字，C 里不是——这是 C 和 C++ 表最大的不同）；双引号字符串绿，**不能裸跨行**（串里裸换行编不过），反斜杠换行续行合法（`"abc\<换行>def"` 编得过、值是 abcdef）；反斜杠转义（`\"`、`\\`、`\n`、`\x41`、`\u00e9` 全合法；注意 `\u0041` 编不过——通用字符名不能指基本字符集里的字符）；没闭合跑到行尾；前缀串 `L"..."`、`u8"..."`、`u"..."`、`U"..."` 整段绿（前缀字母本身只是普通标识符）；`//` 与 `/*` 在串里不当真；字符字面量 `'a'`、`'\n'`、`'\\'`、`'\''` 绿，多字符 `'ab'` 合法（实现定义，gcc 编得过、值 24930）、也染绿，空 `''` 编不过；`//` 行注释灰，到行尾结束；`/* */` 块注释灰，**不嵌套**（`/* /* */ int x = 1; */` 编不过，第一个 `*/` 就关，和 Rust／Swift／Scala／Haskell 不一样，和 C++／Java／Go 一样）；`#include` 后面的 `<...>` 或 `"..."` 头文件名整段绿，`#define` 的值里的字符串照旧染绿、宏名本身不染，`#` 前面可以有空格、指令词和 `#` 之间也可以有空格，`#` 必须是一行里第一个非空白记号（代码后面的 `#include` 编不过），未知指令词 `#foo` 编不过（高亮器不染它，只认表里的词），`#warning` 只警告、编得过，`#` 独占一行合法。
- **数字和类型名这版不染**：`a = 42` 里的 42、`0xFF`、`010`、`1.5`、`1e10`、`.5`、`5.`、`1L`、`2u`、`0b101` 都是黑字（C 里这些数字写法都合法；`1_000` 编不过——C 没有数字分隔符，和 Elixir／Rust／Go 不一样）；`size_t`、`Point`、`FILE`、`printf`、`strlen` 这些类型名和函数名也是黑字。等 MT 截图再定染不染。
- **几个写明的局限**：光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.c 文件（比如本仓库 hidden/ci-0.1.145/test-highlight.c）：int、char、void、if、else、for、while、return、struct、typedef 蓝绿，#include 蓝绿、<stdio.h> 绿，字符串绿，字符字面量绿，`//` 与 `/* */` 注释灰，数字黑字。
- 打开一个.h 文件：同样是 C 着色（以前是 C/C++ 着色，int、return 这些还是一样蓝绿，bool、class 这些词不再蓝绿）。
- 打开一个.cpp 文件：还是 C/C++ 着色（class、template、namespace、nullptr、bool、true、false 蓝绿）。
- 点右上角 ⋮ → 语法：三十二行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 C），选「C」点确定：int 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.c 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 一个.c 选「C/C++」点确定：bool、class 这些词变蓝绿（C++ 的表）；再选回「C」：又不染了。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。
- 打开一个.cpp：颜色照旧（#include 蓝绿、<stdio.h> 绿、int、return、class、template、nullptr 蓝绿，字符串绿，注释灰）。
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
- 打开一个.ex：颜色照旧（defmodule、def、defp、do、end、if、case、cond、for、with、import、alias、require 蓝绿，字符串绿（双引号插值／三引号 heredoc／单引号字符列表绿），`:atom`／`@attribute` 蓝绿，`#` 注释灰，数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测：全量 1094 例 0 失败（v0.1.144 的 1080 例＋新加 C 的 14 例；SyntaxLanguageTest 341 例）。
- 新旧 dex 逐字节对表：classes.dex 3,287,480 → 3,288,160 B（+680）；字符串 19833 → 19841（+8：进 12 出 4——进的是 ': 0.1.145'、'C_KEYWORDS'、'_Alignas'、'_Alignof'、'_Atomic'、'_Generic'、'_Noreturn'、'_Static_assert'、'_Thread_local'、'highlightGo'、'scanCPlusPlusDirective'＋新 R8 标记，出的是 ': 0.1.144'、'highlightCPlusPlus'、'highlightJavaScript'＋旧 R8 标记；highlightC 被 R8 内联进调用方，和 Elixir 那轮一样；highlightCPlusPlus／highlightJavaScript 这轮被内联，highlightGo／scanCPlusPlusDirective 回表里了，是 R8 轮次差异）；类型 4028 不变；方法原型 4563 不变；字段 12547 → 12549（+2：SyntaxLanguage.C、C_KEYWORDS）；方法 16706 不变；类 3331 不变；dexdump 269,467 → 269,475 行（+8）；toString 按 dexdump 文本数 564，和 144 同法重数也是 564，不变（没加新 data class；E2E 里 searchMethods(toString) 566 也是另一种数法，和 144 一致）；六基线全对上（nativeCanvas 105／`(` 42／ModifierNodeElement 57／Invalid icon 1／AnimatorListener 0／ActivityResult 1），`)` 165 行不变。
- 打回包（Repack145）全过：exit=0（三个参数传全），REPACK90_OK 3,793,112 B、REPACK90_DATA_OK 4,465 B，打回包 dexdump 269,475 行、和新包逐行一致；apksigner＋aapt2 验过，删掉的数据值没了、留下的还在。
- 包本身：TXManager-v0.1.145.apk，3,775,103 B，sha256 36032d20f05f1b78bc4e9970d909561c4cd58415d268bde06e9c748f29a23dd1，证书还是测试钥（SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5）；CI run 48373450285 第二轮绿（第一轮 48372415640 红在旧单测——推远端时漏了 SyntaxLanguageTest.kt，只推了 7 个文件，补推后绿），job 148551662579。

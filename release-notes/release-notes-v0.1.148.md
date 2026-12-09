# TX管理器 v0.1.148

## 改了什么

- **打开 .s／.asm 文件，汇编也染上了**：mov、add、sub、call、ret、jmp、push、pop、ldr、str 这些指令助记符蓝绿；x0–x30、w0–w30、sp、lr、pc、r0–r15、eax、ebx、ecx、edx 这些寄存器蓝绿；foo:、.L1: 这些标号蓝绿（冒号本身不染）；"hello, asm" 这种字符串绿；`//`、`/* */`、`;` 注释灰。`.S` 大写也认，.asm 也认。
- **数字和立即数还是黑字**：`mov x0, #0x10` 里的 x10 不染（它是 0x10 的一部分，不是 x10 寄存器），`mov x0, #42` 里的 42 不染，`0b1010` 里的 b1010 不染。
- **伪指令不染**：`.text`、`.globl`、`.int 42` 里的 int、`.ascii`、`.word` 都是黑字——点后面的词是伪指令名，不是助记符。
- **⋮ 菜单「语法」多了一行汇编**：现在三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，汇编在 Objective-C 之后、纯文本之前。打开一个 .txt 手动选「汇编」也能着色。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色（.mm 里 C++ 关键字照旧染），中英 strings 各加了 1 条（汇编／Assembly）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只搭了分词结构（630 个助记符的表、寄存器模式、标号、注释、字符串），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：630 个助记符每个词至少在一个目标上编成一条真指令（clang 18.1.3：aarch64 用 -mcpu=cortex-a57、armv7 用 -mcpu=cortex-a15、x86_64／i386 默认目标；GNU as 2.42：x86 用 --64／--32；探针 hidden/ci-0.1.148/probe-asm.py 全过）。寄存器范围也逐条验过：x0–x30／w0–w30、r0–r15、v0–v31、xmm0–xmm31／ymm0–ymm31／zmm0–zmm31、sp／lr／pc／fp／xzr／wzr／rip 全编得过；x31／w31 是 SP 的别名、r16 是 clang 的寄存器号取模怪癖（编出来是 rax），真代码里没有，故意不染；v32／q32／d32／s32／h32／b32／xmm32／ymm32／zmm32／eip 编不过，也不染。标号、注释、字符串、字符字面量、大小写、b.eq／beq、伪指令、0x10 全拿真汇编器验过。
- **有 7 个词故意不染**：bnv 是“branch never”，已废弃，clang 拒；insd／lodsd／outsd／scasd／stosd 是 Intel 写法，AT&T 里串指令的双字后缀是 l 不是 d（insl／lodsl／outsl／scasl／stosl 都在表里）；iretd 是 Intel 名字，AT&T 用 iret（在表里）。
- **两个已知小毛病**：`;` 在 clang 和 GNU as 里都是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰，所以 clang 文件里 `; nop` 这种真第二条指令会被错染灰；`#` 在 ARM 里是立即数（`mov x0, #1`），所以 `#` 保持黑字，x86 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）。A32 的 moveq／addne 这类条件后缀助记符不染，RISC-V 也不在这版里。
- **数字和类型名这版还是不染**：`mov x0, #42` 里的 42、`0x10`、`0b1010` 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。

## 真机验什么

- 打开一个 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：mov／add／str／ldr／ret／bl／b.eq／svc／subs／b.ne／ldrb／strb 蓝绿，x0／x1／x2／x3／w0／w1／sp 蓝绿，add_and_store／_start／loop／done／.L1／msg 蓝绿，"hello, asm" 绿，`//` 注释和 `/* */` 注释灰，#0x10 里的 x10 黑字，.text／.globl／.data／.asciz／.word 黑字，42 黑字。
- 打开一个 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：mov／add／test／je／call／jmp／dec／jne／xor／ret 蓝绿，%edi／%eax／%esi／%rdx／%rax／(%rsp) 里的 rsp 蓝绿，add_and_store／_start／loop／done／msg 蓝绿，"hello, asm" 绿，`#` 开头的注释行——`#` 本身黑字，行里没有撞上助记符表的词所以整行黑字（`#` 注释不染是已知小毛病）。
- 点右上角 ⋮ → 语法：三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行汇编，比如 `mov x0, x1`），选「汇编」点确定：mov、x0 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。
- 打开一个.c：颜色照旧（int、char、void、if、else、for、while、return、struct、typedef 蓝绿，#include 蓝绿、<stdio.h> 绿，字符串绿，字符字面量绿，注释灰，数字黑字；bool、class 这些词不染）。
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
- 打开一个.go：颜色照旧（func、package、import、var、const、type、struct、interface、if、for、range、return、defer、go、chan、map 蓝绿，string、int、bool、error 蓝绿，len、make、append、nil 这些内建函数和常量蓝绿，字符串绿，反引号 raw 字符串绿，字符绿，`//` 与 `/* */` 注释灰，数字黑字）。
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
- 打开一个.m：颜色照旧（@interface、id、nil、YES、NO、NSString、self、super、int、return 蓝绿，#import 蓝绿、头文件名绿，@"..." 字符串绿，字符字面量绿，注释灰，数字黑字；class、template、namespace、bool、true、false、try、catch、throw 这些 C++ 词不染）。
- 打开一个.mm：颜色照旧（@interface、id、nil、YES、NO、NSString、self、super、int、return 蓝绿，class、template、namespace、bool、true、false、try、catch、throw、new、delete、this、virtual、typename、friend、mutable、explicit、operator、nullptr、constexpr、using、static_assert、noexcept、decltype、dynamic_cast、static_cast、reinterpret_cast、private、protected、public、alignas、alignof、thread_local、and、or、not、xor、bitand、bitor、compl、not_eq、and_eq、or_eq、xor_eq 蓝绿，@encode(struct Point) 里的 Point、@protocol(Greetable) 里的 Greetable 蓝绿）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测：全量 1129 例 0 失败（v0.1.147 的 1119 例＋新加汇编的 10 例；SyntaxLanguageTest 376 例）。
- 新旧 dex 逐字节对表：strings 19870→20555（+685：687 进－2 出；608 个新表词＋79 个新标识符／寄存器名／条件码／扩展名／版本号等，22 个表词旧池里已有；出的 2 个是旧版本号和旧 R8 标记）；types 4028 不变、protos 4564 不变；fields 12554→12557（+3：ASSEMBLY_MNEMONICS／ASSEMBLY_COND_CODES／ASSEMBLY）；methods 16708→16714（+6：5 个 highlight 函数因 spansForLanguage 多了分支不再内联＋dropLast 新调用）；classes 3331 不变；dexdump 269,519→269,603 行。六目标基线全不动（nativeCanvas 105／`(` 42／ModifierNodeElement 57／Invalid icon 1／AnimatorListener 0／ActivityResult 1）、`)` 基线 165 不动（无新 data class）。方法／字段／注解普查只差三处：census56 int +1（dropLast 的 int 参数）、String +6（5 个 highlight 函数的 String 参数＋dropLast），census57 id +1（ASSEMBLY 枚举常量本身）；其余四份普查和 v0.1.147 包完全相同。
- 打回包（Repack148）全过：REPACK90_OK 3,826,083 B、REPACK90_DATA_OK 4,465 B；打回包 dex dexdump 269,603 行，与新包一致；apksigner v2 真。
- 包本身：APK 3,808,075 B，sha256 d5ba06c0797d421ee821d6bc39bc3579b90007ba87124a5794e46aea23b35b5e；aapt2 全对（com.tuxunmanager.android／versionCode 149／versionName 0.1.148／minSdk 29／targetSdk 35）；apksigner v2 真，证书 SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5；zipalign 过；CI run 48403676621 第一轮绿。

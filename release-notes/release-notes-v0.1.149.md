# TX管理器 v0.1.149

## 改了什么

- **RISC-V 汇编也染上了**：打开 RISC-V 的 .s 文件，addi、lw、sw、beq、jal、ret、call、li、mv、fence 这些指令助记符蓝绿；fence.i、c.addi、c.mv、vadd.vv、vle32.v、lr.w、amoadd.w、fadd.s、fclass.s 这些带点的助记符整段一起染（`c.addi` 不会只染一半）；a0–a7、t0–t6、s0–s11、f0–f31、fa0–fa7、ft0–ft11、fs0–fs11、x0–x31、v0–v31、sp、gp、tp、ra、fp、zero 这些寄存器蓝绿；foo:、.L1: 这些标号蓝绿；"hello, riscv" 这种字符串绿；`//`、`/* */`、`;` 注释灰。
- **x31 这版起染**：RISC-V 里 x31 是真寄存器 t6（v0.1.148 里 x31 是黑字，因为 AArch64 里 x31 是 SP 的别名、真代码只写 sp）。同一个高亮器分不出架构，只能一起染——A64 文件里 `mov x31, x0` 也跟着染了（它本来就能编成 mov sp, x0，不算错染）。w31、r16 还是黑字。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：RISC-V 文件和 A64／x86 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，A64 的 .s（test-highlight.s）和 x86 的 .s（test-highlight-x86.s）颜色照旧（只有 x31 变了），中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，RISC-V 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只搭了分词结构（336 个助记符的表、寄存器模式、标号、注释、字符串），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：336 个助记符每个词都在 rv64gcv 下编成一条真指令（clang 18.1.3：`--target=riscv64-linux-gnu -march=rv64gcv -mabi=lp64d -c`，一条目标盖 RV64I／M／A／F／D／C／V；探针 hidden/ci-0.1.149/probe-riscv.py 全过）。寄存器范围也逐条验过：x0–x31、f0–f31、a0–a7、t0–t6、s0–s11、ft0–ft11、fa0–fa7、fs0–fs11、sp、gp、tp、ra、fp、zero、v0–v31 全编得过；x32／f32／a8／t7／ft12／fa8／fs12／v32 编不过，也不染。标号、注释、字符串、字符字面量、大小写、带点助记符、伪指令、0x10 全拿真汇编器验过。s12 是个例外：它在 RISC-V 里编不过，但 AArch64 的 s 寄存器本来就到 31，共用高亮器分不出架构，所以 s12 也会染上色（和 x31 一个道理）。
- **有 6 个词故意不染**：c.flw／c.flwsp／c.fsw／c.fswsp／c.jal 是 RV32C 专属（RV64C 没有这几个）；pause 是 Zihintpause 扩展、不在 G 里（x86 表里本来就有 pause 这个词，所以 pause 照样染，不用新加）。
- **V 扩展这轮只做了核心**：vset*、单位步长读写（vle*／vse*／vlm／vsm）、整数／浮点算术（.vv／.vx／.vi／.vf）、移动（vmv*／vfmv*）、比较（vmseq／vmsne／vmslt／vmsle／vmsgt）、滑动（vslide*）、聚集（vrgather*）、合并压缩（vmerge／vcompress）、规约（vred*）、掩码逻辑（vmand／vmor／vmxor）和宽窄整数转换（vsext／vzext）都在表里；分段读写（vlseg*／vsseg*）、步长读写（vlse*／vsse*）、索引读写（vlxei*／vsxei*）、首错读写（vle*ff）、整寄存器读写（vl1re*）、浮点乘加（vfmacc*）、浮点宽窄转换（vfwcvt*／vfncvt*）、浮点规约（vfred*）这轮没进表，下一轮再走同一套探针补。
- **三个已知小毛病**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染，和 v0.1.148 的 x86 `#` 注释同款）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰（v0.1.148 同款）。clang 的 RISC-V 汇编器只认行首的 `/* */` 块注释，指令后面同行跟块注释编不过——高亮器照旧染灰，那行本来就编不过。
- **数字和类型名这版还是不染**：`addi a0, a0, 0x10` 里的 x10、`addi a0, a0, 42` 里的 42 都是黑字；标号引用（`j .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。

## 真机验什么

- 打开一个 RISC-V 的 .s 文件（比如本仓库 hidden/ci-0.1.149/test-highlight-riscv.s）：add／sub／mul／div／addi／addiw／addw／slli／slt／and／or／xor／lui／auipc／lw／sw／ld／sd／beq／bne／blt／jal／jalr／fence／fence.i／lr.w／sc.w／amoadd.w／flw／fsw／fadd.s／fmul.s／fcvt.w.s／fcvt.s.w／feq.s／fld／fsd／fadd.d／fdiv.d／c.addi／c.mv／c.add／c.lw／c.sw／c.beqz／c.j／vsetvli／vle32.v／vse32.v／vadd.vv／vadd.vx／vmv.v.v／vfadd.vv／call／li／mv／nop／ecall／ret 蓝绿，a0／a1／a2／t0／fa0／fa1／fa2／v0／v1／v2／sp 蓝绿，add_and_store／_start／done／msg 蓝绿，"hello, riscv" 绿，`#` 开头的注释行——`#` 本身黑字，行里没有撞上助记符表的词所以整行黑字（`#` 注释不染是已知小毛病）。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧，只有一处变了——x31 这版起染（原来黑字）。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 RISC-V 汇编，比如 `add a0, a1, a2`、`c.addi a0, 1`），选「汇编」点确定：add、a0、c.addi 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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

- 单测：全量 1136 例 0 失败（v0.1.148 的 1129 例＋新加 RISC-V 的 7 例；SyntaxLanguageTest 383 例）。
- 新旧 dex 逐字节对表：strings 20877（148 是 20555，+322：315 个新助记符词＋版本号、字段名、6 个寄存器字面量、R8 标记；方法名 highlightGroovy／highlightScala 一出一进是 R8 内联换位，Groovy／Scala 的关键词串都在包里，高亮照旧）；types 4028、protos 4564、methods 16714、classes 3331 全不动；fields 12558（+1：ASSEMBLY_DOTTED_MNEMONICS 新表）；dexdump 269,607 行（148 是 269,603 行，+4 行是新字段的条目）；六目标全不动（nativeCanvas 105／`(` 42／ModifierNodeElement 57／Invalid icon 1／AnimatorListener 0／ActivityResult 1），`)` 还是 165。
- 打回包（Repack149）全过：exit=0，打回包 dexdump 行数与新包一致（770,820 行）。
- 包本身：APK 3,808,075 B，sha256 248cb4fd94ee9170e113f50842e4f7dafdc66f0686a3e5f2d3250dc077b46fe8；aapt2 全对（com.tuxunmanager.android／versionCode 150／versionName 0.1.149／minSdk 29／targetSdk 35）；apksigner v2 真，证书 SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5；zipalign 过；CI run 48411175143 第一轮绿。

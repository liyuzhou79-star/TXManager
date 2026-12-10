# TX管理器 v0.1.163

## 改了什么

- **A64 的 SME／SME2 拿真汇编器逐条核查过了**：162 的 SVE／SVE2 做完了，SME（可伸缩矩阵扩展）／SME2 这些组还是同一类「真代码里天天出现、打开还是黑字」的缺口。这版拿 clang aarch64 探针逐条验完，基底 `--target=aarch64-linux-gnu -march=armv9-a+sme2 -c`，每组按特性开对应旗标验，结论是——
  - 14 个候选词，分 5 组：状态 2 个（smstart／smstop）、ZA 2 个（zero／addva）、外积 4 个（smopa／umopa／fmopa／bfmopa）、SME2 外积 2 个（usmopa／sumopa）、查表 2 个（luti2／luti4）；
  - **14 个全验过，掉队 2 个**：mova／movaz 不是助记符——ARM 手册里的 MOVA 操作，clang 自己汇编出来是 `mov`（`mov za0h.q[w12, 0], p0/m, z0.q`／`mov z0.q, p0/m, za0h.q[w12, 0]`），mov 表里早有了，不多染；
  - 操作数规矩：外积取两个谓词（`smopa za0.s, p0/m, p1/m, z0.b, z1.b`，只写一个编不过）；addva 也取两个谓词（`addva za0.s, p0/m, p0/m, z0.s`，一个编不过）、tile 只能是 .s（.d 要 +sme-i16i64，.h／.b 的 tile 没有）；fmopa 的 .s tile 接 .s 或 .h 输入（.h 是 FP16 扩成 FP32，编得过）、.b 输入要 +sme-f8f32、.d tile 要 +sme-f64f64、.d tile 接 .s 输入编不过；smopa 的 .d tile 接 .h 输入要 +sme-i16i64、接 .s 输入怎么都编不过；smstart／smstop 只取一个操作数（`smstart sm` 或 `smstart za`，两个一起写编不过）；luti2／luti4 的源要带段下标（`luti2 z0.b, zt0, z1[0]`，不带下标编不过）；`zero` 要加大括号（`zero {za0.s}`，裸写编不过）；ZA tile 的访存是大括号加横切形（`ld1w {za0h.s[w12, 0]}, p0/z, [x0]`，`{za0.s}` 这种写法编不过）；ZT0 的访存还是 `ldr`／`str`；
  - **这 12 个词补进表了**：以前打开 .s 文件、写到 smstart／smstop／zero／addva／smopa／umopa／fmopa／bfmopa／usmopa／sumopa／luti2／luti4 这些词是黑字，这版起蓝绿。已在表里的 add／mov／ld1w／st1w／fmla／sdot／smmla／bfdot／ldr／str 照旧染；smstartx／smstopx／zerox／movax／movazx／addvax／smopax／umopax／fmopax／bfmopax／usmopax／sumopax／fmlalbx／fmlaltx／bfmlalbx／bfmlaltx／luti2x／luti4x／sme／sme2／za 这 21 个近似词编不过、表里没有，不染；fmlalb／fmlalt／bfmlalb／bfmlalt 是 SVE2 的向量词（`fmlalb z0.s, z1.h, z2.h`，没有 ZA、没有谓词），162 就在表里了，裸的 fmlal／fmlall／bfmlal／bfmlall 根本没有。
- **za0／zt0 这版不染**：SME 行里 `za0.s`、`zt0` 的 tile 名和查表寄存器，扫描器只认 z／p／x／w／v／q／d／s／b／h 这些前缀，za／zt 不在里面，所以这版只染助记符、不染 tile 名和查表寄存器。想染得改寄存器表，那是另一版的事。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：SME／SME2 文件和系统级／扩展文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，A64 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（12 个 SME／SME2 词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：14 个候选词 5 组，12 个新加、掉队 2 个（mova／movaz 不是词）；边界全过；编码抽查 12 条全过（clang 18.0.4，NDK 里那把：`--target=aarch64-linux-gnu -march=armv9-a+sme2 -c` 为基底，特性组按需加旗标；探针 hidden/ci-0.1.163/probe-sme.py 全过，样例 test-highlight-sme.s 0 警告编过）。编码抽查里有几处是读真字节定的：smstart＝7f 47 03 d5、smstop＝7f 46 03 d5、zero＝11 00 08 c0、addva＝00 00 91 c0、smopa＝00 20 81 a0、umopa＝00 20 a1 a1、fmopa＝00 20 81 80、bfmopa＝00 20 81 81、usmopa＝00 20 81 a1、sumopa＝00 20 a1 a0、luti2＝20 00 cc c0、luti4＝20 10 ca c0。
- **三条只记事实、不进表**：162 没钉住的 ld1b／ld1h gather 形，这把 clang 里编不过（`ld1b z0.b, p0/z, [x0, z1.b, uxtw]` 报错，ld1w／ld1d／ld1sb 的 gather 形编得过）——备选方向到此为止，不再追；fmla／smlal 没有以 ZA 为目的的写法；系统里没有 aarch64 的 GAS（/usr/bin/as 是 x86-64 的），这版没有 GAS 交叉核对；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **三个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；**这版新记的**：`zero` 以前是 RISC-V 寄存器表里的词、染寄存器色，这版起先按助记符查表、染关键字色（两个都是蓝绿、颜色没变，只是归属换了）；za0／zt0 这版不染（见上）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1195 例全过（SyntaxLanguageTest 442 例，v0.1.162 的 1191＋4 新例）。

## 真机验什么

- 打开一个 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.163/test-highlight-sme.s）：smstart／smstop／zero／addva／smopa／umopa／fmopa／bfmopa／usmopa／sumopa／luti2／luti4 蓝绿，z0／z1／p0／p1 蓝绿（寄存器色），sme_demo 标号蓝绿，注释灰，.text／.globl 黑字；za0／zt0 这版不染，是黑字。
- 打开 162 的 SVE／SVE2 样例（hidden/ci-0.1.162/test-highlight-sve.s）：颜色照旧，ptrue／pfalse／ptest／punpklo／punpkhi／pnext／pfirst／cntp／cntd／cntw／cnth／cntb／incb／decb／inch／dech／incw／decw／incd／decd／incp／decp／sqincb／sqdecb／uqincb／uqdecb／sqincw／sqdecw／uqincw／uqdecw／sqinch／sqdech／uqinch／uqdech／sqincd／sqdecd／uqincd／uqdecd／sqincp／sqdecp／uqincp／uqdecp／whilelo／whilels／whilelt／whilele／whilehs／whilehi／whilege／whilegt／brka／brkb／brkn／brkpa／brkpb／brkas／brkbs／brkns／brkpas／brkpbs／rdvl／addvl／addpl／movprfx／index／sdiv／udiv／saddv／uaddv／andv／orv／eorv／cmpeq／cmpne／cmpgt／cmpge／cmplt／cmple／cmphi／cmpls／cmphs／cmplo／dupm／insr／splice／compact／clasta／clastb／lasta／lastb／fadda／faddv／fcmla／fcmne／fexpa／fmad／fmlalb／fmlalt／fmlslb／fmlslt／fmsb／fnmad／fnmla／fnmls／fnmsb／ftmad／histcnt／histseg／match／nmatch／ld1b／ld1h／ld1w／ld1d／ld1sb／ld1sh／ld1sw／ld1rb／ld1rh／ld1rw／ld1rd／ld1rsb／ld1rsh／ld1rsw／ldnt1b／ldnt1h／ldnt1w／ldnt1d／ldff1b／ldff1h／ldff1w／ldff1d／ldff1sb／ldff1sh／ldff1sw／ld2b／ld2h／ld2w／ld2d／ld3b／ld3h／ld3w／ld3d／ld4b／ld4h／ld4w／ld4d／st1b／st1h／st1w／st1d／stnt1b／stnt1h／stnt1w／stnt1d／st2b／st2h／st2w／st2d／st3b／st3h／st3w／st3d／st4b／st4h／st4w／st4d／prfb／prfh／prfw／prfd／sdot／udot／cdot／usdot／smmla／ummla／usmmla／cadd／cmla／sqrdcmlah／saba／uaba／sabd／uabd／sabalb／sabalt／uabalb／uabalt／sabdlb／sabdlt／uabdlb／uabdlt／saddlb／saddlt／uaddlb／uaddlt／ssublb／ssublt／usublb／usublt／saddlbt／ssublbt／smlalb／smlalt／smlslb／smlslt／umlalb／umlalt／umlslb／umlslt／sqdmlalb／sqdmlalt／sqdmlslb／sqdmlslt／sqrdmlah／sqrdmlsh／sqdmulh／sqrdmulh／sshllb／sshllt／ushllb／ushllt／adclb／adclt／sbclb／sbclt／srshl／urshl／uqrshl／sqrshl／srshr／urshr／sri／sli／sqrshrnb／sqrshrnt／sqshrnb／sqshrnt／uqrshrnb／uqrshrnt／uqshrnb／uqshrnt／sqrshrunb／sqrshrunt／rshrnb／rshrnt／shrnb／shrnt／sqshl／uqshl／eor3／bcax／bsl1n／bsl2n／nbsl／xar／pmullb／pmullt／sha512h／sha512h2／sha512su0／sha512su1／sm4e／sm4ekey／rax1／bdep／bgrp／tbx／ld1rob／ld1roh／ld1row／ld1rod／ld1rqb／ld1rqh／ld1rqw／ld1rqd／bfdot／bfmlalb／bfmlalt／bfmlslb／bfmlslt／bfmmla 蓝绿，z0／z1／z2／p0／p1／p2 蓝绿（寄存器色），sve_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 161 的系统级／扩展样例（hidden/ci-0.1.161/test-highlight-sysx.s）：颜色照旧，encls／enclu／enclv／xbegin／xend／xabort／xtest／tileloadd／tileloaddt1／tilestored／tilezero／tdpbssd／tdpbsud／tdpbusd／tdpbuud／tdpbf16ps／tdpfp16ps／aesenc128kl／aesdec128kl／aesenc256kl／aesdec256kl／aesencwide128kl／aesdecwide128kl／aesencwide256kl／aesdecwide256kl／encodekey128／encodekey256／loadiwkey／vpdpbusd／vpdpbusds／vpdpwssd／vpdpwssds／gf2p8affineqb／gf2p8affineinvqb／gf2p8mulb／xsave64／xrstor64／xsaves64／xrstors64／clac／stac／tpause／umonitor／umwait／movdir64b／movdiri／enqcmd／enqcmds／serialize／cldemote／wbnoinvd／pconfig／monitorx／mwaitx 蓝绿。
- 打开 160 的 FMA／CET 样例（hidden/ci-0.1.160/test-highlight-fma.s）：颜色照旧，vfmadd132pd／vfmaddps／endbr64／rdsspq 蓝绿。
- 打开 159 的 BMI 样例（hidden/ci-0.1.159/test-highlight-bmi.s）：颜色照旧，bzhi／pclmulhqhqdq 蓝绿。
- 打开 158 的 NEON 样例（hidden/ci-0.1.158/test-highlight-neon.s）：颜色照旧，addv／fmla／ld1／st1／ushl 蓝绿。
- 打开 157 的 SIMD 样例（hidden/ci-0.1.157/test-highlight-simd.s）：颜色照旧，addps／mulps／vaddps／vpermq／vpgatherdd 蓝绿。
- 打开 156 的 x87 余词样例（hidden/ci-0.1.156/test-highlight-x87rest.s）：颜色照旧，finit／fldcw／fprem／flds／fistpl 蓝绿。
- 打开 155 的 x87 样例（hidden/ci-0.1.155/test-highlight-x87.s）：颜色照旧，faddp／fchs／fcmovb／fild／fistp 蓝绿。
- 打开 154 的 x86 样例（hidden/ci-0.1.154/test-highlight-x86cond.s）：颜色照旧，cmovc／setc／jc 蓝绿。
- 打开 153 的 A64 样例（hidden/ci-0.1.153/test-highlight-a64condcmp.s）：颜色照旧，ccmp／ccmn／fccmp／fccmpe 蓝绿。
- 打开 152 的 A64 样例（hidden/ci-0.1.152/test-highlight-a64condsel.s）：颜色照旧，bl.eq 还是只有 bl 蓝绿。
- 打开 151 的 A32 样例（hidden/ci-0.1.151/test-highlight-a32cond.s）：颜色照旧。
- 打开 149 的 RISC-V 样例（hidden/ci-0.1.149/test-highlight-riscv.s）：颜色照旧。
- 打开 150 的 RISC-V 样例（hidden/ci-0.1.150/test-highlight-v150.s）：颜色照旧。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 SME／SME2 汇编，比如 `smstart`、`smopa za0.s, p0/m, p1/m, z0.b, z1.b`、`luti2 z0.b, zt0, z1[0]`、`zero {za0.s}`），选「汇编」点确定：smstart、smopa、luti2、zero 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

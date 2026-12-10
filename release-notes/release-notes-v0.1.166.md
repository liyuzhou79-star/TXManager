# TX管理器 v0.1.166

## 改了什么

- **SME2 多向量词这版拿真汇编器逐条核查过了，38 个漏网词补进表了**：165 递延的 52 个 SME2 多向量词＋下半 FP8 长转换 f1cvtl／f2cvtl／bf1cvtl／bf2cvtl（165 只验过上半 T 形），全部拿 clang aarch64 探针逐词验过，基底 `--target=aarch64-linux-gnu -march=armv9.4-a`，特性组按需加旗标，结论是——
  - 候选 56 个：165 递延的 52 个＋4 个下半 FP8 长转换；
  - **38 个验过**：外积谓词形 smops／sumops／umops／usmops（za0.s, p0/m, p1/m, z0.b, z1.b；另有 .h 输入、.d 瓦片形）、bmopa／bmops（za0.s, p0/m, p1/m, z0.s, z1.s）、fmops／bfmops（za0.h, p0/m, p1/m, z0.h, z1.h；另有 .s 瓦片形）；垂直点积 fvdot／bfvdot／svdot／uvdot（za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]）、fvdotb／fvdott（za.s[w8, 0, vgx4], { z0.b, z1.b }, z0.b[0]）、suvdot／usvdot（za.s[w8, 0, vgx4], { z0.b - z3.b }, z0.b[0]）；FP8 转换 f1cvt／f2cvt／bf1cvt／bf2cvt／f1cvtl／f2cvtl／bf1cvtl／bf2cvtl（{ z0.h, z1.h }, z0.b）；饱和窄化 sqcvt／sqcvtu／uqcvt（z0.h, { z0.s, z1.s }）、sqcvtn／sqcvtun／uqcvtn（z0.b, { z0.s - z3.s }）、sqrshr／sqrshru／uqrshr（z0.h, { z0.s, z1.s }, #16；另有四向量 #32 形）；解包 sunpk／uunpk（{ z0.h, z1.h }, z0.b）；宽化乘加 usmlall（za.s[w8, 0x0:0x3, vgx2], { z0.b, z1.b }, z0.b）；BF16 加减 bfadd／bfsub（za.h[w8, 0, vgx2], { z0.h, z1.h }），全部染蓝绿；
  - **18 个没验过**：MOP4 四分瓦片 12 个（bfmop4a／bfmop4s／fmop4a／fmop4s／smop4a／smop4s／sumop4a／sumop4s／umop4a／umop4s／usmop4a／usmop4s——`+sme2`／`+sme2p1` 下这把 clang 18 都报 "unrecognized instruction mnemonic"，`+sme2p2` 这个 march 词本身就不合法，这批指令要 LLVM 20 才加，等工具链跟上再说）、稀疏外积 TMOPA 6 个（bftmopa／ftmopa／stmopa／sutmopa／ustmopa／utmopa——ARM 官方语法 `ftmopa za0.s, { z0.s, z1.s }, z0.s, z20[0]` 在这把 clang 上第 2 操作数的花括号处报 "vector register expected"，单向量形、裸 z20、z20, #0、z20.s[0]、z20.b[0]、z28[0] 全编不过，操作数形式未知）——这些词不进表、不染。
  - **两处旧说法这版翻过来了**：165 说编不过的 4 个下半 FP8 长转换 f1cvtl／f2cvtl／bf1cvtl／bf2cvtl 这版以多向量组形编过了、进表了；158 说不是真指令的 sqrshr／uqrshr 这版以 SME2 多向量形（sqrshr z0.h, { z0.s, z1.s }, #16）编过了、进表了（NEON 形 `sqrshr v0.8b, v1.8b, #1` 还是编不过，但高亮器是按词染的，词进了表、NEON 形那行也会染）。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：SME2 多向量词文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，A64 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（38 个漏网词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：56 个候选词，38 个验过、18 个掉队；对照词 21／21、边界全过；编码抽查 12 条全过（clang 18.0.4，NDK 里那把：`--target=aarch64-linux-gnu -march=armv9.4-a` 为基底，特性组按需加旗标；探针 hidden/ci-0.1.166/probe-sme2.py 一轮全过，样例 test-highlight-sme2.s 63 行 0 警告编过，38 验过词＋21 对照词）。编码抽查是读真字节定的：smops＝10 20 81 A0、sqcvt＝00 E0 23 C1、svdot＝20 00 50 C1、f1cvt＝00 E0 26 C1、usmlall＝04 00 20 C1、sunpk＝00 E0 65 C1、bfadd＝00 1C E4 C1、suvdot＝38 80 50 C1、sqrshr＝00 D4 E0 C1、f1cvtl＝01 E0 26 C1、bmopa＝08 20 81 80、fvdotb＝00 08 D0 C1。
- **四条只记事实、不进表**：18 个掉队词（见上）；系统里没有 aarch64 的 GAS，无交叉核对；AVX-512 照旧不做（157 设计卡＋派单亲口）；165 掉队的 f1cvtl 谓词 SVE 形（f1cvtl z0.h, p0/m, z1.b）照旧编不过——165 掉队的原因正是没试多向量组形，这版组形编得过。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；**这版新记的**：裸 bc 会多染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染，和裸 al／cs 染成 x86 寄存器同款）；`za0.q`／`zt0.s`／`zt0.b` 里瓦片／查表名那半截还是会染（164 同款，是扫描器按点拆词的局限）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1208 例全过（SyntaxLanguageTest 455 例，v0.1.165 的 1204＋4 新例）。

## 真机验什么

- 打开 SME2 多向量样例（本仓库 hidden/ci-0.1.166/test-highlight-sme2.s）：smops／bmopa／fmops／bfmops／fvdot／svdot／suvdot／fvdotb／f1cvt／f1cvtl／sqcvt／sqcvtn／sqrshr／sunpk／usmlall／bfadd 蓝绿，za0／p0／p1／z0／z1／w8 蓝绿（寄存器色），sme2_demo 标号蓝绿，注释灰，.text／.globl 黑字；smop4a／ftmopa 这些掉队词是黑字。
- 打开 165 的 A64 通用组样例（hidden/ci-0.1.165/test-highlight-a64gen.s）：颜色照旧，cas／ldadd／stadd／swp／ldar／ld64b／st64bv／ld1q／cpye／sete／gcspushm／braa／autia／tstart／hint／wfet／setf8／irg／sm3ss1／fdot／fmlal／shll／bfmax 蓝绿，x0／x1／x2／z0／p0／v0／za0h／w12 蓝绿（寄存器色），a64gen_demo 标号蓝绿，注释灰，.text／.globl 黑字；addqv／cbble 这些掉队词是黑字。
- 打开 164 的 za／zt 样例（hidden/ci-0.1.164/test-highlight-za.s）：颜色照旧，za0／za1／za2／za3／za0h／za0v／za1h／za3h／za1v／za3v／zt0／裸 za 染寄存器色，addha 蓝绿。
- 打开 163 的 SME／SME2 样例（hidden/ci-0.1.163/test-highlight-sme.s）：颜色照旧，smstart／smstop／zero／addva／smopa／umopa／fmopa／bfmopa／usmopa／sumopa／luti2／luti4 蓝绿，z0／z1／p0／p1 蓝绿（寄存器色），sme_demo 标号蓝绿，注释灰，.text／.globl 黑字。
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
- 打开 152 的 A64 样例（hidden/ci-0.1.152/test-highlight-a64condsel.s）：颜色照旧，bl.eq 还是只有 bl 蓝绿；bc.eq 这版起 bc 那半截也蓝绿了。
- 打开 151 的 A32 样例（hidden/ci-0.1.151/test-highlight-a32cond.s）：颜色照旧。
- 打开 149 的 RISC-V 样例（hidden/ci-0.1.149/test-highlight-riscv.s）：颜色照旧。
- 打开 150 的 RISC-V 样例（hidden/ci-0.1.150/test-highlight-v150.s）：颜色照旧。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 A64 汇编，比如 `smops za0.s, p0/m, p1/m, z0.b, z1.b`、`svdot za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]`、`f1cvtl { z0.h, z1.h }, z0.b`、`usmlall za.s[w8, 0x0:0x3, vgx2], { z0.b, z1.b }, z0.b`），选「汇编」点确定：smops、svdot、f1cvtl、usmlall 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

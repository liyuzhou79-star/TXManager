# TX管理器 v0.1.165

## 改了什么

- **A64 通用组这版拿 ARM 手册整表再复扫了一遍，640 个漏网词补进表了**：152 到 164 是一轮一轮按专题补的（条件选择、条件比较、x86 条件、x87、SIMD、NEON、BMI、FMA、系统级、SVE、SME、za／zt 寄存器），这版把剩下的通用组——Base 指令、SIMD-FP、SME、SVE 四张手册清单，连同 capstone 5.0.7 的 AArch64 词表做交叉核对——全部拿 clang aarch64 探针逐词验过，基底 `--target=aarch64-linux-gnu -march=armv9-a -c`，特性组按需加旗标，结论是——
  - 候选 755 个：手册四张清单并集 1334 个词，去掉表里已有的 1871 个（A64 通用组当时 671 个），剩下 807 个，再递延 52 个 SME2 多向量词（见下）；
  - **640 个验过**：原子操作 cas／ldadd／stadd／swp 各族（casa／casal／ldadda／ldaddal／staddl……）、访存 ldar／ldur／stlr／ld64b／st64bv／ld1q／ld3q／stlur 各形、系统 hint／eret／wfet／setf8／tstart／irg／addg、MOPS 的 cpy／cpye／sete／seten／setet／setg 各形、GCS 的 gcspushm／gcspopm／gcsstr／gcsss1 各形、指针认证 autia／pacia／braa／blraa 各形、NEON 的 sm3ss1／fdot／fmlal／shll／bfmax／bfmin 各形、SVE 的 sclamp／famax／famin／bfclamp／addhnb 各形，全部染蓝绿；
  - **115 个没验过**：CBB／CBH 14 个（cbble／cbblo／cbbls／cbblt／cbge／cbhle……——2026-06 手册里有，这把 clang 18 报 "unrecognized instruction mnemonic"，工具链还没跟上）、QV 规约 13 个（addqv／andqv／eorqv／orqv／faddqv……——每种操作数写法都试过，目标总报 invalid operand）、LDT*／STT* 原子族和 ldtnp／ldtp／sttnp／sttp／ldap／ldapp／ldtxr／sttxr／stlp／stltxr（这把 clang 不认）、CHKFEAT／GCSB（词认得、操作数全不认）、DFB（只要 Armv8-R）、psb（`+spe` 旗标这把 clang 没有）、cfp／cosp／cpp／dvp（预测限制操作数没找到写法）、rprfm／ldnt1sb／ldnt1sh／ldnt1sw（gather 地址形没找到写法）、saddwb／ssubwb／uaddwb／usubwb 各形（加宽元素映射没找到写法）、FP8 下半长转换 f1cvtl／f2cvtl／bf1cvtl／bf2cvtl（上半形 f1cvtlt／f2cvtlt 验过了，下半形去 166）——这些词不进表、不染；
  - **52 个 SME2 多向量词递延到 v0.1.166**：bfmop4a／bfmop4s／fmop4a／fmops／ftmopa／fvdot／smop4a／smops／stmopa／sumop4a／umop4a／usvdot／uvdot／sqcvt／sqcvtn／uqcvt／uqrshr／sqrshr／usmlall……——都是取多向量组／ZA 瓦片组的操作数形，一版塞不下，166 单独一版探针验；
  - **bc.eq 这版起染 bc 半截了**：152 说 bc.eq 全不染（那时基底 march 下 18 个 bc.<cond> 全编不过）；这版探针验过 18 个 bc.<cond>（eq／ne／cs／hs／cc／lo／mi／pl／vs／vc／hi／ls／ge／lt／gt／le／al／nv）全编得过（`+hbc`），bc 以词干进表——`bc.eq` 染 bc 半截、.eq 不染，和 bl.eq 一个道理。裸 bc 会多染，是已知小局限（见下）。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：A64 通用组文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，A64 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（640 个漏网词＋bc 词干进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：755 个候选词，640 个验过、115 个掉队；边界 23 条全过；编码抽查 21 条全过（clang 18.0.4，NDK 里那把：`--target=aarch64-linux-gnu -march=armv9-a -c` 为基底，特性组按需加旗标；探针 hidden/ci-0.1.165/probe-a64gen.py 三轮全过，样例 test-highlight-a64gen.s 0 警告编过，640 验过词＋20 对照词）。编码抽查是读真字节定的：add＝20 00 02 8B、cas＝41 7C A0 C8、ldadd＝41 00 20 F8、cpye＝40 04 81 1D、setf8＝0D 08 00 3A、tstart＝60 30 23 D5、sclamp＝20 C0 02 44。
- **手册网上版会漏条目**：2026-06 的 Base 清单网页版里 ADD／ADDS／AND／LDR／STR／SUB／SDIV／UDIV 这些常用词没有独立条目（只出现在别名行里），CAS／SWP、MOPS、SM3、BRAA 整族都没有——候选清单是五份来源并集（Base 2026-06、SIMD-FP 2023-12、SME 2025-12、SVE 2025-06、capstone 5.0.7）加 ST*／STT* 别名行里点的 LD*／LDT* 目标词，不是单抓一版网页；capstone 里有 199 个词在手册转录和表里都没有，214 个手册词 capstone 5.0.7 还不认识（FP8／SVE2.1／SME2／GCS 这些新指令）。
- **四条只记事实、不进表**：MTE 的 march 拼法是 `+memtag`（不是 `+mte`）；WFET／WFIT 在 `-march=armv8.7-a` 基底下就编得过（`+wfxt` 旗标不存在）；SM3 指令开 `+sm4`；SETF8／SETF16 是裸指令（带操作数编不过）；系统里没有 aarch64 的 GAS（/usr/bin/as 是 x86-64 的），这版没有 GAS 交叉核对；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；**这版新记的**：裸 bc 会多染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染，和裸 al／cs 染成 x86 寄存器同款）；`za0.q`／`zt0.s`／`zt0.b` 里瓦片／查表名那半截还是会染（164 同款，是扫描器按点拆词的局限）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1204 例全过（SyntaxLanguageTest 451 例，v0.1.164 的 1200＋4 新例）。

## 真机验什么

- 打开 A64 通用组样例（本仓库 hidden/ci-0.1.165/test-highlight-a64gen.s）：cas／ldadd／stadd／swp／ldar／ld64b／st64bv／ld1q／cpye／sete／gcspushm／braa／autia／tstart／hint／wfet／setf8／irg／sm3ss1／fdot／fmlal／shll／bfmax 蓝绿，x0／x1／x2／z0／p0／v0／za0h／w12 蓝绿（寄存器色），a64gen_demo 标号蓝绿，注释灰，.text／.globl 黑字；addqv／cbble 这些掉队词是黑字。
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
- 打开一个.txt（里面贴几行 A64 汇编，比如 `cas x0, x1, [x2]`、`ldadd x0, x1, [x2]`、`cpye [x0]!, [x1]!, x2!`、`gcspushm x0`），选「汇编」点确定：cas、ldadd、cpye、gcspushm 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

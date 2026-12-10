# TX管理器 v0.1.169

## 改了什么

- **%tmm0–tmm7 瓦片寄存器染成寄存器色了**：161 那轮 AMX 的 10 个助记符（tileloadd／tileloaddt1／tilestored／tilezero／tdpbssd／tdpbsud／tdpbusd／tdpbuud／tdpbf16ps／tdpfp16ps）进了表，但 %tmm0–tmm7 一直保持黑字——那是 161 留下的已知缺口。这版把缺口补上了，全部拿 NDK r30 里 clang 21.0.0 探针逐号验过，基底 `--target=x86_64-linux-gnu -march=haswell -c`，AMX 旗标 -mamx-tile／-mamx-int8／-mamx-bf16／-mamx-fp16，结论是——
  - **8 个寄存器全验过**：tmm0／tmm1／tmm2／tmm3／tmm4／tmm5／tmm6／tmm7，每号 6 种写法全过——tilezero %tmmN（单操作数）、tileloadd (%rax), %tmmN（内存源＋tmm 目标）、tilestored %tmmN, (%rax)（tmm 源＋内存目标）、tdpbssd %tmmN 在三个操作数位置各一遍（tdpbssd 三个 tmm 操作数必须互不相同，探针第一轮给 tmm0／tmm1／tmm2 填了撞号的写法栽过一次，是探针写法 bug、不是寄存器问题，修成 (n+1)%8／(n+3)%8 填另外两个位置后 8/8 全过）；
  - **不染的写法**：tmm8／tmm9（报 invalid register name，tilezero／tdpbssd／tileloadd 三种形都验过）、裸 tmm、tmm00／tmm01（前导零写法，汇编器不认——tmm 分支里单独拦了一道，toIntOrNull 会把 "00" 算成 0，不拦就误染）、tmmx；
  - **大小写和 Intel 形**：TMM7／Tmm3／TDPBSSD 大写照旧染，Intel 形 tilezero tmm7／tdpbssd tmm0, tmm1, tmm2 编得过；
  - **161 的操作数形状复核**：tilezero 接内存、tdpbssd 只带 2 个操作数、tileloadd 接寄存器源、tilestored 内存当目标，全还是编不过——这版没动助记符表，形状没悄悄变；
  - **表一个字不动**：tmm 是寄存器前缀、不是助记符，不带点表 2663、带点表 347、合计 3010，全不动；以 tmm 开头的助记符一个没有，前缀不会误染助记符。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：AMX 文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（tmm0–tmm7 染成寄存器色），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：8 个寄存器、每号 6 种写法全过，掉队 0 个；对照词 tilezero／tileloadd／tdpbssd 编得过；边界 16 个全过（tmm8／tmm9／裸 tmm／tmm00／tmmx／大写／Intel 双轨／161 形状复核）；编码抽查 4 条全过且是读真字节定的：tilezero %tmm7＝c4 e2 7b 49 f8、tdpbssd %tmm7, %tmm6, %tmm5＝c4 e2 43 5e ee、tileloadd (%rax), %tmm7＝c4 e2 7b 4b 3c 20、tilestored %tmm7, (%rax)＝c4 e2 7a 4b 3c 20（clang 21.0.0，NDK r30 里那把；探针 hidden/ci-0.1.169/probe-tmm.py 全过，样例 test-highlight-tmm.s 52 行 0 警告编过，8 个寄存器 × 6 形；AMX 四个旗标在 clang 21 下全合法，GAS 交叉 tilezero／tdpbssd／tileloadd 全编得过）。
- **三条只记事实、不进表**：tmm 寄存器只在 AMX 指令里出现（tileloadd／tilezero／tdpb* 一家），别的指令接 %tmm0 编不过（161 已验），这是 AMX 操作数形状的事实，不是扫描器的事；剩下 15 个掉队词等 LLVM 22／NDK r31 出了再重探，这版不动；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；**这版新记的**：裸 bc 会多染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染，和裸 al／cs 染成 x86 寄存器同款）；`za0.q`／`zt0.s`／`zt0.b` 里瓦片／查表名那半截还是会染（164 同款，是扫描器按点拆词的局限）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1220 例全过（SyntaxLanguageTest 467 例，v0.1.168 的 1216＋4 新例）。

## 真机验什么

- 打开 AMX 瓦片寄存器样例（本仓库 hidden/ci-0.1.169/test-highlight-tmm.s）：%tmm0／%tmm1／%tmm2／%tmm3／%tmm4／%tmm5／%tmm6／%tmm7 蓝绿（寄存器色），tilezero／tileloadd／tilestored／tdpbssd 蓝绿，%rax 蓝绿（寄存器色），tmm_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 161 的系统级／扩展样例（hidden/ci-0.1.161/test-highlight-sysx.s）：颜色照旧，encls／enclu／enclv／xbegin／xend／xabort／xtest／tileloadd／tileloaddt1／tilestored／tilezero／tdpbssd／tdpbsud／tdpbusd／tdpbuud／tdpbf16ps／tdpfp16ps／aesenc128kl／aesdec128kl／aesenc256kl／aesdec256kl／aesencwide128kl／aesdecwide128kl／aesencwide256kl／aesdecwide256kl／encodekey128／encodekey256／loadiwkey／vpdpbusd／vpdpbusds／vpdpwssd／vpdpwssds／gf2p8affineqb／gf2p8affineinvqb／gf2p8mulb／xsave64／xrstor64／xsaves64／xrstors64／clac／stac／tpause／umonitor／umwait／movdir64b／movdiri／enqcmd／enqcmds／serialize／cldemote／wbnoinvd／pconfig／monitorx／mwaitx 蓝绿；**%tmm0／%tmm1／%tmm2 这版起也染蓝绿了**（161 那轮保持黑字）。
- 打开 168 的新工具链样例（hidden/ci-0.1.168/test-highlight-newclang.s）：颜色照旧，cbble／ldtadd／smop4a／ftmopa／aesemc／apas／bfscale／expand／fmmla／firstp／pmlal 蓝绿，x0／x1／x2／w0／w1／z0／z1／z2／z3／z16／z20／p0／p1／p2／za0 蓝绿（寄存器色），newclang_demo 标号蓝绿，注释灰，.text／.globl 黑字；autibza／cmlo／cmls／gcsb／ldap／pacibza／psb／shuh／stcph／stlp／stshh 这些掉队词还是黑字。
- 打开 167 的 165 掉队词样例（hidden/ci-0.1.167/test-highlight-leftovers.s）：颜色照旧，cfp／addqv／saddwb／sudot／madpt／ldnt1sb／fcvtnb／dupq／revd／psel／rprfm／brb／chkfeat 蓝绿，x0／x1／x16／v0／v1／z0／z1／z2／z3／p0／p1／p2／w12 蓝绿（寄存器色），leftovers_demo 标号蓝绿，注释灰，.text／.globl 黑字；gcsb 还是黑字（仍掉队）。
- 打开 166 的 SME2 多向量样例（hidden/ci-0.1.166/test-highlight-sme2.s）：颜色照旧，smops／svdot／f1cvt／sqcvt／sunpk／usmlall 蓝绿，za0／p0／p1／z0／z1／w8 蓝绿（寄存器色），sme2_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 165 的 A64 通用组样例（hidden/ci-0.1.165/test-highlight-a64gen.s）：颜色照旧，cas／ldadd／stadd／swp／ldar／ld64b／st64bv／ld1q／cpye／sete／gcspushm／braa／autia／tstart／hint／wfet／setf8／irg／sm3ss1／fdot／fmlal／shll／bfmax 蓝绿，x0／x1／x2／z0／p0／v0／za0h／w12 蓝绿（寄存器色），a64gen_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 164 的 za／zt 样例（hidden/ci-0.1.164/test-highlight-za.s）：颜色照旧，za0／za1／za2／za3／za0h／za0v／za1h／za3h／za1v／za3v／zt0／裸 za 染寄存器色，addha 蓝绿。
- 打开 163 的 SME／SME2 样例（hidden/ci-0.1.163/test-highlight-sme.s）：颜色照旧，smstart／smstop／zero／addva／smopa／umopa／fmopa／bfmopa／usmopa／sumopa／luti2／luti4 蓝绿，z0／z1／p0／p1 蓝绿（寄存器色），sme_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 162 的 SVE／SVE2 样例（hidden/ci-0.1.162/test-highlight-sve.s）：颜色照旧，ptrue／pfalse／ptest／punpklo／punpkhi／pnext／pfirst／cntp／cntd／cntw／cnth／cntb／incb／decb／inch／dech／incw／decw／incd／decd／incp／decp／sqincb／sqdecb／uqincb／uqdecb／sqincw／sqdecw／uqincw／uqdecw／sqinch／sqdech／uqinch／uqdech／sqincd／sqdecd／uqincd／uqdecd／sqincp／sqdecp／uqincp／uqdecp／whilelo／whilels／whilelt／whilele／whilehs／whilehi／whilege／whilegt／brka／brkb／brkn／brkpa／brkpb／brkas／brkbs／brkns／brkpas／brkpbs／rdvl／addvl／addpl／movprfx／index／sdiv／udiv／saddv／uaddv／andv／orv／eorv／cmpeq／cmpne／cmpgt／cmpge／cmplt／cmple／cmphi／cmpls／cmphs／cmplo／dupm／insr／splice／compact／clasta／clastb／lasta／lastb／fadda／faddv／fcmla／fcmne／fexpa／fmad／fmlalb／fmlalt／fmlslb／fmlslt／fmsb／fnmad／fnmla／fnmls／fnmsb／ftmad／histcnt／histseg／match／nmatch／ld1b／ld1h／ld1w／ld1d／ld1sb／ld1sh／ld1sw／ld1rb／ld1rh／ld1rw／ld1rd／ld1rsb／ld1rsh／ld1rsw／ldnt1b／ldnt1h／ldnt1w／ldnt1d／ldff1b／ldff1h／ldff1w／ldff1d／ldff1sb／ldff1sh／ldff1sw／ld2b／ld2h／ld2w／ld2d／ld3b／ld3h／ld3w／ld3d／ld4b／ld4h／ld4w／ld4d／st1b／st1h／st1w／st1d／stnt1b／stnt1h／stnt1w／stnt1d／st2b／st2h／st2w／st2d／st3b／st3h／st3w／st3d／st4b／st4h／st4w／st4d／prfb／prfh／prfw／prfd／sdot／udot／cdot／usdot／smmla／ummla／usmmla／cadd／cmla／sqrdcmlah／saba／uaba／sabd／uabd／sabalb／sabalt／uabalb／uabalt／sabdlb／sabdlt／uabdlb／uabdlt／saddlb／saddlt／uaddlb／uaddlt／ssublb／ssublt／usublb／usublt／saddlbt／ssublbt／smlalb／smlalt／smlslb／smlslt／umlalb／umlalt／umlslb／umlslt／sqdmlalb／sqdmlalt／sqdmlslb／sqdmlslt／sqrdmlah／sqrdmlsh／sqdmulh／sqrdmulh／sshllb／sshllt／ushllb／ushllt／adclb／adclt／sbclb／sbclt／srshl／urshl／uqrshl／sqrshl／srshr／urshr／sri／sli／sqrshrnb／sqrshrnt／sqshrnb／sqshrnt／uqrshrnb／uqrshrnt／uqshrnb／uqshrnt／sqrshrunb／sqrshrunt／rshrnb／rshrnt／shrnb／shrnt／sqshl／uqshl／eor3／bcax／bsl1n／bsl2n／nbsl／xar／pmullb／pmullt／sha512h／sha512h2／sha512su0／sha512su1／sm4e／sm4ekey／rax1／bdep／bgrp／tbx／ld1rob／ld1roh／ld1row／ld1rod／ld1rqb／ld1rqh／ld1rqw／ld1rqd／bfdot／bfmlalb／bfmlalt／bfmlslb／bfmlslt／bfmmla 蓝绿，z0／z1／z2／p0／p1／p2 蓝绿（寄存器色），sve_demo 标号蓝绿，注释灰，.text／.globl 黑字。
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
- 打开一个.txt（里面贴几行 AMX 汇编，比如 `tileloadd (%rax), %tmm0`、`tilezero %tmm7`、`tdpbssd %tmm0, %tmm1, %tmm2`），选「汇编」点确定：tileloadd、tilezero、tdpbssd 和 %tmm0／%tmm1／%tmm2／%tmm7 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

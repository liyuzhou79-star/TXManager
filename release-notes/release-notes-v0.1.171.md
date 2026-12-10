# TX管理器 v0.1.171

## 改了什么

- **za／zt 瓦片名后面跟了不存在的点后缀、整串不再误染了**：164 起就记在账上的小问题——`za0.q`、`zt0.s` 这种编不过的写法，基名那半截（za0／zt0）原来还会染成寄存器色。这版在寄存器匹配处加了一道点后缀检查，全部拿 NDK r30 里 clang 21.0.0 探针逐个后缀验过，结论是——
  - **195 格矩阵全过**：4 个基名 × 30 个后缀全扫（za0 瓦片、za0h 片形、zt0、裸 za；后缀 a–z 加 `2`／`16b`／`s2`／`ss`），再加 10 个基名 × 7 个后缀抽查（za1–za3、za0v、za1h／za1v、za2h／za2v、za3h／za3v）和 5 格大写——47 个真后缀全编得过、148 个无效后缀全编不过、6 个无后缀对照全染；
  - **合法后缀是按基名分的、不是按种类分的**：瓦片 za0 带 b／d／h／s，za1 带 d／h／s，za2／za3 只带 d／s；片形 za0h／za0v 带 b／d／h／q／s，za1h／za1v 带 d／h／q／s，za2h／za2v／za3h／za3v 只带 d／q／s；裸 za 只带 d／h／s（多向量指令专用：fvdot za.s、svdot za.d、bfadd za.h）；zt0 一个后缀都不带。口诀：b 只在 za0、h 只在 za0–za1、s／d 全瓦片和片形都带、q 只在片形上、zt0 什么都不带；
  - **修前现状**：148 个无效后缀原来全染（就是这版修的 bug），47 个真后缀原来也全染（修完必须继续染，一个不少）；大写也一样——ZA0.S／ZA0H.Q／ZA.S 编得过、照旧染，ZA0.Q／ZT0.S／ZA1.B 编不过、这版起不染了；多字后缀（za0.2／za0.s2／za0.16b）整串都不染；点后面什么都没有（za0.）不算后缀、基名照旧染；za0.q: 开头也不是标号、整串不染；
  - **只动寄存器匹配逻辑**：检查只在寄存器那条分支上问一句（za／zt 的词才看后面的点后缀，z0.b／p0／v0.16b／x0 这些一律不看），助记符分支、带点助记符分支、b.eq 分支、条件助记符分支一个字没动；**词表一个字不动**：不带点表 2663、带点表 347、合计 3010，全不动。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（za／zt 后面跟了不存在的点后缀、整串不再染成寄存器色），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：195 格矩阵全过（47 个真后缀全编得过、148 个无效后缀全编不过）；染色现状是拿真高亮函数跑的（不是手抄逻辑）：修前 148 个无效后缀全染、47 个真后缀全染；样例文件 hidden/ci-0.1.171/test-highlight-zazt.s 是探针按矩阵结果自动生成的（50 行＝3 行头＋44 行真写法＋luti2 zt0＋zero {za}＋ret），按 MAX 目标编过、0 警告。探针 hidden/ci-0.1.171/probe-zazt-suffix.py 全过，清单在 verified-table-zazt-suffix.txt。
- **三条只记事实、不进表**：剩下 15 个掉队词等 LLVM 22／NDK r31 出了再重探，这版不动；AVX-512 照旧不做（157 设计卡＋派单亲口）；NDK r30 复用 168 下好的那份，没重新下载。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；裸 bc 会多染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染，和裸 al／cs 染成 x86 寄存器同款）。**这版修掉的**：`za0.q`／`zt0.s`／`zt0.b` 里瓦片／查表名那半截不再误染了（164 起记的账、这版结了：148 个无效后缀整串不染，47 个真后缀照旧染）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1228 例全过（SyntaxLanguageTest 475 例，v0.1.170 的 1224＋4 新例）。

## 真机验什么

- 打开 za／zt 点后缀样例（本仓库 hidden/ci-0.1.171/test-highlight-zazt.s）：za0／za0h／za0v／za1／za1h／za1v／za2／za2h／za2v／za3／za3h／za3v／裸 za／zt0 蓝绿（寄存器色），zero／ld1b／ld1d／ld1h／mov／ld1w／svdot／fvdot／luti2／ret 蓝绿，z0／z1／z3／p0／w8／w12／x0 蓝绿，注释灰。
- 再打开一段手写的 za／zt 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zazt_demo:
      zero {za0.q}
      zero {za0.s}
      luti2 z0.b, zt0.s, z1[0]
      luti2 z0.b, zt0, z1[0]
      zero {za1.b}
      zero {za1.s}
      fvdot za.q[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]
      fvdot za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]
      mov za0h.q[w12, 0], p0/m, z0.q
      zero {za}
  ```
  za0.q／zt0.s／za1.b／za.q 整串黑字不染，za0／za1／za／za0h／zt0／z0／z1／p0／w8／w12 蓝绿（寄存器色），zero／luti2／fvdot／mov 蓝绿，zazt_demo 标号蓝绿。
- 打开前导零样例（本仓库 hidden/ci-0.1.170/test-highlight-leadzero.s）：x0／w0／v0／q0／d0／s0／h0／b0／z0／p0／xmm0／ymm0／zmm0／r0／r8／r8d／za0／za0h／zt0／tmm0／f0／a0／t0／ft0／fa0／fs0 蓝绿（寄存器色），mov／ldr／str／add／ptrue／movaps／vmovaps／tilezero／luti2／zero 蓝绿，注释灰。
- 再打开一段手写的前导零样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  leadzero_demo:
      mov x00, x0
      mov x0, x1
      add z00.b, p0/m, z0.b, z1.b
      ptrue p00.b
      ptrue p0.b
      tilezero %tmm00
      tilezero %tmm0
      mov %r00d, %eax
      mov %r8d, %eax
      ldr q00, [x0]
      ldr q0, [x0]
  ```
  x00／z00／p00／tmm00／r00d／q00 黑字不染，x0／x1／z0／z1／p0／tmm0／r8d／q0／eax 蓝绿（寄存器色），mov／add／ptrue／tilezero／ldr 蓝绿，leadzero_demo 标号蓝绿。
- 打开 169 的 AMX 瓦片寄存器样例（hidden/ci-0.1.169/test-highlight-tmm.s）：颜色照旧，%tmm0–%tmm7 蓝绿（寄存器色），tileloadd／tilezero／tdpbssd 蓝绿，tmm8 黑字，tmm00 黑字。
- 打开 168 的新工具链样例（hidden/ci-0.1.168/test-highlight-newclang.s）：颜色照旧，cbble／ldtadd／smop4a／ftmopa／aesemc／apas／bfscale／expand／fmmla／firstp／pmlal 蓝绿，x0／x1／x2／w0／w1／z0／z1／z2／z3／z16／z20／p0／p1／p2／za0 蓝绿（寄存器色），newclang_demo 标号蓝绿，注释灰，.text／.globl 黑字；autibza／cmlo／cmls／gcsb／ldap／pacibza／psb／shuh／stcph／stlp／stshh 这些掉队词还是黑字。
- 打开 167 的 165 掉队词样例（hidden/ci-0.1.167/test-highlight-leftovers.s）：颜色照旧，cfp／addqv／saddwb／sudot／madpt／ldnt1sb／fcvtnb／dupq／revd／psel／rprfm／brb／chkfeat 蓝绿，x0／x1／x16／v0／v1／z0／z1／z2／z3／p0／p1／p2／w12 蓝绿（寄存器色），leftovers_demo 标号蓝绿，注释灰，.text／.globl 黑字；gcsb 还是黑字（仍掉队）。
- 打开 166 的 SME2 多向量样例（hidden/ci-0.1.166/test-highlight-sme2.s）：颜色照旧，smops／svdot／f1cvt／sqcvt／sunpk／usmlall 蓝绿，za0／p0／p1／z0／z1／w8 蓝绿（寄存器色），sme2_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 165 的 A64 通用组样例（hidden/ci-0.1.165/test-highlight-a64gen.s）：颜色照旧，cas／ldadd／stadd／swp／ldar／ld64b／st64bv／ld1q／cpye／sete／gcspushm／braa／autia／tstart／hint／wfet／setf8／irg／sm3ss1／fdot／fmlal／shll／bfmax 蓝绿，x0／x1／x2／z0／p0／v0／za0h／w12 蓝绿（寄存器色），a64gen_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 164 的 za／zt 样例（hidden/ci-0.1.164/test-highlight-za.s）：颜色照旧，za0／za1／za2／za3／za0h／za0v／za1h／za3h／za1v／za3v／zt0／裸 za 染寄存器色，addha 蓝绿。
- 打开 163 的 SME／SME2 样例（hidden/ci-0.1.163/test-highlight-sme.s）：颜色照旧，smstart／smstop／zero／addva／smopa／umopa／fmopa／bfmopa／usmopa／sumopa／luti2／luti4 蓝绿，z0／z1／p0／p1 蓝绿（寄存器色），sme_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 162 的 SVE／SVE2 样例（hidden/ci-0.1.162/test-highlight-sve.s）：颜色照旧，ptrue／pfalse／ptest／punpklo／punpkhi／pnext／pfirst／cntp／cntd／incb／decb／whilelo／brka／brkn／rdvl／addvl／movprfx／sdiv／udiv／saddv／fadd／fmla／fcvtzs／ld1b／ld1w／st1w／sdot／udot／smmla／cadd／cmla／saba／sabdlb／saddlb／eor3／xar／pmullb／aese／sha256h／sha512h／sm4e／rax1／bdep／ld1rob／ld1rqb／bfdot／bfmlalb 蓝绿，z0／z1／z2／p0／p1／p2 蓝绿（寄存器色），sve_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 161 的系统级／扩展样例（hidden/ci-0.1.161/test-highlight-sysx.s）：颜色照旧，encls／enclu／enclv／xbegin／xend／xabort／xtest／tileloadd／tileloaddt1／tilestored／tilezero／tdpbssd／tdpbf16ps／aesenc128kl／aesdec256kl／aesencwide128kl／encodekey128／loadiwkey／vpdpbusd／vpdpwssd／gf2p8affineqb／gf2p8mulb／xsave64／xrstor64／clac／stac／tpause／umonitor／umwait／movdir64b／movdiri／enqcmd／enqcmds／serialize／cldemote／wbnoinvd／pconfig／monitorx／mwaitx 蓝绿；%tmm0／%tmm1／%tmm2 染蓝绿（169 那轮起染了）。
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
- 打开一个.txt（里面贴几行汇编，比如 `mov x00, x0`、`mov x0, x1`、`tilezero %tmm0`），选「汇编」点确定：mov、tilezero 和 %tmm0 染，x00 黑字不染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

# TX管理器 v0.1.174

## 改了什么

- **10 个 RISC-V Zbc／Zbs 助记符进表了**：173 的下一站，进位乘法（Zbc）＋单比特操作（Zbs）。候选一共 11 个，清单由探针定、不手猜，11 个全验得过，其中 1 个早已在表里（bext，x86 那边先占了），10 个新词进表：
  - **Zbc 进位乘法**（`clmul a0, a1, a2`，无进位乘低位；`clmulh a0, a1, a2`，高位；`clmulr a0, a1, a2`，反向高位）；
  - **Zbs 单比特操作**（`bclr／binv／bset a0, a1, a2`，寄存器形单比特清／反／置；`bclri／binvi／bseti a0, a1, 5`，立即数形，位号 0..63 是 6 位立即数；`bexti a0, a1, 5` 同样 0..63；`bext a0, a1, a2` 早已在表里，这版没动它）；
  - **词表**：不带点 2691→2701、带点 356 不动、合计 3047→3057。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，RISC-V 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了词表（10 个新词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：NDK r30 的 clang 21.0.0（173 用的系统 clang 18.1.3 已不在本机上，find / 全盘找过，一个 clang 都没有），`--target=riscv64-linux-gnu -march=rv64gc_zbc_zbs -mabi=lp64d -c`。探针跑了两轮：第一轮候选名写错了——按 Bitmanip 0.92 草案的旧名 sbset／sbclr／sbinv／sbext（＋i 形）写了 8 个，全掉队，clang 报 `unrecognized instruction mnemonic, did you mean: bset, bseti?`；定罪是候选名本身写错了，不是工具链缺扩展——定稿时这组改叫 bset／bclr／binv／bext（RISC-V ISA 手册 B 扩展章实测，clang 的 did-you-mean 也只给 bset／bseti）。改成 b* 重探后一轮全绿：11 个候选全验过。对照：不带 _zbc／_zbs 时 clmul／bset／bseti 全编不过、基底 add 照旧过；近似词 11 个（词＋x）全编不过；大写 11／11 编过；编码抽查 11／11 钉死（readelf -x .text 读头 4 字节，两次重编一字节不差）；另用 NDK r31 Beta 1 的 clang 23.0.1 交叉验，同一份样例文件一次编过。样例文件 hidden/ci-0.1.174/test-highlight-zbczbs.s 是探针自动生成的（27 行＝11 个词＋12 个对照＋头尾），按 march 编过、0 警告。
- **三条只记事实、不进表**：剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；旧草案拼法 sbset／sbclr／sbinv／sbext（＋i 形）汇编器根本不认、不是掉队词，是写错的候选名，不进表；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；裸 bc 会多染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染，和裸 al／cs 染成 x86 寄存器同款）。**这版新记的**：`gcsb`／`psb`／`gic` 裸着写也染（词进了表，扫描器只认词、不认操作数；裸形编不过是汇编器的事，着色器不管）；`add.uwx` 只染 `add.uw` 那段、`x` 黑字，`sext.b.z` 也只染 `sext.b`（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`s12` 会染（A64 s-前缀到 31，RISC-V s0–s11 是子集，共享扫描器分不出来，149 的教训）；`bseti`／`clmul` 裸着写也染（词进了表，扫描器不认操作数）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1240 例全过（SyntaxLanguageTest 487 例，v0.1.173 的 1236＋4 新例）。

## 真机验什么

- 打开 Zbc／Zbs 样例（本仓库 hidden/ci-0.1.174/test-highlight-zbczbs.s）：clmul／clmulh／clmulr／bclr／bclri／bexti／binv／binvi／bset／bseti 蓝绿（助记符色），bext／sh1add／cpop／max／min／rev8／xnor 蓝绿，a0／a1／a2 蓝绿，注释灰。
- 再打开一段手写的近似词样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zbczbs_near:
      clmulx a0, a1, a2
      bsetx a0, a1, a2
      sbset a0, a1, a2
      sbclr a0, a1, a2
      clmul a0, a1, a2
      bset a0, a1, a2
  ```
  clmulx／bsetx／sbset／sbclr 黑字不染，clmul／bset 蓝绿，zbczbs_near 标号蓝绿，a0／a1／a2 蓝绿（寄存器色）。
- 打开 173 的 Zba／Zbb 样例（hidden/ci-0.1.173/test-highlight-zbazbb.s）：颜色照旧，sh1add／sh2add／sh3add／add.uw／sh1add.uw／sh2add.uw／sh3add.uw／slli.uw／clzw／cpop／cpopw／ctzw／max／maxu／min／minu／rev8／rolw／rori／roriw／rorw／xnor／orc.b／sext.b／sext.h／zext.h 蓝绿，andn／orn／clz／ctz／rol／ror 蓝绿，a0／a1／a2 蓝绿，注释灰。
- 打开 172 的 r31 样例（hidden/ci-0.1.172/test-highlight-r31.s）：颜色照旧，gcsb／gic／gicr／gsb／ldap／ldapp／psb／shuh／stcph／stlp／stshh 蓝绿，autibza／pacibza／cmlo／cmls 黑字不染。
- 打开 171 的 za／zt 点后缀样例（hidden/ci-0.1.171/test-highlight-zazt.s）：za0／za0h／za0v／za1／za1h／za1v／za2／za2h／za2v／za3／za3h／za3v／裸 za／zt0 蓝绿（寄存器色），zero／ld1b／ld1d／ld1h／mov／ld1w／svdot／fvdot／luti2／ret 蓝绿，z0／z1／z3／p0／w8／w12／x0 蓝绿，注释灰；za0.q／zt0.s／za1.b 整串黑字不染。
- 打开 170 的前导零样例（hidden/ci-0.1.170/test-highlight-leadzero.s）：x0／w0／v0／q0／d0／s0／h0／b0／z0／p0／xmm0／ymm0／zmm0／r0／r8／r8d／za0／za0h／zt0／tmm0／f0／a0／t0／ft0／fa0／fs0 蓝绿（寄存器色），mov／ldr／str／add／ptrue／movaps／vmovaps／tilezero／luti2／zero 蓝绿，注释灰。
- 打开 169 的 tmm 样例（hidden/ci-0.1.169/test-highlight-tmm.s）：颜色照旧，%tmm0–%tmm7 蓝绿。
- 打开 168 的新工具链样例（hidden/ci-0.1.168/test-highlight-newclang.s）：颜色照旧，cbble／ldtadd／smop4a／ftmopa／aesemc／apas／bfscale／expand／fmmla／firstp／pmlal 蓝绿，cmlo 黑字不染，gcsb 蓝绿。
- 打开 167 的 165 掉队词样例（hidden/ci-0.1.167/test-highlight-leftovers.s）：颜色照旧，addqv／saddwb／sudot／madpt／ldnt1sb／fcvtnb／dupq／revd／psel／fcvtxn2／rprfm／brb／chkfeat／cfp／shll2／ldap1／dfb／fmmla 蓝绿，gcsb 蓝绿。
- 打开 166 的 SME2 多向量样例（hidden/ci-0.1.166/test-highlight-sme2.s）：颜色照旧。
- 打开 165 的 A64 通用组样例（hidden/ci-0.1.165/test-highlight-a64gen.s）：颜色照旧。
- 打开 164 的 za／zt 样例（hidden/ci-0.1.164/test-highlight-za.s）：颜色照旧。
- 打开 163 的 SME／SME2 样例（hidden/ci-0.1.163/test-highlight-sme.s）：颜色照旧。
- 打开 162 的 SVE／SVE2 样例（hidden/ci-0.1.162/test-highlight-sve.s）：颜色照旧。
- 打开 161 的系统级／扩展样例（hidden/ci-0.1.161/test-highlight-sysx.s）：颜色照旧，encls／enclu／enclv／xbegin／xend／xabort／xtest／tileloadd／tileloaddt1／tilestored／tilezero／tdpbssd／tdpbf16ps／aesenc128kl／aesdec256kl／aesencwide128kl／encodekey128／loadiwkey 蓝绿。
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
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本。
- 打开一个.txt（里面贴几行汇编，比如 `mov x00, x0`、`mov x0, x1`、`tilezero %tmm0`），选「汇编」点确定：mov、tilezero 和 %tmm0 染，x00 黑字不染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件换一个再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

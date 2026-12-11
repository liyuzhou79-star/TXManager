# TX管理器 v0.1.178

## 改了什么

- **58 个 A32 VFP 标量浮点助记符进表了**：177 的下一站，汇编线回 A32——VFP/NEON 队列约 58 个缺词（155 计划里的约数），这版先做 VFP 浮点那一半：标量浮点算术／比较／转换类，外加同一章里的数据处理移动（vmov）。候选一共 61 个带点词＋19 个裸词干＋4 个裸 vmov 传送形，清单由探针定、不手猜，58 个新词进表：
  - **VFP 算术**（`vadd.f32 s0, s1, s2`／`vsub`／`vmul`／`vdiv`／`vnmul`／`vmla`／`vmls`／`vnmla`／`vnmls`，.f64 用 d 寄存器；VFPv3，一共 18 个）；
  - **VFP 融合乘加**（`vfma.f32 s0, s1, s2`／`vfms`／`vfnma`／`vfnms`，VFPv4；不带 vfpv4 编不过，一共 8 个）；
  - **VFP 二元**（`vabs.f32 s0, s1`／`vneg`／`vsqrt`，.f32 s 形／.f64 d 形；裸 `vsqrt` 编出来就是 vsqrt.f32，所以裸 vsqrt 也进表，一共 6 个）；
  - **VFP 比较**（`vcmp.f32 s0, s1`／`vcmpe`，另有 `vcmp.f32 s0, #0.0` 立即数形，同一个词，一共 4 个）；
  - **VFP 转换**（`vcvt.f32.f64 s0, d1`／`vcvt.f64.f32 d0, s1` 精度互转；`vcvt.f32.s32`／`vcvt.f32.u32`／`vcvt.s32.f32`／`vcvt.u32.f32`／`vcvt.f64.s32`／`vcvt.f64.u32`／`vcvt.s32.f64`／`vcvt.u32.f64` 整型互转；`vcvtb.f32.f16`／`vcvtt.f32.f16`／`vcvtb.f16.f32`／`vcvtt.f16.f32` 半精度；`vcvtr.s32.f32`／`vcvtr.u32.f32`／`vcvtr.s32.f64`／`vcvtr.u32.f64` 就近舍入取整，一共 18 个）；
  - **VFP 移动**（`vmov.f32 s0, s1`／`vmov.f64 d0, d1` VFP 寄存器之间；裸 `vmov s0, r0`／`vmov r0, s0`／`vmov d0, r0, r1`／`vmov r0, r1, d0` 核↔VFP 传送，裸 vmov 也进表，一共 2 个带点＋1 个不带点）；
  - **词表**：不带点 2738→2740、带点 358→414、合计 3096→3154。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，178 的 A32 VFP 样例新加，177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，A32 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了词表（58 个新词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：NDK r30 的 clang 21.0.0，armv7 `--target=armv7-linux-gnueabi -mcpu=cortex-a15 -mfpu=vfpv4 -c`，vfpv3 基底对照走 `-mfpu=vfpv3`。探针三轮全绿：61 个带点候选 56 个过，5 个掉队（vadd.f16／vcmp.f16——标量半精度算术要 full half-float，armv7 上没有；vcvt.f16.f32／vcvt.f32.f16——clang 只认 vcvtb／vcvtt 写法；vsel.f32——vsel 必须带条件码）；裸词干 19/19 编不过（vadd／vsub／vmul／vdiv／vnmul／vmla／vmls／vnmla／vnmls／vfma／vfms／vfnma／vfnms／vabs／vneg／vcmp／vcmpe／vcvt／vcvtr——A32 VFP 数据处理指令要带精度后缀）；裸 vmov 四种传送形 4/4 编过；裸 vsqrt s 形＋d 形都编过。对照：不带 vfpv4 时 vfma／vrintz／vselge／vminnm／vrintr 全编不过、基底 vadd／vcvt／vcmp 照旧过；近似词 58 个（带点词干末字母改 x／裸词＋x）全编不过且不在表里；大写 58/58 编过；编码抽查 61/61 钉死（readelf -x .text 读头 4 字节，两次重编一字节不差）；另用 NDK r31 Beta 1 的 clang 23.0.1 交叉验，同一份样例文件一次编过。样例文件 hidden/ci-0.1.178/test-highlight-a32vfp.s 是探针自动生成的（78 行＝58 个词＋12 个对照＋头尾），按 march 编过、0 警告。
- **四条只记事实、不进表**：剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；vrint 一族／vsel 一族／vminnm／vmaxnm 不是 VFPv4，是 ARMv8 的 A32 浮点指令（clang 明说 instruction requires: FPARMv8），已在 fp-armv8 目标下验过 26/26 编过、编码 26/26 钉死，留给下一批 A32（ARMv8）做；NEON 向量指令排在 VFP 之后，下一批；A32 VFP 传送／系统指令（vldr／vstr／vldm／vstm／vpush／vpop／vmrs／vmsr）下一批；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；裸 bc 会多染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染，和裸 al／cs 染成 x86 寄存器同款）。**这版新记的**：`vsqrt`／`vmov` 裸着写也染（词进了表，扫描器只认词、不认操作数——这两个裸形是真词，vsqrt 编出来就是 vsqrt.f32）；`vadd.f32x` 只染 `vadd.f32` 那段、`x` 黑字（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`vaddeq.f32` 不染（条件码贴在词干上的 VFP 写法汇编器认、着色器不认——dotted 扫描只认表里的整词，已知局限）；`vadd`／`vcmp`／`vcvt` 裸着写不染（后缀是必需的，这版没进表）；`gcsb`／`psb`／`gic` 裸着写也染（词进了表，扫描器只认词、不认操作数；裸形编不过是汇编器的事，着色器不管）；`add.uwx` 只染 `add.uw` 那段、`x` 黑字，`sext.b.z` 也只染 `sext.b`（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`s12` 会染（A64 s-前缀到 31，RISC-V s0–s11 是子集，共享扫描器分不出来，149 的教训）；`bseti`／`clmul` 裸着写也染（词进了表，扫描器不认操作数）；`zip`／`unzip`／`pack` 裸着写也染（词进了表，扫描器不认操作数；zip／unzip 还是 RV32 专属，rv64 代码里写了也染——着色器不分 RV32／RV64）；`aes32esi`／`sha512sig0h`／`sm4ed`／`aes64ks1i` 裸着写也染（词进了表，扫描器不认操作数；aes32*／sha512 高低半／旋转形还是 RV32 专属，rv64 代码里写了也染——着色器不分 RV32／RV64）；`czero.eqz`／`czero.nez` 裸着写也染（词进了表，扫描器不认操作数）；`czero.eqzx` 只染 `czero.eqz` 那段、`x` 黑字（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`pause` 裸着写也染（词进了表，扫描器不认操作数——pause 本来就没有操作数）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1256 例全过（SyntaxLanguageTest 503 例，v0.1.177 的 1252＋4 新例）。

## 真机验什么

- 打开 A32 VFP 样例（本仓库 hidden/ci-0.1.178/test-highlight-a32vfp.s）：vadd.f32／vadd.f64／vsub.f32／vmul.f32／vdiv.f32／vfma.f32／vabs.f32／vsqrt.f32／vcmp.f32／vcmpe.f32／vcvt.f32.f64／vcvtb.f32.f16／vmov.f32／vmov.f64 蓝绿（助记符色），裸 vmov／vsqrt 蓝绿，s0／s1／s2／d0／d1／d2／r0／r1／r2 蓝绿，注释灰。
- 再打开一段手写的近似词样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  a32vfp_near:
      vadx.f32 s0, s1, s2
      vcmx.f32 s0, s1
      vmovx s0, r0
      vsqrtx s0, s1
      vadd.f16 s0, s1, s2
      vcvt.f16.f32 s0, s1
      vsel.f32 s0, s1, s2
      vadd.f32 s0, s1, s2
      vcmp.f32 s0, s1
      vmov s0, r0
      vsqrt s0, s1
  ```
  vadx.f32／vcmx.f32／vmovx／vsqrtx／vadd.f16／vcvt.f16.f32／vsel.f32 黑字不染，vadd.f32／vcmp.f32／vmov／vsqrt 蓝绿，a32vfp_near 标号蓝绿，s0／s1／s2／r0 蓝绿（寄存器色）。
- 打开 177 的 Zicond 样例（hidden/ci-0.1.177/test-highlight-zicond.s）：颜色照旧，czero.eqz／czero.nez／pause 蓝绿，sh1add／cpop／max／min／xnor／bset 蓝绿，a0／a1／a2 蓝绿，注释灰。
- 打开 176 的 Zk* 样例（hidden/ci-0.1.176/test-highlight-zk.s）：颜色照旧，aes64ds／aes64dsm／aes64es／aes64esm／aes64im／aes64ks1i／aes64ks2／sha256sig0／sha256sig1／sha256sum0／sha256sum1／sha512sig0／sha512sig1／sha512sum0／sha512sum1／sm3p0／sm3p1／sm4ed／sm4ks 蓝绿（助记符色），sh1add／cpop／max／min／xnor／bset 蓝绿，a0／a1／a2 蓝绿，注释灰。
- 打开 176 的 RV32 样例（hidden/ci-0.1.176/test-highlight-zk-rv32.s）：颜色照旧，aes32dsi／aes32dsmi／aes32esi／aes32esmi／sha512sig0h／sha512sig0l／sha512sig1h／sha512sig1l／sha512sum0r／sha512sum1r 蓝绿，add 蓝绿，a0／a1／a2 蓝绿。
- 打开 175 的 Zbk* 样例（hidden/ci-0.1.175/test-highlight-zbk.s）：颜色照旧，brev8／pack／packh／packw／xperm4／xperm8 蓝绿，clmul／clmulh／rev8／sh1add／cpop／max／min／xnor／bset 蓝绿，a0／a1／a2 蓝绿，注释灰。
- 打开 175 的 RV32 样例（hidden/ci-0.1.175/test-highlight-zbk-rv32.s）：颜色照旧，zip／unzip 蓝绿，add 蓝绿，a0／a1／a2 蓝绿。
- 打开 174 的 Zbc／Zbs 样例（hidden/ci-0.1.174/test-highlight-zbczbs.s）：颜色照旧，clmul／clmulh／clmulr／bclr／bclri／bexti／binv／binvi／bset／bseti 蓝绿，bext／sh1add／cpop／max／min／rev8／xnor 蓝绿，a0／a1／a2 蓝绿，注释灰。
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

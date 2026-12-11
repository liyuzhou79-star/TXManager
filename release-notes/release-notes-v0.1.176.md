# TX管理器 v0.1.176

## 改了什么

- **29 个 RISC-V Zk* 助记符进表了**：175 的下一站，标量密码学扩展（Zkn／Zknh／Zks／Zkr），Zk* 到这版齐了。候选一共 29 个，清单由探针定、不手猜，29 个全验得过，其中 0 个早已在表里，29 个新词进表：
  - **Zkn NIST AES**（`aes32dsi／aes32dsmi／aes32esi／aes32esmi a0, a1, a2, bs`，RV32 专属四元形，bs 字节选择 0..3；`aes64ds／aes64dsm／aes64es／aes64esm a0, a1, a2`，RV64 专属三元形；`aes64im a0, a1`，RV64 专属二元形；`aes64ks1i a0, a1, rnum`，RV64 专属，rnum 轮常数号 0..10；`aes64ks2 a0, a1, a2`，RV64 专属三元形）；
  - **Zknh SHA-2**（`sha256sig0／sha256sig1／sha256sum0／sha256sum1 a0, a1`，XLEN 不分二元形；`sha512sig0／sha512sig1／sha512sum0／sha512sum1 a0, a1`，RV64 专属二元形；`sha512sig0h／sha512sig0l／sha512sig1h／sha512sig1l／sha512sum0r／sha512sum1r a0, a1, a2`，RV32 专属三元形，高低半／旋转形）；
  - **Zks 商密**（`sm4ed／sm4ks a0, a1, a2, bs`，XLEN 不分四元形，bs 0..3；`sm3p0／sm3p1 a0, a1`，XLEN 不分二元形）；
  - **Zkr 0 个新词**——熵源只有 seed CSR，读它走通用 csrr，不进表；
  - **词表**：不带点 2709→2738、带点 356 不动、合计 3065→3094。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，RISC-V 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了词表（29 个新词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：NDK r30 的 clang 21.0.0，rv64 `--target=riscv64-linux-gnu -march=rv64gc_zkn_zknh_zks_zkr -mabi=lp64d -c`，rv32 `--target=riscv32-linux-gnu -march=rv32gc_zkn_zknh_zks_zkr -mabi=ilp32 -c`。探针一轮全绿：29 个候选全验过，0 掉队，0 已在表里。对照：不带 _zkn／_zknh／_zks／_zkr 时 aes64es／sm4ed／sha256sum0 全编不过、基底 add 照旧过；aes32dsi／sm4ed 只给三个操作数编不过；bs 是 0..3（3 编得过、4 报 invalid operand）；aes64ks1i 的 rnum 是 0..10（10 编得过、11 报 range [0, 10]）；aes64ks2 只给两个操作数、aes64im 给三个操作数、sha256sig0 只给一个操作数、sha512sig0h 只给两个操作数全编不过；RV32／RV64 专属互斥钉死（aes32esi、sha512sig0h 在 rv64 下编不过、rv32 下编得过；sha512sig0、aes64es 反过来）；RV32 专属 10 个（aes32* ×4、sha512sig0h／sig0l／sig1h／sig1l／sum0r／sum1r ×6——消除法第 1 轮一次删 10 行，rv32 重验全放回），RV64 专属 11 个（aes64* ×7、sha512sig0／sig1／sum0／sum1 ×4），XLEN 不分 8 个（sha256* ×4、sm3p0／sm3p1、sm4ed／sm4ks）；近似词 29 个（词＋x）全编不过；大写 29／29 编过；编码抽查 29／29 钉死（readelf -x .text 读头 4 字节，两次重编一字节不差）；另用 NDK r31 Beta 1 的 clang 23.0.1 交叉验，两份样例文件一次编过。样例文件 hidden/ci-0.1.176/test-highlight-zk.s 是探针自动生成的（35 行＝19 个词＋12 个对照＋头尾，rv64 样例不含 RV32 专属词），另起 test-highlight-zk-rv32.s（15 行，rv32 目标），都按 march 编过、0 警告。
- **三条只记事实、不进表**：剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；aes32*／sha512 高低半／旋转形是 RV32 专属（rv64 代码里写了汇编器不认），但着色器不分 RV32／RV64，词进了表就染——和 `zip`／`unzip` 是同一个道理；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；裸 bc 会多染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染，和裸 al／cs 染成 x86 寄存器同款）。**这版新记的**：`gcsb`／`psb`／`gic` 裸着写也染（词进了表，扫描器只认词、不认操作数；裸形编不过是汇编器的事，着色器不管）；`add.uwx` 只染 `add.uw` 那段、`x` 黑字，`sext.b.z` 也只染 `sext.b`（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`s12` 会染（A64 s-前缀到 31，RISC-V s0–s11 是子集，共享扫描器分不出来，149 的教训）；`bseti`／`clmul` 裸着写也染（词进了表，扫描器不认操作数）；`zip`／`unzip`／`pack` 裸着写也染（词进了表，扫描器不认操作数；zip／unzip 还是 RV32 专属，rv64 代码里写了也染——着色器不分 RV32／RV64）；`aes32esi`／`sha512sig0h`／`sm4ed`／`aes64ks1i` 裸着写也染（词进了表，扫描器不认操作数；aes32*／sha512 高低半／旋转形还是 RV32 专属，rv64 代码里写了也染——着色器不分 RV32／RV64）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1248 例全过（SyntaxLanguageTest 495 例，v0.1.175 的 1244＋4 新例）。

## 真机验什么

- 打开 Zk* 样例（本仓库 hidden/ci-0.1.176/test-highlight-zk.s）：aes64ds／aes64dsm／aes64es／aes64esm／aes64im／aes64ks1i／aes64ks2／sha256sig0／sha256sig1／sha256sum0／sha256sum1／sha512sig0／sha512sig1／sha512sum0／sha512sum1／sm3p0／sm3p1／sm4ed／sm4ks 蓝绿（助记符色），sh1add／cpop／max／min／xnor／bset 蓝绿，a0／a1／a2 蓝绿，注释灰。
- 再打开 RV32 样例（本仓库 hidden/ci-0.1.176/test-highlight-zk-rv32.s）：aes32dsi／aes32dsmi／aes32esi／aes32esmi／sha512sig0h／sha512sig0l／sha512sig1h／sha512sig1l／sha512sum0r／sha512sum1r 蓝绿（助记符色），add 蓝绿，a0／a1／a2 蓝绿。
- 再打开一段手写的近似词样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zk_near:
      aes64esx a0, a1, a2
      sm4edx a0, a1, a2, 0
      sha256sum0x a0, a1
      aes64es a0, a1, a2
      sm4ed a0, a1, a2, 0
      sha256sum0 a0, a1
  ```
  aes64esx／sm4edx／sha256sum0x 黑字不染，aes64es／sm4ed／sha256sum0 蓝绿，zk_near 标号蓝绿，a0／a1／a2 蓝绿（寄存器色）。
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

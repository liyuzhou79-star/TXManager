# TX管理器 v0.1.183

## 改了什么

- **8 个 x86 MPX 指令助记符进表了**：161 那版掉队的 8 个词——bndmk／bndmov／bndcl／bndcu／bndcn／bndldx／bndstx／bnd，这版用 GNU as（GAS）重新探了一遍，GAS 认的就是真指令，8 个全进表；x86 MPX 到这版齐了：
  - **建界**（`bndmk (%rax), %bnd0`；内存在前、bnd 在后；Intel 语法是 `bndmk bnd0, [rax]`，bnd 在前、内存在后，两边编出来的字节同一串）；
  - **传送**（`bndmov %bnd0, %bnd1` 寄存器形和 `bndmov %bnd0, (%rax)` 内存形都编得过）；
  - **检查**（`bndcl %rax, %bnd0`／`bndcu %rax, %bnd0`／`bndcn %rax, %bnd0`；r/m 在前、bnd 在后；Intel 语法 `bndcl bnd0, rax`，bnd 在前）；
  - **取存**（`bndldx (%rax), %bnd0` 内存在前、`bndstx %bnd0, (%rax)` bnd 在前；Intel 语法 `bndldx bnd0, [rax]`／`bndstx [rax], bnd0`，顺序和 AT&T 相反）；
  - **前缀**（`bnd jmp *(%rax)`；bnd 前缀也挂 call／ret，不挂 nop）；
  - **寄存器**：bnd0–bnd3 这版也染成寄存器色了（`%bnd0`／`%bnd1`／`%bnd2`／`%bnd3` 蓝绿）；bnd4／bnd8 不存在、bnd00／bnd01 带前导零也不认，黑字不染；
  - **词表**：不带点 2758→2766、带点 590 不动、合计 3348→3356。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，183 的 MPX 样例新加，182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了词表（8 个新词进表＋bnd0–bnd3 进寄存器表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的，这版换了一条轨**：以前各版都以 clang 为准，这版 MPX 以 GNU as（系统 /usr/bin/as，GNU Binutils 2.42，`--64`）为准——clang 不认 MPX 不等于指令不存在，GAS 认的就是真指令。**GAS 轨只对 MPX 这一族有权威，clang 轨对其余所有族继续有权威**；两轨冲突时以这条为准，不许事后改口。探针第一轮全绿：8 个候选 8 个编过，掉队 0 个；bnd0–bnd3 全认、bnd4／bnd8／bnd00／bnd01 全拒；近似词 10 个（bndmkk／bndmovv／bndcll／bndcux／bndcnx／bndldxx／bndstxx／bndx／bndmkx／mpx）全编不过且不在表里；大写 6/6 编过；Intel 双轨 6/6 编过（bndmk／bndldx 是 bnd 在前、内存在后，和 AT&T 相反，编码逐字节相同）；bnd 前缀挂 call／ret 也编得过、挂 nop 编不过；编码抽查 11/11 钉死（readelf -x .text 读 .text，两次重编一字节不差；bndmk 编码 f30f1b00、bndmov 寄存器形 660f1ac8、bndmov 内存形 660f1b00、bndcl 编码 f30f1ac0、bndcu 编码 f20f1ac0、bndcn 编码 f20f1bc0、bndldx 编码 0f1a00、bndstx 编码 0f1b00、bnd jmp 编码 f2ff20、bnd call 编码 f2ff10、bnd ret 编码 f2c3——bnd 前缀就是 F2 字节挂在分支指令前面，bnd ret 的 c3 是 ret 本身、F2 是前缀，不是 bug）；另用 NDK r30 的 clang 21.0.0 交叉验，8 个词全编不过（%bnd0 报 invalid register name、bnd 报 invalid instruction mnemonic）——这是两轨确实分工的证据，不参与进表判定。样例文件 hidden/ci-0.1.183/test-highlight-mpx183.s（13 行＝8 个词＋2 个对照＋头尾）是探针自动生成的，按 GAS 编过、0 警告。
- **MPX 是已废弃的扩展，只染、不推荐**：Intel 2019 年起不再在新 CPU 上提供，Linux 内核 5.6 起移除了支持——这版只是让老代码里的 MPX 指令能着色，别让人以为是新东西。
- **四条只记事实、不进表**：x86 MPX 到这版齐了（8 个候选、8 个编过，掉队 0 个）；A32 VFP 传送／系统指令到 182 那版齐了（8 个词干、36 个候选、28 个编过，只掉 vmrs.32／.64／.f32／.f64、vmsr.32／.64／.f32／.f64——vmrs／vmsr 不带数据类型后缀，不是没排上，是真掉队）；仍掉队的 3 个 VFP 词（vcvt.f16.f32／vcvt.f32.f16——写法本身不存在，clang 只认 vcvtb／vcvtt；vsel.f32——vsel 必须带条件码，裸 vsel 不是真词）留待以后；剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；裸 bc 会多染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染，和裸 al／cs 染成 x86 寄存器同款）。**这版新记的**：`bnd` 裸着写也染（词进了表，扫描器只认词、不认操作数——bnd 是前缀，挂在 jmp／call／ret 前面，着色器只看词干、照样染，不是 bug）；`bndmk`／`bndcl`／`bndldx`／`bndstx` 操作数顺序反了汇编器不认，但着色器只看词干、照样染（182 的 vldmdb 同款，不是 bug）；`bnd4`／`bnd8`／`bnd00`／`bnd01` 不染（GAS 不认，bnd 寄存器只有 0–3；bnd00／bnd01 是 170 的前导零 guard 拦的，不是 bug）；`bndmkk`／`bndmovv`／`bndcll`／`bndcux`／`bndcnx`／`bndldxx`／`bndstxx`／`bndx`／`bndmkx`／`mpx` 这些近似词黑字不染（bndcll 在 GAS 里是 invalid instruction suffix，不是 bug）；`bnd jmp` 里 jmp 也染（jmp 早就在表里）；`bnd call`／`bnd ret` 里 bnd 词本身也染（着色器只看词干，前缀挂哪条分支指令不管）；`bndmov` 寄存器形和内存形都染。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1276 例全过（SyntaxLanguageTest 523 例，v0.1.182 的 1272＋4 新例）。

## 真机验什么

- 打开 MPX 样例（本仓库 hidden/ci-0.1.183/test-highlight-mpx183.s）：bndmk／bndmov／bndcl／bndcu／bndcn／bndldx／bndstx／bnd 蓝绿（助记符色），%bnd0／%bnd1 蓝绿（寄存器色），rdrand／adcx 蓝绿，mpx_demo 标号蓝绿，注释灰。
- 再打开一段手写的近似词／坏寄存器样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  mpx183_near:
      bndmkk (%rax), %bnd0
      bndmovv %bnd0, %bnd1
      bndcll %rax, %bnd0
      bndcux %rax, %bnd0
      bndcnx %rax, %bnd0
      bndldxx (%rax), %bnd0
      bndstxx %bnd0, (%rax)
      bndx jmp *(%rax)
      bndmkx (%rax), %bnd0
      mpx
      bndmk (%rax), %bnd4
      bndmov %bnd8, %bnd0
      bndmk (%rax), %bnd00
      bndmov %bnd01, %bnd0
      bndmk (%rax), %bnd0
      bndmov %bnd2, %bnd3
      bnd jmp *(%rax)
      bnd call *(%rax)
      bnd ret
  ```
  bndmkk／bndmovv／bndcll／bndcux／bndcnx／bndldxx／bndstxx／bndx／bndmkx／mpx 黑字不染，bnd4／bnd8／bnd00／bnd01 黑字不染，bndmk／bndmov／bnd／bnd2／bnd3 蓝绿，mpx183_near 标号蓝绿，%bnd0／%rax 蓝绿（寄存器色）。
- 打开 A32 VFP 传送／系统指令样例（本仓库 hidden/ci-0.1.182/test-highlight-a32vfp182.s）：颜色照旧，vldr.32／vldr.64／vldr.f32／vldr.f64／vldr／vstr.32／vstr.64／vstr.f32／vstr.f64／vstr／vldm.32／vldm.64／vldm.f32／vldm.f64／vldmia／vldmdb／vldm／vstm.32／vstm.64／vstm.f32／vstm.f64／vstmia／vstmdb／vstm／vpush.32／vpush.64／vpush.f32／vpush.f64／vpush／vpop.32／vpop.64／vpop.f32／vpop.f64／vpop／vmrs／vmsr 蓝绿（助记符色），s0／s15／d0／d7／r0／r1／r2／lr 蓝绿，注释灰。
- 再打开一段手写的近似词／掉队词样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  a32vfp182_near:
      vldx.32 s0, [r0]
      vstx.64 d0, [r0]
      vpusx.f32 {s0-s15}
      vpox.32 {s0-s15}
      vldrx s0, [r0]
      vldmx r0, {s0-s15}
      vldmiax r0, {s0-s15}
      vldmdbx r0!, {s0-s15}
      vstmiax r0, {s0-s15}
      vstmdbx r0!, {s0-s15}
      vmrsx r0, fpscr
      vmsrx fpscr, r0
      vmrs.32 r0, fpscr
      vmsr.f64 fpscr, r0
      vldr.32 s0, [r0]
      vldm.32 r0, {s0-s15}
      vpush.32 {s0-s15}
      vmrs r0, fpscr
      vmsr fpscr, r0
  ```
  vldx.32／vstx.64／vpusx.f32／vpox.32／vldrx／vldmx／vldmiax／vldmdbx／vstmiax／vstmdbx／vmrsx／vmsrx 黑字不染，vmrs.32／vmsr.f64 只染 vmrs／vmsr 词干那段、整词不染，vldr.32／vldm.32／vpush.32／vmrs／vmsr 蓝绿，a32vfp182_near 标号蓝绿，s0／d0／r0 蓝绿（寄存器色）。
- 打开 A32 NEON 后一半样例（本仓库 hidden/ci-0.1.181/test-highlight-a32neon181.s）：颜色照旧，vrev16.8／vrev32.8／vrev64.32／vdup.8／vdup.32／vtbl.8／vtbx.8／vqadd.s8／vhadd.s8／vrshl.s8／vcge.s8／vcgt.s8／vceq.s8／vbsl.8／vbit.8／vbif.8 蓝绿（助记符色），裸 vbsl／vbit／vbif 蓝绿，d0／d1／d2／r0／r1／r2 蓝绿，注释灰。
- 打开 A32 NEON 前一半样例（本仓库 hidden/ci-0.1.180/test-highlight-a32neon.s）：颜色照旧，vadd.i8／vsub.i8／vmul.i8／vld1.8／vst1.8／vmov.i8／vmov.i64／vshl.s8／vshr.s8／vand.8／vorr.8／veor.8／vzip.8／vuzp.8／vtrn.8 蓝绿（助记符色），裸 vand／vorr／veor 蓝绿，d0／d1／d2／r0／r1／r2 蓝绿，注释灰。
- 打开 179 的 A32 ARMv8 FP 样例（hidden/ci-0.1.179/test-highlight-a32armv8fp.s）：颜色照旧，vrintz.f32／vrintr.f32／vrinta.f32／vrintn.f32／vselge.f32／vselvs.f32／vminnm.f32／vmaxnm.f32／vrintz.f64／vselge.f64／vminnm.f64 蓝绿（助记符色），s0／s1／s2／d0／d1／d2／r0／r1／r2 蓝绿，注释灰。
- 打开 179 的 fp16 样例（hidden/ci-0.1.179/test-highlight-a32fp16-fp16_a_82a.s）：vadd.f16／vcmp.f16 蓝绿，vadd.f32／vcmp.f32 蓝绿，mov／add／nop／bx 蓝绿，注释灰。
- 打开 178 的 A32 VFP 样例（hidden/ci-0.1.178/test-highlight-a32vfp.s）：颜色照旧，vadd.f32／vadd.f64／vsub.f32／vmul.f32／vdiv.f32／vfma.f32／vabs.f32／vsqrt.f32／vcmp.f32／vcmpe.f32／vcvt.f32.f64／vcvtb.f32.f16／vmov.f32／vmov.f64 蓝绿，裸 vmov／vsqrt 蓝绿；vadd.f16／vcmp.f16 照旧蓝绿（179 那版复活进表了），vcvt.f16.f32／vcvt.f32.f16／vsel.f32 还是黑字不染。
- 打开 177 的 Zicond 样例（hidden/ci-0.1.177/test-highlight-zicond.s）：颜色照旧，czero.eqz／czero.nez／pause 蓝绿，sh1add／cpop／max／min／xnor／bset 蓝绿，a0／a1／a2 蓝绿，注释灰。
- 打开 176 的 Zk* 样例（hidden/ci-0.1.176/test-highlight-zk.s）：颜色照旧，aes64ds／aes64dsm／aes64es／aes64esm／aes64im／aes64ks1i／aes64ks2／sha256sig0／sha256sig1／sha256sum0／sha256sum1／sha512sig0／sha512sig1／sha512sum0／sha512sum1／sm3p0／sm3p1／sm4ed／sm4ks 蓝绿（助记符色），sh1add／cpop／max／min／xnor／bset 蓝绿，a0／a1／a2 蓝绿，注释灰。
- 打开 175 的 Zbk* 样例（hidden/ci-0.1.175/test-highlight-zbk.s）：颜色照旧，brev8／pack／packh／packw／xperm4／xperm8 蓝绿，clmul／clmulh／rev8／sh1add／cpop／max／min／xnor／bset 蓝绿，a0／a1／a2 蓝绿，注释灰。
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

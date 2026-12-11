# TX管理器 v0.1.182

## 改了什么

- **36 个 A32 VFP 传送／系统指令助记符进表了**：181 的下一站，VFP 传送／系统指令 8 个词干——带点 24＋不带点 12，候选清单由探针定、不手猜，36 个候选 28 个编过；A32 VFP 传送／系统指令到这版齐了：
  - **单条传送**（`vldr.32 s0, [r0]`／`vldr.64 d0, [r0]`／`vldr.f32`／`vldr.f64`／`vstr.32`／`vstr.64`／`vstr.f32`／`vstr.f64`；.32 和 .f32 编码同一串字节、.64 和 .f64 编码同一串字节，裸 `vldr`／`vstr` 汇编器也认、就是 .32 形；一共 8 个——带点 8）；
  - **多条传送**（`vldm.32 r0, {s0-s15}`／`vldm.64 r0, {d0-d7}`／`vldm.f32`／`vldm.f64`／`vstm.32`／`vstm.64`／`vstm.f32`／`vstm.f64`；寄存器列表形；寻址模式形 `vldmia`／`vstmia r0, {s0-s15}` 和裸形编码同一串字节、ia 就是默认寻址模式，`vldmdb`／`vstmdb` 必须带回写 `!`（`r0!, {s0-s15}`）、不带 `!` 汇编器直接拒；一共 12 个——带点 8＋寻址模式形 4）；
  - **压栈出栈**（`vpush.32 {s0-s15}`／`vpush.64 {d0-d7}`／`vpush.f32`／`vpush.f64`／`vpop.32`／`vpop.64`／`vpop.f32`／`vpop.f64`；多寄存器写法；裸 `vpush`／`vpop` 汇编器也认、就是 .32 形；一共 8 个——带点 8）；
  - **系统寄存器**（`vmrs r0, fpscr`／`vmsr fpscr, r0`；不带数据类型后缀，vmrs.32／vmsr.32 这些后缀形编不过、不进表；一共 2 个——裸 2）；
  - **词表**：不带点 2746→2758、带点 566→590、合计 3312→3348。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，182 的 A32 VFP 传送／系统指令样例新加，181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，A32 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了词表（36 个新词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：NDK r30 的 clang 21.0.0，armv7 `--target=armv7-linux-gnueabi -mcpu=cortex-a15 -mfpu=vfpv4 -c`，neon 基底对照走 `-mfpu=neon`。探针第二轮全绿：36 个候选 28 个编过（24 个带点词＋4 个寻址模式形 vldmia／vldmdb／vstmia／vstmdb）；裸词干 8/8 全是真词（vldr／vstr／vldm／vstm／vpush／vpop／vmrs／vmsr）；3 个 NEON 代表词在 vfpv4 下全编不过、基底 vadd.f32 两组都过、这版代表形（vldr.32／vldm／vpush／vmrs／vmsr／vldmia／vstmdb／vldmdb）在 vfpv4 和 neon 两组下都过；近似词 36 个（vldr 和 vldm 撞成同一个 vldx 形、vstr 和 vstm 撞成同一个 vstx 形，36 个词去重后得 28 个形——探针按 x/y/q/w/k 顺序取第一个不撞词的形）全编不过且不在表里；大写 36/36 编过；编码抽查 36/36 钉死（readelf -x .text 读头 4 字节，两次重编一字节不差；vldr.32 和 vldr.f32 编码相同 ed900a00、vldr.64 和 vldr.f64 编码相同 ed900b00、vldm.32 和 vldm.f32 和 vldmia 和裸 vldm 编码相同 ec900a10、vldmdb 编码 ed300a10、vstm.32 和 vstm.f32 和 vstmia 和裸 vstm 编码相同 ec800a10、vstmdb 编码 ed200a10、vpush.32 和 vpush.f32 和裸 vpush 编码相同 ed2d0a10、vpop.32 和 vpop.f32 和裸 vpop 编码相同 ecbd0a10、vmrs 编码 eef10a10、vmsr 编码 eee10a10——.32 和 .f32 编码相同、.64 和 .f64 编码相同、ia 和裸形编码相同，都是汇编器不看那个字段，不是 bug）；另用 NDK r31 Beta 1 的 clang 23.0.1 交叉验，样例文件一次编过。样例文件 hidden/ci-0.1.182/test-highlight-a32vfp182.s（53 行＝36 个词＋12 个对照＋头尾）是探针自动生成的，按 vfpv4 编过、0 警告。第一轮还抓了一个探针本身的问题：vldmdb／vstmdb 用 `r0, {...}` 形编不过——不是词不存在，是 db 形必须带回写 `!`（`r0!, {...}` 就编过了），180 的 vmov.i64 同款教训。
- **四条只记事实、不进表**：A32 VFP 传送／系统指令到这版齐了（8 个词干、36 个候选、28 个编过，只掉 vmrs.32／.64／.f32／.f64、vmsr.32／.64／.f32／.f64——vmrs／vmsr 不带数据类型后缀，不是没排上，是真掉队）；A32 NEON 到 181 那版齐了（26 个词干、129 个带点候选、128 个编过，只掉 vdup.64——.64 没有标量形，不是没排上，是真掉队）；仍掉队的 3 个 VFP 词（vcvt.f16.f32／vcvt.f32.f16——写法本身不存在，clang 只认 vcvtb／vcvtt；vsel.f32——vsel 必须带条件码，裸 vsel 不是真词）留待以后；剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；裸 bc 会多染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染，和裸 al／cs 染成 x86 寄存器同款）。**这版新记的**：`vbsl`／`vbit`／`vbif` 裸着写也染（这版进了表，扫描器只认词、不认操作数——这三个裸形是真词，就是 .8 形）；`vqadd.s8x` 只染 `vqadd.s8` 那段、`x` 黑字（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`vdup.64` 不染（没有能编过的写法，真掉队）；`vdup`／`vrev`／`vtbl`／`vtbx`／`vqadd`／`vhadd`／`vrshl`／`vcge`／`vcgt`／`vceq` 裸着写不染（后缀是必需的，这版没进表）；`vbsl.16`／`vbsl.32` 和 `vbsl.8` 编码相同、`vceq.s8` 和 `vceq.u8` 编码相同（位宽／符号字段汇编器不看，不是 bug）；`vhadd.s64`／`vhadd.u64` 不染（没有这种写法，探针编不过）；`vbifx`／`vbitx`／`vcgx.s8`／`vtby.8` 这些近似词黑字不染；`vand`／`vorr`／`veor` 裸着写也染（词进了表，扫描器只认词、不认操作数——这三个裸形是真词，就是 .8 形）；`vadd.i8x` 只染 `vadd.i8` 那段、`x` 黑字（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`vand.16`／`vand.32` 和 `vand.8` 编码相同（逻辑指令不看位宽字段，不是 bug）；`vrint`／`vsel`／`vminnm`／`vmaxnm` 裸着写不染（后缀是必需的，这版没进表）；`vrintz.f32x` 只染 `vrintz.f32` 那段、`x` 黑字（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`vminnmeq.f32` 不染（vminnm 在 A32 里不可条件执行，汇编器直接拒——和 `vaddeq.f32` 不一样，vadd 可条件执行）；`vadd.f16`／`vcmp.f16` 照旧染（179 那版复活进表了）；`vcvt.f16.f32`／`vcvt.f32.f16`／`vsel.f32` 还是黑字不染（这版没进表）；`vsqrt`／`vmov` 裸着写也染（词进了表，扫描器只认词、不认操作数——这两个裸形是真词，vsqrt 编出来就是 vsqrt.f32）；`vadd.f32x` 只染 `vadd.f32` 那段、`x` 黑字（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`vaddeq.f32` 不染（条件码贴在词干上的 VFP 写法汇编器认、着色器不认——dotted 扫描只认表里的整词，已知局限）；`vadd`／`vcmp`／`vcvt` 裸着写不染（后缀是必需的，这版没进表）；`gcsb`／`psb`／`gic` 裸着写也染（词进了表，扫描器只认词、不认操作数；裸形编不过是汇编器的事，着色器不管）；`add.uwx` 只染 `add.uw` 那段、`x` 黑字，`sext.b.z` 也只染 `sext.b`（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`s12` 会染（A64 s-前缀到 31，RISC-V s0–s11 是子集，共享扫描器分不出来，149 的教训）；`bseti`／`clmul` 裸着写也染（词进了表，扫描器不认操作数）；`zip`／`unzip`／`pack` 裸着写也染（词进了表，扫描器不认操作数；zip／unzip 还是 RV32 专属，rv64 代码里写了也染——着色器不分 RV32／RV64）；`aes32esi`／`sha512sig0h`／`sm4ed`／`aes64ks1i` 裸着写也染（词进了表，扫描器不认操作数；aes32*／sha512 高低半／旋转形还是 RV32 专属，rv64 代码里写了也染——着色器不分 RV32／RV64）；`czero.eqz`／`czero.nez` 裸着写也染（词进了表，扫描器不认操作数）；`czero.eqzx` 只染 `czero.eqz` 那段、`x` 黑字（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`pause` 裸着写也染（词进了表，扫描器不认操作数——pause 本来就没有操作数）。**这版新记的**：`vldr`／`vstr`／`vldm`／`vstm`／`vpush`／`vpop`／`vmrs`／`vmsr` 裸着写也染（这版进了表，扫描器只认词、不认操作数——这 8 个裸形是真词）；`vldmia`／`vldmdb`／`vstmia`／`vstmdb` 裸着写也染（词进了表，扫描器只认词、不认操作数——这 4 个寻址模式形是真词；注意 `vldmdb r0, {...}` 不带 `!` 汇编器不认，但着色器只看词干、照样染，不是 bug）；`vldr.32x` 只染 `vldr.32` 那段、`x` 黑字（带点扫描取最长在表里的前缀，150 的 fence.i2 同款）；`vmrs.32`／`vmsr.32` 整词不染、只染 `vmrs`／`vmsr` 词干那段（没有能编过的写法，真掉队；带点形不在表里，扫描器掉回不带点查，词干是真词——和 `vldr.32x` 只染 `vldr.32` 那段同款，不是 bug）；`vldx.32`／`vstx.64`／`vpusx.f32`／`vpox.32`／`vldrx`／`vldmx`／`vldmiax`／`vldmdbx`／`vstmiax`／`vstmdbx`／`vmrsx`／`vmsrx` 这些近似词黑字不染；`vldr.32` 和 `vldr.f32` 编码相同、`vldr.64` 和 `vldr.f64` 编码相同（传送指令不看数据类型后缀字段，不是 bug）；`vldmia` 和裸 `vldm` 编码相同、`vstmia` 和裸 `vstm` 编码相同（ia 就是默认寻址模式，不是 bug）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1272 例全过（SyntaxLanguageTest 519 例，v0.1.181 的 1268＋4 新例）。

## 真机验什么

- 打开 A32 VFP 传送／系统指令样例（本仓库 hidden/ci-0.1.182/test-highlight-a32vfp182.s）：vldr.32／vldr.64／vldr.f32／vldr.f64／vldr／vstr.32／vstr.64／vstr.f32／vstr.f64／vstr／vldm.32／vldm.64／vldm.f32／vldm.f64／vldmia／vldmdb／vldm／vstm.32／vstm.64／vstm.f32／vstm.f64／vstmia／vstmdb／vstm／vpush.32／vpush.64／vpush.f32／vpush.f64／vpush／vpop.32／vpop.64／vpop.f32／vpop.f64／vpop／vmrs／vmsr 蓝绿（助记符色），s0／s15／d0／d7／r0／r1／r2／lr 蓝绿，注释灰。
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

- 打开 A32 NEON 后一半样例（本仓库 hidden/ci-0.1.181/test-highlight-a32neon181.s）：vrev16.8／vrev32.8／vrev64.32／vdup.8／vdup.32／vtbl.8／vtbx.8／vqadd.s8／vhadd.s8／vrshl.s8／vcge.s8／vcgt.s8／vceq.s8／vbsl.8／vbit.8／vbif.8 蓝绿（助记符色），裸 vbsl／vbit／vbif 蓝绿，d0／d1／d2／r0／r1／r2 蓝绿，注释灰。
- 再打开一段手写的近似词／后一半词样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  a32neon181_near:
      vbifx d0, d1, d2
      vbitx d0, d1, d2
      vbix.16 d0, d1, d2
      vcgx.s8 d0, d1, d2
      vdux.8 d0, r0
      vhadx.s8 d0, d1, d2
      vqadx.s8 d0, d1, d2
      vrev1x.8 d0, d1
      vrshx.s8 d0, d1, d2
      vtby.8 d0, {d1}, d2
      vdup.64 d0, r0, r1
      vdup d0, r0
      vrev16.8 d0, d1
      vdup.8 d0, r0
      vtbl.8 d0, {d1}, d2
      vqadd.s8 d0, d1, d2
      vbsl d0, d1, d2
  ```
  vbifx／vbitx／vbix.16／vcgx.s8／vdux.8／vhadx.s8／vqadx.s8／vrev1x.8／vrshx.s8／vtby.8／vdup.64／vdup 黑字不染，vrev16.8／vdup.8／vtbl.8／vqadd.s8／vbsl 蓝绿，a32neon181_near 标号蓝绿，d0／d1／d2／r0／r1 蓝绿（寄存器色）。
- 打开 A32 NEON 前一半样例（本仓库 hidden/ci-0.1.180/test-highlight-a32neon.s）：颜色照旧，vadd.i8／vsub.i8／vmul.i8／vld1.8／vst1.8／vmov.i8／vmov.i64／vshl.s8／vshr.s8／vand.8／vorr.8／veor.8／vzip.8／vuzp.8／vtrn.8 蓝绿（助记符色），裸 vand／vorr／veor 蓝绿，d0／d1／d2／r0／r1／r2 蓝绿，注释灰。
- 再打开 180 的手写样例：这回 vbsl／vqadd.s8／vcge.s8／vtbl.8／vdup.8 也蓝绿了（181 进表了），vadx.i8／vldx.8／vmox.i64／vandx／vzipx.8／vdup.64 还是黑字不染，vadd.i8／vand／vld1.8／vmov.i64 蓝绿。
- 打开 179 的 A32 ARMv8 FP 样例（hidden/ci-0.1.179/test-highlight-a32armv8fp.s）：颜色照旧，vrintz.f32／vrintr.f32／vrinta.f32／vrintn.f32／vselge.f32／vselvs.f32／vminnm.f32／vmaxnm.f32／vrintz.f64／vselge.f64／vminnm.f64 蓝绿（助记符色），s0／s1／s2／d0／d1／d2／r0／r1／r2 蓝绿，注释灰。
- 再打开 179 的 fp16 样例（hidden/ci-0.1.179/test-highlight-a32fp16-fp16_a_82a.s）：vadd.f16／vcmp.f16 蓝绿，vadd.f32／vcmp.f32 蓝绿，mov／add／nop／bx 蓝绿，注释灰。
- 再打开一段手写的 179 近似词样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  a32armv8fp_near:
      vrinty.f32 s0, s1
      vselgx.f32 s0, s1, s2
      vminnx.f32 s0, s1, s2
      vadx.f16 s0, s1, s2
      vcvt.f16.f32 s0, s1
      vsel.f32 s0, s1, s2
      vrintz.f32 s0, s1
      vselge.f32 s0, s1, s2
      vadd.f16 s0, s1, s2
      vmov s0, r0
  ```
  vrinty.f32／vselgx.f32／vminnx.f32／vadx.f16／vcvt.f16.f32／vsel.f32 黑字不染，vrintz.f32／vselge.f32／vadd.f16／vmov 蓝绿，a32armv8fp_near 标号蓝绿，s0／s1／s2／r0 蓝绿（寄存器色）。
- 打开 178 的 A32 VFP 样例（hidden/ci-0.1.178/test-highlight-a32vfp.s）：颜色照旧，vadd.f32／vadd.f64／vsub.f32／vmul.f32／vdiv.f32／vfma.f32／vabs.f32／vsqrt.f32／vcmp.f32／vcmpe.f32／vcvt.f32.f64／vcvtb.f32.f16／vmov.f32／vmov.f64 蓝绿，裸 vmov／vsqrt 蓝绿；vadd.f16／vcmp.f16 照旧蓝绿（179 那版复活进表了），vcvt.f16.f32／vcvt.f32.f16／vsel.f32 还是黑字不染。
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

# TX管理器 v0.1.199

**这版没动生产码，可以不装。**只补了探针、设计卡和单测／E2E，验证 RISC-V Zvfh／Zvfhmin 向量半精度浮点没有独有指令词——80 个候选词在 _zvfh／_zvfhmin／_zve32f／rv64gcv 四门下全开，没有哪条是 Zvfh 门下才有的，vfround.v 这个名汇编器根本不认。App 本身一个字没变。

## 改了什么

- **RISC-V Zvfh／Zvfhmin 向量半精度浮点核查，0 个新词**（探针两轮全绿，hidden/ci-0.1.199/probe-run1.log）：标量半精度 Zfh 已在 v0.1.187 进表（29 词），这版做它的向量版。候选 81 个（Zvfhmin 11＋Zvfh 70），验过 80 个、掉队 1 个（vfround.v）。词表还是不带点 2766、带点 728、合计 3494，一个字没动。
- **80 个词四门全开，没有一条是 Zvfh 独有的**：80 个验过的词在 _zvfhmin（rv64gcv_zvfhmin）／_zvfh（rv64gcv_zvfh）／_zve32f（rv64gcv_zve32f）／rv64gcv 四门下全开——base 门 80 个、zve32f 门 80 个、zvfh 门 80 个、zvfhmin 门 80 个；本家门独有 0 个。LLVM 的汇编器根本不按 Zvfh／Zvfhmin 卡这些词：向量指令的助记符本身不带 .h 后缀，SEW 是运行时的、vsetvli 定；同一条指令在 rv64gcv／rv64gcv_zvfhmin／rv64gcv_zvfh 三门下编码一字节不差（抽查 vfadd.vv 022190d7、vfncvt.f.f.w 4a2a10d7）。_zvfh 含 _zvfhmin（vfncvt.f.f.w 在 _zvfh 门下照旧编过），反过来 vfadd.vv 在 _zvfhmin 门下也照旧编过——两个门都含完整 V。rv32 和 rv64 归属一致，无分歧、无 RV32 专属词。
- **44 个已在表、36 个未在表——未在表的是底 V 漏网，不进表**：80 个里已在表 44 个（11 个转换 vfncvt.f.f.w／vfncvt.f.x.w／vfncvt.f.xu.w／vfncvt.rod.f.f.w／vfncvt.x.f.w／vfncvt.xu.f.w／vfwcvt.f.f.v／vfwcvt.f.x.v／vfwcvt.f.xu.v／vfwcvt.x.f.v／vfwcvt.xu.f.v 全在表，33 个算术 vfadd.vv／vfdiv.vv／vfmacc.vv／vfmadd.vv／vfmax.vv／vfmin.vv／vfmv.v.f／vfmv.f.s／vfsqrt.v／vfredusum.vs 这些在表）；未在表 36 个（vfclass.v／vfcvt.f.x.v／vfcvt.f.xu.v／vfcvt.x.f.v／vfcvt.xu.f.v／vfmax.vf／vfmerge.vfm／vfmin.vf／vfrdiv.vf／vfrsub.vf／vfsgnj.vf／vfsgnj.vv／vfsgnjn.vf／vfsgnjn.vv／vfsgnjx.vf／vfsgnjx.vv／vfwadd.vf／vfwadd.vv／vfwadd.wf／vfwadd.wv／vfwmacc.vf／vfwmacc.vv／vfwmsac.vf／vfwmsac.vv／vfwmul.vf／vfwmul.vv／vfwnmacc.vf／vfwnmacc.vv／vfwnmsac.vf／vfwnmsac.vv／vfwredosum.vs／vfwredusum.vs／vfwsub.vf／vfwsub.vv／vfwsub.wf／vfwsub.wv）是底 V 的老词漏网（早先做底 V 那几版没收全），不是 Zvfh 的词——在 _zve32f 下也编得过，按派单规矩不许为它们单开新词，只在设计卡里记一笔，留给以后一版“底 V 漏网词补齐”再定。36 个词的词干全不在不带点表里、也没有任何在表里的带点前缀，整串照旧黑字不染。
- **vfround.v 不存在**：10 个门（rv64／rv32 × zvfhmin／zvfh／gcv／zve32f／gc）逐个验全是 unrecognized instruction mnemonic；vfround／vfround.vv／vfrint.v 也全不认。RISC-V V 里根本没有这个助记符，向量舍入走 vfcvt 转换加舍入模式，不单独设词。
- **操作数形式是死的**（写探针前手工试探已定罪）：转换类全是 vd, vs2 形（`vfncvt.f.f.w v1, v2`／`vfwcvt.f.f.v v1, v2`，掩码 `, v0.t` 可加）；算术 .vv 形 `v1, v2, v3`；.vf 形分两家——普通算术（vfadd／vfsub／vfmul／vfdiv／vfmin／vfmax／vfsgnj／vfsgnjn／vfsgnjx／vfwadd／vfwsub／vfwmul）是 vd, vs2, rs1（`vfadd.vf v1, v2, fa0`），融合乘加家（vfmacc／vfnmacc／vfmsac／vfnmsac／vfmadd／vfnmadd／vfmsub／vfnmsub／vfwmacc／vfwnmacc／vfwmsac／vfwnmsac）是 vd, rs1, vs2（`vfmacc.vf v1, fa0, v2`）；vfrsub.vf／vfrdiv.vf 是 vd, vs2, rs1，标量在后；`vfmerge.vfm` 是 vd, vs2, rs1, v0（`vfmerge.vfm v1, v2, fa0, v0`），写 v0.t 报 operand must be v0、三操作数报 too few operands；`vfadd.vx` 不存在（浮点只有 .vv／.vf，.vx 是整数的）；`vfrsub.vv`／`vfrdiv.vv` 不存在（只有 .vf 形）；`vfmnadd` 是错拼，正确是 `vfnmadd`。
- **80 个词编码全钉死**（encodings-zvfh199.txt，两次重编一字节不差：vfadd.vv＝022190d7、vfadd.vf＝022550d7、vfclass.v＝4e2810d7、vfcvt.f.x.v＝4a2190d7、vfmv.v.f＝5e0550d7、vfmv.f.s＝42101557、vfmerge.vfm＝5c2550d7、vfncvt.f.f.w＝4a2a10d7、vfwcvt.f.f.v＝4a2610d7，全表见 encodings-zvfh199.txt）。近似词 80 个（每词 +x）全编不过；大写 80/80 编过；样例文件 test-highlight-zvfhmin.s（19 行＝11 词＋4 对照＋头尾）＋test-highlight-zvfhmin-rv32.s（5 行）＋test-highlight-zvfh.s（77 行＝69 词＋4 对照＋头尾）＋test-highlight-zvfh-rv32.s（5 行）0 警告编过。清单在 verified-table-zvfh199.txt。
- **80 个词怎么试的**（NDK r30 的 clang 21.0.0 主探，rv64 -march=rv64gcv_zvfhmin／rv64gcv_zvfh、rv32 -march=rv32gcv_zvfhmin／rv32gcv_zvfh 分开探；NDK r31 Beta 1 的 clang 23.0.1 交叉验四份样例文件一次编过）：
  - **r31 正式版 2026-12-12 再查还是没出**：官方下载页最新 LTS 仍是 r30 30.0.16248370、最新预发布仍是 r31 beta 1 31.0.16996043-beta1，Beta 2／RC／正式版无日期。所以这版不干等 r31，直接做向量半精度组。4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）继续等 r31 正式版。
  - **第一轮有个分流预期写错了**：我以为 Zvfh 算术词在 _zvfhmin 门下不开，实测全开（两个门都含完整 V，LLVM 不按门卡词），是预期错、探针没错；修预期后第二轮全绿，0 条“注意”、26 条边界全过。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，198 的 Zicbom／Zicboz／Zicbop／Zihintntl 样例、197 的 Zimop／Zcmop 样例、196 的 Zvknha 样例、195 的 Zvkt 样例、194 的 Zvkb 样例、193 的 Zvknhb 样例、192 的 Zvks 样例、191 的 Zvkn 样例、190 的 Zvkg 样例、189 的 Zvbc 样例、188 的 Zvbb 样例、187 的 Zfh 样例、186 的 Zfa 样例、185 的掉队词样例、184 的 al／cs 条件码样例、183 的 MPX 样例、182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **下次的方向**：剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；Zvfh／Zvfhmin 没有独有词，这版就是 Zvfh／Zvfhmin 的收尾；36 个底 V 漏网词留给以后一版再定；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 在条件指令行里 184 那版起不染了（csel／ccmp／it 这些行），但 RISC-V 文件里一个名叫 `cs` 的标号／符号（如 `j cs`）还是会染——扫描器分不出架构，RISC-V 样例里又一个裸 cs／al 都没有（探针已验），没法按行首助记符再分。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；光秃 `bc` 还是会染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染）。**184 新记的**：`.word al` 这种指令行上的符号、行首裸 `al`／`cs`（前面没有助记符）、`=al` 这种字面量池符号也照旧染——都是同一个“共享扫描器分不出架构／分不出符号和寄存器”的根子，留给以后（真要修得做架构检测，是另一版的事）。**186 新记的**：`fli.h fa0, 1.0` 黑字不染（Zfa 的词、但要 Zfh 才开，留待 Zfh 版）；`fli.s fa0, 3.14159`／`fli.s fa0, 0.0` 里的 `fli.s` 照染（着色器不认立即数是不是 32 个定值之一）；`fcvtmod.w.d a0, fa0`（两操作数形）里的 `fcvtmod.w.d` 照染（着色器不认操作数个数）；`fli.sx`／`fminm.sx`／`fcvtmod.w.dx` 整串黑字不染（带点扫描查的是整段后缀，`fli.sx` 整个不在表里、掉回不带点查 `fli` 也不在表里；只有词干本身就是不带点词的才染词干，如 `fence.i2` 染 `fence`）；`fround.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）。**187 新记的**：`fli.h` 这版蓝绿了（186 那句“黑字不染”作废）；Zfhmin 6 个和 Zfh-only 23 个颜色一样（着色器不分扩展）；`fli.hx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`fadd.hx`／`fmin.hx`／`fcvt.h.sx` 只染词干 `fadd`／`fmin`／`fcvt`（词干本身就是 A64 的不带点词，fence.i2 同款）；`fadd.h fa0, fa1`（两操作数形）里的 `fadd.h` 照染（着色器不认操作数个数）；`fcvt.h.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）；`fmin.h`／`fmax.h` 和 `fmin.s`／`fmax.s` 是不同词（.h 半精度、.s 单精度），别当成重复。**188 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx`／`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbb 的词，门在 Zvbc／Zvkg，等各自的版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vror.vi v1, v2, 32` 里的 `vror.vi` 照染（着色器不认立即数是不是 0–31，汇编器也不卡——实测 32 编得过）；`vwsll.vi v1, v2, 32` 里的 `vwsll.vi` 照染（着色器不认立即数范围，汇编器卡 32 但着色器不卡）；`vclz.vx`／`vrol.vvx`／`vwsll.vix`／`vbrev8.vx`／`vrev8.vx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`vrol.vv` 和 `vrol.vx` 是两个词、`vwsll.vv`／`vwsll.vx`／`vwsll.vi` 是三个词，别当成重复进表。**189 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx` 这版蓝绿了（188 那句“黑字不染”作废）；`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbc 的词，门在 Zvkg，等下一版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vclmul.vi`／`vclmulh.vi` 不染（.vi 形根本不存在，汇编器不认）；`vclmul.vvx`／`vclmulh.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vclmul／vclmulh 不在不带点表里＝整串不染）；`vclmul`／`vclmulh` 裸形不染（后缀是必需的，这版没进表）；`vclmul.vv` 和 `vclmul.vx` 是两个词、`vclmulh.vv`／`vclmulh.vx` 同款，别当成重复进表。**190 新记的**：`vghsh.vv`／`vgmul.vv` 这版蓝绿了（188／189 那句“黑字不染”作废）；`vghsh.vx`／`vgmul.vx`／`vghsh.vi`／`vgmul.vi` 不染（.vx／.vi 形根本不存在，汇编器不认）；`vghsh.vvx`／`vgmul.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vghsh／vgmul 不在不带点表里＝整串不染）；`vghsh`／`vgmul` 裸形不染（后缀是必需的，这版没进表）；`vgmul.vv v1, v2, v3` 里的 `vgmul.vv` 照染、`vghsh.vv v1, v2` 里的 `vghsh.vv` 照染（着色器不认操作数个数，汇编器才卡）；vghsh 是三元形、vgmul 是二元形，别当成写错了。**191 新记的**：`vaesdf.vv`／`vaesdf.vs`／`vaesdm.vv`／`vaesdm.vs`／`vaesef.vv`／`vaesef.vs`／`vaesem.vv`／`vaesem.vs`／`vaeskf1.vi`／`vaeskf2.vi` 这版蓝绿了；`vaesdf.vx`／`vaesdm.vx`／`vaesef.vx`／`vaesem.vx` 不染（.vx 形根本不存在，汇编器不认）；`vaesdf.vvx`／`vaeskf1.vix` 整串黑字不染（186 实测规则：整词不在表里＋词干 vaesdf／vaeskf1 不在不带点表里＝整串不染）；`vaesdf`／`vaesdm`／`vaesef`／`vaesem`／`vaeskf1`／`vaeskf2` 裸形不染（后缀是必需的，这版没进表）；`vaesdf.vv v1, v2, v3` 里的 `vaesdf.vv` 照染、`vaeskf1.vi v1, v2` 里的 `vaeskf1.vi` 照染（着色器不认操作数个数，汇编器才卡）；.vv 形和 .vs 形是二元形、.vi 形是三元形带立即数轮号，别当成写错了；`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvks／Zvknhb 族，留给 Zvks 版）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。**192 新记的**：`vsm4r.vs`／`vsm4k.vi`／`vsm3me.vv`／`vsm3c.vi` 这版蓝绿了；`vsm4r.vv` 不染（.vv 形根本不存在，汇编器不认）；`vsm4r.vsx`／`vsm3me.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vsm4r／vsm3me 不在不带点表里＝整串不染）；`vsm4r`／`vsm4k`／`vsm3me`／`vsm3c` 裸形不染（后缀是必需的，这版没进表）；`vsm4r.vs v1, v2, v3` 里的 `vsm4r.vs` 照染、`vsm3me.vv v1, v2` 里的 `vsm3me.vv` 照染、`vsm4k.vi v1, v2` 里的 `vsm4k.vi` 照染（着色器不认操作数个数，汇编器才卡）；vsm4r.vs 是二元形、vsm3me.vv 是三元形、.vi 形是三元形带立即数，别当成写错了；`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版还是黑字不染（191 那句“留给 Zvks 版”作废——探针已证它们是 Zvknhb／Zvkn 族的，等以后一个 Zvknhb 版）；`vsha256sig0.vv`／`vsha512sum0r.vv` 这些名黑字不染（向量指令里根本没有这些名，汇编器不认）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvks 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。**193 新记的**：`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版蓝绿了（192 那句“等以后一个 Zvknhb 版”到站了——这版就是那个 Zvknhb 版）；`vsha2ms.vs`／`vsha2ch.vs`／`vsha2cl.vs`／`vsha2ms.vx` 不染（.vs／.vx 形根本不存在，汇编器不认）；`vsha2ms.vvx`／`vsha2ch.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vsha2ms／vsha2ch 不在不带点表里＝整串不染）；`vsha2ms`／`vsha2ch`／`vsha2cl` 裸形不染（后缀是必需的，这版没进表）；`vsha2ms.vv v1, v2` 里的 `vsha2ms.vv` 照染（着色器不认操作数个数，汇编器才卡）；三条全是三元形，别当成写错了；`vsha2c.vv` 黑字不染（这个名汇编器根本不认，词本身不存在）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。**194 新记的**：`vandn.vv`／`vandn.vx` 这版蓝绿了（191／192／193 那句“留给 Zvkb 版”到站了——这版就是那个 Zvkb 版）；`vbrev.v` 这版蓝绿了（188 那版探针漏了它，表里一直没有，这版当 Zvbb 补漏收进来了）；`vandn.vs`／`vandn.vi` 不染（.vs／.vi 形根本不存在，汇编器不认；vandn.vi 这个名在八个门下全是 unrecognized，词本身不存在）；`vbrev.vs`／`vbrev.vx` 不染（形根本不存在，汇编器不认）；`vandn.vvx`／`vbrev.vx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vandn／vbrev 不在不带点表里＝整串不染）；`vandn`／`vbrev` 裸形不染（后缀是必需的，这版没进表）；`vandn.vv v1, v2` 里的 `vandn.vv` 照染、`vbrev.v v1, v2, v3` 里的 `vbrev.v` 照染（着色器不认操作数个数，汇编器才卡）；vandn 二人全是三元形、vbrev.v 是二元形，别当成写错了；`vclz.v`／`vctz.v`／`vcpop.v` 在 _zvkb 下编不过、着色器里照旧染（词在表里，着色器不分门）。**195 新记的**：`vsha2kt.vv`／`vkt.vv`／`vzkt.vv`／`vaeskt.vv`／`vsm4kt.vi` 黑字不染（编造名，词本身不存在，汇编器不认——Zvkt 没有新词）；`vandn.vvx`／`vsha2ms.vvx`／`vsm4r.vsx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vandn／vsha2ms／vsm4r 不在不带点表里＝整串不染）；`vclz.v`／`vctz.v`／`vcpop.v` 在 _zvkb 下编不过、着色器里照旧染（词在表里，着色器不分门）；着色器里没有“Zvkt 门”的概念——33 个族词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**196 新记的**：`vsha256ms.vv`／`vsha256ch.vv`／`vsha256cl.vv`／`vsha2c.vv`／`vsha2ms.vs`／`vsha2ms.vx`／`vsha2ms.vi` 黑字不染（词本身不存在，汇编器不认——Zvknha 没有自己独有的词）；`vsha2ms.vvx`／`vsha2ch.vvx`／`vsha2cl.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vsha2ms／vsha2ch／vsha2cl 不在不带点表里＝整串不染）；着色器里没有“Zvknha 门”的概念——3 个真词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**197 新记的**：`mop.r.0`／`mop.rr.0`／`c.mop.1` 这版蓝绿了；`c.mop.0`／`c.mop.2`／`c.mop.4`／`c.mop.6`／`c.mop.8`／`c.mop.10`／`c.mop.12`／`c.mop.14` 黑字不染（偶数 c.mop 根本不存在，汇编器不认——c.mop 只有奇数；c.mop.0 的编码位就是早已在表里的 c.nop）；`mop.r.0x`／`mop.rr.0x`／`c.mop.1x` 整串黑字不染（带点扫描查的是整段后缀，`mop.r.0x` 整个不在表里、掉回不带点查 `mop` 也不在表里；只有词干本身就是不带点词的才染词干，如 `fence.i2` 染 `fence`）；`mop.q.0`／`mop.rz.0`／`mop.rrq.0`／`c.moq.1` 整串黑字不染（词干改了的形，186 实测规则）；`mop.r.0 a0` 里的 `mop.r.0` 照染、`mop.rr.0 a0, a1` 里的 `mop.rr.0` 照染、`c.mop.1 a0` 里的 `c.mop.1` 照染（着色器不认操作数个数，汇编器才卡）；mop.r 是二元形、mop.rr 是三元形、c.mop 无操作数形，别当成写错了；`c.nop` 照旧染（它就是 c.mop.0 那个编码位）；着色器里没有“Zimop 门／Zcmop 门”的概念——48 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**198 新记的**：`cbo.clean`／`prefetch.i`／`ntl.p1` 这版蓝绿了；`cbo.cleanx`／`cbo.zerox`／`ntl.p2`／`ntl.s2`／`ntl.p0`／`ntl.s0` 整串黑字不染（186 实测规则：整词不在表里＋词干 cbo／ntl 不在不带点表里＝整串不染）；`prefetch.x` 只染 `prefetch` 那段、`.x` 黑字（词干 prefetch 本身就是不带点表里的 x86 词，fence.i2 同款）；`prefetch.ix`／`prefetch.rx`／`prefetch.wx`／`ntl.p1x` 整词不染（带点扫描查的是整段后缀，`prefetch.ix` 整个不在表里、掉回不带点查 `prefetch` 才染词干）；`cbo.clean a0` 里的 `cbo.clean` 照染、`prefetch.i a0` 里的 `prefetch.i` 照染、`ntl.p1 a0` 里的 `ntl.p1` 照染（着色器不认操作数个数，汇编器才卡）；cbo／prefetch 是 0 偏移地址形、ntl 无操作数形，别当成写错了；`prefetch` 裸词照旧染（x86 先占了，不是 Zicbop 的词）；着色器里没有“缓存门”的概念——11 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**199 新记的**：`vfadd.vv`／`vfncvt.f.f.w`／`vfwcvt.f.f.v` 这版照旧蓝绿（早已在表里，这版一个字没动）；`vfsgnj.vv`／`vfclass.v`／`vfwadd.vv`／`vfwmacc.vv`／`vfmerge.vfm` 这版还是黑字不染（底 V 漏网，不是 Zvfh 的词，这版不进表，留给以后一版再定）；`vfround.v` 黑字不染（这个名汇编器根本不认，词本身不存在）；`vfaddx`／`vfadd.vvx`／`vfncvt.f.f.wx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vfadd／vfncvt／vfwcvt 不在不带点表里＝整串不染）；`vfadd.vx`／`vfrsub.vv`／`vfrdiv.vv`／`vfmnadd.vv` 不染（形根本不存在，汇编器不认；vfmnadd 是错拼，正确是 vfnmadd）；`vfmerge.vfm v1, v2, fa0, v0` 里的 `vfmerge.vfm` 照旧黑字（词不在表里；着色器不认操作数个数，汇编器才卡）；着色器里没有“半精度门”的概念——80 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1338 例全过（SyntaxLanguageTest 585 例，v0.1.198 的 1334＋4 新例）。

## 真机验什么

- 这版没动生产码，可以不装。想验的话，打开一段手写的 Zvfhmin 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zvfhmin_demo:
      vfncvt.f.f.w v1, v2
      vfncvt.f.x.w v1, v2
      vfwcvt.f.f.v v1, v2
      vfwcvt.x.f.v v1, v2
      add a0, a1, a2
      ret
      .asciz "hi" // done
  ```
  4 个转换词照旧蓝绿（助记符色），add 照旧蓝绿，zvfhmin_demo 标号蓝绿，注释灰。
- 打开一段手写的 Zvfh 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zvfh_demo:
      vfadd.vv v1, v2, v3
      vfadd.vf v1, v2, fa0
      vfmacc.vf v1, fa0, v2
      vfsgnj.vv v1, v2, v3
      vfclass.v v1, v2
      vfmerge.vfm v1, v2, fa0, v0
      vfround.v v1, v2
      add a0, a1, a2
      ret
      .asciz "hi" // done
  ```
  vfadd.vv／vfadd.vf／vfmacc.vf 照旧蓝绿，vfsgnj.vv／vfclass.v／vfmerge.vfm／vfround.v 照旧黑字不染（前三个是底 V 漏网、这版不进表，vfround.v 根本不存在），add 照旧蓝绿，zvfh_demo 标号蓝绿，注释灰。
- 打开 Zvfhmin 样例（本仓库 hidden/ci-0.1.199/test-highlight-zvfhmin.s）：11 个转换词照旧蓝绿。
- 打开 Zvfh 样例（本仓库 hidden/ci-0.1.199/test-highlight-zvfh.s）：69 个算术词里 33 个照旧蓝绿、36 个照旧黑字。
- 打开 198 的 Zicbom 样例（本仓库 hidden/ci-0.1.198/test-highlight-zicbom.s）：3 个 cbo 词蓝绿。
- 打开 198 的 Zicboz 样例（本仓库 hidden/ci-0.1.198/test-highlight-zicboz.s）：cbo.zero 蓝绿。
- 打开 198 的 Zicbop 样例（本仓库 hidden/ci-0.1.198/test-highlight-zicbop.s）：3 个 prefetch 词蓝绿。
- 打开 198 的 Zihintntl 样例（本仓库 hidden/ci-0.1.198/test-highlight-zihintntl.s）：4 个 ntl 词蓝绿。
- 再打开 197 的 Zimop 样例（本仓库 hidden/ci-0.1.197/test-highlight-zimop.s）：40 个 mop 词照旧蓝绿。
- 打开 197 的 Zcmop 样例（本仓库 hidden/ci-0.1.197/test-highlight-zcmop.s）：8 个 c.mop 词照旧蓝绿。
- 打开 196 的 Zvknha 样例（本仓库 hidden/ci-0.1.196/test-highlight-zvknha.s）：3 个真词照旧蓝绿。
- 打开 195 的 Zvkt 样例（本仓库 hidden/ci-0.1.195/test-highlight-zvkt.s）：33 个族词照旧蓝绿。
- 打开 194 的 Zvkb 样例（本仓库 hidden/ci-0.1.194/test-highlight-zvkb.s）：3 个 Zvkb 词照旧蓝绿。
- 打开 193 的 Zvknhb 样例（本仓库 hidden/ci-0.1.193/test-highlight-zvknhb.s）：3 个 Zvknhb 词照旧蓝绿。
- 打开 192 的 Zvks 样例（本仓库 hidden/ci-0.1.192/test-highlight-zvks.s）：4 个 Zvks 词照旧蓝绿。
- 打开 191 的 Zvkn 样例（本仓库 hidden/ci-0.1.191/test-highlight-zvkn.s）：10 个 Zvkn 词照旧蓝绿。
- 打开 190 的 Zvkg 样例（本仓库 hidden/ci-0.1.190/test-highlight-zvkg.s）：2 个 Zvkg 词照旧蓝绿。
- 打开 189 的 Zvbc 样例（本仓库 hidden/ci-0.1.189/test-highlight-zvbc.s）：4 个 Zvbc 词照旧蓝绿。
- 打开 188 的 Zvbb 样例（本仓库 hidden/ci-0.1.188/test-highlight-zvbb.s）：13 个 Zvbb 词照旧蓝绿。
- 打开 187 的 Zfh 样例（本仓库 hidden/ci-0.1.187/test-highlight-zfh.s）：29 个 Zfh／Zfhmin 词照旧蓝绿。
- 打开 186 的 Zfa 样例（本仓库 hidden/ci-0.1.186/test-highlight-zfa.s）：11 个 Zfa 词照旧蓝绿。
- 打开 177 的 Zicond 样例（本仓库 hidden/ci-0.1.177/test-highlight-zicond.s）：czero.eqz／czero.nez 照旧蓝绿。
- 打开 149／150 的 RISC-V 样例（本仓库 hidden/ci-0.1.150/test-highlight-riscv.s）：颜色照旧。

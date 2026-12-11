# TX管理器 v0.1.191

## 改了什么

- **RISC-V Zvkn 向量 AES 指令，10 个新词进表**（探针第一轮全绿，hidden/ci-0.1.191/probe-run1.log）：vaesdf.vv／vaesdf.vs（AES 最终轮解密）／vaesdm.vv／vaesdm.vs（AES 中间轮解密）／vaesef.vv／vaesef.vs（AES 最终轮加密）／vaesem.vv／vaesem.vs（AES 中间轮加密）／vaeskf1.vi／vaeskf2.vi（AES 轮密钥生成）。10 个全是带点词，词表从不带点 2766、带点 649、合计 3415 变成不带点 2766、带点 659、合计 3425。
- **10 个词怎么试的**（NDK r30 的 clang 21.0.0 主探，rv64 -march=rv64gcv_zvkn、rv32 -march=rv32gcv_zvkn 分开探；NDK r31 Beta 1 的 clang 23.0.1 交叉验样例文件一次编过）：
  - **r31 正式版还没出，所以这版不干等**：190 查过官方下载页，最新 LTS 仍是 r30、最新预发布仍是 r31 beta 1；dl.google.com 上 r31 的包还是 404。4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）继续等 r31 正式版。
  - **vaes 一族这版是主角**：10 个在 rv64gcv_zvkn 和 rv32gcv_zvkn 下都编得过，在 _zvbb／_zvbc／_zvkg 下和不带 _zvkn 的 rv64gcv 下都编不过（Zvkn 本族词，不和邻扩展共用）。
  - **各形的元数不一样，别脑补**：.vv 形和 .vs 形全是二元形 `vaesdf.vv v1, v2`、`vaesdf.vs v1, v2`（给三个操作数报 invalid operand）；.vi 形是三元形 `vaeskf1.vi v1, v2, 0`，第三操作数是立即数轮号（只给两个操作数报 too few operands，给向量第三操作数报 immediate must be an integer）。
  - **没有 .vx 形**：vaes 一族只有 .vv／.vs／.vi 三种后缀形，`vaesdf.vx v1, v2, a0`／`vaesdm.vx v1, v2, a0`／`vaesef.vx v1, v2, a0`／`vaesem.vx v1, v2, a0` 都编不过。
  - **操作数形**：目标必须是向量寄存器，整数目标编不过；vaesdf.vv／vaeskf1.vi 的第二操作数必须是向量寄存器，给整数寄存器编不过。
  - **Zvkn 是复合扩展，不只含 AES**：实测 _zvkb 开 9 个词、_zvknhb 开 3 个 SHA 词，所以 _zvkn 下 Zvbb 13 个里有 7 个（vbrev8.v／vrev8.v／vrol.vv／vrol.vx／vror.vi／vror.vv／vror.vx）也编得过——那是子扩展带的，不是漏网，这 7 个 188 已进表；3 个 SHA 词（vsha2ms.vv／vsha2ch.vv／vsha2cl.vv）在 _zvkn 下也编得过，但那是 Zvks／Zvknhb 族，这版不进表；vandn.vv／vandn.vx 在 _zvkn 下编过，是 Zvkb 族，留待 Zvkb 版；其余 6 个纯 Zvbb 词（vclz.v／vcpop.v／vctz.v／vwsll.vi／vwsll.vv／vwsll.vx）＋Zvbc 4 个＋Zvkg 2 个在 _zvkn 下照旧编不过。
  - **立即数轮号汇编器只卡 5 位**：vaeskf1.vi／vaeskf2.vi 的立即数 0／1／10／11／15／16／31 编过、32 编不过，汇编器不卡手册轮号 0–10——探针只记结果，不当边界判。
  - **rv32／rv64 分开探**：10 个词两边都编得过，没有 RV32 专属词；不带 _zvkn 时 2 个代表词全编不过（旗标真管事）；近似词 10 个（每词 +x）全编不过且不在表里；大写 10/10 编过；编码 10/10 钉死（两次重编一字节不差，vaesdf.vv a220a0f7、vaesdf.vs a620a0f7、vaesdm.vv a22020f7、vaesdm.vs a62020f7、vaesef.vv a221a0f7、vaesef.vs a621a0f7、vaesem.vv a22120f7、vaesem.vs a62120f7、vaeskf1.vi 8a2020f7、vaeskf2.vi aa2020f7，encodings-zvkn191.txt）。清单在 verified-table-zvkn191.txt。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，190 的 Zvkg 样例、189 的 Zvbc 样例、188 的 Zvbb 样例、187 的 Zfh 样例、186 的 Zfa 样例、185 的掉队词样例、184 的 al／cs 条件码样例、183 的 MPX 样例、182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **下次的方向**：剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；Zvks 的 SHA 词（vsha2ms.vv／vsha2ch.vv／vsha2cl.vv）和 Zvkb 的 vandn.vv／vandn.vx 留给以后一版；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 在条件指令行里 184 那版起不染了（csel／ccmp／it 这些行），但 RISC-V 文件里一个名叫 `cs` 的标号／符号（如 `j cs`）还是会染——扫描器分不出架构，RISC-V 样例里又一个裸 cs／al 都没有（探针已验），没法按行首助记符再分。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；光秃 `bc` 还是会染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染）。**184 新记的**：`.word al` 这种指令行上的符号、行首裸 `al`／`cs`（前面没有助记符）、`=al` 这种字面量池符号也照旧染——都是同一个“共享扫描器分不出架构／分不出符号和寄存器”的根子，留给以后（真要修得做架构检测，是另一版的事）。**186 新记的**：`fli.h fa0, 1.0` 黑字不染（Zfa 的词、但要 Zfh 才开，留待 Zfh 版）；`fli.s fa0, 3.14159`／`fli.s fa0, 0.0` 里的 `fli.s` 照染（着色器不认立即数是不是 32 个定值之一）；`fcvtmod.w.d a0, fa0`（两操作数形）里的 `fcvtmod.w.d` 照染（着色器不认操作数个数）；`fli.sx`／`fminm.sx`／`fcvtmod.w.dx` 整串黑字不染（带点扫描查的是整段后缀，`fli.sx` 整个不在表里、掉回不带点查 `fli` 也不在表里；只有词干本身就是不带点词的才染词干，如 `fence.i2` 染 `fence`）；`fround.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）。**187 新记的**：`fli.h` 这版蓝绿了（186 那句“黑字不染”作废）；Zfhmin 6 个和 Zfh-only 23 个颜色一样（着色器不分扩展）；`fli.hx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`fadd.hx`／`fmin.hx`／`fcvt.h.sx` 只染词干 `fadd`／`fmin`／`fcvt`（词干本身就是 A64 的不带点词，fence.i2 同款）；`fadd.h fa0, fa1`（两操作数形）里的 `fadd.h` 照染（着色器不认操作数个数）；`fcvt.h.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）；`fmin.h`／`fmax.h` 和 `fmin.s`／`fmax.s` 是不同词（.h 半精度、.s 单精度），别当成重复。**188 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx`／`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbb 的词，门在 Zvbc／Zvkg，等各自的版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vror.vi v1, v2, 32` 里的 `vror.vi` 照染（着色器不认立即数是不是 0–31，汇编器也不卡——实测 32 编得过）；`vwsll.vi v1, v2, 32` 里的 `vwsll.vi` 照染（着色器不认立即数范围，汇编器卡 32 但着色器不卡）；`vclz.vx`／`vrol.vvx`／`vwsll.vix`／`vbrev8.vx`／`vrev8.vx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`vrol.vv` 和 `vrol.vx` 是两个词、`vwsll.vv`／`vwsll.vx`／`vwsll.vi` 是三个词，别当成重复进表。**189 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx` 这版蓝绿了（188 那句“黑字不染”作废）；`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbc 的词，门在 Zvkg，等下一版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vclmul.vi`／`vclmulh.vi` 不染（.vi 形根本不存在，汇编器不认）；`vclmul.vvx`／`vclmulh.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vclmul／vclmulh 不在不带点表里＝整串不染）；`vclmul`／`vclmulh` 裸形不染（后缀是必需的，这版没进表）；`vclmul.vv` 和 `vclmul.vx` 是两个词、`vclmulh.vv`／`vclmulh.vx` 同款，别当成重复进表。**190 新记的**：`vghsh.vv`／`vgmul.vv` 这版蓝绿了（188／189 那句“黑字不染”作废）；`vghsh.vx`／`vgmul.vx`／`vghsh.vi`／`vgmul.vi` 不染（.vx／.vi 形根本不存在，汇编器不认）；`vghsh.vvx`／`vgmul.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vghsh／vgmul 不在不带点表里＝整串不染）；`vghsh`／`vgmul` 裸形不染（后缀是必需的，这版没进表）；`vgmul.vv v1, v2, v3` 里的 `vgmul.vv` 照染、`vghsh.vv v1, v2` 里的 `vghsh.vv` 照染（着色器不认操作数个数，汇编器才卡）；vghsh 是三元形、vgmul 是二元形，别当成写错了。**191 新记的**：`vaesdf.vv`／`vaesdf.vs`／`vaesdm.vv`／`vaesdm.vs`／`vaesef.vv`／`vaesef.vs`／`vaesem.vv`／`vaesem.vs`／`vaeskf1.vi`／`vaeskf2.vi` 这版蓝绿了；`vaesdf.vx`／`vaesdm.vx`／`vaesef.vx`／`vaesem.vx` 不染（.vx 形根本不存在，汇编器不认）；`vaesdf.vvx`／`vaeskf1.vix` 整串黑字不染（186 实测规则：整词不在表里＋词干 vaesdf／vaeskf1 不在不带点表里＝整串不染）；`vaesdf`／`vaesdm`／`vaesef`／`vaesem`／`vaeskf1`／`vaeskf2` 裸形不染（后缀是必需的，这版没进表）；`vaesdf.vv v1, v2, v3` 里的 `vaesdf.vv` 照染、`vaeskf1.vi v1, v2` 里的 `vaeskf1.vi` 照染（着色器不认操作数个数，汇编器才卡）；.vv 形和 .vs 形是二元形、.vi 形是三元形带立即数轮号，别当成写错了；`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvks／Zvknhb 族，留给 Zvks 版）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1306 例全过（SyntaxLanguageTest 553 例，v0.1.190 的 1302＋4 新例）。

## 真机验什么

- 打开一段手写的 Zvkn 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zvkn_demo:
      vaesdf.vv v1, v2
      vaesdf.vs v1, v2
      vaesdm.vv v1, v2
      vaesem.vv v1, v2
      vaeskf1.vi v1, v2, 0
      vadd.vv v1, v2, v3
      fadd.s fa0, fa1, fa2
      add a0, a1, a2
      ret
      .asciz "hi" // done
  ```
  10 个新词蓝绿（助记符色），vadd.vv 照旧蓝绿，zvkn_demo 标号蓝绿，注释灰。
- 再打开 190 的 Zvkg 样例（本仓库 hidden/ci-0.1.190/test-highlight-zvkg.s）：2 个 Zvkg 词照旧蓝绿。
- 打开 189 的 Zvbc 样例（本仓库 hidden/ci-0.1.189/test-highlight-zvbc.s）：4 个 Zvbc 词照旧蓝绿。
- 打开 188 的 Zvbb 样例（本仓库 hidden/ci-0.1.188/test-highlight-zvbb.s）：13 个 Zvbb 词照旧蓝绿。
- 打开 187 的 Zfh 样例（本仓库 hidden/ci-0.1.187/test-highlight-zfh.s）：29 个 Zfh／Zfhmin 词照旧蓝绿。
- 打开 186 的 Zfa 样例（本仓库 hidden/ci-0.1.186/test-highlight-zfa.s）：11 个 Zfa 词照旧蓝绿。
- 打开 177 的 Zicond 样例（本仓库 hidden/ci-0.1.177/test-highlight-zicond.s）：czero.eqz／czero.nez 照旧蓝绿。
- 打开 149／150 的 RISC-V 样例（本仓库 hidden/ci-0.1.150/test-highlight-riscv.s）：颜色照旧。

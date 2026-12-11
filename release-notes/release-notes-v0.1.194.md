# TX管理器 v0.1.194

## 改了什么

- **RISC-V Zvkb 向量位操作指令，3 个新词进表**（探针第二轮全绿，hidden/ci-0.1.194/probe-run2.log）：vandn.vv／vandn.vx（Zvkb 本族的与非）＋vbrev.v（Zvbb 的词，188 那版探针漏了，这版顺手补进表）。3 个全是带点词，词表从不带点 2766、带点 666、合计 3432 变成不带点 2766、带点 669、合计 3435。
- **探针又纠正了三个前提（第一轮跑完定罪，见 probe-run1.log）**。派单写的是候选清单，汇编器说了算：
  - **vandn.vi 这个名根本不存在**：派单列了 vandn.vv／vandn.vx／vandn.vi 三形，但 vandn.vi 在 _zvkb／_zvkn／_zvbb／_zvks／_zvknhb 八个门下全是 unrecognized instruction mnemonic（did-you-mean 只给 vand.vi／vandn.vv／vandn.vx），Zvkb 的 vandn 只有 .vv／.vx 两形，没有 .vi。
  - **vbrev.v 不在表里，是 188 漏掉的词**：派单说 vbrev.v「已在 Zvbb 里」，实际表里没有——188 的探针候选清单里就没它（probe-zvbb188.py 只有 vbrev8.v）。vbrev.v 是真词，在 _zvbb 下编得过、在 _zvkb／_zvkn／_zvks 下编不过（报 requires 'Zvbb'），这版当 Zvbb 补漏收进表。
  - **LLVM 里 Zvkb 是 Zvbb 的子集**：派单默认 vandn 二人在 _zvbb 下编不过，实际 _zvbb 门下 Zvkb 的 9 个词全开（vandn 二人也不例外）；反过来 _zvkb 不开 vbrev.v／vclz.v／vctz.v／vcpop.v／vwsll 这 7 个 Zvbb 专属词。
- **vclz.v／vctz.v／vcpop.v 是 Zvbb 专属词**：手册上它们也算 Zvkb 的词，但在 LLVM 里只认 Zvbb 的门——在 _zvkb／_zvkn／_zvks 下编不过（报 requires 'Zvbb'），只在 _zvbb 下开。探针以汇编器为准，不手猜手册。
- **3 个词怎么试的**（NDK r30 的 clang 21.0.0 主探，rv64 -march=rv64gcv_zvkb、rv32 -march=rv32gcv_zvkb 分开探；NDK r31 Beta 1 的 clang 23.0.1 交叉验三份样例文件一次编过）：
  - **r31 正式版还没出，所以这版不干等**：193 查过官方下载页，最新 LTS 仍是 r30、最新预发布仍是 r31 beta 1；dl.google.com 上 r31 的包还是 404。4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）继续等 r31 正式版。
  - **3 个词的门各不相同**：vandn 二人在 _zvkb／_zvkn／_zvbb／_zvks 四个门下都编得过，在 _zvknhb 下编不过；vbrev.v 只在 _zvbb 下开；和 Zvbb 重叠的 7 个词（vbrev8.v／vrev8.v／vrol.vv／vrol.vx／vror.vi／vror.vv／vror.vx）在 _zvkb／_zvkn／_zvbb／_zvks 下都开；9 个词在 _zvknhb 下全不开（Zvknhb 不含 Zvkb／Zvbb）。Zvkb 是 Zvkn 的子扩展，也是 Zvks 的子扩展——复合的是 Zvkn（Zvkned + Zvknha + Zvknhb + Zvkb + Zvkt）与 Zvks（Zvksed + Zvksh + Zvkb + Zvkt），Zvkb 本身是单一子扩展。
  - **各形的元数一样，别脑补**：vandn 二人全是三元形 `vandn.vv v1, v2, v3`／`vandn.vx v1, v2, a0`（只给两个操作数报 too few operands）；vbrev.v 是二元形 `vbrev.v v1, v2`（给三个编不过）；vandn 没有 .vs 形、也没有 .vi 形，vbrev 没有 .vs 形、也没有 .vx 形（`vandn.vs`／`vandn.vi`／`vbrev.vs`／`vbrev.vx` 全是 unrecognized instruction mnemonic）。
  - **操作数形**：目标必须是向量寄存器，整数目标编不过；第二操作数必须是向量寄存器，给整数寄存器编不过。
  - **rv32／rv64 分开探**：9 个词两边都编得过，没有 RV32 专属词；不带 _zvkb 时 3 个代表词全编不过（旗标真管事）；近似词 9 个（每词 +x）全编不过且不在表里；大写 9/9 编过；编码 10/10 钉死（两次重编一字节不差，vandn.vv 062180d7、vandn.vx 062540d7、vbrev.v 4a2520d7、vbrev8.v 4a2420d7、vrev8.v 4a24a0d7、vrol.vv 562180d7、vrol.vx 562540d7、vror.vi 5221b0d7、vror.vv 522180d7、vror.vx 522540d7，encodings-zvkb194.txt）。清单在 verified-table-zvkb194.txt。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，193 的 Zvknhb 样例、192 的 Zvks 样例、191 的 Zvkn 样例、190 的 Zvkg 样例、189 的 Zvbc 样例、188 的 Zvbb 样例、187 的 Zfh 样例、186 的 Zfa 样例、185 的掉队词样例、184 的 al／cs 条件码样例、183 的 MPX 样例、182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **下次的方向**：剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；Zvkt 的词留给以后一版；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 在条件指令行里 184 那版起不染了（csel／ccmp／it 这些行），但 RISC-V 文件里一个名叫 `cs` 的标号／符号（如 `j cs`）还是会染——扫描器分不出架构，RISC-V 样例里又一个裸 cs／al 都没有（探针已验），没法按行首助记符再分。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；光秃 `bc` 还是会染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染）。**184 新记的**：`.word al` 这种指令行上的符号、行首裸 `al`／`cs`（前面没有助记符）、`=al` 这种字面量池符号也照旧染——都是同一个“共享扫描器分不出架构／分不出符号和寄存器”的根子，留给以后（真要修得做架构检测，是另一版的事）。**186 新记的**：`fli.h fa0, 1.0` 黑字不染（Zfa 的词、但要 Zfh 才开，留待 Zfh 版）；`fli.s fa0, 3.14159`／`fli.s fa0, 0.0` 里的 `fli.s` 照染（着色器不认立即数是不是 32 个定值之一）；`fcvtmod.w.d a0, fa0`（两操作数形）里的 `fcvtmod.w.d` 照染（着色器不认操作数个数）；`fli.sx`／`fminm.sx`／`fcvtmod.w.dx` 整串黑字不染（带点扫描查的是整段后缀，`fli.sx` 整个不在表里、掉回不带点查 `fli` 也不在表里；只有词干本身就是不带点词的才染词干，如 `fence.i2` 染 `fence`）；`fround.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）。**187 新记的**：`fli.h` 这版蓝绿了（186 那句“黑字不染”作废）；Zfhmin 6 个和 Zfh-only 23 个颜色一样（着色器不分扩展）；`fli.hx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`fadd.hx`／`fmin.hx`／`fcvt.h.sx` 只染词干 `fadd`／`fmin`／`fcvt`（词干本身就是 A64 的不带点词，fence.i2 同款）；`fadd.h fa0, fa1`（两操作数形）里的 `fadd.h` 照染（着色器不认操作数个数）；`fcvt.h.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）；`fmin.h`／`fmax.h` 和 `fmin.s`／`fmax.s` 是不同词（.h 半精度、.s 单精度），别当成重复。**188 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx`／`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbb 的词，门在 Zvbc／Zvkg，等各自的版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vror.vi v1, v2, 32` 里的 `vror.vi` 照染（着色器不认立即数是不是 0–31，汇编器也不卡——实测 32 编得过）；`vwsll.vi v1, v2, 32` 里的 `vwsll.vi` 照染（着色器不认立即数范围，汇编器卡 32 但着色器不卡）；`vclz.vx`／`vrol.vvx`／`vwsll.vix`／`vbrev8.vx`／`vrev8.vx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`vrol.vv` 和 `vrol.vx` 是两个词、`vwsll.vv`／`vwsll.vx`／`vwsll.vi` 是三个词，别当成重复进表。**189 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx` 这版蓝绿了（188 那句“黑字不染”作废）；`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbc 的词，门在 Zvkg，等下一版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vclmul.vi`／`vclmulh.vi` 不染（.vi 形根本不存在，汇编器不认）；`vclmul.vvx`／`vclmulh.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vclmul／vclmulh 不在不带点表里＝整串不染）；`vclmul`／`vclmulh` 裸形不染（后缀是必需的，这版没进表）；`vclmul.vv` 和 `vclmul.vx` 是两个词、`vclmulh.vv`／`vclmulh.vx` 同款，别当成重复进表。**190 新记的**：`vghsh.vv`／`vgmul.vv` 这版蓝绿了（188／189 那句“黑字不染”作废）；`vghsh.vx`／`vgmul.vx`／`vghsh.vi`／`vgmul.vi` 不染（.vx／.vi 形根本不存在，汇编器不认）；`vghsh.vvx`／`vgmul.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vghsh／vgmul 不在不带点表里＝整串不染）；`vghsh`／`vgmul` 裸形不染（后缀是必需的，这版没进表）；`vgmul.vv v1, v2, v3` 里的 `vgmul.vv` 照染、`vghsh.vv v1, v2` 里的 `vghsh.vv` 照染（着色器不认操作数个数，汇编器才卡）；vghsh 是三元形、vgmul 是二元形，别当成写错了。**191 新记的**：`vaesdf.vv`／`vaesdf.vs`／`vaesdm.vv`／`vaesdm.vs`／`vaesef.vv`／`vaesef.vs`／`vaesem.vv`／`vaesem.vs`／`vaeskf1.vi`／`vaeskf2.vi` 这版蓝绿了；`vaesdf.vx`／`vaesdm.vx`／`vaesef.vx`／`vaesem.vx` 不染（.vx 形根本不存在，汇编器不认）；`vaesdf.vvx`／`vaeskf1.vix` 整串黑字不染（186 实测规则：整词不在表里＋词干 vaesdf／vaeskf1 不在不带点表里＝整串不染）；`vaesdf`／`vaesdm`／`vaesef`／`vaesem`／`vaeskf1`／`vaeskf2` 裸形不染（后缀是必需的，这版没进表）；`vaesdf.vv v1, v2, v3` 里的 `vaesdf.vv` 照染、`vaeskf1.vi v1, v2` 里的 `vaeskf1.vi` 照染（着色器不认操作数个数，汇编器才卡）；.vv 形和 .vs 形是二元形、.vi 形是三元形带立即数轮号，别当成写错了；`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvks／Zvknhb 族，留给 Zvks 版）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。**192 新记的**：`vsm4r.vs`／`vsm4k.vi`／`vsm3me.vv`／`vsm3c.vi` 这版蓝绿了；`vsm4r.vv` 不染（.vv 形根本不存在，汇编器不认）；`vsm4r.vsx`／`vsm3me.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vsm4r／vsm3me 不在不带点表里＝整串不染）；`vsm4r`／`vsm4k`／`vsm3me`／`vsm3c` 裸形不染（后缀是必需的，这版没进表）；`vsm4r.vs v1, v2, v3` 里的 `vsm4r.vs` 照染、`vsm3me.vv v1, v2` 里的 `vsm3me.vv` 照染、`vsm4k.vi v1, v2` 里的 `vsm4k.vi` 照染（着色器不认操作数个数，汇编器才卡）；vsm4r.vs 是二元形、vsm3me.vv 是三元形、.vi 形是三元形带立即数，别当成写错了；`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版还是黑字不染（191 那句“留给 Zvks 版”作废——探针已证它们是 Zvknhb／Zvkn 族的，等以后一个 Zvknhb 版）；`vsha256sig0.vv`／`vsha512sum0r.vv` 这些名黑字不染（向量指令里根本没有这些名，汇编器不认）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvks 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。**193 新记的**：`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版蓝绿了（192 那句“等以后一个 Zvknhb 版”到站了——这版就是那个 Zvknhb 版）；`vsha2ms.vs`／`vsha2ch.vs`／`vsha2cl.vs`／`vsha2ms.vx` 不染（.vs／.vx 形根本不存在，汇编器不认）；`vsha2ms.vvx`／`vsha2ch.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vsha2ms／vsha2ch 不在不带点表里＝整串不染）；`vsha2ms`／`vsha2ch`／`vsha2cl` 裸形不染（后缀是必需的，这版没进表）；`vsha2ms.vv v1, v2` 里的 `vsha2ms.vv` 照染（着色器不认操作数个数，汇编器才卡）；三条全是三元形，别当成写错了；`vsha2c.vv` 黑字不染（这个名汇编器根本不认，词本身不存在）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。**194 新记的**：`vandn.vv`／`vandn.vx` 这版蓝绿了（191／192／193 那句“留给 Zvkb 版”到站了——这版就是那个 Zvkb 版）；`vbrev.v` 这版蓝绿了（188 那版探针漏了它，表里一直没有，这版当 Zvbb 补漏收进来了）；`vandn.vs`／`vandn.vi` 不染（.vs／.vi 形根本不存在，汇编器不认；vandn.vi 这个名在八个门下全是 unrecognized，词本身不存在）；`vbrev.vs`／`vbrev.vx` 不染（形根本不存在，汇编器不认）；`vandn.vvx`／`vbrev.vx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vandn／vbrev 不在不带点表里＝整串不染）；`vandn`／`vbrev` 裸形不染（后缀是必需的，这版没进表）；`vandn.vv v1, v2` 里的 `vandn.vv` 照染、`vbrev.v v1, v2, v3` 里的 `vbrev.v` 照染（着色器不认操作数个数，汇编器才卡）；vandn 二人全是三元形、vbrev.v 是二元形，别当成写错了；`vclz.v`／`vctz.v`／`vcpop.v` 在 _zvkb 下编不过、着色器里照旧染（词在表里，着色器不分门）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1318 例全过（SyntaxLanguageTest 565 例，v0.1.193 的 1314＋4 新例）。

## 真机验什么

- 打开一段手写的 Zvkb 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zvkb_demo:
      vandn.vv v1, v2, v3
      vandn.vx v1, v2, a0
      vbrev.v v1, v2
      vadd.vv v1, v2, v3
      fadd.s fa0, fa1, fa2
      add a0, a1, a2
      ret
      .asciz "hi" // done
  ```
  3 个新词蓝绿（助记符色），vadd.vv 照旧蓝绿，zvkb_demo 标号蓝绿，注释灰。
- 打开 _zvbb 样例（本仓库 hidden/ci-0.1.194/test-highlight-zvkb-zvbb.s）：vbrev.v 蓝绿，vclz.v／vctz.v／vcpop.v／vrev8.v／vrol.vv 照旧蓝绿。
- 再打开 193 的 Zvknhb 样例（本仓库 hidden/ci-0.1.193/test-highlight-zvknhb.s）：3 个 Zvknhb 词照旧蓝绿。
- 打开 192 的 Zvks 样例（本仓库 hidden/ci-0.1.192/test-highlight-zvks.s）：4 个 Zvks 词照旧蓝绿。
- 打开 191 的 Zvkn 样例（本仓库 hidden/ci-0.1.191/test-highlight-zvkn.s）：10 个 Zvkn 词照旧蓝绿。
- 打开 190 的 Zvkg 样例（本仓库 hidden/ci-0.1.190/test-highlight-zvkg.s）：2 个 Zvkg 词照旧蓝绿。
- 打开 189 的 Zvbc 样例（本仓库 hidden/ci-0.1.189/test-highlight-zvbc.s）：4 个 Zvbc 词照旧蓝绿。
- 打开 188 的 Zvbb 样例（本仓库 hidden/ci-0.1.188/test-highlight-zvbb.s）：13 个 Zvbb 词照旧蓝绿。
- 打开 187 的 Zfh 样例（本仓库 hidden/ci-0.1.187/test-highlight-zfh.s）：29 个 Zfh／Zfhmin 词照旧蓝绿。
- 打开 186 的 Zfa 样例（本仓库 hidden/ci-0.1.186/test-highlight-zfa.s）：11 个 Zfa 词照旧蓝绿。
- 打开 177 的 Zicond 样例（本仓库 hidden/ci-0.1.177/test-highlight-zicond.s）：czero.eqz／czero.nez 照旧蓝绿。
- 打开 149／150 的 RISC-V 样例（本仓库 hidden/ci-0.1.150/test-highlight-riscv.s）：颜色照旧。

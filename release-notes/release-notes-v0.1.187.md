# TX管理器 v0.1.187

## 改了什么

- **RISC-V Zfh／Zfhmin 半精度浮点指令，29 个新词进表**（探针第二轮全绿，hidden/ci-0.1.187/probe-run2.log）：fli.h（186 版掉队、这版主角）、fadd.h／fsub.h／fmul.h／fdiv.h／fsqrt.h（算术）、fmin.h／fmax.h／fsgnj.h／fsgnjn.h／fsgnjx.h（符号与极值）、fmadd.h／fmsub.h／fnmsub.h／fnmadd.h（融合乘加）、fcvt.h.s／fcvt.s.h／fcvt.h.d／fcvt.d.h／fcvt.w.h／fcvt.wu.h／fcvt.h.w／fcvt.h.wu（转换）、fle.h／flt.h／feq.h（比较）、fclass.h（分类）、fmv.h.x／fmv.x.h（移动）。29 个全是带点词，词表从不带点 2766、带点 601、合计 3367 变成不带点 2766、带点 630、合计 3396。
- **29 个词怎么试的**（NDK r30 的 clang 21.0.0 主探，rv64 -march=rv64gc_zfh、rv32 -march=rv32gc_zfh 分开探；NDK r31 Beta 1 的 clang 23.0.1 交叉验样例文件一次编过）：
  - **Zfhmin 只有 6 个**：fcvt.h.s／fcvt.s.h／fcvt.h.d／fcvt.d.h（浮点↔半精度转换）＋ fmv.h.x／fmv.x.h（移动）。**整数↔半精度转换 fcvt.w.h／fcvt.wu.h／fcvt.h.w／fcvt.h.wu 是 Zfh-only**——在 _zfhmin 下报 `instruction requires the following: 'Zfh' (Half-Precision Floating-Point)`。第一轮探针我原来以为 Zfhmin 是“转换／移动 10 个”，实测打脸，已纠正；r31 clang 23.0.1 和 rv32 目标交叉验过同一结论，不是 r30 的怪癖。
  - **Zfh-only 23 个**：算术 14 个（fadd.h／fsub.h／fmul.h／fdiv.h／fsqrt.h／fmin.h／fmax.h／fsgnj.h／fsgnjn.h／fsgnjx.h／fmadd.h／fmsub.h／fnmsub.h／fnmadd.h）＋比较／分类 4 个（fle.h／flt.h／feq.h／fclass.h）＋整数↔半精度转换 4 个（fcvt.w.h／fcvt.wu.h／fcvt.h.w／fcvt.h.wu）＋ fli.h。着色器里 Zfhmin 和 Zfh-only 颜色一样（只看词在不在表里，不分扩展），归属只写在设计卡和代码注释里。
  - **fli.h 这版进表了**：fli.h 是 Zfa 的词、但半精度操作数要 Zfh 才开——光 _zfh 下编不过（要 Zfa），_zfa_zfhmin 下编不过（186 同款），只在 _zfa_zfh 下编过。
  - **操作数形**：fadd.h／fmin.h／fmax.h／fsgnj.h 一族是三元形 `fa0, fa1, fa2`，只给两个操作数编不过；fsqrt.h／fclass.h 是二元形，只给一个操作数编不过；fmadd.h 一族是四元形 `fa0, fa1, fa2, fa3`，只给三个操作数编不过；fcvt.h.s 三元形带显式舍入模式也编得过（`fcvt.h.s fa0, fa1, rne`）；fle.h／flt.h／feq.h／fcvt.w.h 的目标必须是整数寄存器，浮点目标编不过；fmv.h.x 的目标必须是浮点寄存器，整数目标编不过。
  - **rv32／rv64 分开探**：29 个词两边都编得过，没有 RV32 专属词；Zfhmin 分流 rv32 和 rv64 归属一致，无分歧；不带 _zfh 时 6 个代表词全编不过（旗标真管事）；_zfhmin 下算术 7 个代表词全编不过；近似词 29 个（每词 +x）全编不过且不在表里；大写 29/29 编过；编码 29/29 钉死（两次重编一字节不差，encodings-zfh187.txt）。清单在 verified-table-zfh187.txt。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，186 的 Zfa 样例、185 的掉队词样例、184 的 al／cs 条件码样例、183 的 MPX 样例、182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **下次的方向**：剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 在条件指令行里 184 那版起不染了（csel／ccmp／it 这些行），但 RISC-V 文件里一个名叫 `cs` 的标号／符号（如 `j cs`）还是会染——扫描器分不出架构，RISC-V 样例里又一个裸 cs／al 都没有（探针已验），没法按行首助记符再分。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；光秃 `bc` 还是会染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染）。**184 新记的**：`.word al` 这种指令行上的符号、行首裸 `al`／`cs`（前面没有助记符）、`=al` 这种字面量池符号也照旧染——都是同一个“共享扫描器分不出架构／分不出符号和寄存器”的根子，留给以后（真要修得做架构检测，是另一版的事）。**186 新记的**：`fli.h fa0, 1.0` 黑字不染（Zfa 的词、但要 Zfh 才开，留待 Zfh 版）；`fli.s fa0, 3.14159`／`fli.s fa0, 0.0` 里的 `fli.s` 照染（着色器不认立即数是不是 32 个定值之一）；`fcvtmod.w.d a0, fa0`（两操作数形）里的 `fcvtmod.w.d` 照染（着色器不认操作数个数）；`fli.sx`／`fminm.sx`／`fcvtmod.w.dx` 整串黑字不染（带点扫描查的是整段后缀，`fli.sx` 整个不在表里、掉回不带点查 `fli` 也不在表里；只有词干本身就是不带点词的才染词干，如 `fence.i2` 染 `fence`）；`fround.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）。**187 新记的**：`fli.h` 这版蓝绿了（186 那句“黑字不染”作废）；Zfhmin 6 个和 Zfh-only 23 个颜色一样（着色器不分扩展）；`fli.hx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`fadd.hx`／`fmin.hx`／`fcvt.h.sx` 只染词干 `fadd`／`fmin`／`fcvt`（词干本身就是 A64 的不带点词，fence.i2 同款）；`fadd.h fa0, fa1`（两操作数形）里的 `fadd.h` 照染（着色器不认操作数个数）；`fcvt.h.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）；`fmin.h`／`fmax.h` 和 `fmin.s`／`fmax.s` 是不同词（.h 半精度、.s 单精度），别当成重复。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1290 例全过（SyntaxLanguageTest 537 例，v0.1.186 的 1286＋4 新例）。

## 真机验什么

- 打开一段手写的 Zfh 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zfh_demo:
      fli.h fa0, 1.0
      fadd.h fa0, fa1, fa2
      fsub.h fa0, fa1, fa2
      fmul.h fa0, fa1, fa2
      fdiv.h fa0, fa1, fa2
      fsqrt.h fa0, fa1
      fmin.h fa0, fa1, fa2
      fmax.h fa0, fa1, fa2
      fsgnj.h fa0, fa1, fa2
      fmadd.h fa0, fa1, fa2, fa3
      fcvt.h.s fa0, fa1
      fcvt.s.h fa0, fa1
      fcvt.h.d fa0, fa1
      fcvt.d.h fa0, fa1
      fcvt.w.h a0, fa1
      fcvt.h.w fa0, a1
      fle.h a0, fa1, fa2
      feq.h a0, fa1, fa2
      fclass.h a0, fa1
      fmv.h.x fa0, a1
      fmv.x.h a0, fa1
      fmin.s fa0, fa1, fa2
      fmax.s fa0, fa1, fa2
      add a0, a1, a2
      ret
      .asciz "hi" // done
  ```
  29 个新词蓝绿（助记符色），fmin.s／fmax.s 照旧蓝绿，zfh_demo 标号蓝绿，注释灰。
- 再打开 186 的 Zfa 样例（本仓库 hidden/ci-0.1.186/test-highlight-zfa.s）：11 个 Zfa 词照旧蓝绿，fli.h 这版也蓝绿了（186 那版黑字）。
- 打开 177 的 Zicond 样例（本仓库 hidden/ci-0.1.177/test-highlight-zicond.s）：czero.eqz／czero.nez 照旧蓝绿。
- 打开 149／150 的 RISC-V 样例（本仓库 hidden/ci-0.1.150/test-highlight-riscv.s）：颜色照旧。

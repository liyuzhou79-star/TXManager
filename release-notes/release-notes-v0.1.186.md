# TX管理器 v0.1.186

## 改了什么

- **RISC-V Zfa 浮点附加指令，11 个新词进表**（探针第一轮全绿，hidden/ci-0.1.186/probe-run1.log）：fli.s／fli.d（立即数加载）、fminm.s／fminm.d／fmaxm.s／fmaxm.d（带 NaN 规则的最小最大）、fround.s／fround.d／froundnx.s／froundnx.d（舍入到整数）、fcvtmod.w.d（双精度转 32 位带符号整数再取模）。11 个全是带点词，词表从不带点 2766、带点 590、合计 3356 变成不带点 2766、带点 601、合计 3367。
- **11 个词怎么试的**（NDK r30 的 clang 21.0.0 主探，rv64 -march=rv64gc_zfa、rv32 -march=rv32gc_zfa 分开探；NDK r31 Beta 1 的 clang 23.0.1 交叉验样例文件一次编过）：
  - **fli.s／fli.d**：立即数加载，canonical 形 `fli.s fa0, 1.0`。立即数只有 32 个定值能过——1.0／-1.0／0.5／2.0／0.25／1.5／3.0／4.0／16.0／0.125／inf 手验过；-0.5／-2.0／0.0／3.14159／1e2 在这把 clang 下编不过（只影响操作数，助记符照染）。缺立即数、整数目标都编不过。
  - **fminm.s／fminm.d／fmaxm.s／fmaxm.d**：三元形 `fa0, fa1, fa2`，NaN 规则和 F 扩展的 fmin／fmax 不一样（quiet NaN 透传、-0.0 < +0.0）——是不同词，别当成重复。只给两个操作数、给四个操作数都编不过。
  - **fround.s／fround.d／froundnx.s／froundnx.d**：二元形（动态舍入模式），只给一个操作数编不过；三元形带显式舍入模式也编得过（`fround.s fa0, fa1, rne`）。
  - **fcvtmod.w.d**：三元形，第三操作数是舍入模式助记符、只认 rtz——两操作数报 `too few operands for instruction`，第三操作数是寄存器报 `operand must be a valid floating point rounding mode mnemonic`，rne／rdn／rup／rmm／dyn 全拒，只有 rtz 过；浮点目标编不过；`.w.s`／`.wu.d` 形不存在（fcvtmod 只有 .w.d 形）。
  - **fli.h 没进表，留待 Zfh 版**：fli.h 是 Zfa 的词、但半精度操作数要 Zfh 才开——plain _zfa 下报 `instruction requires the following: 'Zfh' (Half-Precision Floating-Point) or 'Zvfh'`，_zfa_zfhmin 下还是同一句，只在 _zfa_zfh 下编过；光 _zfh 下报 `requires 'Zfa'`。派单：Zfh 的半精度词不混进 Zfa 这版。
  - **rv32／rv64 分开探**：11 个词两边都编得过，没有 RV32 专属词；不带 _zfa 时 6 个代表词全编不过（旗标真管事）；近似词 11 个（每词 +x）全编不过且不在表里；大写 11/11 编过；编码 11/11 钉死（两次重编一字节不差，encodings-zfa186.txt）。清单在 verified-table-zfa186.txt。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，185 的掉队词样例、184 的 al／cs 条件码样例、183 的 MPX 样例、182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **下次的方向**：Zfh／Zfhmin 版（fli.h 在那版进表，rv32 下的 Zfh 门那版再验）；剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 在条件指令行里 184 那版起不染了（csel／ccmp／it 这些行），但 RISC-V 文件里一个名叫 `cs` 的标号／符号（如 `j cs`）还是会染——扫描器分不出架构，RISC-V 样例里又一个裸 cs／al 都没有（探针已验），没法按行首助记符再分。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；光秃 `bc` 还是会染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染）。**184 新记的**：`.word al` 这种指令行上的符号、行首裸 `al`／`cs`（前面没有助记符）、`=al` 这种字面量池符号也照旧染——都是同一个“共享扫描器分不出架构／分不出符号和寄存器”的根子，留给以后（真要修得做架构检测，是另一版的事）。**186 新记的**：`fli.h fa0, 1.0` 黑字不染（Zfa 的词、但要 Zfh 才开，留待 Zfh 版）；`fli.s fa0, 3.14159`／`fli.s fa0, 0.0` 里的 `fli.s` 照染（着色器不认立即数是不是 32 个定值之一）；`fcvtmod.w.d a0, fa0`（两操作数形）里的 `fcvtmod.w.d` 照染（着色器不认操作数个数）；`fli.sx`／`fminm.sx`／`fcvtmod.w.dx` 整串黑字不染（带点扫描查的是整段后缀，`fli.sx` 整个不在表里、掉回不带点查 `fli` 也不在表里；只有词干本身就是不带点词的才染词干，如 `fence.i2` 染 `fence`）；`fround.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1286 例全过（SyntaxLanguageTest 533 例，v0.1.185 的 1282＋4 新例）。

## 真机验什么

- 打开一段手写的 Zfa 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zfa_demo:
      fli.s fa0, 1.0
      fli.d fa0, 1.0
      fminm.s fa0, fa1, fa2
      fmaxm.d fa0, fa1, fa2
      fround.s fa0, fa1
      froundnx.d fa0, fa1
      fcvtmod.w.d a0, fa0, rtz
      fli.h fa0, 1.0
      fmin.s fa0, fa1, fa2
      fmax.s fa0, fa1, fa2
      add a0, a1, a2
      ret
      .asciz "hi" // done
  ```
  11 个新词蓝绿（助记符色），fli.h 黑字不染（留待 Zfh 版），fmin.s／fmax.s 照旧蓝绿，zfa_demo 标号蓝绿，注释灰。
- 再打开 177 的 Zicond 样例（本仓库 hidden/ci-0.1.177/test-highlight-zicond.s）：czero.eqz／czero.nez 照旧蓝绿。
- 打开 149／150 的 RISC-V 样例（本仓库 hidden/ci-0.1.150/test-highlight-riscv.s）：颜色照旧。

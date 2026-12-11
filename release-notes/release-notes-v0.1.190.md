# TX管理器 v0.1.190

## 改了什么

- **RISC-V Zvkg 向量 GHASH 指令，2 个新词进表**（探针第一轮全绿，hidden/ci-0.1.190/probe-run1.log）：vghsh.vv（GHASH 缩减）／vgmul.vv（GHASH 乘法）。2 个全是带点词，词表从不带点 2766、带点 647、合计 3413 变成不带点 2766、带点 649、合计 3415。
- **2 个词怎么试的**（NDK r30 的 clang 21.0.0 主探，rv64 -march=rv64gcv_zvkg、rv32 -march=rv32gcv_zvkg 分开探；NDK r31 Beta 1 的 clang 23.0.1 交叉验样例文件一次编过）：
  - **r31 正式版还没出，所以这版不干等**：189 查过官方下载页，最新 LTS 仍是 r30、最新预发布仍是 r31 beta 1；dl.google.com 上 r31 的包还是 404。4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）继续等 r31 正式版。
  - **vghsh／vgmul 这版是主角**：188／189 那版它们在 _zvbb 下和 _zvbc 下全编不过、只在 _zvkg 下开，这版逐个验过——2 个在 rv64gcv_zvkg 和 rv32gcv_zvkg 下都编得过，在 _zvbb／_zvbc 下和不带 _zvkg 的 rv64gcv 下都编不过（Zvkg 本族词，不和邻扩展共用）。
  - **两条的操作数个数不一样**：vghsh.vv 是三元形 `vghsh.vv v1, v2, v3`（只给两个操作数报 too few operands），vgmul.vv 是二元形 `vgmul.vv v1, v2`（给三个操作数报 invalid operand）——别当成写错了。
  - **没有 .vx／.vi 形**：vghsh／vgmul 只有 .vv 一种后缀形，`vghsh.vx v1, v2, a0`／`vgmul.vx v1, v2, a0`／`vghsh.vi v1, v2, 3`／`vgmul.vi v1, v2, 3` 都编不过。
  - **操作数形**：目标必须是向量寄存器，整数目标编不过；vghsh.vv 的第三操作数必须是向量寄存器，给整数寄存器编不过；vgmul.vv 的第二操作数必须是向量寄存器，给整数寄存器编不过。
  - **rv32／rv64 分开探**：2 个词两边都编得过，没有 RV32 专属词；Zvbb 的 13 个词和 Zvbc 的 4 个词在 _zvkg 下全编不过（边界重验钉死）；不带 _zvkg 时 2 个代表词全编不过（旗标真管事）；近似词 2 个（每词 +x）全编不过且不在表里；大写 2/2 编过；编码 2/2 钉死（两次重编一字节不差，vghsh.vv b221a0f7、vgmul.vv a228a0f7，encodings-zvkg190.txt）。清单在 verified-table-zvkg190.txt。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，189 的 Zvbc 样例、188 的 Zvbb 样例、187 的 Zfh 样例、186 的 Zfa 样例、185 的掉队词样例、184 的 al／cs 条件码样例、183 的 MPX 样例、182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **下次的方向**：剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；Zvkn／Zvks 的其他向量密码词（Zvkned／Zvknhb／Zvkb／Zvkt／Zksed／Zksh）留给以后一版；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 在条件指令行里 184 那版起不染了（csel／ccmp／it 这些行），但 RISC-V 文件里一个名叫 `cs` 的标号／符号（如 `j cs`）还是会染——扫描器分不出架构，RISC-V 样例里又一个裸 cs／al 都没有（探针已验），没法按行首助记符再分。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；光秃 `bc` 还是会染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染）。**184 新记的**：`.word al` 这种指令行上的符号、行首裸 `al`／`cs`（前面没有助记符）、`=al` 这种字面量池符号也照旧染——都是同一个“共享扫描器分不出架构／分不出符号和寄存器”的根子，留给以后（真要修得做架构检测，是另一版的事）。**186 新记的**：`fli.h fa0, 1.0` 黑字不染（Zfa 的词、但要 Zfh 才开，留待 Zfh 版）；`fli.s fa0, 3.14159`／`fli.s fa0, 0.0` 里的 `fli.s` 照染（着色器不认立即数是不是 32 个定值之一）；`fcvtmod.w.d a0, fa0`（两操作数形）里的 `fcvtmod.w.d` 照染（着色器不认操作数个数）；`fli.sx`／`fminm.sx`／`fcvtmod.w.dx` 整串黑字不染（带点扫描查的是整段后缀，`fli.sx` 整个不在表里、掉回不带点查 `fli` 也不在表里；只有词干本身就是不带点词的才染词干，如 `fence.i2` 染 `fence`）；`fround.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）。**187 新记的**：`fli.h` 这版蓝绿了（186 那句“黑字不染”作废）；Zfhmin 6 个和 Zfh-only 23 个颜色一样（着色器不分扩展）；`fli.hx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`fadd.hx`／`fmin.hx`／`fcvt.h.sx` 只染词干 `fadd`／`fmin`／`fcvt`（词干本身就是 A64 的不带点词，fence.i2 同款）；`fadd.h fa0, fa1`（两操作数形）里的 `fadd.h` 照染（着色器不认操作数个数）；`fcvt.h.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）；`fmin.h`／`fmax.h` 和 `fmin.s`／`fmax.s` 是不同词（.h 半精度、.s 单精度），别当成重复。**188 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx`／`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbb 的词，门在 Zvbc／Zvkg，等各自的版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vror.vi v1, v2, 32` 里的 `vror.vi` 照染（着色器不认立即数是不是 0–31，汇编器也不卡——实测 32 编得过）；`vwsll.vi v1, v2, 32` 里的 `vwsll.vi` 照染（着色器不认立即数范围，汇编器卡 32 但着色器不卡）；`vclz.vx`／`vrol.vvx`／`vwsll.vix`／`vbrev8.vx`／`vrev8.vx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`vrol.vv` 和 `vrol.vx` 是两个词、`vwsll.vv`／`vwsll.vx`／`vwsll.vi` 是三个词，别当成重复进表。**189 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx` 这版蓝绿了（188 那句“黑字不染”作废）；`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbc 的词，门在 Zvkg，等下一版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vclmul.vi`／`vclmulh.vi` 不染（.vi 形根本不存在，汇编器不认）；`vclmul.vvx`／`vclmulh.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vclmul／vclmulh 不在不带点表里＝整串不染）；`vclmul`／`vclmulh` 裸形不染（后缀是必需的，这版没进表）；`vclmul.vv` 和 `vclmul.vx` 是两个词、`vclmulh.vv`／`vclmulh.vx` 同款，别当成重复进表。**190 新记的**：`vghsh.vv`／`vgmul.vv` 这版蓝绿了（188／189 那句“黑字不染”作废）；`vghsh.vx`／`vgmul.vx`／`vghsh.vi`／`vgmul.vi` 不染（.vx／.vi 形根本不存在，汇编器不认）；`vghsh.vvx`／`vgmul.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vghsh／vgmul 不在不带点表里＝整串不染）；`vghsh`／`vgmul` 裸形不染（后缀是必需的，这版没进表）；`vgmul.vv v1, v2, v3` 里的 `vgmul.vv` 照染、`vghsh.vv v1, v2` 里的 `vghsh.vv` 照染（着色器不认操作数个数，汇编器才卡）；vghsh 是三元形、vgmul 是二元形，别当成写错了。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1302 例全过（SyntaxLanguageTest 549 例，v0.1.189 的 1298＋4 新例）。

## 真机验什么

- 打开一段手写的 Zvkg 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  zvkg_demo:
      vghsh.vv v1, v2, v3
      vgmul.vv v1, v2
      vadd.vv v1, v2, v3
      fadd.s fa0, fa1, fa2
      add a0, a1, a2
      ret
      .asciz "hi" // done
  ```
  2 个新词蓝绿（助记符色），vadd.vv 照旧蓝绿，zvkg_demo 标号蓝绿，注释灰。
- 再打开 189 的 Zvbc 样例（本仓库 hidden/ci-0.1.189/test-highlight-zvbc.s）：4 个 Zvbc 词照旧蓝绿。
- 打开 188 的 Zvbb 样例（本仓库 hidden/ci-0.1.188/test-highlight-zvbb.s）：13 个 Zvbb 词照旧蓝绿。
- 打开 187 的 Zfh 样例（本仓库 hidden/ci-0.1.187/test-highlight-zfh.s）：29 个 Zfh／Zfhmin 词照旧蓝绿。
- 打开 186 的 Zfa 样例（本仓库 hidden/ci-0.1.186/test-highlight-zfa.s）：11 个 Zfa 词照旧蓝绿。
- 打开 177 的 Zicond 样例（本仓库 hidden/ci-0.1.177/test-highlight-zicond.s）：czero.eqz／czero.nez 照旧蓝绿。
- 打开 149／150 的 RISC-V 样例（本仓库 hidden/ci-0.1.150/test-highlight-riscv.s）：颜色照旧。

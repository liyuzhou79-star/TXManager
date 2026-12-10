# TX管理器 v0.1.159

## 改了什么

- **x86 的 BMI1／BMI2＋AES-NI＋SHA 余下部分拿真汇编器逐条核查过了**：154 的条件指令、155／156 的 x87、157 的 SIMD、158 的 NEON 都做完了，BMI1／BMI2／AES-NI／SHA 这几个扩展还是同一类「真代码里天天出现、打开还是黑字」的缺口。这版拿 clang x86-64 探针逐条验完，结论是——
  - 32 个候选词全编过，分五组：BMI1 6 个（andn／bextr／blsi／blsmsk／blsr／tzcnt）、BMI2 8 个（bzhi／mulx／pdep／pext／rorx／sarx／shlx／shrx）、AES-NI 6 个（aesenc／aesenclast／aesdec／aesdeclast／aeskeygenassist／aesimc）、PCLMULQDQ 5 个（pclmulqdq＋4 个别名写法）、SHA 7 个（sha1msg1／sha1msg2／sha1nexte／sha1rnds4／sha256msg1／sha256msg2／sha256rnds2）；
  - **派单点名的 8 个词里 7 个早已在表里**（andn／bextr／blsi／pdep／pext／aesenc／pclmulqdq），真缺口只有 bzhi；另外 4 个缺口是探针按手册列出来的 pclmulqdq 别名写法（pclmulhqhqdq／pclmulhqlqdq／pclmullqhqdq／pclmullqlqdq）——MASM 式写法，不带 imm，各自固定选哪一半（hqhq=0x11、lqlq=0x00、hqlq=0x01、lqh=0x10），编码和带 imm 的 pclmulqdq 同一串字节；
  - 操作数规矩：bzhi／pdep 的目标必须是寄存器（接内存编不过）；mulx 的两个目标必须是寄存器、源可以是内存；rorx 的计数是 imm8（放寄存器里编不过），sarx／shlx／shrx 的计数在寄存器里（写 imm8 编不过）；bextr 要 3 个操作数（2 个编不过）；aeskeygenassist／pclmulqdq／sha1rnds4 不带 imm8 编不过；sha256rnds2 的目标也是源——AT&T 写法里目标在后，`sha256rnds2 (%rax), %xmm1` 是源内存、目标 xmm1，编得过，`sha256rnds2 %xmm0, (%rax)` 是目标内存，编不过；
  - **这 5 个词补进表了**：以前打开 .s 文件、写到 bzhi／pclmulhqhqdq／pclmulhqlqdq／pclmullqhqdq／pclmullqlqdq 是黑字，这版起蓝绿。已在表里的 andn／bextr／blsi／pdep／pext／aesenc／pclmulqdq／sha1msg1 照旧染；bzhix／andnn／bextrr／pdepx／pextx／aesencx／pclmulqdqx／sha1msg3／sha256msg3／sha256rnds4／sha1rnds2 这 11 个近似词编不过、表里没有，不染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：BMI／AES／SHA 文件和 NEON／x86／A64／A32／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（5 个 BMI／PCLMUL 词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：32 个候选词 5 组全编过、0 掉队；边界全过；编码抽查 18 条全过（clang 18.0.4，NDK 里那把：`--target=x86_64-linux-gnu -march=haswell -msha -c`；探针 hidden/ci-0.1.159/probe-bmi.py 全过，样例 test-highlight-bmi.s 0 警告编过）。编码抽查里有几处是读真字节定的：andn＝c4 e2 60 f2 c8、bzhi＝c4 e2 78 f5 cb、pdep＝c4 e2 63 f5 c8、pclmulqdq＝66 0f 3a 44 c8 00、pclmulhqhqdq＝66 0f 3a 44 c8 11、sha1msg1＝0f 38 c9 c8。
- **三条只记事实、不进表**：VAES／VPCLMULQDQ 7 个词（vaesenc／vaesenclast／vaesdec／vaesdeclast／vaesimc／vaeskeygenassist／vpclmulqdq）编得过，但它们是 AVX-512 扩展的词——157 设计卡明确写了 AVX-512 专属词不在盘子里，这版不做；AT&T 尺寸后缀拼法 7 个（andnl／andnq／bzhiq／tzcntq／pdepq／mulxq／rorxq）编得过，但它们是同一条指令的后缀写法、不是独立助记符，真实 .s（GCC 打出来的）里 BMI 指令都写裸词，不进表（和 155 的 fildl 不一样——fildl 是 GCC 输出里真天天出现的后缀形，所以 156 把它加进了表）；SHA 要 -msha 才编得过（默认 haswell 目标没开 SHA 扩展）。
- **三个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1179 例全过（SyntaxLanguageTest 426 例，v0.1.158 的 1175＋4 新例）。

## 真机验什么

- 打开一个 x86 的 .s 文件（比如本仓库 hidden/ci-0.1.159/test-highlight-bmi.s）：bzhi／pclmulhqhqdq／pclmulhqlqdq／pclmullqhqdq／pclmullqlqdq 蓝绿，%eax／%ebx／%ecx／%xmm0 蓝绿，bmi_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 158 的 NEON 样例（hidden/ci-0.1.158/test-highlight-neon.s）：颜色照旧，addv／fmla／ld1／st1／ushl 蓝绿。
- 打开 157 的 SIMD 样例（hidden/ci-0.1.157/test-highlight-simd.s）：颜色照旧，addps／mulps／vaddps／vpermq／vpgatherdd 蓝绿。
- 打开 156 的 x87 余词样例（hidden/ci-0.1.156/test-highlight-x87rest.s）：颜色照旧，finit／fldcw／fprem／flds／fistpl 蓝绿。
- 打开 155 的 x87 样例（hidden/ci-0.1.155/test-highlight-x87.s）：颜色照旧，faddp／fchs／fcmovb／fild／fistp 蓝绿。
- 打开 154 的 x86 样例（hidden/ci-0.1.154/test-highlight-x86cond.s）：颜色照旧，cmovc／setc／jc 蓝绿。
- 打开 153 的 A64 样例（hidden/ci-0.1.153/test-highlight-a64condcmp.s）：颜色照旧，ccmp／ccmn／fccmp／fccmpe 蓝绿。
- 打开 152 的 A64 样例（hidden/ci-0.1.152/test-highlight-a64condsel.s）：颜色照旧，bl.eq 还是只有 bl 蓝绿。
- 打开 151 的 A32 样例（hidden/ci-0.1.151/test-highlight-a32cond.s）：颜色照旧。
- 打开 149 的 RISC-V 样例（hidden/ci-0.1.149/test-highlight-riscv.s）：颜色照旧。
- 打开 150 的 RISC-V 样例（hidden/ci-0.1.150/test-highlight-v150.s）：颜色照旧。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 BMI 汇编，比如 `bzhi %eax, %ebx, %ecx`、`pclmulhqhqdq %xmm0, %xmm1`、`sha1msg1 %xmm0, %xmm1`），选「汇编」点确定：bzhi、pclmulhqhqdq、sha1msg1 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

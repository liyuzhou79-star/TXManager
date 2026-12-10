# TX管理器 v0.1.160

## 改了什么

- **x86 的 FMA 余下部分＋CET 拿真汇编器逐条核查过了**：154 的条件指令、155／156 的 x87、157 的 SIMD、158 的 NEON、159 的 BMI／AES／SHA 都做完了，FMA 和 CET 这两组还是同一类「真代码里天天出现、打开还是黑字」的缺口。这版拿 clang x86-64 探针逐条验完，结论是——
  - 99 个候选词，分三组：FMA3 60 个（fmadd／fmaddsub／fmsub／fmsubadd／fnmadd／fnmsub × 132／213／231 × ps／pd／ss／sd；fmaddsub／fmsubadd 只有 ps／pd，没有 ss／sd——Intel 手册只定义了打包形）、FMA4 20 个（fmadd／fmaddsub／fmsub／fmsubadd／fnmadd／fnmsub × ss／sd／ps／pd，4 操作数）、CET 15 个（endbr32／endbr64／rdsspd／rdsspq／wrssd／wrssq／wrussd／wrussq／incsspd／incsspq／setssbsy／clrssbsy／saveprevssp／rstorssp／testui）；
  - **95 个验过，掉队 4 个**：全是 FMA4 标量 addsub 形（vfmaddsubss／vfmaddsubsd／vfmsubaddss／vfmsubaddsd），clang 报 invalid instruction mnemonic——AMD FMA4 规范里 addsub／subadd 只有打包形 ps／pd，没有 ss／sd，不是真助记符，不进表；
  - **派单点名的方向里 12 个词早已在表里**（vfmadd132／213／231ps、vfmsub132／213／231ps、vfnmadd132／213／231ps、vfnmsub132／213／231ps——157 只拿 vfmadd132ps 当对照词验过），真缺口是 FMA3 的 48 个（132／213／231 的 pd／ss／sd 后缀＋fmaddsub／fmsubadd 两族）＋FMA4 的 20 个＋CET 的 15 个，一共 83 个；
  - 操作数规矩：FMA3 只要 3 个操作数（2 个、4 个都编不过）、FMA4 只要 4 个操作数（3 个编不过）；目标必须是寄存器（接内存编不过）；FMA3 有 ymm 形（vfmadd132ps %ymm0, %ymm1, %ymm2 编得过）；FMA4 内存源形编得过；CET 各词形状不一——rdsspq 目标必须是寄存器（接内存编不过）、wrssq 目标必须是内存（接寄存器编不过）、incsspq 不能接内存、rstorssp 不能接寄存器、endbr64／setssbsy／testui 不能带操作数；clrssbsy 裸词编不过——这把 clang 的 CLRSSBSY 要一个内存操作数（`clrssbsy (%rax)`）；
  - **这 83 个词补进表了**：以前打开 .s 文件、写到 vfmadd132pd／vfmadd213ss／vfmadd231sd／vfmsub132pd／vfnmadd213sd／vfmaddsub132ps／vfmsubadd231pd／vfmaddps／vfmaddss／vfmaddsubps／vfmsubaddpd／vfnmaddsd／endbr64／endbr32／rdsspq／wrssq／incsspq／clrssbsy／setssbsy／saveprevssp／rstorssp／testui 是黑字，这版起蓝绿。已在表里的 vfmadd132ps／vfmadd213ps／vfmadd231ps／vfmsub132ps／vfnmadd132ps／vfnmsub132ps 照旧染；vfmadd133ps／vfmadd132pp／vfmadd132px／vfmsub132pp／vfmaddpsx／vfnmadd132pp／vfmadd4ps／vfmadd132／endbr128／endbr／rdsspx／wrssx／incsspx／setssbsyx／testuix／saveprevsspx／clrssbsyx／rstorsspx／vfmaddsub132pp 这 19 个近似词编不过、表里没有，不染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：FMA／CET 文件和 BMI／NEON／x86／A64／A32／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（83 个 FMA／CET 词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：99 个候选词 3 组，95 个验过、4 个掉队（全是 FMA4 标量 addsub 形，不是真助记符）；边界全过；编码抽查 26 条全过（clang 18.0.4，NDK 里那把：`--target=x86_64-linux-gnu -march=haswell -c`；探针 hidden/ci-0.1.160/probe-fma.py 全过，样例 test-highlight-fma.s 0 警告编过）。编码抽查里有几处是读真字节定的：vfmadd132ps＝c4 e2 71 98 d0、vfmadd132pd＝c4 e2 f1 98 d0、vfmaddps（FMA4）＝c4 e3 e9 68 d8 10、endbr64＝f3 0f 1e fa、rdsspq＝f3 48 0f 1e c8、wrssq＝48 0f 38 f6 03、testui＝f3 0f 01 ed、clrssbsy＝f3 0f ae 30。
- **四条只记事实、不进表**：FMA4 是 AMD 的扩展，Intel CPU 没有它，但 GAS／LLVM 照样认；GCC 在 x86-64 上打出来的 .s 里 FMA 只写 FMA3 的 VEX 三操作数形，FMA4 四操作数形只在 AMD 目标的 .s 里出现；-mcet 不是这把 clang 的合法参数（unknown argument），探针不用它——CET 指令汇编器本来就不拦；FMA3 的 EVEX（zmm）形用同一个助记符（vfmadd132ps %zmm0, %zmm1, %zmm2 编得过），不是新词，不另列候选；AVX-512 照旧不做（157 设计卡＋派单亲口）：FMA 没有 AVX-512 专属的新助记符，VAES／VPCLMULQDQ 同 159——只记事实、不进表。
- **三个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1183 例全过（SyntaxLanguageTest 430 例，v0.1.159 的 1179＋4 新例）。

## 真机验什么

- 打开一个 x86 的 .s 文件（比如本仓库 hidden/ci-0.1.160/test-highlight-fma.s）：vfmadd132pd／vfmadd213ss／vfmadd231sd／vfmsub132pd／vfnmadd213sd／vfmaddsub132ps／vfmsubadd231pd／vfmaddps／vfmaddss／vfmaddsubps／vfmsubaddpd／vfnmaddsd／endbr64／endbr32／rdsspq／wrssq／incsspq／clrssbsy／setssbsy／saveprevssp／rstorssp／testui 蓝绿，%xmm0／%ymm0／%rax／%eax 蓝绿，fma_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 159 的 BMI 样例（hidden/ci-0.1.159/test-highlight-bmi.s）：颜色照旧，bzhi／pclmulhqhqdq 蓝绿。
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
- 打开一个.txt（里面贴几行 FMA／CET 汇编，比如 `vfmadd132pd %xmm0, %xmm1, %xmm2`、`vfmaddps %xmm0, %xmm1, %xmm2, %xmm3`、`endbr64`、`rdsspq %rax`），选「汇编」点确定：vfmadd132pd、vfmaddps、endbr64、rdsspq 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

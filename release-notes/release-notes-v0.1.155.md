# TX管理器 v0.1.155

## 改了什么

- **x86 的 x87 浮点指令拿真汇编器逐条核查过了**：154 那版末尾就提过方向——fld／fst／fstp／fcom／fild／fist／fcmovcc 这些词，查过源码，44 个候选里缺 37 个，是真实集中的缺口；fcmovb／fcmove 等条件浮点传送是条件指令的最后一块，正好接 154 的条件主题。打开 x86 的 .s 文件、写到这些词是一点颜色没有，是真缺口。这版拿 clang x86-64 探针逐条验完，结论是——
  - 44 个候选词全编过，分四组：装载／存储 6 个（fld／fst／fstp／fild／fist／fistp）、比较 10 个（fcom／fcomp／fcompp／fcomi／fcomip／fucom／fucomp／fucompp／fucomi／fucomip）、算术 15 个（fadd／faddp／fsub／fsubp／fsubr／fsubrp／fmul／fmulp／fdiv／fdivp／fdivr／fdivrp／fsqrt／fabs／fchs）、条件传送 13 个（fcmovb／fcmove／fcmovbe／fcmovu／fcmovnb／fcmovne／fcmovnbe／fcmovnu＋5 个别名）；
  - **fcmov 有 13 个写法，不是 8 个**：手册只列 8 个规范写法，但 fcmovnae／fcmovae／fcmovz／fcmovna／fcmova 这 5 个别名也能编过，编码和本名同一串字节（fcmovnae＝fcmovb＝da c1、fcmovz＝fcmove＝da c9、fcmovna＝fcmovbe＝da d1、fcmova＝fcmovnbe＝db d1、fcmovae＝fcmovnb＝db c1），按 154 别名全进表的先例一并补进去了。反过来 fcmovc／fcmovnc／fcmovnz 这 3 个看着像别名的写法编不过（和 jcc／cmov 那套后缀别名表不一样），不进表；fcmov 只有 b／e／be／u／nb／ne／nbe／nu 这 8 个条件，没有 o／s／p／l／g 那几档；
  - fild／fist／fistp 只有内存操作数，AT&T 下裸词接内存编不过（要加后缀，filds／fildl 这种），裸词本身是真助记符——Intel 语法下 `fild dword ptr [rax]` 编得过，字节和 AT&T 后缀形一模一样（fild＝fildl＝db 00、fist＝fistl＝db 10、fistp＝fistpl＝db 18），裸词进表；
  - fcompp／fucompp／fsqrt／fabs／fchs 不带操作数（带了编不过），fcomi／fcomip／fucomi／fucomip 是 `%st(1), %st` 两操作数（反着写编不过），fistp 只收内存，faddp 单操作数能编过，fld／fst／fstp 接内存也要后缀；
  - **这 37 个词补进表了**：以前打开 .s 文件、写到 fld／fst／fcom／fild／fcmovb 是黑字，这版起蓝绿。已在表里的 fld／fadd／fsub／fmul／fdiv／fsqrt／fabs 照旧染；287 时代的老词 fcom2／fcom3／feni／fdisi／fsetpm 编不过、表里没有，不染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：x87 文件和 A64／A32／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（37 个 x87 词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：矩阵 A 36 个裸词 36/36（1 轮，0 掉队）、矩阵 B fcmov × 30 个后缀 11/30（2 轮，掉队 19 个单独重验 0 放回，全是真掉队）；边界 39 条全过；编码抽查 35 条全过（clang 18.0.4，NDK 里那把：`--target=x86_64-linux-gnu -c`，AT&T 语法；探针 hidden/ci-0.1.155/probe-x87.py 全过，样例 test-highlight-x87.s 0 警告编过）。
- **别名和本名编出来是同一串字节**：fcmovnae＝fcmovb＝da c1、fcmovz＝fcmove＝da c9、fcmovna＝fcmovbe＝da d1、fcmova＝fcmovnbe＝db d1、fcmovae＝fcmovnb＝db c1（readelf 读真字节，不是汇编器悄悄改掉的）；fcmov 13 个写法各是不同编码，条件真写进了指令字。
- **一条只记事实、不进表**：同一份矩阵 A 在 i386 目标（`--target=i386-linux-gnu -c`）上也 36/36 全过——x87 从 8087 就有，i386 目标不拦，是目标的事，不影响 x86-64 的表。
- **一个已知缺口**：GCC 打出来的 AT&T 代码里，`fildl (%rax)`、`fistl (%rax)`、`fistpl (%rax)`、`flds (%rax)`、`fldl (%rax)` 这种带后缀的内存写法，这版还不染——后缀形（flds／fldl／fldt、filds／fildl／fildq、fists／fistl、fistps／fistpl／fistpq）不在这版的表里，留给下一版。寄存器写法（`fld %st(1)`、`fcom %st(1)`、`fcmovb %st(1), %st`）和 Intel 语法里的裸词（`fild dword ptr [rax]`）这版都染。
- **三个已知小毛病（148 同款），加一个这版新记的**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**新记的**：`%st(1)` 里的 st 不是寄存器表里的词（寄存器表里没有 st），所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1163 例全过（SyntaxLanguageTest 410 例，v0.1.154 的 1159＋4 新例）。

## 真机验什么

- 打开一个 x86 的 .s 文件（比如本仓库 hidden/ci-0.1.155/test-highlight-x87.s）：faddp／fchs／fcmova／fcmovae／fcmovb／fcmovbe／fcmove／fcmovna／fcmovnae／fcmovnb／fcmovnbe／fcmovne／fcmovnu／fcmovu／fcmovz／fcom／fcomi／fcomip／fcomp／fcompp／fdivp／fdivr／fdivrp／fild／fist／fistp／fmulp／fst／fstp／fsubp／fsubr／fsubrp／fucom／fucomi／fucomip／fucomp／fucompp 蓝绿，%rax 蓝绿，x87_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 154 的 x86 样例（hidden/ci-0.1.154/test-highlight-x86cond.s）：颜色照旧，cmovc／setc／jc 蓝绿。
- 打开 153 的 A64 样例（hidden/ci-0.1.153/test-highlight-a64condcmp.s）：颜色照旧，ccmp／ccmn／fccmp／fccmpe 蓝绿。
- 打开 152 的 A64 样例（hidden/ci-0.1.152/test-highlight-a64condsel.s）：颜色照旧，bl.eq 还是只有 bl 蓝绿。
- 打开 151 的 A32 样例（hidden/ci-0.1.151/test-highlight-a32cond.s）：颜色照旧。
- 打开 149 的 RISC-V 样例（hidden/ci-0.1.149/test-highlight-riscv.s）：颜色照旧。
- 打开 150 的 RISC-V 样例（hidden/ci-0.1.150/test-highlight-v150.s）：颜色照旧。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 x87 汇编，比如 `fld %st(1)`、`fcomi %st(1), %st`、`fcmovb %st(1), %st`），选「汇编」点确定：fld、fcomi、fcmovb 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。

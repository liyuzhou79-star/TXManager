# TX管理器 v0.1.154

## 改了什么

- **x86 的条件指令拿真汇编器逐条核查过了**：153 那版末尾就提过方向——三族各 30 个词（16 个条件码 × 别名写法），查过源码，表里已有 16＋16＋20，缺口 14＋14＋10＝38 个词，全是别名写法（c＝b、z＝e、na＝be、nbe＝a、pe＝p、po＝np、nge＝l、nl＝ge、ng＝le、nle＝g），打开 x86 的 .s 文件、写到这些词是一点颜色没有，是真缺口。这版拿 clang x86-64 探针逐条验完，结论是——
  - 3 族 × 30 个词 = 90 个词，全编过：cmovcc／setcc／jcc 每个词都带全部 30 个后缀写法（16 个条件码 × 别名），只有一套条件码集；
  - x86 的条件是贴在词尾的后缀（`cmovc`、`setc`、`jc`），不是 A64 那种第 4 个操作数；
  - cmov 的目标必须是寄存器（源可以是内存、不能是立即数），set 只收 8 位目标（`%al`、`%ah`、内存字节），j 只收标号（立即数、内存编不过）；
  - **这 38 个词补进表了**：以前打开 .s 文件、写到 cmovc／setc／jc 是黑字，这版起蓝绿。裸族名 `cmov`／`set`／`cmovcc` 不存在（编不过、表里也没有），不染；已在表里的 cmove／sete／je 照旧染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：x86 文件和 A64／A32／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（38 个别名条件指令词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：条件指令 3 族 × 30 个词 = 90 个词，90 个全编过（1 轮，0 掉队）；边界 19 条全过；编码抽查 14 条全过（clang 18.0.4，NDK 里那把：`--target=x86_64-linux-gnu -c`，AT&T 语法；探针 hidden/ci-0.1.154/probe-x86cond.py 全过，样例 test-highlight-x86cond.s 0 警告编过）。
- **别名和本名编出来是同一串字节**：cmovc＝cmovb＝0f 42 d8、cmovz＝cmove＝0f 44 d8、cmovpe＝cmovp＝0f 4a d8、setc＝setb＝0f 92 c0、setz＝sete＝0f 94 c0、jc＝jb＝72 00、jz＝je＝74 00（readelf 读真字节，不是汇编器悄悄改掉的）。
- **一条只记事实、不进表**：同一份 90 行在 i386 目标（`--target=i386-linux-gnu -c`）上也 90/90 全过——这把 clang 的 i386 默认目标不拦 cmov，是目标的事，不影响 x86-64 的表。
- **三个已知小毛病（148 同款），加一个这版新记的**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**新记的**：裸 `j` 一个词在 x86 里编不过，但它已经在表里——那是 RISC-V 的 j（无条件跳），不是 x86 的词，裸 `j` 会照旧染；和 al／cs 同款小毛病（扫描器全架构共用、分不出架构），不是这版新出的。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1159 例全过（SyntaxLanguageTest 406 例，v0.1.153 的 1155＋4 新例）。

## 真机验什么

- 打开一个 x86 的 .s 文件（比如本仓库 hidden/ci-0.1.154/test-highlight-x86cond.s）：cmovc／setc／jc 这些别名词蓝绿，%eax／%ebx／%al 蓝绿，x86cond_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 153 的 A64 样例（hidden/ci-0.1.153/test-highlight-a64condcmp.s）：颜色照旧，ccmp／ccmn／fccmp／fccmpe 蓝绿。
- 打开 152 的 A64 样例（hidden/ci-0.1.152/test-highlight-a64condsel.s）：颜色照旧，bl.eq 还是只有 bl 蓝绿。
- 打开 151 的 A32 样例（hidden/ci-0.1.151/test-highlight-a32cond.s）：颜色照旧。
- 打开 149 的 RISC-V 样例（hidden/ci-0.1.149/test-highlight-riscv.s）：颜色照旧。
- 打开 150 的 RISC-V 样例（hidden/ci-0.1.150/test-highlight-v150.s）：颜色照旧。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 x86 汇编，比如 `cmovc %eax, %ebx`、`setc %al`、`jc L_done`），选「汇编」点确定：cmovc、setc、jc 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。

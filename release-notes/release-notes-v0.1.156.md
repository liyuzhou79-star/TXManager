# TX管理器 v0.1.156

## 改了什么

- **x87 余下的词拿真汇编器逐条核查过了**：155 那版末尾就提过方向——控制／环境词、超越函数词、AT&T 内存后缀形，三组都是 155 设计卡里明确记下的下一版盘子；后缀形那组是 155 唯一的可见缺口，GCC 打出来的真代码里天天出现。这版拿 clang x86-64 探针逐条验完，结论是——
  - 44 个候选词全编过，分三组：控制／环境 21 个（finit／fninit／fldcw／fstcw／fnstcw／fstsw／fnstsw／fclex／fnclex／ffree／fxch／fdecstp／fincstp／fldenv／fstenv／fnstenv／fsave／fnsave／frstor／fwait／wait）、超越函数 7 个（fprem／fprem1／fscale／fxtract／frndint／ftst／fxam）、内存后缀形 16 个（flds／fldl／fldt、filds／fildl／fildq、fists／fistl、fistps／fistpl／fistpq、fsts／fstl、fstps／fstpl／fstpt）；
  - **派单说 37 个，探针验出 44 个**：多 7 个——①fninit／wait：155 设计卡「不做」里写的是 finit／fninit／…／fwait／wait，fninit 是 finit 的无等待版（编码 db e3，finit 是 9b db e3）、wait 是 fwait 的裸写法（同是 9b），同一组里的一员，编得过就一并进表；②fst／fstp 的后缀形 fsts／fstl／fstps／fstpl／fstpt：派单只列了 fld／fild／fist 三词的后缀形，但 GCC 打出来的代码里 fst 的后缀形一样天天出现，矩阵问了一遍、5 个全编过，是同一类缺口，一并补进去了；
  - 后缀形有讲究：fld 只有 s／l／t，fst 只有 s／l，fstp 只有 s／l／t，fild 只有 s／l／q，fist 只有 s／l，fistp 只有 s／l／q——fldq／fldw／fstt／fstq／fstw／fstpq／fstpw／fildt／fildw／fistpt／fistpw／fistq／fistt／fistw 这 14 个写法编不过，不进表；w 后缀在 x87 里不存在；
  - 操作数规矩：fldcw／fstcw／fnstcw／fldenv／fstenv／fnstenv／fsave／fnsave／frstor 只收内存（接寄存器编不过），fstsw／fnstsw 收 %ax 或内存（%eax 编不过），ffree 必须带 %st(i)（裸词编不过），fxch 可带可不带（裸 fxch 就是 fxch %st(1)，同编码 d9 c9），finit／fclex／fdecstp／fwait 和 7 个超越函数词全不带操作数（带了编不过）；
  - **这 44 个词补进表了**：以前打开 .s 文件、写到 finit／fldcw／fprem／flds／fistpl 是黑字，这版起蓝绿。155 的缺口补上了——GCC 打出来的 `fildl (%rax)`、`fistpl (%rax)`、`flds (%rax)` 这版都染。已在表里的 fld／fadd／fsqrt／fild／fist／fistp 照旧染；287 时代的老词 fcom2／feni／fdisi／fsetpm 编不过、表里没有，不染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：x87 文件和 A64／A32／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（44 个 x87 余词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：矩阵 A 控制／环境词 21/21（1 轮，0 掉队）、矩阵 B 超越函数词 7/7（1 轮）、矩阵 C 内存后缀形 30 个候选 16/30（2 轮，掉队 14 个单独重验 0 放回，全是真掉队）；边界 39 条全过；编码抽查 44 条全过（clang 18.0.4，NDK 里那把：`--target=x86_64-linux-gnu -c`，AT&T＋Intel 语法双轨；探针 hidden/ci-0.1.156/probe-x87rest.py 全过，样例 test-highlight-x87rest.s 0 警告编过）。
- **带等待前缀的词和无等待版只差一个 9b 前缀**：finit＝9b db e3、fninit＝db e3、fstcw＝9b d9 38、fnstcw＝d9 38、fclex＝9b db e2、fnclex＝db e2、fstenv＝9b d9 30、fnstenv＝d9 30、fsave＝9b dd 30、fnsave＝dd 30、fstsw %ax＝9b df e0、fnstsw %ax＝df e0；fwait＝wait＝9b（readelf 读真字节，不是汇编器悄悄改掉的）；fprem／fprem1／fscale／fxtract／frndint／ftst／fxam 各是不同编码，后缀形 16 个也各有自己的编码。
- **一条只记事实、不进表**：同一份矩阵 A+B 在 i386 目标（`--target=i386-linux-gnu -c`）上也 28/28 全过——x87 从 8087 就有，i386 目标不拦；内存操作数那 9 个词要换成 (%eax) 寻址，(%rax) 在 32 位目标下不是合法寻址，和助记符无关。
- **三个已知小毛病（148 同款），加一个这版新记的**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**新记的**：`%st(1)` 里的 st 不是寄存器表里的词（寄存器表里没有 st），所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1167 例全过（SyntaxLanguageTest 414 例，v0.1.155 的 1163＋4 新例）。

## 真机验什么

- 打开一个 x86 的 .s 文件（比如本仓库 hidden/ci-0.1.156/test-highlight-x87rest.s）：finit／fninit／fldcw／fstcw／fnstcw／fstsw／fnstsw／fclex／fnclex／ffree／fxch／fdecstp／fincstp／fldenv／fstenv／fnstenv／fsave／fnsave／frstor／fwait／wait／fprem／fprem1／fscale／fxtract／frndint／ftst／fxam／flds／fldl／fldt／filds／fildl／fildq／fists／fistl／fistps／fistpl／fistpq／fsts／fstl／fstps／fstpl／fstpt 蓝绿，%st／%st(1)／%rax／%ax 蓝绿，x87rest_demo 标号蓝绿，注释灰，.text／.globl 黑字。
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
- 打开一个.txt（里面贴几行 x87 汇编，比如 `finit`、`fldcw (%rax)`、`fprem`、`flds (%rax)`），选「汇编」点确定：finit、fldcw、fprem、flds 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

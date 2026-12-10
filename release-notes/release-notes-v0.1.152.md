# TX管理器 v0.1.152

## 改了什么

- **A64 的条件选择指令拿真汇编器逐条核查过了**：148 那版 A64 条件选择指令只有裸词（csel、cset……），条件是操作数（`csel x0, x1, x2, eq`）不是后缀；`b.eq` 那套点号路子在 148 就有了，但从来没拿真汇编器逐条验过哪些条件码真能编、表里有没有漏的／多染的。这版拿 clang aarch64 探针逐条验完，结论是——
  - 9 个条件选择词全在表里，一个没漏：csel／csinc／csinv／csneg／cset／csetm／cinc／cinv／fcsel 这些词照旧染，条件操作数（eq、ne……）本身不染；
  - 条件码分两套：csel／csinc／csinv／csneg／fcsel 带全部 18 个条件码（eq／ne／cs／hs／cc／lo／mi／pl／vs／vc／hi／ls／ge／lt／gt／le／al／nv），cinc／cinv／cset／csetm 只带 16 个（eq 到 le，al 和 nv 编不过）；
  - `b.eq`／`b.ne`／`b.al`／`b.nv` 这些点号形整段染，18 个条件码全能编；
  - **`bl.eq` 不再整段染了**：A64 没有带条件的 bl，`bl.eq` 编不过（和乱写的 `bl.zz` 一个错），以前高亮器把它当点号形整段染是多染——这版修了，只染 bl 本身，`.eq` 留黑。A32 的 `bleq`／`blal` 这些裸词是真指令，照旧染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：A64 文件和 A32／x86／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，A64 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只核查了分词结构（条件选择词的条件码集＋`b.cond` 的点号染法），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：条件选择 9 个词 × 18 个条件码 = 162 对，154 对编过；条件分支 3 个头 × 18 个条件码 = 54 对，18 对编过（只有 `b.` 全 18 码，`bl.` 0 个、`bc.` 0 个）；边界 29 条全过；编码抽查 5 条全过（clang 18.1.3：`--target=aarch64-linux-gnu -c`；探针 hidden/ci-0.1.152/probe-a64condsel.py 全过，消除法 2 轮、掉队单独重验 0 误杀，样例 test-highlight-a64condsel.s 0 警告编过）。
- **条件码真写进了指令字**：csel eq／al／nv 的条件位分别是 0x0／0xE／0xF，b.eq／b.nv 的条件位分别是 0x0／0xF（readelf 读真字节，不是汇编器悄悄改掉的）。
- **`bc.eq` 不动**：要 +hbc 扩展才编得过（instruction requires: hbc），默认目标没有，现在不染是对的。ccmp／ccmn（条件比较，不是条件选择）不在这版 scope 里。
- **b.nv 和 A32 的 bnv 是两回事**：b.nv 在 A64 上编得过（条件位 0xF），bnv 这个裸词在 A32 上编不过，别混淆。
- **三个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1151 例全过（SyntaxLanguageTest 398 例，v0.1.151 的 1147＋4 新例）。

## 真机验什么

- 打开一个 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.152/test-highlight-a64condsel.s）：csel／csinc／csinv／csneg／cset／csetm／cinc／cinv／fcsel 蓝绿，b.eq／b.ne／b.al／b.nv 整段蓝绿，x0／x1／x2／w0／s0／d0 蓝绿，a64condsel_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 再看 bl.eq 那行：只有 bl 蓝绿、.eq 黑字——这就是这版修的。
- 打开 151 的 A32 样例（hidden/ci-0.1.151/test-highlight-a32cond.s）：颜色照旧。
- 打开 149 的 RISC-V 样例（hidden/ci-0.1.149/test-highlight-riscv.s）：颜色照旧。
- 打开 150 的 RISC-V 样例（hidden/ci-0.1.150/test-highlight-v150.s）：颜色照旧。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 A64 汇编，比如 `csel x0, x1, x2, eq`、`b.eq loop`），选「汇编」点确定：csel、b.eq 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。

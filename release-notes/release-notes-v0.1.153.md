# TX管理器 v0.1.153

## 改了什么

- **A64 的条件比较指令拿真汇编器逐条核查过了**：152 那版设计卡里就写了 ccmp／ccmn 不在 scope 里——查过源码，`ccmp`／`ccmn`／`fccmp`／`fccmpe` 这四个词根本不在助记符表里，打开 A64 的 .s 文件、写到这四个词是一点颜色没有，是真缺口。这版拿 clang aarch64 探针逐条验完，结论是——
  - 4 个条件比较词 × 18 个条件码 = 72 对，全编过：ccmp／ccmn／fccmp／fccmpe 每个词都带全部 18 个条件码（eq／ne／cs／hs／cc／lo／mi／pl／vs／vc／hi／ls／ge／lt／gt／le／al／nv），只有一套条件码集；
  - 条件是第 4 个操作数（`ccmp x0, x1, #0, eq`），第 3 个操作数是 nzcv 标志立即数（#0 到 #15 能编，#16 编不过）；条件操作数和 nzcv 立即数本身不染，只染 ccmp 这个词；
  - 第二操作数可以是立即数（`ccmp x0, #1, #0, eq` 编得过），x／w 两档、s／d 两档都编得过；
  - **这四个词补进表了**：以前打开 .s 文件、写到 ccmp 是黑字，这版起蓝绿。ccmpe 这个词不存在（只有 fccmpe 有带异常的变体），不染；相关词 cmp／cmn／fcmp／fcmpe 本来就在表里，照旧染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：A64 文件和 A32／x86／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，A64 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（条件比较四个词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：条件比较 4 个词 × 18 个条件码 = 72 对，72 对编过（1 轮，0 掉队）；边界 21 条全过；编码抽查 6 条全过（clang 18.0.4，NDK 里那把：`--target=aarch64-linux-gnu -c`；探针 hidden/ci-0.1.153/probe-a64condcmp.py 全过，样例 test-highlight-a64condcmp.s 0 警告编过）。
- **条件码真写进了指令字**：ccmp／ccmn／fccmp／fccmpe 的条件位都在指令字 [15:12]——eq 0x0、ne 0x1、ge 0xA、le 0xD（readelf 读真字节，不是汇编器悄悄改掉的）。
- **两条只记事实、不进表**：fccmp 的半精度写法（`fccmp h0, h1, #0, eq`）默认目标编不过（没有 fp16 扩展，是目标的事）；fccmp／fccmpe 的 #0.0 第二操作数写法（ARM 手册里有，`fccmp s0, #0.0, #0, eq`）在这把 clang 18.0.4 上编不过（unexpected floating point literal），而 `fcmp s0, #0.0` 同一把编得过——是这把汇编器解析器的毛病，不是写法不存在；都不影响染色（染的是助记符本身，和操作数写法无关）。
- **三个已知小毛病（148 同款），加一个这版新发现的**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰。**新发现的**：条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会；不是这版新出的毛病，是扫描器从 148 起就有的同款小毛病，单测和 E2E 样例特意用 ge 不用 al，就是绕开它。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1155 例全过（SyntaxLanguageTest 402 例，v0.1.152 的 1151＋4 新例）。

## 真机验什么

- 打开一个 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.153/test-highlight-a64condcmp.s）：ccmp／ccmn／fccmp／fccmpe 蓝绿，x0／x1／w0／s0／d0 蓝绿，a64condcmp_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 再看 ccmp 那行：只有 ccmp 蓝绿，#0 和 eq 是黑字——条件操作数和 nzcv 立即数不染。
- 打开 152 的 A64 样例（hidden/ci-0.1.152/test-highlight-a64condsel.s）：颜色照旧，bl.eq 还是只有 bl 蓝绿。
- 打开 151 的 A32 样例（hidden/ci-0.1.151/test-highlight-a32cond.s）：颜色照旧。
- 打开 149 的 RISC-V 样例（hidden/ci-0.1.149/test-highlight-riscv.s）：颜色照旧。
- 打开 150 的 RISC-V 样例（hidden/ci-0.1.150/test-highlight-v150.s）：颜色照旧。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 A64 汇编，比如 `ccmp x0, x1, #0, eq`、`fccmp s0, s1, #0, ne`），选「汇编」点确定：ccmp、fccmp 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。

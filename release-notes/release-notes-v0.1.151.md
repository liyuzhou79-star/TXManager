# TX管理器 v0.1.151

## 改了什么

- **A32 的条件后缀助记符染上了**：v0.1.148 那版 A32 助记符只认不带后缀的裸词（mov、add），真代码里 `moveq`、`addne` 这种带后缀的写法一直是黑字，这版染上了——后缀是直接贴在词尾、没有点，和 `b.eq` 那套点号路子不一样，高亮器里新加了一层剥离检查（剥最后两个字母，裸词和后缀各查一张表，都对上才整词染）：
  - 137 个裸词带 17 个后缀：moveq、addne、subcs、mullo、ldrmi、strpl、bxge、blxlt、svchi、mrsvc、ldmiale、stmdbgt、pushne、popeq、movseq、addsne、ldrexcc、strexhs、adrvs、teqal、cmpls、sdiveq 这些（eq／ne／cs／hs／cc／lo／mi／pl／vs／vc／hi／ls／ge／lt／gt／le／al，共 17 个）蓝绿；
  - 11 个词只带 al 后缀：bkptal、clrexal、cpsidal、cpsieal、dmbal、dsbal、isbal、ital、pldal、plial、setendal（共 11 个）蓝绿；
  - `b`／`bl` 的后缀形（beq、bal、bleq…）本来就在表里，这版不用新表，照旧染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：A32 文件和 A64／x86／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，A32 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只搭了分词结构（条件后缀的剥离检查＋两张新表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：151 个裸词 × 18 个条件码 = 2718 对，2374 对编过（clang 18.1.3：`--target=armv7-linux-gnueabi -mcpu=cortex-a15 -c`；探针 hidden/ci-0.1.151/probe-a32cond.py 全过，消除法 2 轮、掉队单独重验 0 误杀，边界 21 条全过，样例 test-highlight-a32cond.s 0 警告编过）。
- **后缀集只有两种**：137 个词带 17 个后缀（差 nv），11 个词只带 al；nv 一个词都带不了（movnv 报错 invalid instruction, did you mean: mov, mvn?，所以 movnv／addnv／ldmnv 不染）；sevl 一个后缀都带不了（sevlal 在 armv7 上报错 instruction requires: armv8，裸 sevl 照旧染）。
- **it＋al 是个特殊情况**：`ital eq` 在 ARM 态下编得过，还会开一个 Thumb IT 块——下一行指令的条件必须和 IT 块的条件对上（`it eq` 后跟 moveq 过、跟 movne 报错），`iteq`／`itne` 编不过（不染）；探针矩阵里 `ital eq` 那行会污染下一行，消除＋单独重验兜住了（误杀 0 个），矩阵结果可信。
- **条件提示指令真能带后缀**：seveq／wfieq／yieldeq／nopeq／sevne／wfine 反汇编验过字节——0x0320f004（seveq，cond=eq）、0x1320f004（sevne，cond=ne），条件码真写进了指令高 4 位，不是汇编器悄悄丢掉。bkptal 编出 0xe1200070（cond=al）、moval 编出 0xe1a00001。
- **不染的对照**：jaleq（RISC-V 的 jal 不带条件，剥 eq 剩 jal 不在 A32 条件集里）、fleq（剥 eq 剩 fl 不在集里）、moveqx（qx 不是条件码）、movxx。
- **三个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰。
- **数字和类型名这版还是不染**：`mov r0, #0x10` 里的 x10、`mov r0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1147 例全过（SyntaxLanguageTest 394 例，v0.1.150 的 1143＋4 新例）。

## 真机验什么

- 打开一个 A32 的 .s 文件（比如本仓库 hidden/ci-0.1.151/test-highlight-a32cond.s）：moveq／addne／subcs／mullo／ldrmi／strpl／beq／blne／bxge／blxlt／svchi／mrsvc／ldmiale／stmdbgt／pushne／popeq／movseq／addsne／ldrexcc／strexhs／adrvs／teqal／cmpls／sdiveq 蓝绿，r0／r1／r2／sp／lr 蓝绿，a32cond_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 149 的 RISC-V 样例（hidden/ci-0.1.149/test-highlight-riscv.s）：颜色照旧。
- 打开 150 的 RISC-V 样例（hidden/ci-0.1.150/test-highlight-v150.s）：颜色照旧。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 A32 汇编，比如 `moveq r0, r1`、`addne r0, r1, r2`），选「汇编」点确定：moveq、addne 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。

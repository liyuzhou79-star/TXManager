# TX管理器 v0.1.158

## 改了什么

- **A64 的 NEON 向量指令拿真汇编器逐条核查过了**：x86 SIMD 这版做完了（157 的 420 个），A64 那边标量指令和条件指令都有了，但 addv／dup／fmla／ld1／st1／sqadd／ushl／tbl／zip 这些向量指令还不在表里，是同一类「真代码里天天出现、打开还是黑字」的缺口。这版拿 clang AArch64 探针逐条验完，结论是——
  - 187 个候选词全编过，分六组：NEON 整数 82 个（mla／mls／sqsub／uqsub／smaxp／sminp／umaxp／uminp／bif／bit／bsl／sabal／smlal／sqdmull／sabdl／saddl／sabd／saddw／sqdmulh／sqrdmlah／sqneg／sqabs／suqadd／usqadd／cls／cnt／addv／saddlv／uaddlv／smaxv／sminv／umaxv／uminv／saddlp／sadalp／addhn／raddhn／subhn／rsubhn 等）、NEON 移位 41 个（sshl／ushl／srshl／urshl／sqrshl／uqrshl／sqshl／uqshl／sqshlu／sli／sri／srshr／urshr／sqshrn／sqrshrn／uqrshrn／uqshrn／sshll／ushll／sxtl／uxtl／sqxtn／sqxtun／uqxtn／xtn 等）、NEON 比较 13 个（cmge／cmhi／cmhs／cmtst／cmle／cmlt／fcmge／fcmgt／fcmeq／facge／facgt／fcmle／fcmlt）、NEON 浮点 36 个（fmla／fmls／fmulx／fabd／faddp／fmaxp／fminp／fmaxnmp／fminnmp／fmaxnm／fminnm／fmaxv／fminv／fmaxnmv／fminnmv／frecpe／frecps／frecpx／frsqrte／frsqrts／fcvtn／fcvtl／fcvtns／fcvtps／fcvtms／fcvtas／fcvtxn／frinta／frintm／frintp／frintx／frinti 等）、NEON 访存 12 个（ld1／ld2／ld3／ld4／st1／st2／st3／st4／ld1r／ld2r／ld3r／ld4r）、NEON 搬运 3 个（movi／mvni／tbx）；
  - **派单只列了十几个例子，探针按 ARM 手册分组列了 187 个**；其中 5 个已在表里（faddp／mla／mls／smlal／umlal——smlal／umlal 是 A32 组里本来就有的），剩下 182 个是真缺口；
  - 操作数规矩：排布要对上（add v0.8b, v1.8h, v2.8b 编不过）；横向目标必须是标量（addv v0.8b, v1.8b 编不过）；ld1／st1 花括号是必需的（ld1 v0.8b, [x0] 编不过），ld1 最多 4 个寄存器；dup 的 GPR 宽度要对上（dup v0.8b, x0 编不过，dup v0.8b, w0／dup v0.2d, x0 编得过）；长形目标比源宽一档（sabal v0.8h, v1.8b, v2.8b），宽加／宽减第一源是宽排布（saddw v0.8h, v1.8h, v2.8b），窄化移位目标是窄排布向量（sqshrn v0.8b, v1.8h, #1）；tbl／tbx 的表寄存器必须是 .16b（tbl v0.8b, {v1.16b}, v2.8b 编得过，{v1.8b} 编不过）；mvni 没有 .8b 形（编码位被标量 movi 占了）；frecpx 只有标量形（frecpx s0, s1）；SHA／AES／RDM 要开扩展（默认目标没开，`.arch_extension sha2/aes/rdm`）；
  - **这 182 个词补进表了**：以前打开 .s 文件、写到 addv／fmla／ld1／st1／ushl／sqshl／sqrshl／tbx／movi／mvni／fmaxv／cmge／cmtst／sabd／smlal／sqdmulh／ld1r／st4 是黑字，这版起蓝绿。已在表里的 add／dup／ext／ins／tbl／trn1／zip1／smov／umov／sqadd／uqadd／cmeq／cmgt／addp／pmull／fadd／fmul／fmax／fmin／fneg／fsqrt／aesd／sha1h 照旧染；addvv／fmlaa／ld11／st11／zip3／tblx／ushl2／sqaddd／movvi／ld0／st0／neonadd／sqrshr／uqrshr 这 14 个近似词编不过、表里没有，不染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：NEON 文件和 x86／A64／A32／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，A64 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（182 个 NEON 词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：187 个候选词 6 组全编过、0 掉队；边界 27 条全过；编码抽查 8 条全过（clang 18.0.4，NDK 里那把：`--target=aarch64-linux-gnu -c`；探针 hidden/ci-0.1.158/probe-neon.py 全过，样例 test-highlight-neon.s 0 警告编过）。编码抽查里有几处是读真字节定的：add v0.8b＝20 84 22 0e、addv b0＝00 b8 31 0e、fmla v0.4s＝20 cc 22 4e、ld1 {v0.8b}＝00 70 40 0c、ushl v0.8b＝20 44 22 2e。
- **两条只记事实、不进表**：半精度 .4h 形（fmla／fadd／fcvt 的 .4h）在默认目标上编不过——默认目标没有 fp16 扩展，编不过是目标的事（和 153 的 fccmp h0 同款），不影响染色；sqrshr／uqrshr 不是真指令——移位立即数 opcode 表里没有它们的位置，只有窄化版 sqrshrn／uqrshrn 和寄存器版 sqrshl／uqrshl 是真的（和 153 的 ccmpe 同款）。
- **三个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1175 例全过（SyntaxLanguageTest 422 例，v0.1.157 的 1171＋4 新例）。

## 真机验什么

- 打开一个 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.158/test-highlight-neon.s）：addv／fmla／ld1／st1／ushl／sqshl／sqrshl／tbx／movi／mvni／fmaxv／cmge／cmtst／sabd／smlal／sqdmulh／ld1r／st4 蓝绿，v0／s0／x0／w0 蓝绿，neon_demo 标号蓝绿，注释灰，.text／.globl 黑字。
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
- 打开一个.txt（里面贴几行 NEON 汇编，比如 `addv b0, v0.8b`、`fmla v0.4s, v1.4s, v2.4s`、`ld1 {v0.8b}, [x0]`），选「汇编」点确定：addv、fmla、ld1 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

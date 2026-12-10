# TX管理器 v0.1.157

## 改了什么

- **x86 的 SIMD 指令拿真汇编器逐条核查过了**：x87 两轮做完了（155 的 37 个＋156 的 44 个），汇编表里 SIMD 只进了一部分——表里已有 movaps／movups／movdqa／movdqu／pxor／vmovdqa／movss／movsd 这些，但 addps／mulps／subps／addss／addsd／cvtsi2ss／comiss／ucomiss／pinsrw／pextrw／pshufd／movntps 等还不在表里，是同一类「真代码里天天出现、打开还是黑字」的缺口。这版拿 clang x86-64 探针逐条验完，结论是——
  - 420 个候选词全编过，分十一组：SSE 单精度 44 个（addps／addss／subps／mulps／divps／sqrtps／rcpps／rsqrtps／maxps／minps／andps／orps／xorps／unpckhps／movlhps／comiss／ucomiss／shufps／movlps／movhps／movntps／cvtps2pd／cvtss2sd／cvtsi2ss／cvtss2si／ldmxcsr／stmxcsr／movntq／emms 等）、SSE2 双精度 36 个（addpd／addsd／subpd／mulsd／divsd／sqrtpd／maxpd／andpd／orpd／comisd／ucomisd／movhpd／movlpd／movmskpd／movntpd／cvtpd2ps／cvtsi2sd／cvtdq2pd／cvtps2dq 等）、SSE2 整数 65 个（paddb／paddw／paddq／psubb／pmulhw／pmullw／pmuludq／pmaddwd／psadbw／pavgb／pminub／pmaxsw／pcmpeqb／pcmpgtb／packsswb／punpckhbw／pand／por／pshufd／pshufhw／psllw／pslldq／pextrw／pinsrw／movntdq／movnti／maskmovdqu 等）、SSE3 14 个（addsubps／haddps／hsubps／movddup／movsldup／movshdup／lddqu／fisttp／fisttps／fisttpl／fisttpq）、SSSE3 16 个（pabsb／pshufb／phaddw／phsubw／pmaddubsw／pmulhrsw／psignb／palignr 等）、SSE4.1 45 个（blendpd／blendvpd／dpps／extractps／insertps／movntdqa／mpsadbw／packusdw／pblendvb／pcmpeqq／pextrb／pinsrb／pminsb／pmaxud／pmuldq／pmulld／ptest／pmovsxbw／pmovzxbw／roundps 等）、SSE4.2 5 个（pcmpestri／pcmpestrm／pcmpistri／pcmpistrm／pcmpgtq）、AVX 浮点 56 个（vaddps／vaddpd／vaddss／vsubps／vmulps／vdivps／vsqrtps／vmaxps／vminps／vandps／vorps／vxorps／vunpckhps／vtestps／vcomiss／vucomiss／vshufps／vcvtsi2ss／vcvtps2pd 等）、AVX 搬运 25 个（vmovapd／vmovss／vmovmskps／vmovntdq／vmaskmovps／vpermilps／vlddqu／vldmxcsr／vbroadcastss／vbroadcastf128／vinsertf128／vperm2f128／vmovd／vmovq 等）、AVX2 整数 95 个（vpaddb／vpsubb／vpmullw／vpmuludq／vpand／vpcmpeqb／vpcmpgtb／vpacksswb／vpunpckhbw／vpsadbw／vphaddw／vpsignb／vpabsb／vpshufb／vptest／vpmovsxbw／vpshufd／vpslldq／vpalignr／vpextrw／vpinsrw／vpblendvb／vpermq／vpermd／vpsllvd 等）、AVX2 搬运 19 个（vpmovmskb／vextracti128／vinserti128／vperm2i128／vbroadcasti128／vpbroadcastb／vpgatherdd／vpgatherdq／vgatherdps／vpmaskmovd 等）；
  - **派单只列了十几个例子，探针按 Intel 手册分组列了 418 个**；vmovd 本来写在「编不过的近似词」里，探针发现它是真 AVX 词（vmovd %eax, %xmm0 编得过），反手加进候选、连带 vmovq 一起——420 个；
  - 操作数规矩：comiss／ucomiss／comisd 只收 xmm，接 %rax 编不过；imm8 词（pshufd／shufps／pinsrw／roundps／dpps）不带 imm8 编不过；movntps／movntdq／movntdqa 是存数形，接寄存器编不过；fisttp 裸词接内存编不过（和 155 的 fild 一个毛病，AT&T 下要后缀形 fisttps／fisttpl／fisttpq，Intel 语法下 `fisttp dword ptr [rax]` 编得过——裸词进表，后缀形也进表）；pslldq／psrldq 是 imm8＋单 xmm（不是双 xmm）；VEX imm 词分两档：三操作数（vpshufd／vpermq）和四操作数（vshufps／vpalignr／vperm2f128）；混宽收集的索引寄存器宽度要对上——32 位索引用 xmm（vpgatherdq／vgatherdpd），64 位索引用 ymm（vpgatherqd／vgatherqps）；
  - **这 420 个词补进表了**：以前打开 .s 文件、写到 addps／mulps／addss／cvtsi2ss／comiss／pinsrw／pshufd／movntps／vaddps／vpermq／vpgatherdd 是黑字，这版起蓝绿。已在表里的 movaps／movups／movdqa／pxor／vmovdqa／movss／movsd／crc32／popcnt 照旧染；addpp／pshuf／vadd／movnt／padd／blend／round／vperm／vbroadcast／extract／insert／vzero／emms2 这 13 个近似词编不过、表里没有，不染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：SIMD 文件和 x87／A64／A32／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（420 个 SIMD 词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：420 个候选词 11 组全编过、0 掉队；边界 38 条全过；编码抽查 34 条全过（clang 18.0.4，NDK 里那把：`--target=x86_64-linux-gnu -march=haswell -c`，AT&T＋Intel 语法双轨；探针 hidden/ci-0.1.157/probe-simd.py 全过，样例 test-highlight-simd.s 0 警告编过）。编码抽查里有几处是读真字节定的：addps＝0f 58 c8、cvtsi2ss＝f3 0f 2a c0、comiss＝0f 2f c8、pshufd＝66 0f 70 c8 00、vaddps＝c5 f4 58 d0、vpermq＝c4 e3 fd 00 c8 00、pslldq＝66 0f 73 f8 00。
- **一条只记事实、不进表**：同一份 SSE＋SSE2 的 145 个词在 i386 目标（pentium4）上也 145/145 全过；这把 clang 的集成汇编不按 -march 拦指令（AVX-512 写法也编得过），所以 -march=haswell 只起文档作用，AVX-512 挡在候选之外靠的是清单本身——清单按 Intel 手册的 ISA 分组手写，只含 SSE..AVX2 的词，AVX-512 专属词（vpsllvq、vpternlogd、zmm 形）一个不列，这版不做。emms 是 MMX 的词、不是 SSE 的——和 pshufw 一样写进候选，设计卡里明说，不冒充。
- **三个已知小毛病（148 同款），加一个这版新记的**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**新记的**：`%st(1)` 里的 st 不是寄存器表里的词（寄存器表里没有 st），所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1171 例全过（SyntaxLanguageTest 418 例，v0.1.156 的 1167＋4 新例）。

## 真机验什么

- 打开一个 x86 的 .s 文件（比如本仓库 hidden/ci-0.1.157/test-highlight-simd.s）：addps／mulps／subps／addss／addsd／cvtsi2ss／comiss／ucomiss／pinsrw／pextrw／pshufd／movntps／paddb／pmuludq／psadbw／haddps／pabsb／pshufb／blendps／roundps／pcmpgtq／vaddps／vmulps／vbroadcastss／vpermq／vpgatherdd／vpmaskmovd 蓝绿，%xmm0／%ymm0／%rax／%eax 蓝绿，simd_demo 标号蓝绿，注释灰，.text／.globl 黑字。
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
- 打开一个.txt（里面贴几行 SIMD 汇编，比如 `addps %xmm0, %xmm1`、`cvtsi2ss %eax, %xmm0`、`vaddps %ymm0, %ymm1, %ymm2`），选「汇编」点确定：addps、cvtsi2ss、vaddps 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

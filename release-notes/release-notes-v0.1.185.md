# TX管理器 v0.1.185

## 改了什么

- **这版没动生产码，可以不装**：4 个掉队词（vcvt.f16.f32／vcvt.f32.f16／vsel.f32／vdup.64）这版换目标重探了一遍，一个都没复活——词表一个字没动（不带点 2766、带点 590、合计 3356），SyntaxHighlight.kt 一个字没动，打开 .s 文件看到的颜色和上一版一模一样。这版出的是复探本身：探针＋设计卡里记下试过的目标组合（下次别重复试）＋单测／E2E 里钉住“4 个词继续不染”的回归断言。
- **4 个词怎么试的**（探针两轮全绿，hidden/ci-0.1.185/probe-run2.log）：
  - **vcvt.f16.f32／vcvt.f32.f16**：s 形和 d 形各试，14 个合法 fp16 目标全灭（-march=armv8.2-a+fp16、-march=armv8-a+fp16、-mfpu=neon-vfpv4、-mfpu=neon-fp-armv8、-mfpu=vfpv3-fp16、cortex-a75 的 neon-fp-armv8、-mfpu=fp-armv8、armv8.1／8.3／8.4／8.6-a+fp16、-mfloat-abi=hard、-mfpu=crypto-neon-fp-armv8、-mfpu=neon-fp16）。clang 的原话是 `invalid instruction, any one of the following would fix this`，两个后缀点各被指一次 `invalid operand`——这把 clang 的 A32 解析器里根本没有双后缀的 vcvt f16 形。半精度转换只认 vcvtb／vcvtt 写法（`vcvtb.f16.f32 s0, s1` 照旧蓝绿），那是另一条写法。
  - **vsel.f32**：s 形和 d 形各试，同样 14 个合法 fp16 目标全灭。clang 的原话是 `invalid instruction, did you mean: … vseleq, vselge, vselgt, vselvs …`——裸 vsel 根本不是助记符，条件码必须贴在词干上（vselge.f32 这种照旧蓝绿）。
  - **vdup.64**：5 种写法各试（标量 `d0, r0`、双寄存器 `d0, r0, r1`、lane `d0, d1[0]`／`q0, d1[0]`／`q0, d0[0]`），6 个合法 NEON 目标全灭（-mfpu=neon、-mfpu=neon-vfpv4、-march=armv8-a+fp16、-march=armv8.2-a+fp16、-mfpu=crypto-neon-fp-armv8、纯 vfpv4 对照）。clang 的原话是 `invalid operand for instruction`，箭头指在 `.64` 那个点上——.64 这个位宽后缀 VDUP 不认。lane 语法本身没问题（vdup.8／vdup.32 的 lane 形在同一目标下编得过），标量语法本身没问题（vdup.8 标量形编得过），只卡 .64。
  - **3 个写法本身就不合法**（clang 直接拒旗标，词都没验上）：-mfpu=vfpv4+fp16、-march=armv7-a+neon-fp16、-march=armv7-a+neon+fp16——armv7-a+neon-fp16 这个意图在这把 clang 里没有合法写法，最接近的合法 armv7 fp16 路子是 -mfpu=vfpv3-fp16／neon-fp16／neon-vfpv4，全试过。
  - **对照全过**：vadd.f16／vcmp.f16 在 fp16 目标下照旧过（179 复活的那两个，旗标真开了 fp16）、vadd.i8 在 neon 下过、在纯 vfpv4 下编不过、vadd.f32 在 fp16／neon 目标下照旧过；近似词 4 个（vcvx.f16.f32／vcvx.f32.f16／vsex.f32／vdux.64）全编不过且不在表里；大写 4/4 编不过；NDK r31 Beta 1 的 clang 23.0.1 交叉验也全编不过。清单在 verified-table-stragglers185.txt。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，184 的 al／cs 条件码样例、183 的 MPX 样例、182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版没动生产码，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **下次复探的方向**：NDK r31 正式版出了再拿这 4 个词重跑一遍 probe-stragglers185.py；vcvt 两词也可以拿 ARM 官方手册再对一次写法——这把 clang 不认不等于手册上没有，但进表只认编得过，手册写法进不了表。剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）也等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 在条件指令行里 184 那版起不染了（csel／ccmp／it 这些行），但 RISC-V 文件里一个名叫 `cs` 的标号／符号（如 `j cs`）还是会染——扫描器分不出架构，RISC-V 样例里又一个裸 cs／al 都没有（探针已验），没法按行首助记符再分。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；光秃 `bc` 还是会染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染）。**184 新记的**：`.word al` 这种指令行上的符号、行首裸 `al`／`cs`（前面没有助记符）、`=al` 这种字面量池符号也照旧染——都是同一个“共享扫描器分不出架构／分不出符号和寄存器”的根子，留给以后（真要修得做架构检测，是另一版的事）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1282 例全过（SyntaxLanguageTest 529 例，v0.1.184 的 1280＋2 新例）。

## 真机验什么

- 这版没动生产码，颜色和上一版一模一样，可以不装。想验就打开一段手写的掉队词样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  stragglers_demo:
      vadd.f16 s0, s1, s2
      vcmp.f16 s0, s1
      vcvtb.f16.f32 s0, s1
      vselge.f32 s0, s1, s2
      vdup.8 d0, d1[0]
      vcvt.f16.f32 s0, s1
      vcvt.f32.f16 s0, s1
      vsel.f32 s0, s1, s2
      vdup.64 d0, d1[0]
      vdup.64 q0, d1[0]
      csel x0, x1, x2, al
      mov r0, r1
      bx lr
      .asciz "hi" // done
  ```
  vadd.f16／vcmp.f16／vcvtb.f16.f32／vselge.f32／vdup.8 蓝绿（助记符色），vcvt.f16.f32／vcvt.f32.f16／vsel.f32／vdup.64 黑字不染，csel 行里的 al 黑字不染、mov 行里的 r0 蓝绿，stragglers_demo 标号蓝绿，注释灰。
- 再打开 179 的 fp16 样例（本仓库 hidden/ci-0.1.179/test-highlight-a32fp16-fp16_a_82a.s）：vadd.f16／vcmp.f16 照旧蓝绿。
- 打开 180 的 NEON 样例（本仓库 hidden/ci-0.1.180/test-highlight-a32neon.s）：vdup.8／vdup.16／vdup.32 照旧蓝绿，vdup.64 照旧黑字。

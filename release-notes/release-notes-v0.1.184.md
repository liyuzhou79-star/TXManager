# TX管理器 v0.1.184

## 改了什么

- **裸 al／cs 不再误染了**：148 那版起就记在设计卡里的老毛病——裸 `al`／`cs` 会被当成 x86 寄存器染上色，在 A64 文件里它们其实是条件码（`csel x0, x1, x2, al` 里的 al、`ccmp x0, x1, #0, cs` 里的 cs），这版修掉了：分词器按行首的助记符判定——条件指令行里的裸 al／cs 是条件码，变回黑字不染；其余照旧染：
  - **不染了**（条件码位置）：`csel x0, x1, x2, al`／`csel x0, x1, x2, cs`、`csinc／csinv／csneg／fcsel` 这些选择词行里的 al／cs、`cinc／cinv／cset／csetm` 这些行里的 cs（al 对这 4 个词汇编器不认，但还是条件码位置，照样不染）、`ccmp／ccmn／fccmp／fccmpe` 这些比较词行里的 al／cs、`it al`／`it cs`（A32 的 it 指令）、`foo: csel x0, x1, x2, al`（标号跳过、助记符是 csel）、大写 `CSEL X0, X1, X2, AL` 也一样不染；
  - **照旧染**（真寄存器）：`mov al, 1`、`movb $1, %al`、`movzbq %al, %rax`、`cmpb $1, %al`、`setc %al`、`push cs`、`mov eax, cs`、`mov eax, cs:[ebx]`、`mov %cs:0x10(%rax), %eax`，大写 `MOV AL, 1` 也照旧染；
  - **注释／字符串里的 al／cs 照旧不染**：`// mov al, 1` 灰、`"mov al, 1"` 绿，al／cs 本身不单独变色；
  - **词表一个字没动**：不带点 2766、带点 590、合计 3356——这版是修染色逻辑、不是加词。
- **bc.eq 这版起整段染了**（顺手修）：`bc.eq`／`bc.ne`／`bc.al`／`bc.nv` 以前只染 `bc` 半截、`.eq` 不染，这版整段蓝绿——b.eq 那个分支多认一个 `bc`（bc 是 bc.<条件码> 的词干，18 个形全编得过）；`bl.eq` 还是只染 `bl`（A64 没有带条件的 bl），光秃 `bc` 照旧染（bc 只有带条件码才是真指令，裸 bc 编不过、但 bc 以词干进表）。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：汇编文件和前面各版一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，183 的 MPX 样例、182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只改了染色逻辑（条件码位置的 al／cs 不染、bc.eq 整段染），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **判定是照真汇编器验的**：探针第二轮全绿（hidden/ci-0.1.184/probe-run2.log）：A64 条件指令 × al／cs 逐对验过——13 个条件指令 × 2 个条件码＝26 对，cs 13 对全编过，al 9 对编过、只在 cinc／cinv／cset／csetm 上编不过（152 矩阵原话：condition codes AL and NV are invalid for this instruction）；ccmpe／ccmne 不是真助记符（clang 报 unrecognized instruction mnemonic），不进条件指令集；A32 的 it al（后跟 plain mov）、it cs（后跟 movcs）均编过；x86 真寄存器用法 Intel 形（mov al, 1／mov eax, cs／mov eax, cs:[ebx]，GAS .intel_syntax）＋AT&T 64 位形（movb／movzbq／cmpb／setc %al／mov %cs:0x10(%rax), %eax）＋32 位形（push %cs／mov %cs, %eax）全编过——64 位下 push cs 本来就不存在，别拿 64 位目标验它。清单在 verified-table-alcs184.txt。
- **四条只记事实、不进表**：x86 MPX 到 183 那版齐了；A32 VFP 传送／系统指令到 182 那版齐了（8 个词干、36 个候选、28 个编过，只掉 vmrs.32／.64／.f32／.f64、vmsr.32／.64／.f32／.f64——vmrs／vmsr 不带数据类型后缀，不是没排上，是真掉队）；仍掉队的 3 个 VFP 词（vcvt.f16.f32／vcvt.f32.f16——写法本身不存在，clang 只认 vcvtb／vcvtt；vsel.f32——vsel 必须带条件码，裸 vsel 不是真词）留待以后；剩下 4 个 A64 掉队词（autibza／pacibza／cmlo／cmls）等 NDK r31 正式版或更新的 clang 出了再重探，这版不动；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **四个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 在条件指令行里这版起不染了（csel／ccmp／it 这些行），但 RISC-V 文件里一个名叫 `cs` 的标号／符号（如 `j cs`）还是会染——扫描器分不出架构，RISC-V 样例里又一个裸 cs／al 都没有（探针已验），没法按行首助记符再分。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；光秃 `bc` 还是会染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染）。**这版新记的**：`.word al` 这种指令行上的符号、行首裸 `al`／`cs`（前面没有助记符）、`=al` 这种字面量池符号也照旧染——都是同一个“共享扫描器分不出架构／分不出符号和寄存器”的根子，留给以后（真要修得做架构检测，是另一版的事）。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1280 例全过（SyntaxLanguageTest 527 例，v0.1.183 的 1276＋4 新例）。

## 真机验什么

- 打开一段手写的条件码／x86 混合样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  alcs_demo:
      csel x0, x1, x2, al
      ccmp x0, x1, #0, cs
      it al
      mov al, 1
      setc %al
      push cs
      b.al alcs_demo
      bc.eq alcs_demo
      .asciz "hi" // done
  ```
  csel／ccmp／it 行里的 al／cs 黑字不染，mov／setc／push 行里的 al／cs 蓝绿（寄存器色），b.al／bc.eq 整段蓝绿，alcs_demo 标号蓝绿，注释灰。
- 再打开 153 的 A64 条件比较样例（本仓库 hidden/ci-0.1.183/test-highlight-a64condcmp.s）：`ccmp x0, x1, #0, al` 和 `fccmp s0, s1, #0, al` 两行里的 al 这版起黑字不染（是修好的样子，不是回归），其余行颜色照旧。
- 打开 MPX 样例（本仓库 hidden/ci-0.1.183/test-highlight-mpx183.s）：颜色照旧，bndmk／bndmov／bndcl／bndcu／bndcn／bndldx／bndstx／bnd 蓝绿（助记符色），%bnd0／%bnd1 蓝绿（寄存器色），rdrand／adcx 蓝绿，mpx_demo 标号蓝绿，注释灰。
- 打开 A32 VFP 传送／系统指令样例（本仓库 hidden/ci-0.1.182/test-highlight-a32vfp182.s）：颜色照旧，vldr.32／vldr.64／vldr.f32／vldr.f64／vldr／vstr.32／vstr.64／vstr.f32／vstr.f64／vstr／vldm.32／vldm.64／vldm.f32／vldm.f64／vldmia／vldmdb／vldm／vstm.32／vstm.64／vstm.f32／vstm.f64／vstmia／vstmdb／vstm／vpush.32／vpush.64／vpush.f32／vpush.f64／vpush／vpop.32／vpop.64／vpop.f32／vpop.f64／vpop／vmrs／vmsr 蓝绿（助记符色），s0／s15／d0／d7／r0／r1／r2／lr 蓝绿，注释灰。

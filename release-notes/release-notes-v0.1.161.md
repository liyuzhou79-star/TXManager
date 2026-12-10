# TX管理器 v0.1.161

## 改了什么

- **x86 的系统级／扩展余下部分拿真汇编器逐条核查过了**：154 的条件指令、155／156 的 x87、157 的 SIMD、158 的 NEON、159 的 BMI／AES／SHA、160 的 FMA／CET 都做完了，SGX／TSX／AMX／KL／VNNI＋GFNI／XSAVE64／SMAP／WAITPKG／MOVDIR／ENQCMD／SERIALIZE／CLDEMOTE／WBNOINVD／PCONFIG／MONITORX 这些组还是同一类「真代码里天天出现、打开还是黑字」的缺口。这版拿 clang x86-64 探针逐条验完，每组按扩展开对应 -m 旗标验，结论是——
  - 62 个候选词，分 16 组：SGX 3 个（encls／enclu／enclv）、MPX 8 个（bndmk／bndmov／bndcl／bndcu／bndcn／bndldx／bndstx／bnd）、TSX 4 个（xbegin／xend／xabort／xtest）、AMX 10 个（tileloadd／tileloaddt1／tilestored／tilezero／tdpbssd／tdpbsud／tdpbusd／tdpbuud／tdpbf16ps／tdpfp16ps）、KL 11 个（aesenc128kl／aesdec128kl／aesenc256kl／aesdec256kl／aesencwide128kl／aesdecwide128kl／aesencwide256kl／aesdecwide256kl／encodekey128／encodekey256／loadiwkey）、AVX-VNNI＋GFNI 7 个（vpdpbusd／vpdpbusds／vpdpwssd／vpdpwssds／gf2p8affineqb／gf2p8affineinvqb／gf2p8mulb）、XSAVE 64 位形 4 个（xsave64／xrstor64／xsaves64／xrstors64）、SMAP 2 个（clac／stac）、WAITPKG 3 个（tpause／umonitor／umwait）、MOVDIR 2 个（movdir64b／movdiri）、ENQCMD 2 个（enqcmd／enqcmds）、SERIALIZE 1 个、CLDEMOTE 1 个、WBNOINVD 1 个、PCONFIG 1 个、MONITORX 2 个（monitorx／mwaitx）；
  - **54 个验过，掉队 8 个**：掉的全是 MPX——bndmk／bndmov／bndcl／bndcu／bndcn／bndldx／bndstx／bnd，LLVM 10 起删了 MPX 支持，这把 clang 一个都编不过（%bnd0 报 invalid register name、bnd 报 invalid instruction mnemonic），按一贯的 clang 探针路子掉队不进表；GNU as 2.42 照样认这 8 个词，只记事实；
  - **派单的方向里有四处探针改数**：SGX 说是 22 个，实际那 23 个名字（ecreate／eenter／eexit／egetkey／eadd／eextend／einit／eldb／eldu／ewb／eblock／etrack／eaug／emodpr／emodt／eremove／eaccept／eacceptcopy／emodpe／edbgwr／edbgrd／edeccssa／etrackc）根本不是助记符，是 ENCLS／ENCLU／ENCLV 三条指令的叶功能（EAX 里传叶号），clang 和 GNU as 都拒，真助记符是 encls／enclu／enclv 3 个；KL 说是 7 个，探针按手册列了 11 个（含 4 个 wide 形）；VNNI＋GFNI 说是 10 个，探针列了 7 个（VNNI 4 个＋GFNI 3 个）；XSAVE 64 位形说是 2 个，探针列了 4 个（xsave64／xrstor64／xsaves64／xrstors64）；
  - 操作数规矩：encls／enclu／enclv 不能带操作数；xbegin 要标号（`xbegin 1f`）、xabort 要 imm8（`xabort $0`）、xend／xtest 裸词；tilezero 目标必须是 %tmm、tilestored 内存是目标、tdpb* 只要 3 个 tmm 操作数、tileloadd 源必须是内存；aesenc128kl 源必须是内存句柄、wide KL 只要一个内存操作数（数据走隐含 XMM0-7）、encodekey128／256 是两个 32 位寄存器（`encodekey128 %eax, %eax`，密钥在隐含 XMM0 里）、loadiwkey 是 %xmm0, %xmm1；vpdp* 只要 3 个 xmm、gf2p8affine* 的 imm8 在前（`gf2p8affineqb $0, %xmm1, %xmm0`）、gf2p8mulb 只要 2 个 xmm；xsave64 接内存（接寄存器编不过）；clac／stac 裸词；tpause 接 %eax、umonitor 接 %rax 或 %eax（两种宽度都编得过）、umwait 接 %eax；movdir64b 目标是寄存器（`movdir64b (%rax), %rbx`）、movdiri 是寄存器在前、内存在后；enqcmd 源是内存、目标是寄存器；serialize／wbnoinvd／pconfig 裸词、cldemote 接内存、monitorx 只要 0 或 3 个操作数、mwaitx 裸词；
  - **这 54 个词补进表了**：以前打开 .s 文件、写到 encls／enclu／enclv／xbegin／xend／xabort／xtest／tileloadd／tileloaddt1／tilestored／tilezero／tdpbssd／tdpbsud／tdpbusd／tdpbuud／tdpbf16ps／tdpfp16ps／aesenc128kl／aesdec128kl／aesenc256kl／aesdec256kl／aesencwide128kl／aesdecwide128kl／aesencwide256kl／aesdecwide256kl／encodekey128／encodekey256／loadiwkey／vpdpbusd／vpdpbusds／vpdpwssd／vpdpwssds／gf2p8affineqb／gf2p8affineinvqb／gf2p8mulb／xsave64／xrstor64／xsaves64／xrstors64／clac／stac／tpause／umonitor／umwait／movdir64b／movdiri／enqcmd／enqcmds／serialize／cldemote／wbnoinvd／pconfig／monitorx／mwaitx 是黑字，这版起蓝绿。已在表里的 rdrand／rdseed／adcx／adox 照旧染；ecreatex／enclss／enclux／bndmkk／xbeginn／tilezer／tdpbssdx／aesenc128klx／vpdpbusdx／gf2p8affineqbx／xsave65／clacc／tpausee／movdir64bx／enqcmdd／serializee／cldemotee／wbnoinvdd／pconfigg／monitorxx／mwaitxx／sgx／mpx／tsx／amx 这 26 个近似词编不过、表里没有，不染；SGX 的叶名（ecreate／eenter／eexit／egetkey／eadd／einit／eremove）也不是助记符，不染；MPX 的 8 个词这版没进表，也不染。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：系统级／扩展文件和 FMA／CET／BMI／NEON／x86／A64／A32／RISC-V 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（54 个系统级／扩展词进表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：62 个候选词 16 组，54 个验过、8 个掉队（全是 MPX，LLVM 10 删了 MPX 支持）；边界全过；编码抽查 36 条全过（clang 18.0.4，NDK 里那把：`--target=x86_64-linux-gnu -march=haswell -c` 为基底，每组按扩展加 -m 旗标；探针 hidden/ci-0.1.161/probe-sysx.py 全过，样例 test-highlight-sysx.s 0 警告编过）。编码抽查里有几处是读真字节定的：encls＝0f 01 cf、enclu＝0f 01 d7、xend＝0f 01 d5、tilezero＝c4 e2 7b 49 c0、tdpbssd＝c4 e2 7b 5e d1、aesenc128kl＝f3 0f 38 dc 00、encodekey128＝f3 0f 38 fa c0、vpdpbusd＝62 f2 75 08 50 d0、gf2p8affineqb＝66 0f 3a ce c1 00、xsave64＝48 0f ae 20、clac＝0f 01 ca、tpause＝66 0f ae f0、movdir64b＝66 0f 38 f8 18、enqcmd＝f2 0f 38 f8 18、serialize＝0f 01 e8、cldemote＝0f 1c 00、wbnoinvd＝f3 0f 09、pconfig＝0f 01 c5、monitorx＝0f 01 fa。
- **六条只记事实、不进表**：SGX 的 23 个叶名不是助记符，真词是 encls／enclu／enclv；MPX 8 个词是真助记符（GNU as 认），但这把 clang 编不过，这版不进表，以后要不要加一条 GAS 探针轨等定；-msmap／-mmonitorx 不是这把 clang 的合法参数，SMAP／MONITORX 两组用基底旗标验——clang 不按 -march 拦指令，clac／stac／monitorx／mwaitx 裸词照样编得过；ENCODEKEY128／256 的真形式是两个 32 位寄存器（clang 自己给 _mm_encodekey128_u32 生成的就是 `encodekey128 %eax, %eax`）；KL 短拼法（aesenc128k／aesdec128k／aesenc256k／aesdec256k／aesencwide128k／aesdecwide128k／aesencwide256k／aesdecwide256k）是 clang 专属别名——编出来和 KL 形一模一样的字节，GAS 报 no such instruction，真实 .s 里只写 KL 形，不进表；AVX-512 照旧不做（157 设计卡＋派单亲口）。
- **三个已知小毛病（148 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 裸着写会按 x86 寄存器染（al 是 eax 的低 8 位、cs 是代码段寄存器），因为扫描器分不出架构——`ccmp x0, x1, #0, al` 里那个 al 会带颜色，eq／ne／ge／le 这些不会。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；**这版新记的**：%tmm0–tmm7 这版不染（isAssemblyRegister 里没有 tmm 前缀），AMX 行里 tile 寄存器保持黑字，留待以后。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1187 例全过（SyntaxLanguageTest 434 例，v0.1.160 的 1183＋4 新例）。

## 真机验什么

- 打开一个 x86 的 .s 文件（比如本仓库 hidden/ci-0.1.161/test-highlight-sysx.s）：encls／enclu／enclv／xbegin／xend／xabort／xtest／tileloadd／tileloaddt1／tilestored／tilezero／tdpbssd／tdpbsud／tdpbusd／tdpbuud／tdpbf16ps／tdpfp16ps／aesenc128kl／aesdec128kl／aesenc256kl／aesdec256kl／aesencwide128kl／aesdecwide128kl／aesencwide256kl／aesdecwide256kl／encodekey128／encodekey256／loadiwkey／vpdpbusd／vpdpbusds／vpdpwssd／vpdpwssds／gf2p8affineqb／gf2p8affineinvqb／gf2p8mulb／xsave64／xrstor64／xsaves64／xrstors64／clac／stac／tpause／umonitor／umwait／movdir64b／movdiri／enqcmd／enqcmds／serialize／cldemote／wbnoinvd／pconfig／monitorx／mwaitx 蓝绿，%xmm0／%rax／%eax 蓝绿（%tmm0–tmm7 这版不染），sysx_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 160 的 FMA／CET 样例（hidden/ci-0.1.160/test-highlight-fma.s）：颜色照旧，vfmadd132pd／vfmaddps／endbr64／rdsspq 蓝绿。
- 打开 159 的 BMI 样例（hidden/ci-0.1.159/test-highlight-bmi.s）：颜色照旧，bzhi／pclmulhqhqdq 蓝绿。
- 打开 158 的 NEON 样例（hidden/ci-0.1.158/test-highlight-neon.s）：颜色照旧，addv／fmla／ld1／st1／ushl 蓝绿。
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
- 打开一个.txt（里面贴几行系统级／扩展汇编，比如 `encls`、`tilezero %tmm0`、`aesenc128kl (%rax), %xmm0`、`xsave64 (%rax)`、`serialize`），选「汇编」点确定：encls、tilezero、aesenc128kl、xsave64、serialize 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。

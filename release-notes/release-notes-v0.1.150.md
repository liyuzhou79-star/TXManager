# TX管理器 v0.1.150

## 改了什么

- **RISC-V 的 V 扩展缺口补上了**：v0.1.149 那版 V 扩展只做了核心，分段读写、步长读写、索引读写、首错读写、整寄存器读写、浮点乘加、浮点宽窄转换、浮点规约这 8 类没进表，这版全补进来了——125 个助记符，每个词都在真汇编器（clang 18.1.3，rv64gcv）下编成一条真指令才进表：
  - 分段读写：vlseg2e8.v、vlseg4e32.v、vlseg8e64.v、vsseg2e8.v、vsseg4e32.v、vsseg8e64.v 这些（nf 2..8，e8／e16／e32／e64，共 56 个）蓝绿；
  - 步长读写：vlse8.v、vlse32.v、vsse16.v、vsse64.v（共 8 个）蓝绿；
  - 索引读写：vluxei32.v、vloxei16.v、vsuxei64.v、vsoxei8.v（共 16 个）蓝绿；
  - 首错读写：vle8ff.v、vle32ff.v、vle64ff.v（共 4 个）蓝绿；
  - 整寄存器读写：vl1re8.v、vl1re32.v、vs1r.v（共 5 个）蓝绿；
  - 浮点乘加：vfmacc.vv、vfmacc.vf、vfnmacc.vv、vfmsac.vf、vfmadd.vv、vfnmsub.vf（共 16 个）蓝绿；
  - 浮点宽窄转换：vfwcvt.xu.f.v、vfwcvt.f.f.v、vfncvt.xu.f.w、vfncvt.rod.f.f.w（共 15 个）蓝绿；
  - 浮点规约：vfredsum.vs、vfredosum.vs、vfredmin.vs、vfredmax.vs、vfredusum.vs（共 5 个）蓝绿。
  - 带两个点、三个点的词（vfwcvt.rtz.x.f.v、vfncvt.rod.f.f.w）也是整段一起染，不会只染一半。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**：RISC-V 文件和 A64／x86 文件一样是 .s／.asm，自动识别已经是汇编那一档，手动切「汇编」也一样管所有架构。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，149 的 RISC-V 样例、A64 的 .s、x86 的 .s 颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，RISC-V 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版只搭了分词结构（125 个新助记符的表），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **分词是照真汇编器验的**：125 个助记符每个词都在 rv64gcv 下编成一条真指令（clang 18.1.3：`--target=riscv64-linux-gnu -march=rv64gcv -mabi=lp64d -c`；探针 hidden/ci-0.1.150/probe-riscv150.py 全过，125/125 一轮全绿，边界 15 条全过，样例 test-highlight-v150.s 0 警告编过）。
- **整寄存器写只有一个 vs1r.v，没有 vs1re\***：探针第一轮里 vs1re8／vs1re16／vs1re32／vs1re64 四个全编不过（clang 报认不出这个助记符），vs1r.v 才是真写法——所以 vs1re* 不染，vs1r.v 染。分段读写 nf 只能是 2..8（vlseg1e32.v、vlseg9e32.v 编不过，不染）；首错读写只有读没有写（vse32ff.v 编不过，不染）；宽转换后缀只能是 .v、窄转换后缀只能是 .w，写反了编不过（vfwcvt.xu.f.w、vfncvt.xu.f.v 不染）。步长读写的步长是标量寄存器（a1），索引读写的索引是向量寄存器（v1），写反了也编不过。
- **三个已知小毛病（149 同款）**：`#` 在 RISC-V 里是行注释（ARM 里 # 是立即数 `mov x0, #1`），但高亮器是全架构共用的扫描器，`#` 染了就会把 ARM 的 `#1` 也当注释，所以 `#` 保持黑字，RISC-V 的 `#` 注释行不染（行里的词如果撞上助记符表还是会染）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰。clang 的 RISC-V 汇编器只认行首的 `/* */` 块注释，指令后面同行跟块注释编不过——高亮器照旧染灰，那行本来就编不过。
- **数字和类型名这版还是不染**：`addi a0, a0, 0x10` 里的 x10、`addi a0, a0, 42` 里的 42 都是黑字；标号引用（`j .L1` 里的 .L1）也不染，只有标号定义（`foo:`、`.L1:`）才染。
- **单测**：1143 例全过（SyntaxLanguageTest 390 例，v0.1.149 的 1136＋7 新例）。

## 真机验什么

- 打开一个 RISC-V 的 .s 文件（比如本仓库 hidden/ci-0.1.150/test-highlight-v150.s）：vlseg2e8.v／vlseg3e16.v／vlseg4e32.v／vlseg8e64.v／vsseg2e8.v／vsseg4e32.v／vsseg8e64.v／vlse8.v／vlse32.v／vsse16.v／vsse64.v／vluxei32.v／vloxei16.v／vsuxei64.v／vsoxei8.v／vle8ff.v／vle32ff.v／vle64ff.v／vl1re8.v／vl1re32.v／vs1r.v／vfmacc.vv／vfmacc.vf／vfnmacc.vv／vfmsac.vf／vfnmsac.vv／vfmadd.vv／vfnmadd.vf／vfmsub.vv／vfnmsub.vf／vfwcvt.xu.f.v／vfwcvt.x.f.v／vfwcvt.f.f.v／vfwcvt.rtz.x.f.v／vfncvt.xu.f.w／vfncvt.f.x.w／vfncvt.f.f.w／vfncvt.rod.f.f.w／vfredsum.vs／vfredosum.vs／vfredmin.vs／vfredmax.vs 蓝绿，a0／a1／t0／fa0／fa1／v0／v1／v2 蓝绿，vgap_demo 标号蓝绿，注释灰，.text／.globl 黑字。
- 打开 149 的 RISC-V 样例（hidden/ci-0.1.149/test-highlight-riscv.s）：颜色照旧。
- 打开 A64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight.s）：颜色照旧。
- 打开 x86-64 的 .s 文件（比如本仓库 hidden/ci-0.1.148/test-highlight-x86.s）：颜色照旧。
- 点右上角 ⋮ → 语法：还是三十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／汇编／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 RISC-V 汇编，比如 `vlseg2e32.v v0, (a0)`、`vfmacc.vv v0, v1, v2`），选「汇编」点确定：vlseg2e32.v、vfmacc.vv 染；同一个 .s 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。
- 打开一个.c：颜色照旧（int、char、void、if、else、for、while、return、struct、typedef 蓝绿，#include 蓝绿、<stdio.h> 绿，字符串绿，字符字面量绿，注释灰，数字黑字；bool、class 这些词不染）。
- 打开一个.cpp：颜色照旧（#include 蓝绿、<stdio.h> 绿、int、return、class、template、nullptr 蓝绿，字符串绿，注释灰）。
- 打开一个.json：颜色照旧（键和值字符串绿、true／false／null 蓝绿，数字黑字）。
- 打开一个.xml：颜色照旧（标签和属性名蓝绿、属性值绿、注释灰、文本黑字）。
- 打开一个.html：颜色照旧（标签和属性名蓝绿、属性值绿、注释灰、文本黑字，`<script>` 里面一片黑字）。
- 打开一个.css：颜色照旧（选择器和属性名蓝绿、属性值里的字符串绿、注释灰，数字和颜色词黑字）。
- 打开一个.yaml：颜色照旧（键蓝绿、值里的引号字符串绿、`#` 注释灰、true／false／null 蓝绿，数字和普通标量值黑字）。
- 打开一个.sh：颜色照旧（命令和关键字蓝绿，字符串绿，`#` 注释灰，变量绿整段，数字和参数黑字）。
- 打开一个.toml：颜色照旧（表头和键蓝绿，字符串绿，`#` 注释灰，true／false 蓝绿，日期时间和数字黑字）。
- 打开一个.ini：颜色照旧（节和键蓝绿，值里的引号字符串绿，行首 `;`／`#` 注释灰，整值 true／false 蓝绿，数字黑字）。
- 打开一个.md：颜色照旧（标题行和粗体／斜体／列表标记／水平线蓝绿，围栏里和行内代码绿，链接 `[文字]` 绿、`(地址)` 灰，引用行和围栏行灰，表格和数字黑字）。
- 打开一个.diff：颜色照旧（文件头和块头蓝绿，加行绿，删行红，元数据行灰，上下文行黑字）。
- 打开一个.sql：颜色照旧（SELECT、FROM、WHERE、JOIN 蓝绿，字符串绿，`--`／`/* */` 注释灰，反引号和双引号里的标识符黑字，数字黑字）。
- 打开一个.rs：颜色照旧（fn、let、mut、impl、trait、match 蓝绿，i32、String、Vec 蓝绿，println! 蓝绿，#[derive(Debug)] 蓝绿，'a 生命周期蓝绿，字符串绿，字符绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.go：颜色照旧（func、package、import、var、const、type、struct、interface、if、for、range、return、defer、go、chan、map 蓝绿，string、int、bool、error 蓝绿，len、make、append、nil 这些内建函数和常量蓝绿，字符串绿，反引号 raw 字符串绿，字符绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.php：颜色照旧（`<?php` 蓝绿，echo、function、class、if、foreach、return 蓝绿，`$变量` 蓝绿，字符串绿，Heredoc 整段绿，`//`、`#` 与 `/* */` 注释灰，数字黑字，标签外面 HTML 黑字）。
- 打开一个.swift：颜色照旧（func、var、let、class、struct、enum、if、guard、switch、return 蓝绿，`@属性` 与 `#指令` 蓝绿，字符串绿，插值整段绿，多行字符串整段绿，`//` 与 `/* */` 注释灰，`?`／`!` 黑字，数字黑字）。
- 打开一个.rb：颜色照旧（def、class、module、if、else、end、require 蓝绿，字符串绿，`#` 与 `=begin`／`=end` 注释灰，符号 `:sym` 与 `@var`／`@@var`／`$var` 蓝绿，数字黑字）。
- 打开一个.lua：颜色照旧（local、function、if、then、else、elseif、end、for、while、do、return、require 蓝绿，字符串绿，长字符串整段绿，`--` 与 `--[[...]]` 注释灰，数字黑字）。
- 打开一个.cs：颜色照旧（using、namespace、class、public、void、int、string、if、else、for、foreach、return、new、var 蓝绿，字符串绿，逐字字符串绿，内插字符串整段绿，原始字符串整段绿，字符字面量绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.dart：颜色照旧（class、void、int、String、final、var、if、else、for、return、import 蓝绿，字符串绿，三引号字符串整段绿，原始字符串绿，插值整段绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.gradle：颜色照旧（def、class、import、if、else、for、return、trait、in、as 蓝绿，字符串绿，三引号字符串整段绿，GString 插值整段绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.scala：颜色照旧（def、val、var、class、object、trait、if、else、for、match、case、return、import、given、then、enum、export 蓝绿，字符串绿，插值整段绿，三引号字符串整段绿，字符字面量绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.hs：颜色照旧（module、import、where、let、in、if、then、else、case、of、do、data、type、class、instance、deriving、newtype 蓝绿，字符串绿，字符绿，`--` 与 `{- -}` 注释灰，数字黑字）。
- 打开一个.ex：颜色照旧（defmodule、def、defp、do、end、if、case、cond、for、with、import、alias、require 蓝绿，字符串绿（双引号插值／三引号 heredoc／单引号字符列表绿），`:atom`／`@attribute` 蓝绿，`#` 注释灰，数字黑字）。
- 打开一个.m：颜色照旧（@interface、id、nil、YES、NO、NSString、self、super、int、return 蓝绿，#import 蓝绿、头文件名绿，@\"...\" 字符串绿，字符字面量绿，注释灰，数字黑字；class、template、namespace、bool、true、false、try、catch、throw 这些 C++ 词不染）。
- 打开一个.mm：颜色照旧（@interface、id、nil、YES、NO、NSString、self、super、int、return 蓝绿，class、template、namespace、bool、true、false、try、catch、throw、new、delete、this、virtual、typename、friend、mutable、explicit、operator、nullptr、constexpr、using、static_assert、noexcept、decltype、dynamic_cast、static_cast、reinterpret_cast、private、protected、public、alignas、alignof、thread_local、and、or、not、xor、bitand、bitor、compl、not_eq、and_eq、or_eq、xor_eq 蓝绿，@encode(struct Point) 里的 Point、@protocol(Greetable) 里的 Greetable 蓝绿）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

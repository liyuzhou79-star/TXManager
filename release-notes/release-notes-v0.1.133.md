# TX管理器 v0.1.133

## 改了什么

- **打开.go 文件有 Go 语法高亮了**：func、package、import、var、const、type、struct、interface、if、for、range、return、defer、go、chan、map、select、switch 这些关键字蓝绿，string、int、bool、error、any、comparable 这些类型名蓝绿，len、make、append、cap、new、panic、nil、true、false、iota 这些内建函数和常量蓝绿，字符串 `"hi"` 绿，反引号 raw 字符串 `` `...` `` 绿，字符 `'x'` 绿，`//` 行注释和 `/* */` 块注释灰。关键字大小写敏感，`Func` 不是关键字，不染。
- **⋮ 菜单「语法」里多了一行 Go**：现在二十一行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／纯文本。一个.txt 里贴了一段 Go，手动选「Go」就能着色看一眼；一个.go 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.go 也能看**：.go 打开就有颜色；大写 `.GO` 也认；`.go.bak` 还是纯文本，不会误认。

## 老实话

- **Go 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Go 在 MT 里关键字／字符串／注释／内建函数到底是什么颜色，我手头没有截图——这版分词是照 Go 语法、拿真.go 样例（go 1.23.4 真编译，go build 0 错误、go vet 干净）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.go 的截图来，下版按截图调色。
- **分词是照真.go 样例验的**：关键字只认整词，`package1` 里的 package、`formatted` 里的 format、`go1` 里的 go、`mapping` 里的 map、`range1` 里的 range 都不染；字符串 `"it\"s"` 里的 `\"` 是转义、不提前断，字符串里的 func、`//` 都不当真；双引号字符串不能跨行——没闭合只染到行尾，下一行代码重新着色，和 Rust 不一样；反引号 raw 字符串整段一个绿 span，可以跨行，里面 `"` 和 `\n` 都不当真；结构体标签 `` `json:"name"` `` 整段绿；字符 `'x'`、`'\n'`、`'\U0001F600}'` 绿，没闭合的单引号不染、不吞行；`//` 注释里的关键字和引号不当真，`//go:generate` 指令注释也是灰；`/* */` 块注释不嵌套——`/* a /* b */` 到第一个 `*/` 就结束，后面的代码重新着色，和 Rust 不一样，没闭合跑到文件尾。
- **数字这版不染**：`var a = 42` 里的 42、`1_000`、`0xFF`、`0b101`、`1.5`、`1e10` 都是黑字。等 MT 截图再定数字染不染。
- **几个写明的局限**：类型名也染蓝绿（string、int、bool、error 这些，照 SQL 类型名同款路子）——变量名正好撞上类型名时会一起染上色，漏染只是黑字、错染才是真错，这个取舍和 Python 内建函数一样；内建函数也染蓝绿（len、make、append 这些）——自己写的同名函数会一起染上色，同款取舍；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.go 文件（比如本仓库 hidden/ci-0.1.133/test-highlight.go）：func、package、import、var、const、type、struct、interface、if、for、range、return、defer、go、chan、map 蓝绿，string、int、bool、error 蓝绿，len、make、append 蓝绿，字符串绿，反引号 raw 字符串绿（结构体标签整段绿），字符绿，`//` 与 `/* */` 注释灰（块注释不嵌套），数字黑字。
- 点右上角 ⋮ → 语法：二十一行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 Go），选「Go」点确定：func 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.go 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个.kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个.java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个.js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个.ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。
- 打开一个.cpp：颜色照旧（#include 蓝绿、<stdio.h> 绿、int、return 蓝绿，字符串绿，注释灰）。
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
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 941 例全过（v0.1.132 的 931 例＋新加 Go 的 10 例）。
- 新旧 dex 逐字节对表：字符串 19592→19626（+34：新增 36 条、去掉 2 条——新增是 `.go`、`: 0.1.133`、`GO`、`GO_WORDS`、30 条 Go 关键字／类型名／内建函数词、`highlightIni`（R8 内联轮换）、新 R8 指纹串；去掉是 `: 0.1.132` 和旧 R8 指纹串），类型 4028 不变，方法原型 4560 不变，字段 12523→12525（+2：GO 枚举成员＋GO_WORDS 表），方法 16661→16662（+1：highlightIni 在 R8 内联轮换里留下来了），类 3331 不变；dexdump 268852→268872 行（+20）。
- 打回包（Repack133）REPACK90_OK 4,043,608 B＋REPACK90_DATA_OK 4,465 B，apksigner＋aapt2 全过。

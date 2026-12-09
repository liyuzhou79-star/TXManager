# TX管理器 v0.1.135

## 改了什么

- **打开.swift 文件有 Swift 语法高亮了**：func、var、let、class、struct、enum、protocol、extension、actor、if、guard、switch、return、import、defer、throw、try、catch、async、await 这些关键字蓝绿（Swift 的关键字分大小写，`Func`、`Let` 不染），`@available`、`@IBAction` 这些 `@属性` 和 `#if`、`#endif`、`#available` 这些 `#指令` 蓝绿，字符串 `"hi"` 绿，插值 `"Hello, \(name)!"` 整段绿，多行字符串 `"""..."""` 整段绿，`//` 行注释和 `/* */` 块注释灰，可选类型 `String?`、强制解包 `value!` 里的 `?`／`!` 是黑字、不打断分词。
- **⋮ 菜单「语法」里多了一行 Swift**：现在二十三行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／纯文本。一个.txt 里贴了一段 Swift，手动选「Swift」就能着色看一眼；一个.swift 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.swift 也能看**：.swift 打开就有颜色；大写 `.SWIFT` 也认；`.swift.bak` 还是纯文本，不会误认。

## 老实话

- **Swift 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Swift 在 MT 里关键字／字符串／注释／可选类型到底是什么颜色，我手头没有截图——这版分词是照 Swift 语法、拿真.swift 样例（swift 6.1.2 真编译，swiftc -typecheck 0 错误）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.swift 的截图来，下版按截图调色。
- **分词是照真.swift 样例验的**：关键字只认整词，`functional` 里的 func、`variable` 里的 var、`classify` 里的 class、`guardian` 里的 guard 都不染；关键字分大小写，`Func`、`Let`、`FUNC` 都不染；字符串 `"it\"s"` 里的 `\"` 是转义、不提前断，字符串里的 func、`//` 都不当真；单行字符串不能跨行——没闭合只染到行尾，下一行代码重新着色（和 PHP 不一样，和 Go 一个路子）；插值 `\(name)`、`\(a + b)`、`\(foo(bar))` 整段留在绿 span 里不拆，插值里的括号数对了才算完，插值里嵌套字符串 `"a(b"` 里的括号不当真；多行字符串 `"""..."""` 整段一个绿 span，可以跨行，里面的插值同样整段绿，没闭合跑到文件尾；`//` 注释里的关键字和引号不当真；`/* */` 块注释会嵌套——`/* a /* b */ c */` 到第二个 `*/` 才结束，嵌套层数数对了才算完，和 Rust 一样，和 Java／Go／PHP 不一样，没闭合跑到文件尾；`@available`、`@IBAction` 的 `@` 连着名字整个一档蓝绿；`#if`、`#endif`、`#available`、`#selector` 的 `#` 连着名字整个一档蓝绿；`#` 后面不是字母时不当指令。
- **数字和类型名这版不染**：`let a = 42` 里的 42、`1_000`、`0xFF`、`1.5`、`1e10` 都是黑字；`String`、`Int`、`Bool`、`Array` 这些大写类型名也是黑字。等 MT 截图再定染不染。
- **几个写明的局限**：扩展定界符 raw 字符串 `#"…"#` 这版不单独处理、按普通字符串走（C++ 原始字符串同款先例）：串里没有内层引号时 span 是对的，串里有内层引号会提前断开；Swift 没有字符字面量，`'x'` 不是合法写法，`'` 只当标点跳过；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.swift 文件（比如本仓库 hidden/ci-0.1.135/test-highlight.swift）：func、var、let、class、struct、enum、if、guard、switch、return 蓝绿，字符串绿（插值整段绿、多行字符串整段绿），`//` 与 `/* */` 注释灰（块注释会嵌套），`@属性` 与 `#指令` 蓝绿，`?`／`!` 黑字，数字黑字。
- 点右上角 ⋮ → 语法：二十三行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 Swift），选「Swift」点确定：func 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.swift 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 打开一个.go：颜色照旧（func、package、import、var、const、type、struct、interface、if、for、range、return、defer、go、chan、map 蓝绿，string、int、bool、error 蓝绿，len、make、append 蓝绿，字符串绿，反引号 raw 字符串绿，字符绿，`//` 与 `/* */` 注释灰，数字黑字）。
- 打开一个.php：颜色照旧（`<?php` 蓝绿，echo、function、class、if、foreach、return 蓝绿，`$变量` 蓝绿，字符串绿，Heredoc 整段绿，`//`、`#` 与 `/* */` 注释灰，数字黑字，标签外面 HTML 黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 961 例全过（v0.1.134 的 951 例＋新加 Swift 的 10 例）。
- 新旧 dex 逐字节对表：字符串 19646→19678（+32：新增 34 条、去掉 2 条——新增是 `"""`、`.swift`、`: 0.1.135`、`SWIFT`、`SWIFT_KEYWORDS`、24 条 Swift 关键字词（actor、associatedtype、convenience、deinit、didSet、dynamic、extension、fileprivate、guard、indirect、inout、mutating、nonisolated、nonmutating、optional、precedencegroup、protocol、required、rethrows、some、subscript、unowned、weak、willSet——别的语言里没有这些词）、`isSwiftIdentifierChar`、`scanSwiftInterpolation`、`highlightDiff`、`highlightSql`（R8 内联轮换）、新 R8 指纹串；去掉是 `: 0.1.134`、旧 R8 指纹串），类型 4028 不变，方法原型 4561→4560（−1：R8 内联轮换），字段 12527→12529（+2：SWIFT 枚举成员＋SWIFT_KEYWORDS 表），方法 16665→16668（+3：highlightSwift 等新函数在 R8 内联轮换里留下来了），类 3331 不变；dexdump 268904→268939 行（+35）。
- 打回包（Repack135）全过：打回包 4,043,777 B、apksigner v2 真、1 个签名者、datatest 数据增删查全对、打回包 dexdump 268939 行与新包完全一致；apksigner＋aapt2 全过。

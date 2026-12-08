# TX管理器 v0.1.123

## 改了什么

- **打开 .html／.htm 文件有 HTML 语法高亮了**：标签和属性名蓝绿，属性值字符串绿，注释灰，文本内容黑字。`<div id="main" class=box>` 里 `<div`、`id`、`class` 蓝绿，`"main"` 和不带引号的 `box` 都绿，`<!-- 注释 -->` 灰，标签中间的文字留黑字。
- **⋮ 菜单「语法」里多了一行 HTML**：现在十一行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／纯文本。一个 .txt 里写了 HTML，手动选「HTML」就能着色看一眼；一个 .html 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。

## 老实话

- **HTML 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，HTML 在 MT 里标签／属性／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 HTML 语法实打实做的，颜色先沿用 Python 那套（标签和属性名蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .html 的截图来，下版按截图调色。
- **`<script>`／`<style>` 里面的东西这版只当文本**：`<script>` 里是 JS、`<style>` 里是 CSS，里面的 `<`、引号、关键字样子的词一个都不染，直到 `</script>`／`</style>` 出现；闭合标签本身照常染蓝绿。没写闭合标签就一直黑到文件尾。
- **属性值可以不带引号**：`<div id=main>`、`<input type=text disabled>` 都是合法写法，没引号的值从 `=` 后面开始、到空白或 `>` 为止，整个染绿；`disabled` 这种只有名、没有值的布尔属性只染名。`<br>`／`<img>` 这些没有闭合标签，写完就是写完了，不用等 `</br>`。
- **这版不染的三样**：`<textarea>`／`<title>` 里面的 `<` 还会被当成标签染；Vue 的 `@click`、Angular 的 `[bind]`／`*ngIf` 这种框架味的属性名还留黑字；数字还是不单独着色。等 MT 的 .html 截图再定要不要按 MT 的样子做。
- **属性值里 `&quot;`、`&amp;` 这些转义实体不会提前结束字符串**，整个属性值含实体一个绿；`\"` 里的 `"` 照样结束字符串——HTML 没有反斜杠转义，和 XML 一样；`<!--` 没闭合会一直灰到文件尾；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个 .html 文件：标签和属性名蓝绿，属性值字符串绿，注释灰，文本内容黑字；`<br>`／`<img>` 后面不用闭合标签；`<script>` 里面的 JS 一片黑字，`</script>` 照常蓝绿。
- 点右上角 ⋮ → 语法：十一行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／纯文本，当前选中的是「自动」。
- 打开一个 .txt（里面写几行 HTML），选「HTML」点确定：标签蓝绿、属性值绿；保存后文件内容还是原文。
- 一个 .html 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个 .kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个 .java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个 .js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个 .ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。
- 打开一个 .cpp：颜色照旧（#include 蓝绿、<stdio.h> 绿、int、return 蓝绿，字符串绿，注释灰）。
- 打开一个 .json：颜色照旧（键和值字符串绿、true／false／null 蓝绿，数字黑字）。
- 打开一个 .xml：颜色照旧（标签和属性名蓝绿、属性值绿、注释灰、文本黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 825 例全过（v0.1.122 的 814 例＋新加 11 例 HTML）。
- 新旧 dex 逐字节对表：strings 19310→19319（进来的只有 `.htm`／`.html`／`HTML`／`equalsIgnoreCase`／`highlightKotlin`／`scanHtmlRawText`／`scanXmlComment`／`scanXmlMarkup`／`scanXmlString`／`script`／新版本串／新 R8 标记，出去的只有旧版本串／`buildHighlightedText`／旧 R8 标记；`highlightHtml` 和 `scanHtmlUnquotedValue` 这两个分词函数名不在池里——被 R8 内联进唯一调用方了，和 highlightJson／highlightXml 同款）、types 4028→4028、protos 4550→4550、fields 12508→12509（HTML 枚举成员）、methods 16623→16628（`scanHtmlRawText` 新函数＋`scanXmlComment`／`scanXmlMarkup`／`scanXmlString` 三个 XML 扫描器现在也被 HTML 调、R8 不再内联＋`highlightKotlin` 这回留下来了＋`String.equalsIgnoreCase` 新引用，出去的是 `buildHighlightedText` 这回被 R8 内联掉了）、classes 3331→3331；dexdump 268339→268391 行。
- 打回包（Repack123）：主包 4,009,986 B、数据包 4,465 B，apksigner v2 真、aapt2 数据值在、删掉的两个没了；打回包 dexdump 268391 行、order 数和新包一致。

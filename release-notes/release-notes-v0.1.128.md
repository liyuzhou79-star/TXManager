# TX管理器 v0.1.128

## 改了什么

- **打开 .ini／.properties 文件有 INI 语法高亮了**：节和键蓝绿，值里的引号字符串绿，行首 `;`／`#`／`!` 注释灰，整值 true／false 蓝绿，数字黑字。`[server]` 整段蓝绿，`port = 8080` 里 `port` 蓝绿、`8080` 黑字；`name = "TX"` 里 `"TX"` 绿；`; 注释`、`# 注释` 灰；`enabled = true` 里 `true` 蓝绿。
- **⋮ 菜单「语法」里多了一行 INI**：现在十六行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／纯文本。一个 .txt 里写了 INI 配置，手动选「INI」就能着色看一眼；一个 .ini 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **配置文件四种格式齐了**：JSON、YAML、TOML、INI——`.json`、`.yaml`／`.yml`、`.toml`、`.ini`／`.properties` 打开都有着色；前面一版一版做的 Python／Kotlin／Java／JavaScript／TypeScript／C／C++／XML／HTML／CSS／Shell 都还在。

## 老实话

- **INI 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，INI 在 MT 里节／键／字符串／注释／true／false 到底是什么颜色，我手头没有截图——这版分词是照 INI 语法实打实做的，颜色先沿用 Python 那套（节和键蓝绿、字符串绿、注释灰、true／false 蓝绿）。觉得不对味就发一张 MT 打开 .ini 的截图来，下版按截图调色。
- **注释只认行首**：行首（缩进之后也算）的 `;`、`#`、`!` 是注释，整行灰——`;`／`#` 是 INI 的，`!` 是 .properties 的，单一一档取并集。值后面的 `;`／`#` 不是注释，是值的一部分（拿真解析器验过，默认设置下 `key = v ; trailing` 的值就是 `v ; trailing` 整段），留黑字，不染灰；字符串里的 `#`（`"a#b"`）也不是注释。
- **续行是真的有**：比键行缩进更深的行就是上一条值的续行，里面的引号字符串照常染绿，不认键、不认表头；缩进相同就不算续行，是新键；续行里带 `=` 也照样吞进去；空行、注释行都不断续行。反斜杠续行才是真的没有——`k = first \` 的反斜杠就是值里的一个普通字符。
- **键就是第一个 `=` 或 `:` 前面那段**：`key=value` 没空格也认，值里第一个 `=` 之后的东西全是值（`k = a=b` 的值是 `a=b`），键里可以有空格（`my key = v` 的键就是 `my key`）；没有分隔符的裸行没有键，不染；空键（`=v`）非法，不染。
- **表头从 `[` 到行里最后一个 `]` 整段蓝绿**：`[section]`、`[[x]]`、`[ a.b ]` 都是整段；值里的 `[1, 2]` 不是表头，不染；没闭合的 `[abc` 不是表头，不染；表头后面跟的东西（`[s] junk`）解析器直接忽略，留黑字。
- **true／false 只染整值是它俩的**：`enabled = true` 染，`description = this is true` 不染（值是自由文本，半句里的 true 不是布尔值）；`True`／`TRUE` 也染（拿真解析器验过，configparser 的 getboolean 大小写不敏感——和 TOML 不一样，TOML 里 `True` 根本不合法）；`true` 后面跟了续行也不染，值已经不是单单一个 true 了；`yes`／`no`／`on`／`off` 这版先不染。
- **值里的字符串**：`"…"` 在值里任何位置都染绿，没闭合只到行尾；`'…'` 只在值开头认（避开 `don't` 这种词中撇号）；没有转义处理，`\"` 里的引号照样是收尾引号。
- **数字这版不染**：`port = 8080` 里 `8080` 是黑字。等 MT 截图再定数字染不染。
- **两个写明的局限**：`.properties` 的纯空白分隔（`key value`）这版不认；反斜杠续行这版不做。光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个 .ini 文件：节和键蓝绿，值里的引号字符串绿，行首 `;`／`#` 注释灰，整值 true／false 蓝绿，数字黑字；续行里一片值色、键不乱染。
- 点右上角 ⋮ → 语法：十六行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／纯文本，当前选中的是「自动」。
- 打开一个 .txt（里面写几行 INI），选「INI」点确定：节蓝绿、键蓝绿、字符串绿；保存后文件内容还是原文。
- 一个 .ini 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个 .kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个 .java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个 .js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个 .ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。
- 打开一个 .cpp：颜色照旧（#include 蓝绿、<stdio.h> 绿、int、return 蓝绿，字符串绿，注释灰）。
- 打开一个 .json：颜色照旧（键和值字符串绿、true／false／null 蓝绿，数字黑字）。
- 打开一个 .xml：颜色照旧（标签和属性名蓝绿、属性值绿、注释灰、文本黑字）。
- 打开一个 .html：颜色照旧（标签和属性名蓝绿、属性值绿、注释灰、文本黑字，`<script>` 里面一片黑字）。
- 打开一个 .css：颜色照旧（选择器和属性名蓝绿、属性值里的字符串绿、注释灰，数字和颜色词黑字）。
- 打开一个 .yaml：颜色照旧（键蓝绿、值里的引号字符串绿、`#` 注释灰、true／false／null 蓝绿，数字和普通标量值黑字）。
- 打开一个 .sh：颜色照旧（命令和关键字蓝绿，字符串绿，`#` 注释灰，变量绿整段，数字和参数黑字）。
- 打开一个 .toml：颜色照旧（表头和键蓝绿，字符串绿，`#` 注释灰，true／false 蓝绿，日期时间和数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 882 例全过（v0.1.127 的 872 例＋新加 10 例 INI）。
- 新旧 dex 逐字节对表：strings 19361→19366（进来的只有 `.ini`／`.properties`／`: 0.1.128`／`INI`／`highlightJavaScript`／`highlightShell`／`highlightTypeScript`／`scanIniValueStrings`／新 R8 标记；出去的只有旧版本串 `: 0.1.127`／`highlightCss`／`highlightYaml`／旧 R8 标记）、types 4028→4028、protos 4556→4557（新一支是 `(Ljava/lang/String;IILjava/util/ArrayList;)V`——scanIniValueStrings 的签名）、fields 12514→12515（INI 枚举成员）、methods 16647→16649（`highlightJavaScript`／`highlightShell`／`highlightTypeScript` 这回没被 R8 内联掉，`highlightCss`／`highlightYaml` 这回被内联掉了，再加 scanIniValueStrings 一个新方法，一进四出二净 +2；`highlightIni`／`iniHasContinuationAhead` 名字不在池里，被 R8 内联进唯一调用方）、classes 3331→3331；dexdump 268651→268679 行。
- 打回包（Repack128）：主包 4,026,792 B、数据包 4,465 B，apksigner v2 真、aapt2 数据值在、删掉的两个没了；打回包 dexdump 268679 行、order 数和新包一致。

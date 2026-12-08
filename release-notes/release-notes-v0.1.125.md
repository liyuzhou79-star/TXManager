# TX管理器 v0.1.125

## 改了什么

- **打开 .yaml／.yml 文件有 YAML 语法高亮了**：键蓝绿，值里的引号字符串绿，`#` 注释灰，true／false／null 蓝绿，数字和普通标量值黑字。`name: "app"` 里 `name` 蓝绿，`"app"` 绿；`enabled: true` 里 `enabled` 和 `true` 都蓝绿；`version: 1` 里 `version` 蓝绿、`1` 黑字；`# 注释` 灰。
- **⋮ 菜单「语法」里多了一行 YAML**：现在十三行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／纯文本。一个 .txt 里写了 YAML，手动选「YAML」就能着色看一眼；一个 .yaml 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **配置文件最常见的语言也齐了**：YAML 是写配置用的，键值对、列表、注释都是它；前面一版一版做的 Python／Kotlin／Java／JavaScript／TypeScript／C／C++／JSON／XML／HTML／CSS 都还在。

## 老实话

- **YAML 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，YAML 在 MT 里键／字符串／注释／true／false／null 到底是什么颜色，我手头没有截图——这版分词是照 YAML 语法实打实做的，颜色先沿用 Python 那套（键蓝绿、字符串绿、注释灰、true／false／null 蓝绿）。觉得不对味就发一张 MT 打开 .yaml 的截图来，下版按截图调色。
- **键是行首的普通标量加冒号**：`my key: v` 整个算一个键；`key:` 后面什么都没有也是键；`"name": v` 这种带引号的键照样蓝绿；`- name: x` 列表项里的键也蓝绿；缩进几格的嵌套键一样染。
- **`#` 只有行首或前面是空白时才算注释**：`a#b: 1` 里的 `#` 是键的一部分，不染；字符串里的 `#`（`"a#b"`）不是注释；`|` 块标量内容行里的 `#` 是原文，不染。拿真解析器验过，`a#b` 读出来就是一个键。
- **值里的引号字符串才绿**：双引号认反斜杠转义，单引号认 `''` 双写转义（`'it''s'` 整个一个绿 span）；没闭合跑到行尾。`name: John` 这种没引号的普通标量值留黑字；`key: say "hi"` 里引号前面已经有个词，整段就是一个普通标量，不单独染。
- **true／false／null 只有值就那一个词时才染**：`key: true false` 整个是一个普通标量（拿真解析器验过，读出来就是 `'true false'`），不染；大小写不分，`True`／`FALSE`／`Null` 也染。
- **`|`／`>` 块标量里的内容一片黑字**：`key: |` 后面缩进比键深的几行、或空行，都是原文——里面的 `key: value` 样子不染成键、`#` 不染成注释；直到某一行缩进退回来，下一行恢复正常。`|-`、`|+2` 这种带指示符的也一样。
- **流式集合也染**：`{name: "x", enabled: true}` 里键蓝绿、字符串绿、true 蓝绿；`[1, "a", false]` 里字符串绿、false 蓝绿；流式集合可以跨行写。`{a:1}` 读出来是整个一个标量 `a:1`，不是键 `a`（拿真解析器验过），不染；`[http://x]` 里 `http` 后面的 `:` 也不是键分隔，不染。
- **锚点／别名／标签不染**：`&a`、`*a`、`!tag`、`!!str` 留黑字，但它们后面的值照常染（`a: &x "hello"` 里 `"hello"` 照样绿）；`---`／`...` 文档标记留黑字；`yes`／`no`／`on`／`off`／`~` 这版不染，等截图再定；多行引号字符串这版只染到行尾，续行按新行分词；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个 .yaml 文件：键蓝绿，值里的引号字符串绿，`#` 注释灰，true／false／null 蓝绿，数字和普通标量值黑字；`|` 块标量里一片黑字，块标量结束后的键恢复蓝绿。
- 点右上角 ⋮ → 语法：十三行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／纯文本，当前选中的是「自动」。
- 打开一个 .txt（里面写几行 YAML），选「YAML」点确定：键蓝绿、值里的字符串绿；保存后文件内容还是原文。
- 一个 .yaml 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 847 例全过（v0.1.124 的 836 例＋新加 11 例 YAML）。
- 新旧 dex 逐字节对表：strings 19330→19342（进来的只有 `---`／`.yaml`／`.yml`／`: 0.1.125`／`YAML`／`highlightCPlusPlus`／`isYamlLiteral`／`scanYamlFlow`／`scanYamlQuoted`／`scanYamlValue`／`spansForLanguage`／`yamlCommentAt`／`ILIIIL`／`LLIIIIL`（R8 混淆名，同类旧池里已有 `ILIIL`）／新 R8 标记；出去的只有旧版本串 `: 0.1.124`／`buildHighlightedText`／旧 R8 标记）、types 4028→4028、protos 4552→4554（`scanYamlFlow`、`scanYamlValue`、`spansForLanguage` 各一支新签名；出去的是 `buildHighlightedText` 那支）、fields 12510→12511（YAML 枚举成员）、methods 16635→16641（5 个 YAML 新函数 `isYamlLiteral`／`scanYamlFlow`／`scanYamlQuoted`／`scanYamlValue`／`yamlCommentAt` 留下来了＋`highlightCPlusPlus`／`spansForLanguage` 这回没被 R8 内联掉；`buildHighlightedText` 这回被 R8 内联掉了；`highlightYaml`／`scanYamlLine`／`scanYamlBareScalar` 名字不在池里，被 R8 内联进唯一调用方）、classes 3331→3331；dexdump 268479→268555 行。
- 打回包（Repack125）：主包 4,026,542 B、数据包 4,465 B，apksigner v2 真、aapt2 数据值在、删掉的两个没了；打回包 dexdump 268555 行、order 数和新包一致。

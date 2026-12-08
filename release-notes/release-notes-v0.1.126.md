# TX管理器 v0.1.126

## 改了什么

- **打开 .sh 文件有 Shell 语法高亮了**：命令和关键字蓝绿，字符串绿，`#` 注释灰，变量绿整段，数字和参数黑字。`echo "hi"` 里 `echo` 蓝绿，`"hi"` 绿；`# 注释` 灰；`if [ -f x ]; then` 里 `if`、`[`、`then` 都蓝绿；`$HOME`、`${HOME}`、`$(ls)`、`$((1+2))` 整个绿；`cat <<EOF` 后面 heredoc 的内容行一片黑字。
- **⋮ 菜单「语法」里多了一行 Shell**：现在十四行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／纯文本。一个 .txt 里写了 Shell 脚本，手动选「Shell」就能着色看一眼；一个 .sh 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **脚本语言也齐了**：Shell 是写脚本用的，命令、变量、注释、heredoc 都是它；前面一版一版做的 Python／Kotlin／Java／JavaScript／TypeScript／C／C++／JSON／XML／HTML／CSS／YAML 都还在。

## 老实话

- **Shell 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Shell 在 MT 里命令／关键字／字符串／注释／变量到底是什么颜色，我手头没有截图——这版分词是照 Shell 语法实打实做的，颜色先沿用 Python 那套（命令和关键字蓝绿、字符串绿、注释灰、变量绿）。觉得不对味就发一张 MT 打开 .sh 的截图来，下版按截图调色。
- **命令是命令位置上的第一个词**：行首、`;`、`&&`、`||`、`|`、`(`、`)`、`;;` 之后，或 then／do／else／elif 之后，第一个词就是命令，蓝绿；后面的参数（`-la`、`/tmp`、普通词）黑字。`ls`、`grep` 这些外部命令和 `echo`、`cd` 这些内建长得一样，不分开，都染。
- **变量整个染绿**：`$HOME`、`$1`、`$@`、`$#`、`$?`、`$$`、`$!`、`$*`、`$-`、`$0`、`$(...)`、`$((...))`、反引号 `` `...` ``，整个一个绿 span，括号和反引号本身也绿，不拆；`${HOME:-/tmp}` 里面的默认值也不单独拆。单引号里的 `$` 不是变量（单引号里是原文），不单独染；`$#` 是变量（位置参数个数），不是注释。
- **`#` 只有在词开头才算注释**：行首、或前面是空白／`;`／`|`／`&`／`(` 时，`#` 到行尾都是灰；`a#b` 里的 `#` 是词的一部分，不染；字符串里的 `#`（`"a#b"`）不是注释；`$#` 是变量。
- **关键字整词才染**：if／then／else／elif／fi／for／while／until／do／done／case／esac／function／select／time／coproc 整词才蓝绿；`in` 只有跟在 `for <词>`／`case <词>` 后面才染（`grep in file` 里的 `in` 是参数，黑字）；`[[`／`]]` 蓝绿，里面词黑字；`FOO=bar` 这种赋值黑字，后面那个词还是命令。
- **heredoc 内容行一片黑字**：`cat <<EOF` 后面几行、直到单独一行 `EOF`，都是原文，一个 span 都不染；`<<-` 的定界词行前面带制表符也认；`<<<` 不是 heredoc，不触发。
- **`$(...)` 里面的命令这版不二次分词**：整段绿；`((i++))` 算术整段绿；行尾 `\` 续行后下一行还是参数；`foo()` 这种函数定义里的名字不染；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个 .sh 文件：命令和关键字蓝绿，字符串绿，`#` 注释灰，变量绿整段，数字和参数黑字；heredoc 里一片黑字，定界词行之后恢复正常。
- 点右上角 ⋮ → 语法：十四行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／纯文本，当前选中的是「自动」。
- 打开一个 .txt（里面写几行 Shell），选「Shell」点确定：命令蓝绿、字符串绿、变量绿；保存后文件内容还是原文。
- 一个 .sh 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 863 例全过（v0.1.125 的 847 例＋新加 16 例 Shell）。
- 新旧 dex 逐字节对表：strings 19342→19359（进来的只有 `.sh`／`: 0.1.126`／`SHELL`／`SHELL_KEYWORDS`／`[[`／`]]`／`coproc`／`esac`／`fi`／`select`／`highlightCss`／`highlightJavaScript`／`highlightTypeScript`／`highlightXml`／`isShellWordChar`／`removeAt(...)`／`scanShellBalanced`／`ILIICCL`（R8 混淆名，同类旧池里已有 `ILIIL`／`ILIIIL`）／新 R8 标记；出去的只有旧版本串 `: 0.1.125`／旧 R8 标记）、types 4028→4028、protos 4554→4555（新一支是 `scanShellBalanced` 的签名 `(String, I, I, C, C, ArrayList)→I`；`isShellWordChar` 的 `(C)→Z` 池里已有）、fields 12511→12513（SHELL 枚举成员＋`SHELL_KEYWORDS` 静态字段）、methods 16641→16647（`isShellWordChar`／`scanShellBalanced` 留下来了＋`highlightCss`／`highlightJavaScript`／`highlightTypeScript`／`highlightXml` 这回没被 R8 内联掉；`highlightShell`／`scanShellQuoted`／`scanShellVariable`／`scanShellBackquote`／`skipShellQuoted`／`isShellAssignment` 名字不在池里，被 R8 内联进唯一调用方）、classes 3331→3331；dexdump 268555→268635 行。`removeAt(...)` 是 Kotlin 编译器给 `heredocQueue.removeAt(0)` 生成的 checkNotNullExpressionValue 标签串（`highlightShell` 被内联进 `spansForLanguage` 后落在那里面，dexdump 已对上）。
- 打回包（Repack126）：主包 4,026,627 B、数据包 4,465 B，apksigner v2 真、aapt2 数据值在、删掉的两个没了；打回包 dexdump 268635 行、order 数和新包一致。

# TX管理器 v0.1.122

## 改了什么

- **打开 .xml 文件有 XML 语法高亮了**：标签和属性名蓝绿，属性值字符串绿，注释灰，文本内容黑字。`<LinearLayout android:layout_width="match_parent">` 里 `<LinearLayout` 和 `android:layout_width` 蓝绿，`"match_parent"` 绿，`<!-- 注释 -->` 灰，标签中间的文字留黑字。
- **⋮ 菜单「语法」里多了一行 XML**：现在十行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／纯文本。一个 .txt 里写了 XML，手动选「XML」就能着色看一眼；一个 .xml 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。

## 老实话

- **XML 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，XML 在 MT 里标签／属性／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 XML 语法实打实做的，颜色先沿用 Python 那套（标签和属性名蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .xml 的截图来，下版按截图调色。
- **AndroidManifest 是二进制 XML，不走这条路**：APK 里的 AndroidManifest.xml 点开还是清单页（包名、权限、组件那套），不变；只有文本查看器里打开的 .xml 文本文件才用得上这版的高亮。
- **`<!--` 没闭合会一直灰到文件尾**：注释没写完、后面全当注释染，这是 XML 注释的老规矩；属性值里 `&quot;`、`&amp;` 这些转义实体不会提前结束字符串，整个属性值含实体一个绿；`\"` 里的 `"` 照样结束字符串——XML 没有反斜杠转义，和 C++ 不一样。
- **数字还是不单独着色**：123 这些数字留黑字；处理指令 `<?xml ...?>` 整段染蓝绿、里面的属性值不单独拆；`<!DOCTYPE ...>` 到第一个 `>` 染蓝绿，带内部子集 `[...]` 的 DOCTYPE 会提前断开，这是已知的小毛病；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个 .xml 文件：标签和属性名蓝绿，属性值字符串绿，注释灰，文本内容黑字。
- 点右上角 ⋮ → 语法：十行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／纯文本，当前选中的是「自动」。
- 打开一个 .txt（里面写几行 XML），选「XML」点确定：标签蓝绿、属性值绿；保存后文件内容还是原文。
- 一个 .xml 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 换一个文件再打开，选择回到自动；退出编辑器重进，选择不留；点取消不改颜色。
- 打开他那份测试.py（5 行）：颜色照旧（第 1 行整行灰；print、int、input 蓝绿；两个字符串绿；光标行淡黄）。
- 打开一个 .kt：颜色照旧（fun、val、class 蓝绿，字符串绿，注释灰）。
- 打开一个 .java：颜色照旧（public、class、void 蓝绿，字符串绿，注释灰）。
- 打开一个 .js：颜色照旧（const、function、return 蓝绿，字符串绿，注释灰）。
- 打开一个 .ts：颜色照旧（interface、type、const 蓝绿，字符串绿，注释灰，@装饰器蓝绿）。
- 打开一个 .cpp：颜色照旧（#include 蓝绿、<stdio.h> 绿、int、return 蓝绿，字符串绿，注释灰）。
- 打开一个 .json：颜色照旧（键和值字符串绿，true／false／null 蓝绿，数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 814 例全过（v0.1.121 的 806 例＋新加 8 例 XML）。
- 新旧 dex 逐字节对表：strings 19304→19310（进来的只有 `XML`／`<![CDATA[`／`isXmlNameStart`／`isXmlNameChar`／`buildHighlightedText`／`isDigit`／新版本串／新 R8 标记，出去的只有旧版本串／旧 R8 标记；`.xml` 池里早有，不是新进来的；`highlightXml` 和 `scanXml*` 这几个分词函数名不在池里——被 R8 内联进唯一调用方了，和 highlightJson 同款）、types 4028→4028、protos 4549→4550（`String.startsWith(String, int)` 那支新引用）、fields 12507→12508（XML 枚举成员）、methods 16618→16623（`isXmlNameStart`／`isXmlNameChar` 两个新 helper 留下来了、`buildHighlightedText` 这回没被 R8 内联掉、`Character.isDigit` 和 `String.startsWith` 两支新引用）、classes 3331→3331；dexdump 268299→268339 行。
- 打回包（Repack122）：主包 4,009,911 B、数据包 4,465 B，apksigner v2 真、aapt2 数据值在、删掉的两个没了；打回包 dexdump 268339 行、order 数和新包一致。

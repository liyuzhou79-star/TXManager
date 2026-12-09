# TX管理器 v0.1.137

## 改了什么

- **打开.lua 文件有 Lua 语法高亮了**：local、function、if、then、else、elseif、end、for、while、do、return、goto、repeat、until、break、and、or、not、in、nil、true、false 这些关键字蓝绿（Lua 的关键字分大小写，`Local`、`Function`、`True` 不染），require、print、pairs、ipairs、tostring、tonumber、type、pcall、xpcall、error、assert、select、next、rawget、rawset、setmetatable、getmetatable、load、dofile 这些内建函数蓝绿，字符串 `"hi"`、`'hi'` 绿，长字符串 `[[...]]`、`[=[...]=]`、`[==[...]==]` 整段绿，`--` 行注释和 `--[[...]]`、`--[==[...]==]` 块注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 Lua**：现在二十五行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／纯文本。一个.txt 里贴了一段 Lua，手动选「Lua」就能着色看一眼；一个.lua 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.lua 也能看**：.lua 打开就有颜色；大写 `.LUA` 也认；`.lua.bak` 还是纯文本，不会误认。

## 老实话

- **Lua 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，Lua 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 Lua 语法、拿真.lua 样例（lua 5.4.6 真解释器，luac -p 0 错误、跑 0 退出）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.lua 的截图来，下版按截图调色。
- **分词是照真.lua 样例验的**：关键字只认整词，`localize` 里的 local、`endif` 里的 end、`format` 里的 for、`endless` 里的 end、`returnValue` 里的 return 都不染；关键字分大小写，`Local`、`Function`、`True` 都不染（当局部变量名用一点问题没有）；短字符串不能跨行——`"multi<换行>line"` 真解释器报 unfinished string，没闭合只染到行尾，下一行重新着色（和 Swift／Go 一样，和 Ruby／PHP 不一样）；字符串里的 local、`--` 都不当真；转义 `\"`、`\'`、`\\`、`\x41`、`\65`、`\u{1F600}`、`\z` 全是合法的，反斜杠跳过下一字符、引号不提前断；长字符串 `[[...]]`、`[=[...]=]`、`[==[...]==]` 整段绿，等号层级必须对上才闭合（`[[a]==]` 真解释器报 unfinished long string，`]==]` 关不了 0 级长串），不嵌套（`[[a [[b]] c]]` 真解释器报 syntax error，第一个 `]]` 就闭合），开头紧跟的换行会被吞掉（`[[\nabc]]` 的值就是 `abc`），长串里的关键字、`--` 都不当真，没闭合跑到文件尾；`--` 行注释到行尾，`--[[...]]`、`--[==[...]==]` 块注释整段灰，等号层级必须对上才闭合（`--[==[` 里面的 `]=]` 关不掉，`]==]` 才关），`---[[` 是行注释不是块注释（后面代码照常跑），注释里的引号、关键字不当真，没闭合跑到文件尾；`1 .. 2`、`"x" .. "y"` 是连接（值是 `12`、`xy`），`...` 只在变长函数里出现，`1..2` 不写空格真解释器报 malformed number；`//` 整除、`~=`、`::label::`＋goto、`:` 方法调用全合法，这版都只当标点、不单独染。
- **数字和类型名这版不染**：`a = 42` 里的 42、`0xFF`、`0x1p-2`（十六进制浮点，= 0.25）、`1.5`、`1e10`、`.5`、`5.` 都是黑字；`0b101`、`1_000` 在 Lua 里根本不存在（真解释器都报 malformed number），分词器不用认它们；`string`、`table`、`math` 这些库名、大写开头的常量名也是黑字。等 MT 截图再定染不染。
- **几个写明的局限**：光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.lua 文件（比如本仓库 hidden/ci-0.1.137/test-highlight.lua）：local、function、if、then、else、elseif、end、for、while、do、return、require 蓝绿，字符串绿（双引号／单引号绿、长字符串整段绿），`--` 与 `--[[...]]` 注释灰，数字黑字。
- 点右上角 ⋮ → 语法：二十五行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 Lua），选「Lua」点确定：local 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.lua 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 打开一个.swift：颜色照旧（func、var、let、class、struct、enum、if、guard、switch、return 蓝绿，`@属性` 与 `#指令` 蓝绿，字符串绿，插值整段绿，多行字符串整段绿，`//` 与 `/* */` 注释灰，`?`／`!` 黑字，数字黑字）。
- 打开一个.rb：颜色照旧（def、class、module、if、else、end、require 蓝绿，字符串绿，`#` 与 `=begin`／`=end` 注释灰，符号 `:sym` 与 `@var`／`@@var`／`$var` 蓝绿，数字黑字）。
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测 985 例全过（v0.1.136 的 973 例＋新加 Lua 的 12 例）。
- 新旧 dex 逐字节对表：字符串 19707 → 19729（+22：新进 25——`.lua`／`: 0.1.137`／`LUA`／`LUA_KEYWORDS`／`LUA_BUILTINS`／local／pairs／ipairs／pcall／xpcall／tonumber／tostring／rawget／rawset／rawequal／rawlen／setmetatable／getmetatable／load／loadfile／dofile／luaLongBracketLevel／luaLongBracketClose／R8 新 map id／本轮 R8 改外联的 highlightGo／highlightTypeScript；出去 3——旧版本号、旧 R8 map id、highlightSql（本轮被 R8 内联）；类型 4028 不变、方法原型 4560 不变、类 3331 不变；字段 12532 → 12535（+3：SyntaxLanguage.LUA、LUA_KEYWORDS、LUA_BUILTINS）；方法 16675 → 16678（+3：新进 4——luaLongBracketLevel／luaLongBracketClose 两个 Lua 助手＋本轮 R8 改外联的 highlightGo／highlightTypeScript；出去 1——highlightSql 被 R8 内联；highlightLua 本身和 scanLuaLongString／scanLuaLongComment／scanLuaShortString／isLuaIdentifierChar 也被 R8 内联了，不占方法数）；dexdump 行数 269035 → 269083（+48）；`)` 基线 165 不动；六目标逐条对上基线：nativeCanvas 105／`(` 42／ModifierNodeElement 57／Invalid icon 1／AnimatorListener 0／ActivityResult 1。
- 打回包（Repack137）全过：dexdump 行数与新包一致；datatest.apk 打回后 apksigner＋aapt2 过，改过的 data 值在、删掉的两个不在。
- 包本身：APK 4,042,323 B，sha256 a2212e9d831e9e5007fa87af9b9f35e1a54c1be31c0abbeb013874fd67c12778，v2 签名（测试签名 CN=TuxunQR Test），zipalign 过，targetSdk 35，versionCode 138。

# TX管理器 v0.1.147

## 改了什么

- **打开.mm 文件，C++ 关键字也染上了**：class、template、namespace、bool、true、false、try、catch、throw、new、delete、this、virtual、typename、friend、mutable、explicit、operator、nullptr、constexpr、using、static_assert、noexcept、decltype、dynamic_cast、static_cast、reinterpret_cast、private、protected、public、alignas、alignof、thread_local、and、or、not、xor、bitand、bitor、compl、not_eq、and_eq、or_eq、xor_eq 这些词，在 .mm 里蓝绿——.mm 是 ObjC++，这些词在里面是真关键字。打开 .m 还是老样子：这些词黑字，因为在 .m 里它们全是普通标识符（`int class = 1` 在 .m 里是合法代码）。
- **@encode(...)／@protocol(...) 括号里的类型名染上了**：@encode(struct Point) 里的 Point、@encode(int (*)(void)) 里的 int 和 void、@encode(NSString *) 里的 NSString、@protocol(Greetable) 里的 Greetable，现在都蓝绿——括号里装的是类型名，不是普通代码。@selector(foo:bar:) 括号里是方法名（foo、bar 还是黑字），@available(iOS 13, *) 括号里是版本号（iOS 还是黑字），@protocol Foo 声明式（没有括号）里的 Foo 还是黑字。
- **其余一律没动**：⋮ 菜单「语法」还是三十三行，没有多一行；中英 strings 一条没加；.c 还是 C 着色，.h 还是 C 着色，.cpp 还是 C/C++ 着色；@interface、id、nil、YES、NO、NSString、self、super、int、return 蓝绿，#import 蓝绿、头文件名绿，@"..." 字符串绿，字符字面量绿，`//` 与 `/* */` 注释灰，数字黑字，都照 v0.1.146。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，ObjC／ObjC++ 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版只补了分词结构（.mm 里 C++ 关键字、@encode／@protocol 括号里的类型名），颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .m／.mm 的截图来，下版按截图调色。
- **分词是照真样例验的**：.mm 里 C++ 关键字每词两面验过（clang 18.1.3 真编译器，-x objective-c++ -fsyntax-only 当变量名编不过、-x objective-c -fsyntax-only 编得过，只有两面都对上的 46 个词才染）；@encode(struct Point)、@encode(const char *)、@encode(int[3])、@encode(int (*)(void))（嵌套括号）、@encode(NSString *)、@protocol(P) 全编得过，@encode(NoSuchType)、@protocol(NoSuch) 编不过——括号里的名字真是类型名。样例是 hidden/ci-0.1.147/test-highlight.mm（.m 原样＋C++ 段＋@encode／@protocol 段），clang -x objective-c++ 通过、0 警告；同一份当 .m 编则在 template 处报错，正好证明 C++ 段是真的 C++。
- **有 5 个词故意不染**：asm 是 GNU 扩展关键字，.m 和 .mm 里当变量名都编不过，不算 C++ 专属——和 C 那张表一样不染；concept、consteval、constinit、requires 是 C++20 才有的关键字，默认标准下在 .mm 里当变量名编得过，是普通标识符——这版不染；和 .cpp 那张表（照抄 C++ 关键字全表，这 4 个词也染）不一致，留待以后按标准版本统一。
- **数字和类型名这版还是不染**：`a = 42` 里的 42、`0xFF`、`010`、`1.5`、`1e10`、`.5`、`5.`、`1L`、`2u`、`0b101` 都是黑字；`NSObject`、`NSCopying`、`NSArray`、`NSDictionary`、`size_t`、`Point`、`FILE`、`printf` 这些类型名和函数名也是黑字（@encode／@protocol 括号里的类型名除外——Point 在 @encode(struct Point) 里染，在别处还是黑字）；方法名 doThing、greet: 这些也是黑字。等 MT 截图再定染不染。

## 真机验什么

- 打开一个.mm 文件（比如本仓库 hidden/ci-0.1.147/test-highlight.mm）：template、class、namespace、bool、true、false、try、catch、throw、new、delete、this、virtual、typename、friend、mutable、explicit、operator、nullptr、constexpr、using、static_assert、noexcept、decltype、dynamic_cast、static_cast、reinterpret_cast、private、protected、public、alignas、alignof、thread_local、and、or、not、xor、bitand、bitor、compl、not_eq、and_eq、or_eq、xor_eq 蓝绿；@encode(struct Point) 里的 Point、@encode(int (*)(void)) 里的 int 和 void、@protocol(Greetable) 里的 Greetable 蓝绿；@selector(foo:bar:) 里的 foo、bar 黑字；@available(iOS 13, *) 里的 iOS 黑字。
- 打开一个.m 文件（比如本仓库 hidden/ci-0.1.146/test-highlight.m）：class、template、namespace、bool、true、false、try、catch、throw 这些词还是黑字；@encode(int) 里的 int 蓝绿，@encode(MyStruct) 里的 MyStruct 蓝绿（这版新染）；@protocol(P) 里的 P 蓝绿。
- 打开一个.c 文件：还是 C 着色（bool、class 这些词不染）。打开一个.h 文件：还是 C 着色。打开一个.cpp 文件：还是 C/C++ 着色。
- 点右上角 ⋮ → 语法：还是三十三行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 ObjC++，比如 `template<class T> class Box {};`），选「Objective-C」点确定：class 不染（按 .m 算，文件名不是 .mm）；同一个 .mm 选「Objective-C」点确定：class 染；一个 .mm 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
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
- 其余行为照旧：中文拼音输入不断、行号不错位、查找、撤销重做、保存、浏览、搜索、排序、收藏、长按菜单、十六进制查看、改 arsc／Manifest、改 dex、重新打包安装照旧能用。

## 包里有什么（实测）

- 单测：全量 1119 例 0 失败（v0.1.146 的 1111 例＋新加 Objective-C 收尾的 8 例；SyntaxLanguageTest 366 例）。
- 新旧 dex 逐字节对表：classes.dex 3,289,672 → 3,290,416 B（+744）；字符串 19868 → 19870（+2：进 4 出 2——进的是 ': 0.1.147'、'OBJECTIVE_C_CPP_KEYWORDS'、'highlightJavaScript' 回表、新 R8 标记，出的是 ': 0.1.146'、旧 R8 标记；46 个 C++ 词全是 CPLUSPLUS 表里已有的串，一个新串没加；highlightObjectiveC／scanObjectiveCTypeParens 被 R8 内联进 spansForLanguage，和 146 的 highlightC 一样）；类型 4028 不变；方法原型 4564 不变；字段 12553 → 12554（+1：OBJECTIVE_C_CPP_KEYWORDS）；方法 16707 → 16708（+1：highlightJavaScript 回表，是 R8 轮次差异，和 146 的 highlightLua 回表同款）；类 3331 不变；dexdump 269,503 → 269,519 行（+16）；toString 按 dexdump 文本数 564，不变；六基线全对上（nativeCanvas 105／`(` 42／ModifierNodeElement 57／Invalid icon 1／AnimatorListener 0／ActivityResult 1），`)` 165 行不变。E2E147 新包 exit=0（ObjC++ 纯逻辑 OK、日志 0 处 FAILED／Exception）。
- 打回包（Repack147）全过：exit=0（三个参数传全），REPACK90_OK 3,809,585 B、REPACK90_DATA_OK 4,465 B，打回包 dexdump 269,519 行、和新包一致；apksigner＋aapt2 验过，删掉的数据值没了、留下的还在。
- 包本身：TXManager-v0.1.147.apk，3,791,583 B，sha256 d88066ea071058c4cedd1f9e7eef1809874ae1ab360ca95d5e3a1e04ca97b92d，证书还是测试钥（SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5）；CI run 48391330520 第一轮绿，job 148615679090。

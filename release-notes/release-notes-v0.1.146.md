# TX管理器 v0.1.146

## 改了什么

- **打开.m／.mm 文件有 Objective-C 语法高亮了**：@interface、@implementation、@end、@protocol、@property、@synthesize、@dynamic、@class、@public、@private、@protected、@optional、@required、@selector、@encode、@synchronized、@try、@catch、@finally、@throw、@autoreleasepool、@import、@available 这些 @ 指令词蓝绿（@ 带着词整段染，裸词不染——`int interface = 1` 是合法代码，interface 本身不染），id、Class、SEL、IBOutlet、IBAction、__strong、__weak、__autoreleasing、__unsafe_unretained、self、super、instancetype、in、out、inout、byref、bycopy、oneway、nil、YES、NO、NSString 这些关键字蓝绿，int、char、void、if、else、for、while、return、struct、typedef、sizeof、static、const、enum、union、extern、volatile、signed、unsigned、long、short、float、double、_Bool、restrict、inline 这些 C 关键字蓝绿（Objective-C 的关键字表就是 C 的表加 ObjC 自己的词），`#import`、`#include`、`#define`、`#ifdef`、`#ifndef`、`#endif`、`#pragma`、`#if`、`#else`、`#elif`、`#undef` 这些预处理指令词蓝绿，头文件名 `<Foundation/Foundation.h>` 和 `@"..."` 字符串绿，字符字面量 `'a'`、`'\n'`、`'ab'` 绿，`//` 与 `/* */` 注释灰，数字黑字。
- **⋮ 菜单「语法」里多了一行 Objective-C**：现在三十三行——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／纯文本。一个.txt 里贴了一段 ObjC，手动选「Objective-C」就能着色看一眼；一个.m 选「纯文本」，颜色立刻全黑；换文件、退出重进，选择照旧回到自动。只改显示的颜色，不改文件本身一个字。
- **打开.m／.mm 也能看**：.m、.mm 打开就有颜色；大写 `.M`、`.MM` 也认；`.m.bak` 还是纯文本，不会误认；`.c`、`.h` 还是纯 C 着色，`.cpp`、`.cc`、`.cxx`、`.hpp` 还是 C/C++ 着色。**注意：.mm 是 ObjC++，class、template、namespace 这些 C++ 关键字这版不染**——已知小毛病，等 MT 截图再说。

## 老实话

- **Objective-C 的颜色是暂定的**：Python 是照他发的 MT 截图配的色，ObjC 在 MT 里关键字／字符串／注释到底是什么颜色，我手头没有截图——这版分词是照 ObjC 语法、拿真.m 样例（clang 18.1.3 真编译器，-x objective-c -fsyntax-only，编过、0 警告）逐条验过的，颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开.m 的截图来，下版按截图调色。
- **分词是照真.m 样例验的**：关键字只认整词，`integer` 里的 int、`identity`／`hide` 里的 id、`nils` 里的 nil、`interfacex` 里的 interface 都不染；关键字分大小写，`Interface`、`ID`、`NIL` 都是普通标识符；C11 关键字一共 44 个（auto、break、case、char、const、continue、default、do、double、else、enum、extern、float、for、goto、if、inline、int、long、register、restrict、return、short、signed、sizeof、static、struct、switch、typedef、union、unsigned、void、volatile、while、_Bool、_Complex、_Imaginary、_Alignas、_Alignof、_Atomic、_Generic、_Noreturn、_Static_assert、_Thread_local，当变量名全编不过）；ObjC 真关键字是 id、Class、SEL（clang 内置类型，不带头文件也认，`int SEL = 1` 报重定义）、IBOutlet、IBAction、__strong、__weak、__autoreleasing、__unsafe_unretained；self、super、instancetype、in、out、inout、byref、bycopy、oneway 是上下文关键字（文件作用域当变量名编得过，只在特定位置才是关键字：self 是方法里的隐含参数，方法内重声明报重定义；super 只是接收者表达式，方法里重声明为局部变量编得过；in 还是 for...in 快速枚举的关键字——照惯例都染）；nil、YES、NO、NSString 要老实说一句：**它们根本不是编译器关键字**——nil／YES／NO 是 objc.h 的宏、NSString 是 Foundation 的类，不带头文件时 `id x = nil` 直接报未声明；但每个真 .m 都 import Foundation，派单点名要染，就染了（和 Python 里 print、int 这些内建名照染一个道理）；BOOL、IMP、Nil、NSObject、NSCopying、nonatomic、strong、weak、copy、readonly、assign、retain、getter、setter、atomic、IBOutletCollection（只有 IBOutlet／IBAction 是关键字，它不是）、interface、implementation、end、protocol、property、synthesize、dynamic、selector、encode、synchronized、autoreleasepool、class、public、private、protected、optional、required、try、catch、throw、bool、true、false 当变量名全编得过，全是普通标识符、不染；@ 指令词一共 23 个（interface、implementation、end、protocol、property、synthesize、dynamic、class、public、private、protected、optional、required、selector、encode、synchronized、try、catch、finally、throw、autoreleasepool、import、available，@ 带着词整段蓝绿）；@"..." 字符串绿，**不能裸跨行**（串里裸换行编不过），反斜杠换行续行合法（`@"abc\<换行>def"` 编得过）；反斜杠转义（`@"a\"b"`、`@"a\\b"`、`@"a\nb"` 全合法）；没闭合跑到行尾；`@"http://x"` 里的 `//`、`@"@interface"` 里的 @ 都不当真；装箱字面量 `@42`、`@3.14`、`@'c'`、`@(1 + 2)`、`@[@"a", @"b"]`、`@{@"k": @"v"}` 全合法（clang 要先有 NSNumber／NSArray／NSDictionary 的类定义才是语义检查），高亮器只跳过 @ 本身、不单独染——@ 后面的数字黑字、`@[...]`／`@{...}` 里面的字符串照旧染绿、`@'c'` 里面的字符字面量照旧染绿、`@(...)` 里面的代码照常着色；消息发送 `[receiver message]`、`[obj method:arg withOther:arg2]`、`[[Foo alloc] init]`、`[super init]` 全合法，方括号只是标点、不单独染；方法定义 `- (void)doThing`／`+ (id)shared` 全合法，-／+ 只是标点；字符字面量 `'a'`、`'\n'`、`'\\'`、`'\''` 绿，多字符 `'ab'` 合法（实现定义）、也染绿，空 `''` 编不过；`//` 行注释灰，到行尾结束；`/* */` 块注释灰，**不嵌套**（`/* /* */ int x = 1; */` 编不过，第一个 `*/` 就关，和 C／C++／Java／Go 一样）；`#import` 后面的 `<...>` 或 `"..."` 头文件名整段绿，`#define` 的值里的字符串照旧染绿、宏名本身不染，`#` 前面可以有空格、指令词和 `#` 之间也可以有空格，`#` 必须是一行里第一个非空白记号（代码后面的 `#import` 编不过），未知指令词 `#foo` 编不过（高亮器不染它，只认表里的词），`#import` 是 ObjC 的写法（clang 认，和 #include 一样能编过），`@import` 是模块指令（本地模块映射验过，`@import Local;` 编得过），`@available` 是版本检查（`@available(iOS 13, *)` 编得过）。
- **数字和类型名这版不染**：`a = 42` 里的 42、`0xFF`、`010`、`1.5`、`1e10`、`.5`、`5.`、`1L`、`2u`、`0b101` 都是黑字（ObjC 里这些数字写法都合法；`1_000` 编不过——ObjC 也没有数字分隔符）；`NSObject`、`NSCopying`、`NSArray`、`NSDictionary`、`size_t`、`Point`、`FILE`、`printf` 这些类型名和函数名也是黑字（NSString 例外，派单点名要染）；方法名 doThing、greet: 这些也是黑字。等 MT 截图再定染不染。
- **几个写明的局限**：.mm 里的 C++ 关键字（class、template、namespace）这版不染；@encode(int) 里面的 int 会染蓝绿（括号里的内容按普通代码扫）；光标行的淡黄还是只盖到有字的宽度，不是整行通栏；行号那两个固有样子也没变（选区跨行盖行号栏、折行后半段前面没行号）。

## 真机验什么

- 打开一个.m 文件（比如本仓库 hidden/ci-0.1.146/test-highlight.m）：@interface、@implementation、@end、@property、@synthesize、@dynamic、@protocol 蓝绿，id、nil、YES、NO、NSString、self、super、int、return 蓝绿，#import 蓝绿、<stdio.h> 绿，@"..." 字符串绿，字符字面量绿，`//` 与 `/* */` 注释灰，数字黑字。
- 打开一个.mm 文件：同样是 Objective-C 着色（class 这些 C++ 词黑字，已知小毛病）。
- 打开一个.c 文件：还是 C 着色（bool、class 这些词不染）。打开一个.h 文件：还是 C 着色。
- 点右上角 ⋮ → 语法：三十三行都在——自动（按扩展名）／Python／Kotlin／Java／JavaScript／TypeScript／C/C++／JSON／XML／HTML／CSS／YAML／Shell／TOML／INI／Markdown／Diff／SQL／Rust／Go／PHP／Swift／Ruby／Lua／C#／Dart／Groovy／Scala／Haskell／Elixir／C／Objective-C／纯文本，当前选中的是「自动」。
- 打开一个.txt（里面贴几行 ObjC），选「Objective-C」点确定：@interface 蓝绿、字符串绿、注释灰；保存后文件内容还是原文。
- 一个.m 选「纯文本」点确定：颜色立刻全黑；再选回「自动」点确定：颜色回来；文件内容一个字没变。
- 一个.m 选「C」点确定：@interface、nil 这些词不染了（C 的表里没有它们）；再选回「Objective-C」：又染了。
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

- 单测：全量 1111 例 0 失败（v0.1.145 的 1094 例＋新加 Objective-C 的 17 例；SyntaxLanguageTest 358 例）。
- 新旧 dex 逐字节对表：classes.dex 3,288,160 → 3,289,672 B（+1,512）；字符串 19841 → 19868（+27：进 29 出 2——进的是 '.m'、'.mm'、': 0.1.146'、'OBJECTIVE_C'、'OBJECTIVE_C_KEYWORDS'、'OBJECTIVE_C_DIRECTIVES'、'OBJECTIVE_C_HEADER_WORDS'、'Class'、'SEL'、'IBOutlet'、'IBAction'、'__strong'、'__weak'、'__autoreleasing'、'__unsafe_unretained'、'NSString'、'YES'、'NO'、'instancetype'、'oneway'、'bycopy'、'byref'、'property'、'synthesize'、'implementation'、'autoreleasepool'、'ILILLL'（新 5 参数 scanCPlusPlusDirective 的原型短码）、'highlightLua' 回表＋新 R8 标记，出的是 ': 0.1.145'＋旧 R8 标记；highlightObjectiveC 被 R8 内联进 spansForLanguage，和 145 的 highlightC 一样；highlightLua 这轮回表，是 R8 轮次差异）；类型 4028 不变；方法原型 4563 → 4564（+1，新 5 参数 scanCPlusPlusDirective 的原型）；字段 12549 → 12553（+4：OBJECTIVE_C、OBJECTIVE_C_KEYWORDS、OBJECTIVE_C_DIRECTIVES、OBJECTIVE_C_HEADER_WORDS）；方法 16706 → 16707（+1：旧 3 参数 scanCPlusPlusDirective 出表、新 5 参数回表、highlightLua 回表，净 +1）；类 3331 不变；dexdump 269,475 → 269,503 行（+28）；toString 按 dexdump 文本数 564，不变；六基线全对上（nativeCanvas 105／`(` 42／ModifierNodeElement 57／Invalid icon 1／AnimatorListener 0／ActivityResult 1），`)` 165 行不变。E2E146 新包 exit=0（ObjC 纯逻辑 OK、5k29 新串 OK、日志 0 处 FAILED／Exception）。
- 打回包（Repack146）全过：exit=0（三个参数传全），REPACK90_OK 3,809,589 B、REPACK90_DATA_OK 4,465 B，打回包 dexdump 269,503 行、和新包一致；apksigner＋aapt2 验过，删掉的数据值没了、留下的还在。
- 包本身：TXManager-v0.1.146.apk，3,791,583 B，sha256 db5c63c9dff6677ad5f40e1c0a7fac75bd30dae47539b57863f4a4ec4a9f3617，证书还是测试钥（SHA-256 5164d4f3b27bbd2cd963a88c4baebdf8b7f500771a3cf64471daa5348376efa5）；CI run 48382956263 第一轮绿，job 148585662131。

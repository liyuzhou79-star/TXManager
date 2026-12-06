# TX管理器 v0.1.44

## 改了什么

- **改签名能用 dex 里没有的类型了**：类型照 Java 样子写就行（`int`、`String`、`com.example.Foo`、`String[]`），保存时先把这个类型加进类型表、全部类型序号重排一遍，引用处（方法、字段、代码里的 new-instance／const-class 这些）都跟着换过去。类型表只增不减，改完类型表还是排好序的；类型表本身没排好序的 dex 改不了签名，输入框下面会红字写清楚。
- **没人用的旧签名自动清掉**：改完签名，要是旧的 proto 再也没人用了（没有方法指它、没有注解里的类型引用指它、代码里也没有 invoke-polymorphic 指它），保存时顺手删掉，proto 表不留死记录；旧签名还有别的方法在用就留着不动。
- **dex 查看页顶栏能手动清理**：点顶栏的清理按钮，把 dex 里所有没人用的签名一次清掉，清完右下角告诉你清掉了几个、没有就说没有。改之前一样先备份，右上角能恢复。
- **还修了开发中测出来的四处真错**：①读 class_def 的父类序号时错读了 +4（那是 access_flags，`PUBLIC SYNTHETIC` 的 0x1001 被当成父类序号，真包上直接炸）；②字段的类型序号漏收了（field 记录是类 @+0、类型 @+2，只收了 +0，改完字段读出来类型是错的）；③删 proto 和插 proto 时，walk 用的头是加／减条数之前读的，条数是旧的——删完多读一条，把紧接着的 field 记录当成 proto 读（`0x20001` 就是 field 的类／类型拼出来的）；④测试用的种死 proto 那个 helper 先插参数表再插 shorty，shorty 的字符串数据会把参数表往后顶，参数位置就 stale 了。现在四处都修了，合成单测和真包三路全过。
- **测试里的两处旧数也顺手改了**：真包宽 code_off 那个检查以前写死了 v0.1.42 dex 的方法号 14508，v0.1.43 的包里这个方法已经是另一个方法了，现在改成动态定位、没有变宽点就跳过（E2E43 早就是这么做的）；还有一处旧测试原来指望旧 proto 留着，现在旧 proto 会自动清掉，期望改成 proto 数不变。

## 老实话

真包验过三路（都是拿 v0.1.43 的包改的）：新类型全路 `(String)->I` 改成 `(Lcom/tuxunmanager/android/NewThing;)I`（新类型＋shorty＋参数表＋proto 全新建）；死 proto 自动清（找了一个只有一个方法用的 proto，改成 `(NewThing,String)->I`，旧 proto 变死后自动清掉，proto 数不变）；手动清（先种一条死 proto 再清掉，清完数回去）。三路改完 dexdump 打开、新签名在正确位置、全部引用处对得上，打回包后 apksigner v2 和 v1 都通过、aapt2 能解析、zipalign -P 16 过、原包一个字没动。v0.1.43 dex 里已经没有会变宽的 code_off 了，变宽那条靠合成单测里的窄化用例 cover（删 proto 时 code_off 从 3 字节缩到 2 字节）。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.44.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

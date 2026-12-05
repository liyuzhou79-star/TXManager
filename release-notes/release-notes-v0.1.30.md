# TX管理器 v0.1.30 — meta-data 也能新建了

上一版把三层 meta-data 的删补上了，增删改查只差「增」这一件。这版把它补上：组件、application、manifest 三层里都能新建一条 meta-data，名字和值自己填，值有字符串、整数、布尔三种。删完 meta-data 的增删改查就全通了。

## 改了什么

- **三层都能新建**：清单页里，application 组的 meta-data 下面、manifest 组的 meta-data 下面、组件详情块里的 meta-data 下面，各有一行蓝字「添加 meta-data」，点进去填名字、选值类型、填值，保存就加上了，新条目出现在那一层的最后一条。
- **三种值**：字符串（随便填）、整数（正负都可以，数字键盘）、布尔（一个开关，拨一下就是 true／false）；名字空着、值没填对，保存按钮是灰的，点不了。
- **删和加用同一本账**：新建的那条也进重新打包的改动清单，打出来的新包里那条就有了；改之前自动备份原文件，右上角「恢复原文件」一键全撤。
- **提示行也改了**：清单页顶上的提示现在写着「application、manifest 和组件里都能新建一条 meta-data，点组件的箭头展开还能给它新建一个 intent-filter」。

## 老实话

拿本 App 自己的包验过：application 层新建一条字符串、manifest 层新建一条整数、FileProvider 新建一条布尔，保存、重读、恢复都对，恢复后字节和原来一模一样。三种值也用 aapt2 现编的测试包验过：整数和布尔的值属性 rawValue 都写 -1（照 aapt2 自己写的样子），布尔 true 写 1（解析器把非零都读成 true，和可调试开关一个写法，解析回来值对得上）。新建完重新打包 apksigner 也验得过，新包里就是新建后的样子。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.30.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

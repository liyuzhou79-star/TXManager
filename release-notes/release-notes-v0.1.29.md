# TX管理器 v0.1.29 — meta-data 也能删了

上一版把 application 层和 manifest 层的 meta-data 改值补上了，但还不能删。这版把它补上：组件、application、manifest 三层里的 meta-data 行，右边都有一个「删除」，点后确认框确认就整条删掉。删完 meta-data 的增删改查就全通了。

## 改了什么

- **三层都能删**：清单页里，application 组的 meta-data、manifest 组的 meta-data、组件详情块里的 meta-data，每行右边都有一个蓝字「删除」，点后弹确认框（「删掉这个 meta-data？」「删了就没了，恢复要靠右上角的恢复原文件」），点了就删掉整条、列表重读、提示「已删除」。
- **同名条删不错**：同一层里同名的 meta-data（比如一个组件下面三条 "androidx.startup"），按清单里的序号删，删的就是点的那一条，剩下的原样不动；application 和 manifest 两层同名也不串层。
- **资源引用的也能删**：值是资源引用（@0x…）的那几行，改值改不了，但删整条没问题——删是把整个元素块剪掉，不看值的类型。
- **删不了的不显示**：文件截断、位置没记全的那几行（解析得到但没看到结束块），右边没有「删除」，只能看不能删。
- **改之前照样备份**：删之前自动备份原文件，右上角「恢复原文件」一键全撤；删掉的那条也进重新打包的改动清单，打出来的新包里那条就没了。

## 老实话

拿本 App 自己的包验过：组件层 4 条、application 层 0 条、manifest 层 0 条，和 aapt2 dump 出来的逐个对上——删了 InitializationProvider 下面三条 "androidx.startup" 里的一条，剩两条，恢复后回来。两层顶层的删是用 aapt2 现编的测试包验的：application 层删一条、manifest 层删一条，保存、重读、恢复都对，删完重新打包 apksigner 也验得过。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.29.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

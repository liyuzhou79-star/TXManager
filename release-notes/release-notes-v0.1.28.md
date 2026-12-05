# TX管理器 v0.1.28 — application 和 manifest 层的 meta-data 也能改了

上一版把 application 层和 manifest 层的 meta-data 显示出来了，但还不能改。这版把它补上：这两组里的值现在点进去就能改，和组件下面的 meta-data 一个路子。

## 改了什么

- **application 层的 meta-data 能改了**：点「application 的 meta-data」组里的一条，字符串值进字符串编辑页，整数／布尔值进数字编辑页，改完保存、重读确认，改之前自动备份，右上角能恢复。
- **manifest 层的 meta-data 能改了**：下面「manifest 的 meta-data」那组也一样，点进去就能改。
- **改不了的还是改不了**：值是资源引用（@0x…）、浮点数、十六进制的那几行点不了，还是纯文字，不占地方。
- **搜到也能改**：搜这两层 meta-data 的名字或值，搜索结果里那行点进去就是编辑页，不用先回清单里找。
- **两层同名也不串**：application 和 manifest 下面要是有同名的 meta-data，改一层只动那一层，另一层原样不动；改动记录里也按层分开记。
- **改完能打回包里**：改过的顶层 meta-data 照样进重新打包的改动清单，打出来的新包用测试签名重新签，装得上。

## 老实话

拿本 App 自己的包验过：application 层 0 条、manifest 层 0 条、组件层还是 4 条，和 aapt2 dump 出来的逐个对上——所以这只包上那两组还是显示「没有 meta-data」，不是没做出来，是本包本来就没有。真包改写是用 aapt2 现编的测试包验的：application 层和 manifest 层各三条（字符串、整数、布尔），全改了一遍，保存、重读、恢复都对，改完重新打包 apksigner 也验得过。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.28.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

# TX管理器 v0.1.23 — meta-data 的值也能改了

上版清单页把每个组件的 meta-data 展开出来，只能看。这版点进去就能改：详情块里的 meta-data 行，值是字符串、整数、布尔的都能点进去改，改完保存、重读验证、改之前自动备份，右上角能一键恢复。

## 改了什么

- **meta-data 字符串值**：点详情块里的一条 meta-data（比如 `androidx.lifecycle.ProcessLifecycleInitializer = androidx.startup`），进编辑页改值。改法和改属性名那套一样：装得下就原地改写，想改多长改多长、太长就重建字符串池；编辑页顶上显示的是这条 meta-data 的名字，不是笼统的「meta-data 值」。
- **meta-data 整数／布尔值**：值是整数的（比如 `42`）进数字编辑页，填个整数就能改，正负都可以；值是布尔的（`true`／`false`）拨一下开关就能改。改写就是原地换 4 个字节，不碰字符串池。
- **改不了的还是改不了**：值是资源引用的（比如 `android.support.FILE_PROVIDER_PATHS = @0x7f0c0000`）、浮点数、十六进制的，那行还是纯文字，点不了——和基本信息里应用名那行一个路子。
- **改动清单**：改完的 meta-data 进重新打包的改动清单，名字就是这条 meta-data 的名字，重新打包安装那套照旧能用；点「恢复原文件」，改过的 meta-data 全都改回去。

## 老实话

拿本 App 自己的包验过：改一条 `androidx.startup`、保存、重读确认值变了、恢复后值回来。本包里没有整数／布尔型的 meta-data，数字那条路是用 aapt2 现编的一个真包验的（里面一条整数 42、一条布尔 true、一条字符串 hello，三种全改了一遍，保存、重读、恢复都对）。改完一条 meta-data 再重新打包，新包 apksigner 验过、里面的值就是改的那个。改 intent-filter 还没做——那是改结构，不是换个值，下一版再说。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名、改 intent-filter／meta-data 的显示、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.23.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

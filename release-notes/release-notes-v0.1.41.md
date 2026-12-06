# TX管理器 v0.1.41 — 重新打包同时打 v1 和 v2 两种签名

之前重新打包只打 v2 签名，Android 7.0 以下的机器只认 v1，打出来的包装不上。这版 v1 和 v2 一起打。

## 改了什么

- **重新打包现在同时打 v1 和 v2**：v1 是 JAR 签名那套（META-INF 里 MANIFEST.MF 清单＋.SF 签名文件＋.RSA 签名块），v2 是原来那套签名块；两次签名用同一把测试钥，装包时新老机器各认各的。
- **v1 是纯 Kotlin 自己写的**：清单里每条都是条目解压后原数据的 SHA-256 摘要，签名块是手写的 PKCS#7（DER 编码），拿 apksigner 自己打的包逐字段对过表——三个文件追加在包最后、顺序是 .SF／.RSA／MANIFEST.MF，全是压缩存放；目录条目不进清单。
- **打包后照旧核对**：除了原来的 v2 摘要、RSA 签名、4 字节对齐、.so 16KB 页对齐，这版多验 v1——清单摘要逐条重算、.SF 的整单摘要和逐节摘要都对、.RSA 里的签名验得过、v1 和 v2 是同一把证书；有一项不对就报「打出来的包不对」，原包不动。
- **确认页多一句话**：签名那行说明改成「v1 和 v2 都签（老机器认 v1、新机器认 v2）」，别的说明、按钮、流程一个没动。

## 老实话

v1 签名是按 apksigner 35.0.0 自己打的包逐字节对出来的，拿真包验过：改一处字符串打回包，`apksigner verify -v --min-sdk-version 21` 里 v1 true、v2 true，META-INF 里三个文件都在且全是压缩存放，zipalign、aapt2 都过，原包一个字没动。顺便说一句：`apksigner verify -v` 不加 `--min-sdk-version 21` 时报 v1 false 是正常的——这个包 minSdk 29，apksigner 认为 7.0 以上用不上 v1、直接跳过不验，它自己打的 v1 也一样。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.41.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

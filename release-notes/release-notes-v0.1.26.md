# TX管理器 v0.1.26 — 整个 intent-filter 也能删掉了

上版给没有 filter 的组件补了新建入口，但删还是只能删 filter 里面的 action／category／data——新建的空 filter 自己删不掉。这版把删补齐：每个 filter 组头旁边多一行「删除这个 intent-filter」。

## 改了什么

- **删掉整个 intent-filter**：清单页组件详情块里，每个 filter 组头旁边多一行蓝字「删除这个 intent-filter」。点一下弹确认框（「删掉这个 intent-filter？」「删了就没了，恢复要靠右上角的恢复原文件」），点了整个 filter 就没了——不管里面有没有 action／category／data。
- **删完照样能恢复**：删之前自动备份原文件，右上角「恢复原文件」一键改回去；删的这条也进重新打包的改动清单，打包时会一起打进新包。
- **只剪掉那一块**：删就是把 filter 从开始块到结束块那一段直接剪掉、文件头总大小跟着改，别的组件、别的 filter 一个字不动；池子里的字符串留着，不影响使用。

## 老实话

拿本 App 自己的包验过：给没有 filter 的 FileProvider 新建一个空 filter、往里面加一条 `android.intent.action.VIEW`，再整个删掉这个 filter，重读确认没了，恢复后文件字节和原来一模一样。删掉 filter 后重新打包，新包 apksigner 验过、aapt2 能解析，dump 出来 filter 数就是少了一个。删 filter 只删清单里的结构，不动 dex、arsc 和别的组件。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.26.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

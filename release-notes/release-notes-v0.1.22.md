# TX管理器 v0.1.22 — 清单里的 intent-filter 和 meta-data 也看得见了

上版清单页只用 intent-filter 认入口 Activity，meta-data 完全不解析。这版把它展开：每个组件下面都能看到它的 intent-filter（action／category／data）和 meta-data（名字＋值）。

## 改了什么

- **intent-filter**：组件行尾多了一个展开箭头（只有真有 intent-filter 或 meta-data 的组件才有，没有的不显示、不占地方）。点开，组件行下面列出它的 intent-filter：一个就写「intent-filter」，多个按顺序写「intent-filter 1」「intent-filter 2」，下面每行一条：`action: android.intent.action.MAIN`、`category: android.intent.category.LAUNCHER`、`data: scheme=https, host=example.com`，长了换行不截断。
- **meta-data**：在 intent-filter 下面，组头一行「meta-data」，每条一行：名字在前、值在后（`android.support.FILE_PROVIDER_PATHS = @0x7f0c0000`）。值是字符串就直接显示，值是资源引用就显示 @0x…（和上版基本信息里应用名那行一个路子，查 arsc 里的真值还是以后）。
- **搜索**：搜 action、category、data、meta-data 的名字或值，也能找到那个组件；同一个组件只出现一次，不重复。
- 只看不改：这版不加编辑入口，组件名点进去还是改组件名那套（v0.1.10），改 intent-filter／meta-data 还没做。

## 老实话

拿本 App 自己的包对过 aapt2：intent-filter 一共 5 个（MainActivity 1 个 MAIN+LAUNCHER；ProfileInstallReceiver 4 个，各 1 个 action）、meta-data 一共 4 条（FileProvider 1 条资源引用、InitializationProvider 3 条字符串值），解析器读出来的数和 aapt2 逐个对上了。本包里没有 data 元素，data 那行的拼法是拿合成的清单验的（scheme／host／mimeType 各一例）。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.22.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

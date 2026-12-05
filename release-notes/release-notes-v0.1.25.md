# TX管理器 v0.1.25 — 没有 intent-filter 的组件也能新建一个了

上版详情块里的 action／category／data 能增删改，但前提是组件下面已经有一个 filter。没有 filter 的组件连详情块都进不去——这版把这个口子补上。

## 改了什么

- **新建 intent-filter**：每个组件行尾现在都有展开箭头，点开详情块，最下面多一行「添加 intent-filter」。点一下就新建一个空 filter，不用填东西、不用确认，直接建好，提示「已添加」。
- **新 filter 马上就能往里加东西**：建好后详情块里出现这个空 filter 的组，带着三行「添加 action／category／data」，接下来就走上版那套往里面加。
- **改之前自动备份**：新建 filter 和上版一样先备份原文件，右上角能一键恢复；新建的这条也进重新打包的改动清单，打包时会一起打进新包。

## 老实话

拿本 App 自己的包验过：给没有 filter 的 FileProvider 新建一个空 filter，重读确认有了且是空的，再往里面加一条 `android.intent.action.VIEW`、重读确认在，恢复后 filter 没了、文件字节和原来一模一样。新建 filter 后重新打包，新包 apksigner 验过、aapt2 能解析，dump 出来就是新建后的样子。删掉整个 intent-filter 还没做——只能删里面的 action／category／data，空 filter 留着系统会忽略，不影响使用。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.25.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

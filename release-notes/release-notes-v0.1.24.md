# TX管理器 v0.1.24 — intent-filter 能增删改了

上版清单页把每个组件的 intent-filter 展开出来，只能看。这版点进去就能改：详情块里的 action／category／data，每条都能点进去改，还能在每个 filter 下面添新的、删掉不要的。

## 改了什么

- **改 action／category 的名字**：点详情块里的一条 action 或 category，进编辑页改名字。改的是名字那 4 个字节的池子编号，不是池子里的字符串本身——三个 filter 共用同一个池字符串时，改一处不会连累另外两处。
- **改 data**：点详情块里的一条 data，进编辑页改它的 7 个属性（scheme／host／port／path／pathPrefix／pathPattern／mimeType），空着的就当没有，至少填一个；整块 data 是按顺序重写的，改完再读出来还是那几个属性。
- **添新的**：每个 filter 下面多了三行「添加 action／category／data」，点进去填。已经有了的会拦住不让重添。新增的元素插在 filter 的最后面，顺序对 Android 没影响。
- **删**：改名页里有「删除这一项」，点一下先问一句，确认才删。删完 filter 变空了也没事，filter 本身还在，文件照样能读。
- **改动清单**：增删改的 intent-filter 都进重新打包的改动清单，改之前自动备份原文件，右上角能一键恢复。

## 老实话

拿本 App 自己的包验过：给 MainActivity 的 filter 加一条 `android.intent.action.VIEW`、改名、删掉，重读确认每次都变了、恢复后字节一模一样；再加一条 data（scheme=https、host=example.com、mimeType=text/plain），改 scheme、删 host、删掉整条 data，也都对。改完一条 action 再重新打包，新包 apksigner 验过、里面的 action 就是加的那个。新建一个 intent-filter 还没做——组件下面现在没有空 filter 可加，下一版再说。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.24.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

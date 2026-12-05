# TX管理器 v0.1.27 — application 和 manifest 层的 meta-data 也能看了

组件下面的 intent-filter／meta-data 从「只看」一路做到「增删改」全通了，但 application 层和 manifest 层的 meta-data 一直没碰过。这版把它补上：清单页基本信息下面单开两组显示，只看不改。

## 改了什么

- **application 层的 meta-data**：基本信息下面多一组「application 的 meta-data」，里面是 application 元素自己带的 meta-data（名字＝值），一行一条。
- **manifest 层的 meta-data**：再下面多一组「manifest 的 meta-data」，里面是 manifest 元素自己带的 meta-data，写法一样。
- **没有也不藏着**：哪组是空的就显示一行「没有 meta-data」，和权限组空的时候显示「没有声明权限」一个路子。
- **能搜到**：搜这两层 meta-data 的名字或值也能找到，搜索结果里出一行「名字 = 值」，下面小字标是哪一组。
- **只看不改**：这两组里的行都不能点、不进编辑页；改是下一版的事，这版只加解析和显示，改写逻辑一个字没动。

## 老实话

拿本 App 自己的包验过：application 层 0 条、manifest 层 0 条、组件层还是 4 条，和 aapt2 dump 出来的逐个对上——所以这只包上新加的两组都会显示「没有 meta-data」，空状态本身就是验过的，不是没做出来。非空的读法靠单测验过（字符串值、整数值、资源引用值各一例，组件的 meta-data 不会串到这两层里）。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.27.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

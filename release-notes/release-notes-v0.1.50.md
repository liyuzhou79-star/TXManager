# TX管理器 v0.1.50

## 改了什么

- **字符串也能看引用了**：dex 查看页「字符串」组里，每条字符串下面多了「引用」。点开能看到哪些方法用 `const-string` 加载这个字符串（哪个类的方法、第几条指令都列出来），点一条直接跳到那段 smali、那条指令抹黄。没人加载的字符串会直接说「没人用它」。
- **顺手修了一个字**：远端 v0.1.47 的更新说明里写着「约 3.4 MB」，应该是「约 3.5 MB」（3,708,133 B 就是 3.5 MB），这次一起改过来了。

## 老实话

合成测试全过（引用 16 例：新增 3 例——const-string 和 const-string/jumbo 各成一行、名字和指令地址分得清，jumbo 的 32 位序号拼得对，越界的 const-string 序号会抛异常而不是认错串）。

真包回归（拿 v0.1.49 的包实测，独立 Python 探针逐条对过）：全 dex 里 `const-string` 有 8,808 条，涉及 4,775 个不同的字符串；`const-string/jumbo` 一条都没有。`nativeCanvas` 这个字符串有 105 处加载，第一条是 `TextAndroidCanvas` 的 `clipOutPath` 方法里 pc=11、第 7 条指令，点它跳到 smali、那行抹黄；`)` 有 149 处；`Invalid icon` 只有 1 处；`Landroid/animation/Animator$AnimatorListener;` 是 0 处——它只在类型表里，从来没被 `const-string` 加载过，所以显示「没人用它」。引用查看是纯只读，dex 文件一个字没动。

注解、静态值、call_site 里的字符串不算在内，只数代码里 `const-string`／`const-string/jumbo` 加载的；反射（拿字符串找类／方法／字段的）、跨 dex、系统调的引用也数不出来，删之前自己掂量一下。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看（类／字段／方法／smali／注解／字符串改值、改名、改签名、删类／方法／字段、引用查看）、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、新建一个组件、改组件的 exported 开关、给没写 exported 的组件补一个 exported 属性、重新打包安装（v1＋v2 签名）、批量打包、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.50.apk`：Android 9 及以上，约 3.5 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

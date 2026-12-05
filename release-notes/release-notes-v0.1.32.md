# TX管理器 v0.1.32 — 组件也能新建了

上一版把整个组件的删除做完了。这版把组件这条线收尾：清单页组件分组下面多一行蓝字「添加组件」，点进去选类型（Activity／Service／Receiver／Provider）、填名字、选 exported 开关，保存后 application 下面就多了一个组件——开始块＋结束块插在 application 结束块前面，别的组件一个没动。

## 改了什么

- **新增一个组件**：清单页滑到组件分组最下面，一行蓝字「添加组件」，点进去是新增页：类型四行单选（默认 Activity）、名字单行输入、exported 一行开关（默认关）。名字空着、或者和已有组件重名时保存按钮是灰的，重名时下面有红字提示「已经有同名组件了，换个名字」；改过没保存点返回先弹确认框。保存后回列表提示「已添加」，新组件出现在它那个类型的组里——原来没有那个组时（比如本 App 自己就没有 Service 组），组自己冒出来。
- **删和加用同一本账**：新建的组件也进重新打包的改动清单，打出来的新包里就多这个组件；改之前自动备份原文件，右上角「恢复原文件」一键全撤。
- **application 元素本身不动**：只在它下面加组件，application 那层一个字不动。

## 老实话

拿本 App 自己的包验过：新建一个 Service（com.example.TestService，exported 开）、一个 Activity（com.example.TestActivity，exported 关）、再新建一个 Receiver、一个 Provider，四种类型各一处，保存、重读确认都在、恢复后一个没了。新建完重新打包 apksigner 也验得过，新包里就是新建后的样子。

新建的组件只是清单里多了一行，App 里没有它的代码、也没有 intent-filter，系统真去调它会找不到类；Provider 没填 authorities，装包时系统可能不认——想真用还要再加代码和 filter，这版只管清单这一行。

## 其他

双栏浏览、文件管理、APK 查看、dex 查看、十六进制查看、resources.arsc 查看和改字符串、清单改字符串和数字、改组件名／权限名／meta-data 值、改 intent-filter／meta-data 的显示、删 meta-data、新建 meta-data、删整个组件、重新打包安装、图片、压缩包、搜索排序、崩溃记录、收藏、历史、批量操作，这些都和上一版一样，一个没动。

## 安装包

- `TXManager-v0.1.32.apk`：Android 9 及以上，约 3.4 MB
- 签名：测试密钥（和 TuxunQR、TuxunChat 同一把），覆盖安装升级没问题

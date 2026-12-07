# TX管理器 v0.1.93

## 改了什么

- **扫查第十三轮：浏览列表底层（FileModel.kt）逐处核了一遍，发现 3 处真问题，全修了**：
  - 点一个 .rar、.7z、.tar、.gz 文件，以前会进 zip 查看页、显示「这个压缩包里没有文件」——文件不是空的，只是根本不是 zip，提示是假话；长按菜单里的「解压缩到…」也会对它们出现，点了也解不出来。这版只有真 .zip 才进 zip 查看页，.rar 这些改走外部应用打开（和其他打不开的格式一个路子）。
  - 文件大小在小数点是逗号的语言下会显示成「1,5 KB」。这版大小一律按英文小数点显示。
  - 点 .rar 这些文件调外部应用时，以前统一按 zip 的类型去匹配应用，能开 rar 的应用可能不出现。这版每种压缩包各报各的类型。
- **版本号升到 v0.1.93**。

## 老实话

这版只改了浏览列表底层，没动浏览、dex、arsc、清单、重新打包这些功能。旋转屏幕会回浏览页（查看器也关了）这件事核过、这版没动——修它要给查看器目标加一套保存，下一轮他报了再做。

真包回归（拿 v0.1.92 的包和新包两遍实测，独立 Python 探针逐条对过）：六个字符串目标和上版一个没变——`nativeCanvas` 105 处、`(` 42 处、`Landroidx/compose/ui/node/ModifierNodeElement;` 57 处、`Invalid icon` 1 处、`Landroid/animation/Animator$AnimatorListener;` 0 处、`Landroidx/activity/result/ActivityResult;` 1 处；`)` 还是 165——这版没加新 data class。普查：字符串 19006、类型 4007、方法原型 4521、字段 12298、方法 16546、类 3312——比上版多的 3 条字符串是 4 条新 MIME 类型串（`application/x-rar-compressed`、`application/x-7z-compressed`、`application/x-tar`、`application/gzip`）加版本串换代加 R8 指纹串换代（新增 6 条、去掉 3 条：版本串、`ZIP_EXTS` 字段名、旧指纹串）；方法只多 1 个，就是新用的 `String.format(Locale, String, Object...)`；字段少 1 个，就是删掉的 `ZIP_EXTS`。dexdump 重排全验 266396 行，重新打包后复验池子总数一字不差。

## 真机验什么

- 点一个 .rar 文件，不再进 zip 查看页说「这个压缩包里没有文件」，改走外部应用；点一个 .zip 还是正常进 zip 查看页。
- 其余行为照旧：浏览、搜索、排序、收藏、长按菜单、文本编辑照旧能用。

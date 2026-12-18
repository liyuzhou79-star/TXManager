# TX管理器 v0.1.378

这版专查屏保与环境模式的写法：逐语言核了 Kotlin／Java 的 DreamService／AmbientModeSupport／AmbientLifecycleObserver，Scala／Groovy 复用 Java 侧同类，Swift／ObjC 只确认 ScreenSaverView 等确切名，JS／TS 只确认 WakeLockSentinel 等确切名，Dart／Python／C# 只确认确切 API 名。颜色口径不变。

## 改了什么

- **Kotlin 补齐**：Kotlin 的 DreamService／DreamManager／DreamOverlayService／IDreamManager／IDreamOverlay／IDreamOverlayCallback／IDreamOverlayClient／IDreamOverlayClientCallback／AmbientCallbackProvider／AmbientLifecycleObserver／AmbientLifecycleCallback／AmbientDetails／AmbientMode／AmbientModeManager／LocalAmbientModeManager／onDreamingStarted／onDreamingStopped／onWakeUp／setInteractive／setFullscreen／isFullscreen／setScreenBright／isScreenBright／getAmbientCallback／attachAmbientSupport／setAmbientOffloadEnabled／setAutoResumeEnabled／burnInProtectionRequired／deviceHasLowBitAmbient／getBurnInProtectionRequired／getDeviceHasLowBitAmbient／currentAmbientMode／rememberAmbientModeManager／AmbientTickEffect／withAmbientTick／isLowBitAmbientSupported／isBurnInProtectionRequired／isScreensaverEnabled／setScreensaverEnabled／areDreamsSupported／setActiveDream／setSystemDreamComponent／setDreamOverlay／isDreaming／startDream／stopDream／getDreamComponents／setDreamComponents／getDefaultDreamComponent／DREAM_META_DATA／BIND_DREAM_SERVICE／ACTION_DREAM_SETTINGS／ACTION_DREAMING_STARTED／ACTION_DREAMING_STOPPED／SCREENSAVER_ENABLED／SCREENSAVER_COMPONENTS／SCREENSAVER_ACTIVATE_ON_DOCK／SCREENSAVER_ACTIVATE_ON_SLEEP／SCREENSAVER_DEFAULT_COMPONENT／EXTRA_BURN_IN_PROTECTION／EXTRA_LOWBIT_AMBIENT／READ_DREAM_STATE／WRITE_DREAM_STATE／showClockAndComplications／DreamController／DreamManagerService／DreamBackend／DreamInfo／getDreamInfos／getActiveDream／createOverlayConnection／DreamOverlayConnectionHandler／onExitRequested／onWakeUpComplete／requestExitDream／EXTRA_DREAM_OVERLAY_COMPONENT／DREAM_SERVICE 蓝绿。
- **Java 补齐**：Java 的同 Kotlin 一节 77 词蓝绿。
- **Scala／Groovy 补齐**：Scala／Groovy 的同 Kotlin 一节 77 词蓝绿。
- **本来就对、复核照旧的**：Kotlin 的 AmbientModeSupport／AmbientController／AmbientCallback／WearableActivity／AmbientDisplayConfiguration／wakeUp／isInteractive／onAttachedToWindow／onDetachedFromWindow／onEnterAmbient／onExitAmbient／onUpdateAmbient／isAmbient／setAmbientEnabled／onAmbientModeChanged／getAmbientController／isInAmbientMode；Java 的 AmbientModeSupport／AmbientController／AmbientCallback／WearableActivity／AmbientDisplayConfiguration／wakeUp／isInteractive／onAttachedToWindow／onDetachedFromWindow／onEnterAmbient／onExitAmbient／onUpdateAmbient／isAmbient／setAmbientEnabled／onAmbientModeChanged／getAmbientController／isInAmbientMode；JS／TS 的 WakeLockSentinel／WakeLock／window／navigator 本来蓝绿、DreamService／ScreenSaver 只确认照旧黑字；Swift／ObjC 的 ScreenSaverView／ScreenSaverDefaults 只确认照旧黑字；Scala 的 AmbientModeSupport／AmbientController／AmbientCallback／WearableActivity／AmbientDisplayConfiguration／wakeUp／isInteractive／onAttachedToWindow／onDetachedFromWindow／onEnterAmbient／onExitAmbient／onUpdateAmbient／isAmbient／setAmbientEnabled／onAmbientModeChanged／getAmbientController／isInAmbientMode；Groovy 的 AmbientModeSupport／AmbientController／AmbientCallback／WearableActivity／AmbientDisplayConfiguration／wakeUp／isInteractive／onAttachedToWindow／onDetachedFromWindow／onEnterAmbient／onExitAmbient／onUpdateAmbient／isAmbient／setAmbientEnabled／onAmbientModeChanged／getAmbientController／isInAmbientMode；Dart／C#／Python 屏保与环境模式词只确认照旧黑字（WakelockPlus／Tk／socket 本来蓝绿）。
- **故意不改的**：android／androidx／uikit／windows／flutter 等只确认形与小写通用词、包名／模块名照旧黑字；dream／ambient／screensaver／daydream／Dream／Ambient／Daydream／ScreenSaver 太通用词照旧黑字；Swift／ObjC／JS／TS／Dart／Python／C# 屏保与环境模式词只确认照旧黑字（本来蓝绿的除外）；HTML script／style 内嵌照旧不染。
- **汇编词表计数不变**：助记符不带点 3575、带点 1211、合计 4786；系统寄存器名表 647；GAS 伪指令表 180；NASM 裸词 64、预处理器 52；扩展名映射 137 个、文件名 22 个照旧。
- **⋮ 菜单「语法」还是三十四行，不加行、不加 strings**。
- **其余一律没动**：.py 还是 Python 着色，.kt 还是 Kotlin 着色，.m／.mm 还是 Objective-C 着色，378 的屏保与环境模式具名类型审计、377 的设备管理与企业策略具名类型审计、376 的来电拦截与电信框架具名类型审计、375 的使用情况统计与应用操作具名类型审计、374 的 VPN 服务具名类型审计、373 的地理围栏与活动识别具名类型审计、372 的输入设备与指针捕获具名类型审计、371 的壁纸与动态壁纸具名类型审计、370 的自动填充框架具名类型审计、369 的近场分享与 Wi-Fi 直连／热点具名类型审计、368 的电话与短信具名类型审计、367 的备份与恢复具名类型审计、366 的钱包与通行证具名类型审计、365 的文档扫描具名类型审计、364 的游戏手柄具名类型审计、363 的触控笔与手写笔具名类型审计、362 的折叠屏与大屏具名类型审计、361 的电视与 TV 具名类型审计、360 的手表与 Wear OS 具名类型审计、359 的车载与 CarPlay 具名类型审计、358 的智能家居与 Matter 具名类型审计、357 的语音助手与快捷指令具名类型审计、356 的屏幕录制与投屏具名类型审计、355 的闹钟与定时具名类型审计、354 的快捷方式与启动器具名类型审计、353 的桌面小部件具名类型审计、352 的媒体会话与锁屏控制具名类型审计、351 的国际化与本地化具名类型审计、350 的屏幕显示与亮度具名类型审计、349 的应用生命周期具名类型审计、348 的设备信息与系统信息具名类型审计、347 的网络状态与连接性具名类型审计、346 的手势与触摸具名类型审计、345 的窗口管理与多窗口具名类型审计、344 的主题与深色模式具名类型审计、343 的输入法与软键盘具名类型审计、342 的文件选择器与文档提供器具名类型审计、341 的本地存储与偏好设置具名类型审计、340 的云存储与同步具名类型审计、339 的登录认证与 OAuth 具名类型审计、338 的视频播放具名类型审计、337 的搜索与全文检索具名类型审计、336 的消息队列与发布订阅具名类型审计、335 的远程配置与功能开关具名类型审计、334 的崩溃上报与统计具名类型审计、333 的应用内更新具名类型审计、332 的深链与应用链接具名类型审计、331 的权限具名类型审计、330 的后台任务与 Worker 具名类型审计、329 的文件分享与 Intent 具名类型审计、328 的生物识别与凭据具名类型审计、327 的通讯录与日历具名类型审计、326 的音频播放与录音具名类型审计、325 的二维码与条码具名类型审计、324 的 WebView 与浏览器具名类型审计、323 的响应式流命名类型审计、322 的 PDF 与文档查看命名类型审计、321 的依赖注入命名类型审计、320 的图片加载与缓存命名类型审计、319 的健康／健身命名类型审计、318 的支付／内购命名类型审计、317 的 AR／VR 命名类型审计、316 的地图命名类型审计、315 的机器学习与 AI 命名类型审计、314 的语音识别与语音合成命名类型审计、313 的电池与电源与震动命名类型审计、312 的蓝牙与 NFC 与 USB 连接命名类型审计、311 的相机与媒体采集命名类型审计、310 的导航与路由命名类型审计、309 的状态管理命名类型审计、308 的校验与表单命名类型审计、307 的打印命名类型审计、306 的通知与推送命名审计、305 的传感器与定位命名审计、304 的剪贴板与拖放命名审计、303 的无障碍命名审计、302 的动画与过渡审计、301 的字体与文本样式审计、300 的几何与尺寸审计、299 的颜色值审计、298 的字符与 Unicode 审计、297 的大数与精度审计、296 的字符串构建器审计、295 的时长与单位审计、294 的映射与集合审计、293 的队列与栈审计、292 的流与缓冲审计、291 的压缩与归档审计、290 的原子与锁审计、289 的环境与配置审计、288 的编码与字符集审计、287 的路径与 URL 审计、286 的随机与 UUID 审计、285 的排序与比较审计、284 的格式化输出审计、283 的函数式／迭代审计、282 的字面量前缀／后缀复检、281 的空安全审计、280 的注释／文档复检、279 的图形审计、278 的反射审计、277 的日志审计、276 的 UI／框架审计、275 的数据库审计、274 的事件／回调审计、273 的集合方法审计、272 的进程／系统审计、271 的字符串函数审计、270 的数学函数审计、269 的加密／哈希审计、268 的序列化／JSON 审计、267 的网络／HTTP 审计、266 的文件／IO 审计、265 的模糊／病理输入复检、264 的日期／时间审计、263 的测试／断言审计、262 的内存／指针审计、261 的类型转换／转型审计、260 的正则审计、259 的集合／字面量审计、258 的字符串插值／模板审计、257 的导入／模块审计、256 的控制流审计、255 的变量／声明审计、254 的函数／闭包审计、253 的类／接口／继承审计、252 的异常／错误处理审计、251 的异步／并发审计、250 的宏／元编程审计、249 的标签／跳转审计、248 的注释嵌套／文档注释审计、247 的模式匹配／解构审计、246 的转义序列审计、245 的模糊／病理输入审计、244 的结构化格式键名审计、243 的泛型审计、242 的标识符字符集审计、241 的大小写审计、240 的编码审计、239 的运算符审计、238 的内置函数审计、237 的类型名审计、236 的预处理器／宏审计、235 的注解／装饰器审计、234 的数字字面量审计、233 的关键词表审计、232 的注释审计、231 的字符串审计、230 的映射审计、229 的 NASM 样例、228 的数字／标签／注释审计样例、227 的掉队词复探样例、226 的伪指令样例、225 的系统寄存器名第二批样例、224 的系统寄存器名样例、223 的寄存器审计样例、222 的 A32 余组样例、221 的 AMX／AVX10.2 样例、220 的 A64 近年扩展样例、219 的 RISC-V 近年扩展样例、218 的 x86 近年扩展样例、217 的掩码寄存器样例、216 的 AVX-512 第九片样例、215 的 AVX-512 第八片样例、214 的 AVX-512 第七片样例、213 的 AVX-512 第六片样例、212 的 AVX-512 第五片样例、211 的 AVX-512 第四片样例、210 的 AVX-512 第三片样例、209 的 AVX-512 第二片样例、208 的 AVX-512 样例、207 的压缩指令样例、206 的伪指令样例、205 的 CSR 样例、204 的 CFI 样例、203 的 hypervisor 样例、202 的 Svinval 样例、201 的 BF16 样例、200 的底 V 漏网词样例、198 的 Zicbom／Zicboz／Zicbop／Zihintntl 样例、197 的 Zimop／Zcmop 样例、196 的 Zvknha 样例、195 的 Zvkt 样例、194 的 Zvkb 样例、193 的 Zvknhb 样例、192 的 Zvks 样例、191 的 Zvkn 样例、190 的 Zvkg 样例、189 的 Zvbc 样例、188 的 Zvbb 样例、187 的 Zfh 样例、186 的 Zfa 样例、185 的掉队词样例、184 的 al／cs 条件码样例、183 的 MPX 样例、182 的 A32 VFP 传送／系统指令样例、181 的 A32 NEON 样例、180 的 A32 NEON 样例、179 的 A32 ARMv8 FP 样例和 fp16 样例、178 的 A32 VFP 样例、177 的 Zicond 样例、176 的 Zk* 样例、175 的 Zbk* 样例、174 的 Zbc／Zbs 样例、173 的 Zba／Zbb 样例、172 的 r31 样例、171 的 za／zt 点后缀样例、170 的前导零样例、169 的 tmm 样例、168 的新工具链样例、167 的 165 掉队词样例、166 的 SME2 多向量样例、165 的 A64 通用组样例、164 的 za／zt 样例、163 的 SME／SME2 样例、162 的 SVE／SVE2 样例、161 的系统级／扩展样例、160 的 FMA／CET 样例、159 的 BMI 样例、158 的 NEON 样例、157 的 SIMD 样例、156 的 x87 余词样例、155 的 x87 样例、154 的 x86 条件指令样例、153 的 A64 条件比较样例、152 的 A64 条件选择样例、151 的 A32 样例、148 的 A64 样例、x86 样例、149／150 的 RISC-V 样例颜色照旧，中英 strings 一条不加（各 34 条）。

## 老实话

- **颜色还是暂定的**：Python 是照他发的 MT 截图配的色，x86 汇编在 MT 里助记符／寄存器／标号／字符串／注释到底是什么颜色，我手头没有截图——这版颜色先沿用 Python 那套（关键字蓝绿、字符串绿、注释灰）。觉得不对味就发一张 MT 打开 .s 的截图来，下版按截图调色。
- **下次的方向**：掉队词这版总复探过了（227，147 个名字试全门、复活 4 个，143 个仍掉队已汇总成总表）；剩下 autibza／pacibza 等 NDK r31 正式版——2026-12-12 复查官方渠道 repository2-1.xml，31.0.16996043 仍是 beta 1 预览、稳定版仍是 r30 30.0.16248370，正式版出了照总表重探；AVX-512 第一片（208）＋第二片（209）＋第三片（210）＋第四片（211）＋第五片（212）＋第六片（213）＋第七片（214）＋第八片（215）＋第九片（216）已进，其余家族和 VAES／VPCLMULQDQ 以后一片一片开；k0–k7 掩码寄存器染色已做完（217）；x86 近年扩展余组已做完（218）；RISC-V 近年扩展余组已做完（219，Zvabd／FP8 组等更新的汇编器）；A64 近年扩展余组已做完（220，autibza／pacibza 等更新的汇编器）；x86 AMX 新组＋AVX10.2 余组已做完（221，ACE 5 词等更新的汇编器）；A32 余组已做完（222，185 四词复探仍拒、vpt／vpst 形没定罪）；寄存器审计已做完（223，58 个拼法新染）；系统寄存器名已整类上色（224，210 个名进表）；第二批补齐余组（225，437 个名进表、表总数 647，编号 CSR 走前缀规则，x86 系统名维持黑字）；汇编伪指令这版整类上色了（226，178 条进表，.eq 定罪不是伪指令），VAES／VPCLMULQDQ／GFNI 还没排。
- **四个已知小毛病（148 同款）**：`#` 注释 228 那版起染灰了（行首整行灰、行尾注释灰，ARM 逗号后的 #立即数照旧黑字；代价是 A32 移位符号形 `lsl #foo` 会被染灰、行尾以数字开头的 # 注释不灰）；RISC-V 寄存器区分大小写（ADD 能编过，A0 编不过），但高亮器查表前先小写，所以 RISC-V 文件里写 A0 也会染；`;` 在 clang 里是语句分隔符、不是注释——高亮器仍按 ARM 汇编／NASM／MASM 的规矩把 `;` 当注释染灰；条件码 al／cs 在条件指令行里 184 那版起不染了（csel／ccmp／it 这些行），但 RISC-V 文件里一个名叫 `cs` 的标号／符号（如 `j cs`）还是会染——扫描器分不出架构，RISC-V 样例里又一个裸 cs／al 都没有（探针已验），没法按行首助记符再分。**另记的**：v0.8b 里的 v0 会染（v0 是寄存器表里的词），.8b 这种排布后缀不染；`%st(1)` 里的 st 不是寄存器表里的词，所以 `fld %st(1)` 里只有 fld 染、st 是黑字——和 154 那版 `%eax` 里 eax 会染不一样，不是 bug；光秃 `bc` 还是会染（bc 只有带条件码 `bc.eq` 才是真指令，裸 bc 编不过，但 bc 以词干进表、所以裸 bc 也染）。**184 新记的**：`.word al` 这种指令行上的符号、行首裸 `al`／`cs`（前面没有助记符）、`=al` 这种字面量池符号也照旧染——都是同一个“共享扫描器分不出架构／分不出符号和寄存器”的根子，留给以后（真要修得做架构检测，是另一版的事）。**186 新记的**：`fli.h fa0, 1.0` 黑字不染（Zfa 的词、但要 Zfh 才开，留待 Zfh 版）；`fli.s fa0, 3.14159`／`fli.s fa0, 0.0` 里的 `fli.s` 照染（着色器不认立即数是不是 32 个定值之一）；`fcvtmod.w.d a0, fa0`（两操作数形）里的 `fcvtmod.w.d` 照染（着色器不认操作数个数）；`fli.sx`／`fminm.sx`／`fcvtmod.w.dx` 整串黑字不染（带点扫描查的是整段后缀，`fli.sx` 整个不在表里、掉回不带点查 `fli` 也不在表里；只有词干本身就是不带点词的才染词干，如 `fence.i2` 染 `fence`）；`fround.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）。**187 新记的**：`fli.h` 这版蓝绿了（186 那句“黑字不染”作废）；Zfhmin 6 个和 Zfh-only 23 个颜色一样（着色器不分扩展）；`fli.hx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`fadd.hx`／`fmin.hx`／`fcvt.h.sx` 只染词干 `fadd`／`fmin`／`fcvt`（词干本身就是 A64 的不带点词，fence.i2 同款）；`fadd.h fa0, fa1`（两操作数形）里的 `fadd.h` 照染（着色器不认操作数个数）；`fcvt.h.s fa0, fa1, rne` 三元形照染（助记符一样，着色器不认第三操作数是不是舍入模式）；`fmin.h`／`fmax.h` 和 `fmin.s`／`fmax.s` 是不同词（.h 半精度、.s 单精度），别当成重复。**188 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx`／`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbb 的词，门在 Zvbc／Zvkg，等各自的版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vror.vi v1, v2, 32` 里的 `vror.vi` 照染（着色器不认立即数是不是 0–31，汇编器也不卡——实测 32 编得过）；`vwsll.vi v1, v2, 32` 里的 `vwsll.vi` 照染（着色器不认立即数范围，汇编器卡 32 但着色器不卡）；`vclz.vx`／`vrol.vvx`／`vwsll.vix`／`vbrev8.vx`／`vrev8.vx` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`vrol.vv` 和 `vrol.vx` 是两个词、`vwsll.vv`／`vwsll.vx`／`vwsll.vi` 是三个词，别当成重复进表。**189 新记的**：`vclmul.vv`／`vclmul.vx`／`vclmulh.vv`／`vclmulh.vx` 这版蓝绿了（188 那句“黑字不染”作废）；`vghsh.vv`／`vgmul.vv` 这版还是黑字不染（不是 Zvbc 的词，门在 Zvkg，等下一版；`vgmul.vv v1, v2, v3` 三元形也不染——二元形才是真写法）；`vclmul.vi`／`vclmulh.vi` 不染（.vi 形根本不存在，汇编器不认）；`vclmul.vvx`／`vclmulh.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vclmul／vclmulh 不在不带点表里＝整串不染）；`vclmul`／`vclmulh` 裸形不染（后缀是必需的，这版没进表）；`vclmul.vv` 和 `vclmul.vx` 是两个词、`vclmulh.vv`／`vclmulh.vx` 同款，别当成重复进表。**190 新记的**：`vghsh.vv`／`vgmul.vv` 这版蓝绿了（188／189 那句“黑字不染”作废）；`vghsh.vx`／`vgmul.vx`／`vghsh.vi`／`vgmul.vi` 不染（.vx／.vi 形根本不存在，汇编器不认）；`vghsh.vvx`／`vgmul.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vghsh／vgmul 不在不带点表里＝整串不染）；`vghsh`／`vgmul` 裸形不染（后缀是必需的，这版没进表）；`vgmul.vv v1, v2, v3` 里的 `vgmul.vv` 照染、`vghsh.vv v1, v2` 里的 `vghsh.vv` 照染（着色器不认操作数个数，汇编器才卡）；vghsh 是三元形、vgmul 是二元形，别当成写错了。**191 新记的**：`vaesdf.vv`／`vaesdf.vs`／`vaesdm.vv`／`vaesdm.vs`／`vaesef.vv`／`vaesef.vs`／`vaesem.vv`／`vaesem.vs`／`vaeskf1.vi`／`vaeskf2.vi` 这版蓝绿了；`vaesdf.vx`／`vaesdm.vx`／`vaesef.vx`／`vaesem.vx` 不染（.vx 形根本不存在，汇编器不认）；`vaesdf.vvx`／`vaeskf1.vix` 整串黑字不染（186 实测规则：整词不在表里＋词干 vaesdf／vaeskf1 不在不带点表里＝整串不染）；`vaesdf`／`vaesdm`／`vaesef`／`vaesem`／`vaeskf1`／`vaeskf2` 裸形不染（后缀是必需的，这版没进表）；`vaesdf.vv v1, v2, v3` 里的 `vaesdf.vv` 照染、`vaeskf1.vi v1, v2` 里的 `vaeskf1.vi` 照染（着色器不认操作数个数，汇编器才卡）；.vv 形和 .vs 形是二元形、.vi 形是三元形带立即数轮号，别当成写错了；`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvks／Zvknhb 族，留给 Zvks 版）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。**192 新记的**：`vsm4r.vs`／`vsm4k.vi`／`vsm3me.vv`／`vsm3c.vi` 这版蓝绿了；`vsm4r.vv` 不染（.vv 形根本不存在，汇编器不认）；`vsm4r.vsx`／`vsm3me.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vsm4r／vsm3me 不在不带点表里＝整串不染）；`vsm4r`／`vsm4k`／`vsm3me`／`vsm3c` 裸形不染（后缀是必需的，这版没进表）；`vsm4r.vs v1, v2, v3` 里的 `vsm4r.vs` 照染、`vsm3me.vv v1, v2` 里的 `vsm3me.vv` 照染、`vsm4k.vi v1, v2` 里的 `vsm4k.vi` 照染（着色器不认操作数个数，汇编器才卡）；vsm4r.vs 是二元形、vsm3me.vv 是三元形、.vi 形是三元形带立即数，别当成写错了；`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版还是黑字不染（191 那句“留给 Zvks 版”作废——探针已证它们是 Zvknhb／Zvkn 族的，等以后一个 Zvknhb 版）；`vsha256sig0.vv`／`vsha512sum0r.vv` 这些名黑字不染（向量指令里根本没有这些名，汇编器不认）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvks 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。**193 新记的**：`vsha2ms.vv`／`vsha2ch.vv`／`vsha2cl.vv` 这版蓝绿了（192 那句“等以后一个 Zvknhb 版”到站了——这版就是那个 Zvknhb 版）；`vsha2ms.vs`／`vsha2ch.vs`／`vsha2cl.vs`／`vsha2ms.vx` 不染（.vs／.vx 形根本不存在，汇编器不认）；`vsha2ms.vvx`／`vsha2ch.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vsha2ms／vsha2ch 不在不带点表里＝整串不染）；`vsha2ms`／`vsha2ch`／`vsha2cl` 裸形不染（后缀是必需的，这版没进表）；`vsha2ms.vv v1, v2` 里的 `vsha2ms.vv` 照染（着色器不认操作数个数，汇编器才卡）；三条全是三元形，别当成写错了；`vsha2c.vv` 黑字不染（这个名汇编器根本不认，词本身不存在）；`vandn.vv`／`vandn.vx` 这版还是黑字不染（在 _zvkn 下编得过，但那是 Zvkb 族，留给 Zvkb 版）。**194 新记的**：`vandn.vv`／`vandn.vx` 这版蓝绿了（191／192／193 那句“留给 Zvkb 版”到站了——这版就是那个 Zvkb 版）；`vbrev.v` 这版蓝绿了（188 那版探针漏了它，表里一直没有，这版当 Zvbb 补漏收进来了）；`vandn.vs`／`vandn.vi` 不染（.vs／.vi 形根本不存在，汇编器不认；vandn.vi 这个名在八个门下全是 unrecognized，词本身不存在）；`vbrev.vs`／`vbrev.vx` 不染（形根本不存在，汇编器不认）；`vandn.vvx`／`vbrev.vx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vandn／vbrev 不在不带点表里＝整串不染）；`vandn`／`vbrev` 裸形不染（后缀是必需的，这版没进表）；`vandn.vv v1, v2` 里的 `vandn.vv` 照染、`vbrev.v v1, v2, v3` 里的 `vbrev.v` 照染（着色器不认操作数个数，汇编器才卡）；vandn 二人全是三元形、vbrev.v 是二元形，别当成写错了；`vclz.v`／`vctz.v`／`vcpop.v` 在 _zvkb 下编不过、着色器里照旧染（词在表里，着色器不分门）。**195 新记的**：`vsha2kt.vv`／`vkt.vv`／`vzkt.vv`／`vaeskt.vv`／`vsm4kt.vi` 黑字不染（编造名，词本身不存在，汇编器不认——Zvkt 没有新词）；`vandn.vvx`／`vsha2ms.vvx`／`vsm4r.vsx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vandn／vsha2ms／vsm4r 不在不带点表里＝整串不染）；`vclz.v`／`vctz.v`／`vcpop.v` 在 _zvkb 下编不过、着色器里照旧染（词在表里，着色器不分门）；着色器里没有“Zvkt 门”的概念——33 个族词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**196 新记的**：`vsha256ms.vv`／`vsha256ch.vv`／`vsha256cl.vv`／`vsha2c.vv`／`vsha2ms.vs`／`vsha2ms.vx`／`vsha2ms.vi` 黑字不染（词本身不存在，汇编器不认——Zvknha 没有自己独有的词）；`vsha2ms.vvx`／`vsha2ch.vvx`／`vsha2cl.vvx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vsha2ms／vsha2ch／vsha2cl 不在不带点表里＝整串不染）；着色器里没有“Zvknha 门”的概念——3 个真词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**197 新记的**：`mop.r.0`／`mop.rr.0`／`c.mop.1` 这版蓝绿了；`c.mop.0`／`c.mop.2`／`c.mop.4`／`c.mop.6`／`c.mop.8`／`c.mop.10`／`c.mop.12`／`c.mop.14` 黑字不染（偶数 c.mop 根本不存在，汇编器不认——c.mop 只有奇数；c.mop.0 的编码位就是早已在表里的 c.nop）；`mop.r.0x`／`mop.rr.0x`／`c.mop.1x` 整串黑字不染（带点扫描查的是整段后缀，`mop.r.0x` 整个不在表里、掉回不带点查 `mop` 也不在表里；只有词干本身就是不带点词的才染词干，如 `fence.i2` 染 `fence`）；`mop.q.0`／`mop.rz.0`／`mop.rrq.0`／`c.moq.1` 整串黑字不染（词干改了的形，186 实测规则）；`mop.r.0 a0` 里的 `mop.r.0` 照染、`mop.rr.0 a0, a1` 里的 `mop.rr.0` 照染、`c.mop.1 a0` 里的 `c.mop.1` 照染（着色器不认操作数个数，汇编器才卡）；mop.r 是二元形、mop.rr 是三元形、c.mop 无操作数形，别当成写错了；`c.nop` 照旧染（它就是 c.mop.0 那个编码位）；着色器里没有“Zimop 门／Zcmop 门”的概念——48 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**198 新记的**：`cbo.clean`／`prefetch.i`／`ntl.p1` 这版蓝绿了；`cbo.cleanx`／`cbo.zerox`／`ntl.p2`／`ntl.s2`／`ntl.p0`／`ntl.s0` 整串黑字不染（186 实测规则：整词不在表里＋词干 cbo／ntl 不在不带点表里＝整串不染）；`prefetch.x` 只染 `prefetch` 那段、`.x` 黑字（词干 prefetch 本身就是不带点表里的 x86 词，fence.i2 同款）；`prefetch.ix`／`prefetch.rx`／`prefetch.wx`／`ntl.p1x` 整词不染（带点扫描查的是整段后缀，`prefetch.ix` 整个不在表里、掉回不带点查 `prefetch` 才染词干）；`cbo.clean a0` 里的 `cbo.clean` 照染、`prefetch.i a0` 里的 `prefetch.i` 照染、`ntl.p1 a0` 里的 `ntl.p1` 照染（着色器不认操作数个数，汇编器才卡）；cbo／prefetch 是 0 偏移地址形、ntl 无操作数形，别当成写错了；`prefetch` 裸词照旧染（x86 先占了，不是 Zicbop 的词）；着色器里没有“缓存门”的概念——11 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**199 新记的**：`vfadd.vv`／`vfncvt.f.f.w`／`vfwcvt.f.f.v` 这版照旧蓝绿（早已在表里，这版一个字没动）；`vfsgnj.vv`／`vfclass.v`／`vfwadd.vv`／`vfwmacc.vv`／`vfmerge.vfm` 这版还是黑字不染（底 V 漏网，不是 Zvfh 的词，这版不进表，留给以后一版再定）；`vfround.v` 黑字不染（这个名汇编器根本不认，词本身不存在）；`vfaddx`／`vfadd.vvx`／`vfncvt.f.f.wx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vfadd／vfncvt／vfwcvt 不在不带点表里＝整串不染）；`vfadd.vx`／`vfrsub.vv`／`vfrdiv.vv`／`vfmnadd.vv` 不染（形根本不存在，汇编器不认；vfmnadd 是错拼，正确是 vfnmadd）；`vfmerge.vfm v1, v2, fa0, v0` 里的 `vfmerge.vfm` 照旧黑字（词不在表里；着色器不认操作数个数，汇编器才卡）；着色器里没有“半精度门”的概念——80 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**200 新记的**：`vfsgnj.vv`／`vfclass.v`／`vfwadd.vv`／`vfwmacc.vv`／`vfmerge.vfm` 这版蓝绿了（199 那句“还是黑字不染”作废——这版就是那个补齐版）；36 个漏网词全蓝绿，`vfround.v` 照旧黑字不染（这个名汇编器根本不认，词本身不存在）；`vfsgnjx.vf`／`vfsgnjx.vv` 这版蓝绿（它们就是 36 个里的真词，不是近似形）；`vfsgnjx.vvx`／`vfmax.vfx`／`vfclass.vx` 整串黑字不染（186 实测规则：整词不在表里＋词干 vfsgnjx／vfmax／vfclass 不在不带点表里＝整串不染）；`vfsgnq.vf`／`vfwaddq.vv` 整串黑字不染（词干末字换 q 的形，汇编器不认）；`vfmerge.vfm v1, v2, fa0, v0` 里的 `vfmerge.vfm` 这版蓝绿（着色器不认操作数个数，汇编器才卡）；着色器里没有“底 V 门”的概念——36 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**201 新记的**：`fcvt.bf16.s`／`fcvt.s.bf16`／`vfncvtbf16.f.f.w`／`vfwcvtbf16.f.f.v`／`vfwmaccbf16.vv`／`vfwmaccbf16.vf` 这版蓝绿了；`vfncvt.bf16.f.w`／`vfwcvt.f.bf16.v`／`vfncvt.f.bf16.w`／`vfwmacc.bf16.vv`／`vfwmsacbf16.vv` 黑字不染（汇编器不认的拼法，不是掉队词）；`fcvt.bf16.sx`／`fcvt.s.bf16x` 只染 `fcvt` 那段（fcvt 裸词是不带点表里的 A64 词，扫描器段级取前缀＋词干回落的本来样子）；`vfncvtbf16.f.f.wx`／`vfwcvtbf16.f.f.vx`／`vfwmaccbf16.vfx`／`vfncvtbf1q.f.f.w` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`fcvt.bf16.s fa0, fa1` 里的 `fcvt.bf16.s` 这版蓝绿（着色器不认操作数是不是浮点寄存器，汇编器才卡）；着色器里没有“BF16 门”的概念——6 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**202 新记的**：`sfence.inval.ir`／`sfence.w.inval`／`sinval.vma` 这版蓝绿了；`sfence.inval` 裸形黑字不染（这个拼法汇编器根本不认，不是掉队词）；`sfence.inval.irx`／`sfence.inval.ix`／`sfence.w.invalx`／`sfence.w.invax` 只染 `sfence` 那段（sfence 裸词是不带点表里的词，扫描器段级取前缀＋词干回落的本来样子）；`sfencq.inval.ir`／`sfencq.w.inval`／`sinval.vmax`／`sinval.vmx`／`sinvaq.vma` 整串黑字不染（186 实测规则：整词不在表里＋词干不在不带点表里＝整串不染）；`sinval.vma a0` 里的 `sinval.vma` 照染（着色器不认操作数个数，汇编器才卡）；`sfence.inval.ir a0` 里的 `sfence.inval.ir` 照染（同款，着色器不认操作数个数）；着色器里没有“Svinval 门”的概念——3 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**203 新记的**：`hfence.vvma`／`hinval.vvma`／`hlv.b`／`hsv.b` 这 17 个词这版蓝绿了；`hlv.bx`／`hfence.vvmax`／`hinval.vvmax`／`hsv.bx`／`hlv.x`／`hlq.b`／`hfencq.vvma` 整串黑字不染（186 实测规则：整词不在表里＋词干 hfence／hinval／hlv／hlvx／hsv 不在不带点表里＝整串不染，没有词干回落）；`hinval.vvma a0` 里的 `hinval.vvma` 照染、`hinval.vvma` 裸形也染（着色器不认操作数个数，汇编器才卡）；`hlv.b a0, 4(a1)` 里的 `hlv.b` 照染（着色器不认偏移是不是 0，汇编器才卡）；着色器里没有“H 门／Svinval 门”的概念——17 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**204 新记的**：`lpad`／`sspush`／`sspopchk`／`ssrdp`／`ssamoswap.w`／`ssamoswap.d` 这 6 个词这版蓝绿了；`lpadx`／`sspushx`／`sspopchkx`／`ssrdpx`／`ssamoswap.wx`／`ssamoswap.dx`／`ssamoswap.x`／`lpaq` 整串黑字不染（186 实测规则：整词不在表里＋词干 ssamoswap 不在不带点表里＝整串不染，没有词干回落）；`ssamoswap.w.aq` 只染 `ssamoswap.w` 那段、`.aq` 黑字（.aq／.rl 后缀形不单列进表，和 `amoswap.w.aq` 同款）；`lpad a0` 里的 `lpad` 照染、`lpad` 裸形也染、`sspush a0` 里的 `sspush` 照染（着色器不认操作数，汇编器才卡）；着色器里没有“实验门”的概念——6 个词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**205 新记的**：`rdcycleh`／`rdinstreth`／`rdtimeh` 这 3 个词这版蓝绿了；`rdcyclehx`／`rdinstrethx`／`rdtimehx`／`rdcycleq`／`rdinstretq`／`rdtimeq` 整串黑字不染（plain 扫描器只认整词、没有词干回落，`rdcycleq` 里的 `rdcycle` 那段也不染）；`rdcycleh` 裸形也染、`rdcycleh a0, a1` 里的 `rdcycleh` 照染（着色器不认操作数，汇编器才卡）；着色器里没有 rv32／rv64 宽度的概念——3 个 h 形词在 rv64 文件里也染，汇编器在 rv64 下拒它们。**206 新记的**：`lla`／`negw`／`vmv1r.v`／`vmv2r.v`／`vmv4r.v`／`vmv8r.v` 这 6 个词这版蓝绿了；`llax`／`negwx`／`vmv1r.vx`／`llq`／`negq`／`vmv1r.q` 整串黑字不染（plain 扫描器只认整词、没有词干回落，带点近似形整串不在带点表、词干 `vmv1r` 也不在不带点表）；`vmv3r.v`／`vmv16r.v`／`vmv1r.x` 黑字不染（形根本不存在，汇编器不认）；`lla` 裸形也染、`negw a0` 里的 `negw` 照染、`vmv1r.v v8` 里的 `vmv1r.v` 照染（着色器不认操作数，汇编器才卡）；着色器里没有 rv32／rv64 宽度的概念——`negw` 在 rv32 文件里也染，汇编器在 rv32 下拒它。**207 新记的**：`c.flw`／`c.flwsp`／`c.fsw`／`c.fswsp`／`c.jal`／`c.unimp`／`c.lbu`／`c.lh`／`c.lhu`／`c.mul`／`c.not`／`c.sb`／`c.sext.b`／`c.sext.h`／`c.sh`／`c.zext.b`／`c.zext.h`／`c.zext.w` 这 18 个词这版蓝绿了；`c.lbux`／`c.luq`／`c.zext.bx`／`c.jalx`／`c.mulx`／`c.unimq` 整串黑字不染（带点近似形整串不在带点表、点分前缀也不在、词干 `c` 不在不带点表）；`c.lq`／`c.sq`／`c.lqsp`／`c.sqsp` 黑字不染（128 位形，汇编器不认）；`c.lbu` 裸形也染、`c.mul a0` 里的 `c.mul` 照染、`c.unimp a0` 里的 `c.unimp` 照染（着色器不认操作数，汇编器才卡）；着色器里没有 rv32／rv64 宽度的概念——`c.jal`／`c.flw` 一家在 rv64 文件里也染、`c.zext.w` 在 rv32 文件里也染，汇编器分别在对应宽度下拒它们；着色器里没有“Zcb 门”的概念——12 个 Zcb 词在哪个门下开、哪个门下不开，着色器一律只看词在不在表里。**208 新记的**：`vpermb`／`vpermw`／`vpermi2b`／`vpermt2b`／`vpmovb2m`／`vpmovm2b`／`valignd`／`vblendmps`／`vpblendmb`／`vpternlogd` 这 28 个词这版蓝绿了；`vpermbx`／`vpmovb2mx`／`vpternlogdx` 整串黑字不染（plain 扫描器只认整词、没有词干回落）；`k0`–`k7` 掩码寄存器黑字不染（{k1} 里也一样，留给以后单独一版），`zmm0`–`zmm31` 照旧蓝绿；`vpermb` 裸形也染、`vpmovb2m zmm0, k1` 里的 `vpmovb2m` 照染、`vpternlogd zmm0, zmm1, zmm2` 里的 `vpternlogd` 照染（着色器不认操作数，汇编器才卡）；着色器里没有“AVX-512 门”的概念——28 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**209 新记的**：`vpmovdb`／`vpmovwb`／`vpmovsdb`／`vpmovusdb`／`vexpandps`／`vpexpandd`／`vcompressps`／`vpcompressd`／`vpscatterdd`／`vscatterdps` 这 34 个词这版蓝绿了；`vpmovdbx`／`vexpandpsx`／`vpscatterddx` 整串黑字不染（plain 扫描器只认整词、没有词干回落）；`k0`–`k7` 掩码寄存器黑字不染（{k1} 里也一样，留给以后单独一版），`zmm0`–`zmm31` 照旧蓝绿；`vpmovdb` 裸形也染、`vpmovdb zmm0, zmm1` 里的 `vpmovdb` 照染、`vpscatterdd [rax+zmm2*4], zmm1` 里的 `vpscatterdd` 照染（着色器不认操作数，汇编器才卡）；着色器里没有“AVX-512 门”的概念——34 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**210 新记的**：`vpconflictd`／`vpopcntd`／`vrangeps`／`vscalefps`／`vgetexpps`／`vfixupimmps`／`vrndscaleps`／`vreduceps`／`vfpclassps`／`kmovw`／`kandw` 这 89 个词这版蓝绿了；`vpconflictdx`／`kmovwx`／`vreducemps` 整串黑字不染；`k0`–`k7` 掩码寄存器黑字不染，`zmm0`–`zmm31` 照旧蓝绿；`kmovw` 裸形也染、`kmovw k1, rax` 里的 `kmovw` 照染（着色器不认操作数，汇编器才卡）；着色器里没有“AVX-512 门”的概念——89 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**211 新记的**：`vpmadd52luq`／`vpcompressb`／`vpexpandb`／`vpshldd`／`vpshldvd`／`vpmultishiftqb`／`vpshufbitqmb`／`vpopcntb`／`vpdpbssd`／`vpdpwsuds` 这 26 个词这版蓝绿了，`vpdpbusd` 一家 4 词照旧蓝绿（早已在表里）；`vpdpbusdx`／`vpopcntbx`／`vpshld`／`vpdpwsudss` 整串黑字不染；`vpdpbsud`／`vpdpbsuds` 这版还是黑字不染（探针验过、还没进表，留给以后一片）；`k0`–`k7` 掩码寄存器黑字不染，`zmm0`–`zmm31` 照旧蓝绿；`vpopcntb` 裸形也染、`vpshldd zmm0, zmm1, zmm2` 里的 `vpshldd` 照染（着色器不认操作数，汇编器才卡）；着色器里没有“AVX-512 门”的概念——26 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**212 新记的**：`vpdpbsud`／`vdpbf16ps`／`vexp2ps`／`vrcp28ss`／`vgatherpf0dps`／`vscatterpf1qpd`／`v4fmaddps`／`vp4dpwssd` 这 37 个词这版蓝绿了；`vdpbf16psx`／`vexp2psx`／`vgatherpf0dpsx` 整串黑字不染；`k0`–`k7` 掩码寄存器黑字不染，`zmm0`–`zmm31` 照旧蓝绿；`vexp2ps ymm0, ymm1` 里的 `vexp2ps` 照染、`v4fmaddps zmm0, zmm4, zmm8` 里的 `v4fmaddps` 照染（着色器不认操作数，汇编器才卡）；PF 的 Intel 写法 clang 编不过但照染（词是真指令）；着色器里没有“AVX-512 门”的概念——37 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**213 新记的**：`vpcmpb`／`vpcmpd`／`vpcmpub`／`vcmpps`／`vcmpss`／`vptestmb`／`vptestnmb`／`vp2intersectd`／`vpmullq` 这 23 个词这版蓝绿了，`vtestps`／`vtestpd` 照旧蓝绿（早已在表里）；`vpcmpdx`／`vtestpsx`／`vpmullqx` 整串黑字不染；`k0`–`k7` 掩码寄存器黑字不染，`zmm0`–`zmm31` 照旧蓝绿；`vtestps zmm0, zmm1` 里的 `vtestps` 照染、`vp2intersectd k1, k2, zmm0, zmm1` 里的 `vp2intersectd` 照染、`vcmpss k1, xmm0, xmm1, xmm2, 0` 里的 `vcmpss` 照染（着色器不认操作数，汇编器才卡）；着色器里没有“AVX-512 门”的概念——23 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**214 新记的**：`vprold`／`vprolvd`／`vprorvq`／`vpsravw`／`vpsraq`／`vcvtps2udq`／`vcvtqq2pd`／`vcvttpd2uqq` 这 29 个词这版蓝绿了，`vpsravd` 照旧蓝绿（早已在表里）；`vproldx`／`vcvtps2udqx` 整串黑字不染；`k0`–`k7` 掩码寄存器黑字不染，`zmm0`–`zmm31` 照旧蓝绿；`vprold zmm0, zmm1, zmm2` 里的 `vprold` 照染、`vcvtpd2udq zmm0, zmm1` 里的 `vcvtpd2udq` 照染（着色器不认操作数，汇编器才卡）；着色器里没有“AVX-512 门”的概念——29 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**215 新记的**：`vsha512msg1`／`vsha512rnds2`／`vsm3msg1`／`vsm3rnds2`／`vsm4key4`／`vcvtph2dq`／`vcvtph2pd`／`vcvtph2psx` 这 26 个词这版蓝绿了；`vsha512msg1x`／`vcvtph2dqx` 整串黑字不染；`k0`–`k7` 掩码寄存器黑字不染，`zmm0`–`zmm31` 照旧蓝绿；`vsha512msg1 ymm0, ymm1` 里的 `vsha512msg1` 照染、`vsm4key4 zmm0{k1}{z}, zmm1, zmm2` 里的 `vsm4key4` 照染、`vcvtph2dq zmm0, zmm1` 里的 `vcvtph2dq` 照染（着色器不认操作数，汇编器才卡）；着色器里没有“AVX-512 门”的概念——26 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**216 新记的**：`vaddph`／`vcmpph`／`vcomish`／`vaddsh`／`vmovsh`／`vfmadd132ph`／`vfmadd132sh`／`vfpclassph`／`vgetexpph`／`vscalefph`／`vrcpph` 这 58 个词这版蓝绿了；`vaddphx`／`vfmadd132phx` 整串黑字不染；`vcmph`／`vrangeph`／`vrangesh` 黑字不染（错拼法／词不存在）；`k0`–`k7` 掩码寄存器黑字不染，`zmm0`–`zmm31` 照旧蓝绿；`vaddph zmm0, zmm1` 里的 `vaddph` 照染、`vmovsh xmm0, xmm1` 里的 `vmovsh` 照染、`vfpclassph k1, zmm1` 里的 `vfpclassph` 照染（着色器不认操作数，汇编器才卡）；着色器里没有“AVX-512 门”的概念——58 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**217 新记的**：`k0`–`k7` 掩码寄存器这版蓝绿了（208–216 每版那句“黑字不染，留给以后单独一版”到站了——这版就是那一版）；`k8`／`k9`／`k10` 黑字不染（寄存器不存在，汇编器不认）；`k00`／`k01` 黑字不染（前导零，跟 x00 同一条规则）；`xk1`／`k1x` 整串黑字不染（词中嵌不是寄存器）；`zmm0{k0}` 里的 `k0` 照染（汇编器拒 k0 作掩码装饰器，着色器不认操作数位置）；ARM／RISC-V 文件里符号恰好叫 `k1` 作操作数会染成寄存器色（共享扫描器不分架构，x86 里汇编器本身拒 k1 作标签操作数）；Python／Kotlin／C 里变量名 `k1` 不染（寄存器规则只在汇编扫描器里）。**218 新记的**：`push2`／`ccmpe`／`cfcmove`／`cmpexadd`／`aadd`／`urdmsr`／`vpdpwusd`／`vminmaxps`／`vcomxss` 这 141 个词这版蓝绿了；`push2x`／`ccmpex`／`cmpexaddx` 整串黑字不染（plain 扫描器只认整词、没有词干回落）；`cmpccxadd`／`ccmpp`／`ctestp`／`cfcmov` 裸形黑字不染（词不存在或条件码不存在，汇编器不认）；`ccmpe rax, rbx` 里的 `ccmpe` 照染（汇编器要 {dfv=...} 装饰器，着色器不认操作数）；`ccmp` 裸词照旧染（ARM 条件比较词早在表里）；`r16`–`r31` 这版蓝绿了，`r32`／`r0d`／`r16h`／`r016` 黑字不染；ARM／RISC-V 文件里符号恰好叫 `r16` 作操作数会染成寄存器色（共享扫描器不分架构，ARM 只有 r0–r15）；着色器里没有“APX／AVX10 门”的概念——141 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里（汇编器其实也不卡 march）。**219 新记的**：`wrs.nto`／`amocas.w`／`amoswap.b`／`flh`／`fsh`／`lb.aq`／`vqdot.vv`／`cm.push`／`cm.jt` 这 55 个词这版蓝绿了；`wrs.ntox`／`amocas.wx`／`flhx`／`lb.aqx`／`cm.pushx` 整串黑字不染（近似形整串不在表、词干也不在不带点表）；`vabs.v`／`vabd.vv`／`vfncvt.f.f.q`／`vfext.vf2` 黑字不染（汇编器还不认这些扩展的门，等更新的再重探）；`amocas.w.aq` 只染 `amocas.w` 那段、`.aq` 黑字（后缀形不单列进表，AMO 家族老规矩）；`wrs.nto a0`／`cm.jt 32`／`lb.rl` 里的助记符照染（着色器不认操作数，汇编器才卡）；着色器里没有“Zawrs／Zacas 门”的概念——55 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里。**220 新记的**：`cbgt`／`cbhi`／`cbeq`／`cbne`／`cbbgt`／`cbhgt`／`swpp`／`ldclrp`／`ldsetp`／`cmlo`／`cmls` 这 30 个词这版蓝绿了；`cbgtx`／`swppx`／`cmlox` 整串黑字不染（近似形整串不在表、词干也不在不带点表）；`rndr`／`rndrrs` 黑字不染（系统寄存器名，不是助记符）；`autibza`／`pacibza`／`gcssb` 黑字不染（汇编器编不过或拼写不存在，等更新的再重探）；`bc.eq` 整段蓝绿（条件后缀扫描器整段染，不单列进表）；`cbgt x0, x1`（少标签）／`swpp x0, x1, x2, x3, [x4]`（五操作数形）里的助记符照染（着色器不认操作数，汇编器才卡）；着色器里没有“CMPBR／LSE128 门”的概念——30 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里。**221 新记的**：`ldtilecfg`／`tcmmimfp16ps`／`tilemovrow`／`tileloaddrs`／`vaddbf16`／`vcvtph2ibs`／`movrs`／`vbcstnebf162ps` 这 121 个词这版蓝绿了；`vaddbf16x`／`tilemovrowx` 整串黑字不染（近似形整串不在表、词干也不在不带点表）；`bsrinit`／`tilemovcol` 黑字不染（ACE 词，现在的汇编器不认，等更新的再重探）；`ttmmrlfp16ps`／`tilemovrs`／`tdptf32ps`／`vaddsbf16` 黑字不染（拼法不存在）；`movrsb` 黑字不染（AT&T 后缀形，真词是裸 movrs）；`tilemovrow ymm0, tmm1, eax`（ymm 形）／`vcmpbf16 zmm0, zmm1, zmm2, 0`（zmm 目的形）里的助记符照染（着色器不认操作数，汇编器才卡）；着色器里没有“AMX／AVX10.2 门”的概念——121 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里。**222 新记的**：`tbb [pc, r0]`／`itt eq`／`qadd8 r0, r1, r2`／`sg`／`lda r0, [r1]`／`cdp p15, #0, c0, c1, c2, #0`／`aesd.8 q0, q1`／`vadd.s8 q0, q1, q2`／`vctp.8 r0` 这 498 个词这版蓝绿了；`tbbx`／`qadd8x`／`vadx.s8` 整串黑字不染（近似形整串不在表）；`vcvt.f16.f32`／`vsel.f32`／`vdup.64` 黑字不染（复探还是全拒，半精度转换只认 vcvtb／vcvtt 写法）；`pac`／`aut`／`vpt`／`vpst` 黑字不染（现在的汇编器全门拒或形没定罪，等更新的再重探）；`b.w .` 整段蓝绿（带点表整段染）；`tbb r0`（错操作数形）里的 tbb 照染（着色器不认操作数，汇编器才卡）；着色器里没有“A32 门”的概念——498 个词在哪个 march 下开、哪个 march 下不开，着色器一律只看词在不在表里。**223 新记的**：`c0`–`c15`／`mm0`–`mm7`／`cr0`–`cr15`／`dr0`–`dr15`／`st`／`wsp` 这 58 个拼法这版蓝绿了（上面那句“`%st(1)` 里的 st 是黑字”作废）；`c16`／`mm8`／`cr16`／`dr16`／`c00`／`mm07` 黑字不染（超上限／前导零，汇编器不认）；`apsr`／`fpscr`／`nzcv`／`fpcr`／`mstatus` 黑字不染（系统寄存器名整类维持黑字，口径见上）；`tr6`／`xcr0`／`eip`／`st0` 黑字不染（AT&T 拼法编不过或不是操作数寄存器）；`st(8)` 里的 `st` 照染（着色器不看括号里的数字，汇编器才卡）；错架构形照染（RISC-V 文件里的 `c0`、A32 文件里的 `mm0`，共享扫描器不分架构）；操作数位置的同名符号会误染成寄存器色（和 `x0` 一样），行首 `c0:`／`st:` 按标签染。**224 新记的**：`apsr`／`fpscr`／`primask`／`nzcv`／`sp_el0`／`id_aa64pfr0_el1`／`mstatus`／`satp`／`mhartid` 这 210 个系统寄存器名这版蓝绿了（223 那句“系统寄存器名整类维持黑字”作废——这版就是整类那一版）；`eflags`／`rflags`／`xcr0`／`gdtr`／`idtr` 黑字不染（x86 不是操作数寄存器，`ldtr` 是助记符照旧蓝绿）；`mvfr2`／`elr_fiq`／`ustatus`／`sedeleg` 黑字不染（汇编器不认）；`apsrx`／`nzcvx`／`mstatusx` 整串黑字不染（近似形）；大写 `APSR`／`NZCV`／`MSTATUS` 照染；A64 系统名和 RISC-V CSR 只列常用、不是全集，未列的真名（编号 CSR 家族 pmpcfg 一类）仍黑字；错架构形照染（RISC-V 文件里的 `nzcv`），行首 `mstatus:` 按标签染。**225 新记的**：`vttbr_el2`／`icc_iar1_el1`／`apiakeylo_el1`／`gcr_el1`／`dbgbcr0_el1`／`sp_irq` 这 437 个第二批系统寄存器名这版蓝绿了（表总数 647；224 那句“只列常用、未列的真名仍黑字”对这八组作废）；编号 CSR `pmpcfg0`–`pmpcfg15`／`pmpaddr0`–`pmpaddr63`／`hpmcounter3`–`hpmcounter31`／`hpmcounter3h` 这版蓝绿了（224 那句“编号 CSR 家族仍黑字”作废）；`pmpaddr64`／`hpmcounter32`／`hpmcounter2`／`pmpaddr00`／裸 `pmpcfg` 黑字不染（超上限／下限外／前导零／裸前缀，汇编器不认）；`sp_el3`／`icv_iar1_el1`／`ich_elsr_el2`／`apsr_c` 黑字不染（汇编器不认）；`vttbr_el2x` 整串黑字不染（近似形）；大写 `VTTBR_EL2`／`PMPCFG0` 照染；A64 系统名按组补、仍不是全集，八组之外的冷门真名仍黑字；错架构形照染（RISC-V 文件里的 `vttbr_el2`），行首 `pmpaddr0:` 按标签染。**226 新记的**：`.text`／`.globl`／`.section`／`.cfi_startproc`／`.syntax`／`.option`／`.intel_syntax` 这 178 条伪指令这版蓝绿了（以前整类黑字）；`.eq` 黑字不染（不是伪指令，`b.eq` 照旧整段染）；`.string8`／`.list`／`.struct`／`.stabs` 黑字不染（汇编器不认）；`.textx`／`.2bytex` 整串黑字不染（近似形）；`.2byte`／`.inst.n` 整段蓝绿，`.5`／`.L1` 引用黑字；大写 `.TEXT` 照染；段名 `.rodata.str1.1` 只染 `.rodata` 那段；错架构形照染（RISC-V 文件里的 `.syntax`），行首 `.text:` 按标签染。**227 新记的**：`vpst`／`vrintr.f16`／`.secrel32`／`.cfi_window_save` 这 4 个掉队词复活、这版蓝绿了；`vpt`／`autibza`／`pacibza`／`icv_iar1_el1`／`sedeleg`／`bsrinit` 一类仍掉队的 143 个照旧黑字；近似词 `vpstx` 整串黑字，大写 `VPST` 照染。**228 新记的**：`# mov x0` 行首注释、`ret # mov x0` 行尾注释、`@ mov r0` A32 注释这版染灰了，里面的 `mov` 不再蓝绿；`mov w0, #foo`／`mov x0, #42`／`#:lo12:foo` 照旧黑字不灰；`foo@PAGE` 照旧黑字；`1:`／`foo.bar:`／`foo$bar:`／`foo: bar:`／`foo :` 标签定义这版整段蓝绿；`b 1b`／`foo = 42` 照旧黑字；数字各形照旧黑字，`--` 不是汇编注释、后面的词照旧按代码染。**229 新记的**：`section .text`／`global _start`／`msg db "hi"`／`%define XVAL 1`／`%macro M 0`／`mov byte [rax], 1`／`fld st0` 这版蓝绿了（223 那句“`st0` 黑字不染”作废）；`sectionx`／`library foo`／`require foo`／`%definex`／`%clear defalias`／`fld st8` 照旧黑字；`db 10h`／`db 1010b`／`len equ $ - msg` 里的数字和 `$` 照旧黑字；GAS 文件里同名符号（变量叫 `default`／`times`／`byte`）会误染成蓝绿，共享扫描器分不出 GAS 和 NASM；标签独占一行照旧黑字，宏调用名照旧黑字。**230 新记的**：`app.jsx`／`style.scss`／`icon.svg`／`Main.groovy`／`Gemfile`／`.bashrc`／`Jenkinsfile`／`Cargo.lock` 这版打开就是对应语言着色了（以前全黑）；没扩展名的脚本第一行 `#!/usr/bin/env python3` 按 Python 染；`Makefile`／`Dockerfile`／`.gitignore`／`notes.txt` 照旧纯文本；`.h` 照旧 C、`.m` 照旧 Objective-C、`.inc` 这版按汇编染。**231 新记的**：Python 的 `r"\""`、C++ 的 `R"(a "b")"`、SQL 的 `$$a ' b$$`、Swift 的 `#"a " b"#` 这版整段绿、后面的代码照常着色；JavaScript 的 `/"/` 不再吞行（正则本身照旧黑字）；Scala 的 `'sym` 同行后面的代码照常着色；`1'000'000` 里的 `'000'` 不再绿。**232 新记的**：C++ 里 `// 注释 \` 续的那一行这版整段灰、里面的 `int` 不再蓝绿；HTML 的 `<!-->` 后面正文照常着色；PHP 的 `// 注释 ?>` 到此结束、`#[Route('/x')]` 后面的 `function` 照常着色；Ruby 的 `__END__` 后面整段灰；Groovy／JavaScript／Lua 脚本的 shebang 首行整行灰，路径里的词不再误染。**233 新记的**：Python 的 `match`／`case`、Kotlin 的 `value class`、Java 的 `requires`、JavaScript 的 `using`、C++ 的 `co_await`／`override`、C 的 `bool`／`nullptr`／`constexpr`、SQL 的 `OVER (PARTITION BY …)`、PHP 的 `endfor`、Swift 的 `macro`、C# 的 `required`／`file`、Scala 的 `using`／`extension` 这版蓝绿了；Kotlin 的 `typeof`、JavaScript 的 `int`／`long` 当变量名这版黑字；软关键词裸染，同名普通变量（如 Python 的 `match = …`、C# 的 `file` 变量）也会染。**234 新记的**：CSS 的 `nth-child(2n+1)` 里的 `n`、SCSS 变量 `$w: 10px` 里的 `px` 这版黑字（以前误染蓝绿）；Shell 的 `a=(1 2 3)` 首元素、case 后续模式 `2)`／`*)` 这版黑字（以前误染命令色）；数字各形（0x／0b／1_000／1e10／10n／10u8／1j／1..10／日期时间）照旧黑字、后面的关键词照染。**235 新记的**：Rust 的 `#[doc = '[']` 后面的代码这版恢复各自颜色（以前整段吞进属性色），`#[derive(Debug /* ] */)]` 属性整段蓝绿；汇编 `.type foo, @function` 的 `@function` 这版黑字（以前误染注释灰），ARM 真 `@` 注释照旧灰；各语言注解（@Composable／@Override／@State／@interface／@moduledoc／@media／[[nodiscard]]／#[Route]）照旧，后面的关键词照染。**236 新记的**：拼接写的 `#inc\` 换行 `lude <stdio.h>`、`#include_next <stdio.h>`、`#include /*c*/ <stdio.h>` 这版指令蓝绿、头名绿（以前不染或只染半截）；Scala 的 `'{ println("hi") }` 里面的字符串这版绿、`x'` 下一行照常着色（以前整行吞成绿串）；Swift 的 `#if`／`#available`、Rust 的 `vec!`／`macro_rules!`、Elixir 的 `defmacro`、汇编 `.macro`／`%macro`、Shell 的 `foo() {}` 照旧，C# 的 `#region`、Haskell 的 `#ifdef` 照旧黑字。**237 新记的**：Kotlin 的 `Int`／`String`／`List`、Swift 的 `Int`／`String`、Java 的 `String`／`List`、PHP 的 `int`／`string`、C# 的 `String`／`Task`、TypeScript 的 `Promise`／`Record`、C 的 `size_t`、Objective-C 的 `BOOL`／`NSArray`、Ruby 的 `String` 这版蓝绿了（以前黑字）；用户类名 `Foo`、大写变量 `MAX_SIZE` 照旧黑字，Elixir 的 `integer()`、C++ 的 `std::string` 照旧黑字。**238 新记的**：Kotlin 的 `listOf`／`println`、JavaScript 的 `parseInt`、PHP 的 `count`／`strlen`、Swift 的 `print`／`fatalError`、Ruby 的 `gets`／`warn`、Elixir 的 `length`／`hd`、Haskell 的 `putStrLn`／`map`、Scala 的 `println`、C 的 `printf`／`malloc`、Objective-C 的 `NSLog` 这版蓝绿了（以前黑字）；用户函数名 `foo`、普通词 `get`／`set`／`add` 照旧黑字，Go 的 `len`、Rust 的 `println!`、Shell 的 `echo` 照旧蓝绿。**239 新记的**：Ruby 的 `%I[red green]` 这版与 `%i` 同色蓝绿（以前整段黑字、里面的 `class` 反而蓝绿），`%r{class}` 这版整段黑字（以前里面的 `class` 蓝绿）；各语言符号运算符照旧黑字、后面的关键词照染，Kotlin 的 `shl`／`to`、Haskell 的 `div`、C# 的 `and`／`or`／`not`（247 起蓝绿）、Markdown 的 `~~删除线~~` 照旧黑字。**240 新记的**：带 BOM 的文件首行标题／节名／`#include` 这版照染、无扩展名带 BOM 脚本认得出 shebang；CRLF、中文变量名、emoji 照旧；纯 CR 老行尾整份当一行、全角空格不进 YAML／TOML／INI／Markdown 的结构位置（规范只认半角空格）、组合重音符与非 BMP 字母标识符会切碎、Swift 的 emoji 变量名黑字、文件中间的 BOM 不剥、插值 64 层以外颜色可能少染、超长链接目的地与正则不染，都是既有口径或防崩取舍。读取链路还是 UTF-8 单编码：BOM 原样往返，GBK 一类文件打开是乱码、保存会写坏，这版没扩到编码探测。**241 新记的**：YAML 的 tRuE／nUlL 这版黑字（普通字符串）、九种合法拼法照旧蓝绿，C／C++／Objective-C 的 NULL 这版蓝绿、null 照旧黑字；SQL 列名叫 Count／Select 会染（标识符不分大小写）、CSS 值关键词与媒体特性两形都不染、汇编 lock／ptr 黑字、PHP 的 __CLASS__ 黑字、YAML 的 !!str／.inf 黑字、TOML 的 inf／nan 黑字、INI 的 yes／on 黑字、HTML 的 script／style 内容不染，都是既有口径。**242 新记的**：组合标记／ZWNJ／ZWJ／非 BMP 字母这版整词认（240 那句「组合重音符与非 BMP 字母标识符会切碎」作废）；Pc 连接标点、Nl 罗马数字、No 分数仍切碎，emoji 不进标识符（CSS／HTML／Swift 同），组合符在词首不黏、后面的关键词照染，非 BMP 数字在词首不触发整词读，汇编数学数字后的助记符照染，都是既有口径或本版取舍。**243 新记的**：泛型约束／方差词补漏五表（TypeScript 的 out、C# 的 unmanaged／notnull／allows、Swift 的 each、Objective-C 的 __covariant／__contravariant／_Nullable 一家、Python 的 Generic／TypeVar 一家这版蓝绿）；Scala 的 using、Haskell 的 forall 照旧黑字（软关键词），Scala XML 字面量里 class 误染、Elixir 的 @spec 类型名黑字、Kotlin 的 Number／Swift 的 Equatable／Rust 的 Sized／C++ 的 std::string 黑字，都是既有口径或本版取舍。**244 新记的**：结构化格式键名审计九处真 bug修了（JSONC 注释灰、YAML !!str 后 true 黑字、TOML 引号表头整段、INI 转义分隔符与反斜杠续行、XML DOCTYPE 子集整段、HTML title／textarea 内容黑字、CSS var／@property 的 --x 蓝绿与 SCSS／LESS 行注释灰、Markdown 任务框蓝绿、Diff 第二文件头蓝绿）；YAML 复杂键 ? key 不染、多行引号串只染首行、HTML 框架属性 @click 切半、CSS 转义类名切碎（246 已修）、INI 空格分隔不染、Diff 上下文 diff 不支持，都是既有口径或本版取舍。**245 新记的**：模糊／病理输入审计六处真 bug 修了（空定界符原始串未闭合不再冻、反斜杠结尾字符串不越界、ObjC 原始串不重扫、Ruby heredoc 开头行在文件尾无空段、BOM 连排不爆栈、汇编 al／cs 长行线性）；汇编超长行离行首超过 2048 字符的 al／cs 按寄存器染，是防平方耗时的封顶取舍。**246 新记的**：转义序列审计六处真 bug 修了（Lua 的 \z 跨行跳空白、Shell 转义元字符与 heredoc 转义定界符、CSS 转义名字与 url 转义、Markdown 强调内转义标记、Rust 的 c/cr 字符串前缀、INI 双引号值转义）；Java Unicode 预翻译、SQL 的 MySQL 方言、汇编 NASM/GAS 引号方言冲突记限制。**247 新记的**：模式匹配／解构审计三处漏染修了（Java 守卫 when、C# 模式组合子 and/or/not 与守卫 when、Haskell 守卫 otherwise 蓝绿）；239 那句「C# 的 and/or/not 照旧黑字」作废；软关键词裸染/黑字、绑定名与用户类型名黑字记限制。**248 新记的**：注释嵌套／文档注释审计三处截断修了（Swift 插值洞与原始串插值、Ruby 插值洞跳注释，字符串不再提前结束）；SQL 方言嵌套/井号、JS 的 HTML 式注释、INI 行内注释、MASM 的 COMMENT 块记限制。**249 新记的**：标签／跳转审计补了 SQL 九个跳转/循环词（GOTO/BREAK/CONTINUE/EXIT/LEAVE/ITERATE/LOOP/WHILE/FOR 蓝绿，同名列名也会染）；标签名上色口径维持既有、C++ [[fallthrough]] 属性名黑字记限制。**250 新记的**：宏／元编程审计修了 Haskell 名字引用误染绿（'makeValue 黑字、''Bool 的 Bool 蓝绿、字符 'x' 照旧绿），补了 SQL 十四个存储过程词与 Ruby 十二个元编程词（同名列名/普通方法也会染）；Scala 软关键词、Rust 片段说明符黑字记限制。**251 新记的**：异步／并发审计补了五十个同组漏染词（Kotlin 协程十七词、各语言并发类型、SQL 的 START／WORK 蓝绿，同名普通名也会染）；Elixir 模块名、PHP 类名、C++ std:: 名字黑字记限制。**252 新记的**：异常／错误处理审计补了一百二十一个同组漏染词（Kotlin 的 catch/finally、Python 内置异常三十九词、Scala 的 Success/Failure、SQL 的 GET DIAGNOSTICS 蓝绿，同名普通名也会染）；PHP 类名、C++ std:: 名字、Rust 方法名黑字记限制。**253 新记的**：类／接口／继承审计修了 Java 的 non-sealed 半截染（整段蓝绿、non 变量照旧黑字），补了三十八个同组漏染词（Ruby 可见性九词、SQL 的 CREATE 骨架二十七词、Python 的 NamedTuple、Objective-C 的 @package 蓝绿，同名普通名也会染）；软词／上下文词黑字记限制。**254 新记的**：函数／闭包审计补了十七个同组漏染词（SQL 的 CREATE FUNCTION 骨架十一词、Rust 的 Fn/FnMut/FnOnce、Objective-C 的 NS_INLINE 与导出宏蓝绿，同名普通名也会染）；软词／隐式参数名黑字记限制。**255 新记的**：变量／声明审计修了 SQL 变量名误染（@count/:count 黑字、COUNT 与 ::int 照染）、补了 Lua 的 <const>/<close> 属性形与 Objective-C 六个声明词蓝绿；属性词与常用名上下文词黑字记限制。**256 新记的**：控制流审计补了 SQL 的 ELSEIF/ELSIF/REPEAT/UNTIL/FOREACH、Haskell 的 return/when/unless/guard/forever、Ruby 的 throw/catch 蓝绿；软词与库形黑字记限制。**257 新记的**：导入／模块审计补了 SQL 的 USE、C# 的 alias、JS/TS 的 require、Python 的 __all__/__name__ 蓝绿；软词与常用名黑字记限制。**258 新记的**：字符串插值／模板审计修了 Python f/t 洞、PHP 复杂形洞、Shell 双引号展开、Swift 洞内 raw/正则、Groovy 洞内 slashy、Scala 嵌套前缀、Ruby 洞内正则、Kotlin 多美元前缀，整串绿；Ruby 洞内 heredoc 正文不绿记限制。**259 新记的**：集合／字面量审计补了 Kotlin 数组/集合构造、C++ 标准集合类型、SQL ARRAY 一家、Objective-C @YES/@NO、Java/C#/TypeScript/Elixir/Lua 集合词蓝绿；Kotlin/Scala 范围词黑字记限制。**260 新记的**：正则审计修了 ++/-- 后除法吞行、Swift 主代码正则不跳过、Ruby 多行与参数正则、JS v 标志嵌套类，补了各语言 Regex/Pattern/preg_*/SIMILAR 蓝绿；块后正则、Shell 裸正则内词、模块名黑字记限制。**261 新记的**：类型转换／转型审计补了各语言转换方法蓝绿（Kotlin toInt、Java parseInt、C++ stoi、ObjC __bridge、Rust parse、Go strconv、C# Convert、Ruby to_i、Scala asInstanceOf、Haskell fromIntegral、Elixir to_string、SQL TRY_CAST 一家）；特征名、模块名、Shell -i 标志黑字记限制。**262 新记的**：内存／指针审计补了各语言内存词蓝绿（C alloca、C++ unique_ptr/make_shared、ObjC alloc/release、Rust drop/NonNull、Go unsafe.Pointer、C# Span/GC、Swift withUnsafePointer、JS WeakMap、Ruby freeze、Haskell IORef/nullPtr、Elixir make_ref 一家）；Nil、模块名、Rust ptr/read/write 黑字记限制。**263 新记的**：测试／断言审计补了各语言断言词蓝绿（Kotlin assert/assertEquals、Java Assertions、C/C++ assert 与 EXPECT_EQ、ObjC NSAssert/XCTAssert、Go t.Error、Python assertEqual、JS describe/it/expect、C# [Fact]/Assert.Equal、Swift XCTAssert、Ruby describe/it、Haskell shouldBe、Elixir assert、SQL ASSERT 一家）；Go Example 前缀、模块名、C# 属性方括号黑字记限制。**264 新记的**：日期／时间审计补了各语言时间词蓝绿（Kotlin/Java LocalDate/Instant、JS Temporal/performance、Python datetime/timedelta、Rust Duration/Utc、Go time.Now/time.Second、C++ chrono/steady_clock、ObjC NSDateFormatter、Swift DateFormatter/Calendar、C# TimeSpan/DateOnly、PHP DateTime/microtime、Ruby Time/1.day、Haskell UTCTime/getCurrentTime、Elixir Date/utc_today、SQL EXTRACT/AT TIME ZONE 一家）；YAML/TOML 裸日期、CSS 单位、C++ 1s 后缀、now/today 与模块名黑字记限制。**265 新记的**：模糊／病理输入复检第二轮修了五类真毛病（PHP／Ruby 百分号与正则／Swift 原始串深嵌套插值不再闪退、YAML 锚点／标签链不再闪退、Swift 井号串／Kotlin 与 C# 美元串长行不再冻、Objective-C @encode 括号与 Markdown 参考标签长行封顶）；插值 64 层外颜色可能漂移、@encode 括号超过 2048 字符内层按普通代码扫、Markdown 参考标签超过 1024 字符不染、Ruby 正则超过 2048 字符后段按普通代码扫，都是防崩封顶取舍。**266 新记的**：文件／IO 审计补了十九种语言的 IO 词（File／Path／流类型／stdin／stdout／print 家族）；同名普通类／函数会跟着蓝绿，包名／模块名（os／fmt／sys／std）和 JS 的 log／error 方法名、Elixir 的 read／write 照旧黑字，SQL COPY／LOAD DATA 与 Shell 重定向照旧不染。**267 新记的**：网络／HTTP 审计补了十九种语言的网络词（OkHttpClient／fetch／WebSocket／socket／curl 家族）；同名普通类／函数会跟着蓝绿，包名／模块名（http／net／std／java）和通用小写 get／post／request／client／server 照旧黑字，URL 字符串内部不单独染协议／域名。**268 新记的**：序列化／JSON 审计补了二十组序列化词（Json／JSON.stringify／json.dumps／Marshal／Codable／JsonSerializer 家族）；同名普通类／函数会跟着蓝绿，包名／模块名（json／xml／gob／std）和通用小写 encode／decode／parse／dump／load 照旧黑字，Go 的 struct tag 内部不单独染键名，SQL 的 ->／->> 不染。**269 新记的**：加密／哈希审计补了二十组加密词（MessageDigest／crypto.subtle／hashlib.sha256／Sum256／SHA256／hash_hmac 家族）；同名普通类／函数会跟着蓝绿，包名／模块名（Go 的 sha256／aes／cipher／rand）和通用小写 hash／random／encrypt／decrypt／digest 照旧黑字，Python 的 cryptography／Fernet、C 的 libsodium、Ruby 的 BCrypt、Elixir 的 Plug.Crypto、SQL 的 ENCRYPT／DECRYPT 只确认不染。**270 新记的**：数学函数审计补了二十组数学词（sin／Math.PI／math.sin／math.Pi／M_PI／SIN 家族）；同名普通类／函数会跟着蓝绿，包名／模块名（Go 的 math／big／rand、Rust 的 std）和单字母 E／e、Ruby／Dart 的 x.abs 方法形、JS／Lua 的 random 照旧黑字，CSS 的 calc 值函数名照旧黑字，汇编 fsin／fcos 黑字。**271 新记的**：字符串函数审计补了二十组字符串词（trim／StringBuilder／s.strip／strings.Contains／mb_strlen／CHARINDEX 家族）；同名普通类／函数会跟着蓝绿，包名／模块名（Go 的 strings、Rust 的 std）和 JS 的 at、length／len／bytes／count、Go 的 Builder 照旧黑字，Shell 参数展开整段字符串色不单独染里面。**272 新记的**：进程／系统审计补了十九组进程词（ProcessBuilder／process.argv／os.environ／exec.Command／shell_exec／getEnv 家族）；同名普通类／函数会跟着蓝绿，包名／模块名（Go 的 os／exec／runtime、Rust 的 std）和 env／run／start／open／cmd／arg 照旧黑字，Shell 特殊变量与命令替换整段字符串色不单独染里面。**273 新记的**：集合方法审计补了二十组集合方法词（map／groupBy／stream／Object.keys／append／slices.Sort／Select／Enum.map 家族）；同名普通类／函数会跟着蓝绿，包名／模块名（Go 的 slices／maps、Rust 的 std）和 Kotlin／Java 的 add／remove、at／len／size 照旧黑字，Shell 数组展开整段字符串色不单独染里面。**274 新记的**：事件／回调审计补了十九组事件词（SharedFlow／addEventListener／WithCancel／channel／EventHandler／GenServer 家族）；同名普通类／函数会跟着蓝绿，包名／模块名（Go 的 context／sync、Rust 的 std）和 JS 的 signal、Python 的 register 照旧黑字。**275 新记的**：数据库审计补了十九组数据库词（SQLiteDatabase／indexedDB／localStorage／DB／Connection／SqlConnection／ApplicationRecord 家族）；同名普通类／函数会跟着蓝绿，包名／模块名和只确认形专有词照旧黑字。**276 新记的**：UI／框架审计补了十一组UI 词（remember／Column／useState／Tk／QWidget／UIViewController／VStack／Form／StatelessWidget 家族）；同名普通类／函数会跟着蓝绿，包名／模块名和只确认形专有词照旧黑字。**277 新记的**：日志审计补了十六组日志词（Log／Timber／console 家族／logging／slog／syslog／spdlog／os_log／LogInformation／error_log／Logger／debugPrint／trace 家族）；同名普通类／函数会跟着蓝绿，包名／模块名和只确认形专有词照旧黑字。**278 新记的**：反射审计补了十六组反射词（KClass／getDeclaredMethod／Reflect／Proxy／inspect／ValueOf／TypeId／type_info／NSClassFromString／Mirror／Activator／ReflectionClass／send／runtimeType／metaClass／Typeable／apply 家族）；同名普通类／函数会跟着蓝绿，包名／模块名和只确认形专有词照旧黑字。**279 新记的**：图形审计补了十二组图形词（Canvas／drawRect／getContext／fillRect／ImageDraw／NewRGBA／glBegin／SDL_Init／CGContextRef／UIImage／Graphics／SKCanvas／imagecreate／Imagick／CustomPaint 家族）；同名普通类／函数会跟着蓝绿，包名／模块名和只确认形专有词照旧黑字。**280 新记的**：注释／文档复检修了 SQL 条件注释内字符串／内嵌块提前结束吞代码一处；文档标签与 TODO 不单独上色，Go／TS 指令、Haskell pragma、C# #region、SQL 条件注释整段灰／黑照旧。**281 新记的**：空安全审计补了十三组空安全词（Kotlin／Java／TS／Rust／Scala／Haskell／Swift／C#／C++／ObjC／Ruby／SQL／CSS）；同名普通空安全词会蓝绿，Java 的 of／empty、C# 的 Value、C++ 的 value、CSS 普通值照旧黑字。**282 新记的**：字面量前缀／后缀复检修了 SQL q 引号吞代码一处与六处半染（SQL N／B／X／U&／字符集前缀、Rust b'x'、Shell $"…"、PHP b"…"、Haskell 准引用、C++ UDL 后缀）；C 家族前缀字母与 ObjC 的 @、数字后缀、CSS #色、YAML 标签锚点、TOML 日期、HTML 实体照旧黑字。**283 新记的**：函数式／迭代审计补了十七组迭代词（Kotlin sequence／yield、Java Iterator／Collectors、JS iterator／next、Python itertools 家族、Rust iter_mut／chain、Scala flatMap／foldRight、Haskell cycle、Ruby inject、Swift compactMap、C# Aggregate／IEnumerator、Elixir Stream、C++ cbegin／advance）；JS done／value、模块名、C begin／end、SQL NEXT、Shell seq 照旧黑字。**284 新记的**：格式化输出审计补了十六组格式化词（C vsprintf、C++ setw／fixed／std::format、Java Formatter、JS toFixed、Go Sprint、C# FormattableString、PHP number_format、Dart toStringAsFixed、SQL FORMAT／TO_CHAR）；Swift format: 标签、模块名、Dart NumberFormat 照旧黑字。**285 新记的**：排序与比较审计补了十七组排序词（Kotlin Comparable／sortedDescending、Java Comparator、Rust sort_unstable／binary_search、C++ stable_sort／lower_bound、Go Slice／Search、C# BinarySearch、PHP uasort）；Kotlin min／max 裸形、Ruby <=>、包名照旧黑字。**286 新记的**：随机与 UUID 审计补了二十组随机词（Kotlin Random／nextInt、Java ThreadLocalRandom、Python randint／uuid4、Rust gen_range／new_v4、Go Intn／Shuffle、C++ mt19937、PHP mt_rand、SQL RAND／NEWID）；Kotlin Default、Dart secure、包名／模块名照旧黑字。**287 新记的**：路径与 URL 审计补了十八组路径词（Kotlin absolutePath、Java URLEncoder、Python PurePath／quote、Rust canonicalize、Go Clean、C++ path／canonical、PHP parse_url、Haskell takeExtension）；parent／name／href／scheme、包名／模块名照旧黑字。**288 新记的**：编码与字符集审计补了十七组编码词（Kotlin Base64／Charsets、Java StandardCharsets／HexFormat、Python urlsafe_b64encode／hexlify、Go StdEncoding、C# ToBase64String、PHP bin2hex、SQL TO_BASE64）；UpperCase／Default／char、包名／模块名照旧黑字。**289 新记的**：环境与配置审计补了十七组环境词（Kotlin setProperty、Python ArgumentParser、Rust env var／args_os、Go flag.String、C# GetCommandLineArgs、PHP ini_get、C argc／argv）；args／arg／Bundle、包名／模块名照旧黑字。**290 新记的**：原子与锁审计补了十九组原子／锁词（Kotlin AtomicInteger／withLock、Java ReentrantLock、Python threading.Lock、Rust AtomicUsize／SeqCst、Go RWMutex／AddInt64、C# Interlocked、C atomic_fetch_add）；wait／notify／lock／unlock 小写通用词、包名／模块名照旧黑字。**291 新记的**：压缩与归档审计补了十八组压缩词（Kotlin ZipInputStream／ZipEntry、Java Deflater、Python ZipFile／make_archive、Rust GzEncoder／ZipArchive、Go BestCompression、C# ZipArchive、C compress／crc32）；Archive／create／extract／Header 通用词、包名／模块名／crate 名照旧黑字。**292 新记的**：流与缓冲审计补了十八组流词（Kotlin ByteArrayInputStream／StringReader、Java DataInputStream／Closeable、Python BytesIO／StringIO、JS ReadableStream／TransformStream、Rust Cursor／Seek、Go Buffer／Builder、Swift InputStream、Dart StreamSubscription、C# Stream、PHP stream_context_create、Groovy BufferedReader、C fseek／EOF）；read／write／input／output 小写通用词、包名／模块名照旧黑字。**293 新记的**：队列与栈审计补了十六组队列词（Kotlin ArrayDeque／Queue、Java BlockingQueue／Stack、Python deque／heappush、JS queueMicrotask、Rust BinaryHeap、Go PushBack、Swift OperationQueue、Dart Queue／ListQueue、C# PriorityQueue／Enqueue、PHP SplQueue、Groovy ArrayDeque、ObjC NSOperationQueue）；push／pop／peek／offer／poll 通用操作词、包名／模块名照旧黑字。
- **数字和类型名这版还是不染**：`mov x0, #0x10` 里的 x10、`mov x0, #42` 里的 42 都是黑字；标号引用（`b .L1`／`b 1b`）也不染，只有标号定义（`foo:`、`.L1:`、`1:`、`foo.bar:`）才染。
- **单测**：1952 例全过（SyntaxLanguageTest 1019 例＋SyntaxLanguageHealthTest 3 例＋SyntaxLanguageImageLoadTest 3 例＋SyntaxLanguageDiTest 3 例＋SyntaxLanguagePdfTest 3 例＋SyntaxLanguageRxTest 3 例＋SyntaxLanguageWebTest 3 例＋SyntaxLanguageQrTest 3 例＋SyntaxLanguageAudioTest 3 例＋SyntaxLanguageContactTest 3 例＋SyntaxLanguageBioTest 3 例＋SyntaxLanguageShareTest 3 例＋SyntaxLanguageWorkTest 3 例＋SyntaxLanguagePermTest 3 例＋SyntaxLanguageLinkTest 3 例＋SyntaxLanguageUpdateTest 3 例＋SyntaxLanguageCrashTest 3 例＋SyntaxLanguageFlagTest 3 例＋SyntaxLanguageMqTest 3 例＋SyntaxLanguageSearchTest 3 例＋SyntaxLanguageVideoTest 3 例＋SyntaxLanguageAuthTest 3 例＋SyntaxLanguageCloudTest 3 例＋SyntaxLanguagePrefsTest 3 例＋SyntaxLanguagePickerTest 3 例＋SyntaxLanguageImeTest 3 例＋SyntaxLanguageThemeTest 3 例＋SyntaxLanguageWindowTest 3 例＋SyntaxLanguageGestureTest 3 例＋SyntaxLanguageNetStateTest 3 例＋SyntaxLanguageDeviceTest 3 例＋SyntaxLanguageLifecycleTest 3 例＋SyntaxLanguageDisplayTest 3 例＋SyntaxLanguageI18nTest 3 例＋SyntaxLanguageMediaSessionTest 3 例＋SyntaxLanguageWidgetTest 3 例＋SyntaxLanguageShortcutTest 3 例＋SyntaxLanguageAlarmTest 3 例＋SyntaxLanguageScreenRecordTest 3 例＋SyntaxLanguageAssistantTest 3 例＋SyntaxLanguageHomeTest 3 例＋SyntaxLanguageCarTest 3 例＋SyntaxLanguageWearTest 3 例＋SyntaxLanguageTvTest 3 例＋SyntaxLanguageFoldTest 3 例＋SyntaxLanguageStylusTest 3 例＋SyntaxLanguageGamepadTest 3 例＋SyntaxLanguageScannerTest 3 例＋SyntaxLanguageWalletTest 3 例＋SyntaxLanguageBackupTest 3 例＋SyntaxLanguageTelephonyTest 3 例＋SyntaxLanguageNearbyTest 3 例＋SyntaxLanguageAutofillTest 3 例＋SyntaxLanguageWallpaperTest 3 例＋SyntaxLanguageInputTest 3 例＋SyntaxLanguageGeofenceTest 3 例＋SyntaxLanguageVpnTest 3 例＋SyntaxLanguageUsageTest 3 例＋SyntaxLanguageTelecomTest 3 例＋SyntaxLanguageDeviceAdminTest 3 例＋SyntaxLanguageDreamTest 3 例，v0.1.377 的 1949＋3 新例；新例拆到新测试类，旧类已撞 JVM 类大小上限）。

## 真机验什么

- .kt 写 DreamService、onDreamingStarted；.java 写 AmbientLifecycleObserver、ACTION_DREAM_SETTINGS：蓝绿，dream／ambient 照旧黑字，AmbientModeSupport 本来蓝绿。
- .js 写 WakeLockSentinel、DreamService；.swift 写 ScreenSaverView、animateOneFrame：WakeLockSentinel 蓝绿，DreamService／ScreenSaverView 照旧黑字。
- .dart 写 WakelockPlus、DreamService；.cs 写 SystemParametersInfo、SPI_GETSCREENSAVEACTIVE：WakelockPlus 本来蓝绿，SystemParametersInfo 照旧黑字。
- .scala 写 DreamService、onDreamingStarted；.groovy 写 DreamService、onDreamingStarted：蓝绿。
- .m 写 ScreenSaverView、animateOneFrame：照旧黑字，foundation 照旧黑字。
- .py 写 DreamService、dream：照旧黑字，Tk／socket 本来蓝绿。
- .html 写 data-dream、lang；.s 写 lock inc、fsin：照旧。
- ⋮ → 语法三十四行不变，手动切任意语言能着色、切纯文本能全黑、切回自动颜色回来。
- 打开 248 的注释样例：.swift 带注释插值的字符串、.rb 插值里带井号注释的字符串整串绿照旧。
- 打开 247 的模式样例：.java 的守卫 when、.cs 的 is not null 与 and、.hs 的 otherwise 照旧蓝绿。
- 打开 246 的转义样例：.lua 的 \\z 跨行串、.sh 的 echo \\\"hi\\\"、.css 的 .a\\:b、.rs 的 cr#\"...\"# 照旧。
- 打开 245 的病理样例：.cpp 写 R\"(abc 不冻、.mm 原始串整段绿照旧。
- 打开 244 的结构化样例：.jsonc 注释灰、.yaml 的 !!str 后 true 黑字、.css 的 var(--x) 蓝绿照旧。
- 打开 243 的泛型样例：.ts 的 out、.cs 的 unmanaged、.py 的 Generic 照旧蓝绿。
- 打开 242 的标识符样例：.py 的 cafe+组合重音+class 全黑、print 蓝绿照旧。
- 打开 241 的大小写样例：.yaml 的 TRUE 蓝绿、tRuE 黑字，.c 的 NULL 蓝绿、null 黑字照旧。
- 打开 240 的编码样例：带 BOM 的 .md 首行 # 标题照旧蓝绿、无扩展名带 BOM 脚本认得出 shebang。
- 打开 239 的运算符样例：Ruby 的 %I[red green] 与 %i 同色、%r{class} 整段黑字照旧。
- 打开 238 的内置函数样例：Kotlin 的 listOf／println、JavaScript 的 parseInt、PHP 的 count 照旧蓝绿。
- 打开 237 的类型名样例：Kotlin 的 Int／List、Swift 的 String、PHP 的 int 照旧蓝绿。
- 打开 236 的预处理样例：拼接的 #include、#include_next、Scala 引号宏照旧。
- 打开 235 的注解样例：Rust 的 #[doc = '[']、汇编 .type foo, @function 照旧。
- 打开 234 的数字样例：CSS 的 nth-child(2n+1) 里的 n、SCSS 变量 $w: 10px 里的 px 照旧黑字，Shell 的 a=(1 2 3) 首元素、case 后续模式照旧黑字。
- 打开 233 的关键词样例：Python 的 match／case、Kotlin 的 value、C++ 的 co_await、C 的 bool 照旧蓝绿，Kotlin 的 typeof、JavaScript 的 int 照旧黑字。
- 打开 232 的注释样例：C++ 的 // 续行注释、HTML 的 <!-->、PHP 的 #[Route('/x')]、Ruby 的 __END__ 照旧。
- 打开 230 的映射样例：app.jsx／style.scss／icon.svg／Main.groovy／Gemfile／.bashrc 打开照旧对应语言着色，Makefile 照旧纯文本。
- 打开 229 的 NASM 样例（hidden/ci-0.1.229/test-highlight-nasm229.asm）：section／global／db／%define／byte／st0 蓝绿照旧。
- 打开 226 的伪指令样例（hidden/ci-0.1.226/test-highlight-directive226-a64.s／-arm.s／-rv.s／-x86.s）：.text／.globl／.section／.type／.size／.cfi_startproc／.syntax／.option／.intel_syntax 照旧蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  .text
  .globl strag_demo
  .cfi_startproc
  .cfi_window_save
      mov x0, #1
      ret
  .cfi_endproc
  vpst
  vrintr.f16 s0, s1
  autibza
  ```
  .text／.globl／.cfi_startproc／.cfi_window_save／mov／x0／ret／.cfi_endproc／vpst／vrintr.f16 蓝绿，autibza 整串黑字（仍掉队）。
- 打开 226 的伪指令样例（hidden/ci-0.1.226/test-highlight-directive226-a64.s／-arm.s／-rv.s／-x86.s）：.text／.globl／.section／.type／.size／.cfi_startproc／.syntax／.option／.intel_syntax 蓝绿。
- 打开 225 的系统寄存器名第二批样例（hidden/ci-0.1.225/test-highlight-sysreg225-a64.s／-rv.s／-a32.s）：vttbr_el2／icc_iar1_el1／pmpaddr0／hpmcounter3／sp_irq 照旧蓝绿，其中的 .text／.globl 这次也蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  .text
  .globl dir_demo
  .type dir_demo,@function
  dir_demo:
  .cfi_startproc
      mov x0, #1
      b.eq dir_demo
      ret
  .cfi_endproc
  .size dir_demo, .-dir_demo
  .section .rodata.str,"a"
  .asciz "hi"
  .eq foo, 1
  ```
  .text／.globl／.type／dir_demo／.cfi_startproc／mov／x0／b.eq／ret／.cfi_endproc／.size／.section／.rodata／.asciz 蓝绿，字符串绿，.eq 整串黑字。
- 打开 225 的系统寄存器名第二批样例（hidden/ci-0.1.225/test-highlight-sysreg225-a64.s／-rv.s／-a32.s）：vttbr_el2／icc_iar1_el1／apiakeylo_el1／gcr_el1／pmpcfg0／pmpaddr63／hpmcounter3／sp_irq 蓝绿。
- 打开 224 的系统寄存器名样例（hidden/ci-0.1.224/test-highlight-sysreg224-a64.s／-rv.s）：nzcv／sp_el0／mstatus／satp 照旧蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  sysreg2_demo:
      mrs x0, vttbr_el2
      mrs x0, icc_iar1_el1
      csrr a0, pmpaddr0
      csrr a0, hpmcounter3
      csrr a0, pmpaddr64
      mov %eflags, %rax
      ret
  ```
  mrs／x0／vttbr_el2／icc_iar1_el1／csrr／a0／pmpaddr0／hpmcounter3／mov／rax／ret 蓝绿，pmpaddr64／eflags 整串黑字。
- 打开 224 的系统寄存器名样例（hidden/ci-0.1.224/test-highlight-sysreg224-a32.s／-a64.s／-rv.s／-x86.s）：apsr／fpscr／primask／nzcv／sp_el0／id_aa64pfr0_el1／mstatus／satp／mhartid 蓝绿，x86 样例里 pushfq／cr0 蓝绿。
- 打开 223 的寄存器审计样例（hidden/ci-0.1.223/test-highlight-reg223-a32.s／-a64.s／-rv.s）：c0／wsp／mm0 照旧蓝绿，其中的 apsr／nzcv／mstatus 这次也蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  sysreg_demo:
      mrs r0, apsr
      vmrs r0, fpscr
      mrs x0, nzcv
      mrs x0, sp_el0
      csrr a0, mstatus
      mov %eflags, %rax
      bx lr
  ```
  mrs／r0／apsr／vmrs／fpscr／x0／nzcv／sp_el0／csrr／a0／mstatus／mov／rax／bx 蓝绿，eflags 整串黑字。
- 打开 223 的寄存器审计样例（hidden/ci-0.1.223/test-highlight-reg223-a32.s／-a64.s／-x86.s／-rv.s）：c0／c15／wsp／mm0／mm7／cr0／dr7／st 蓝绿，apsr／nzcv／mstatus 黑字。
- 打开 222 的 A32 余组样例（hidden/ci-0.1.222/test-highlight-a32rest222-v7t.s）：498 个新词照旧全蓝绿，cdp 行的 c0／c1／c2 这次也蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  reg_demo:
      cdp p15, #0, c0, c1, c2, #0
      mrs r0, apsr
      mov wsp, w0
      movq %mm0, %mm1
      mov %cr0, %rax
      fld %st(1)
      bx lr
  ```
  cdp／p15／c0／c1／c2／mrs／r0／wsp／w0／movq／mm0／mm1／cr0／rax／fld／st／bx 蓝绿，apsr 整串黑字。
- 打开 222 的 A32 余组样例（hidden/ci-0.1.222/test-highlight-a32rest222-v7t.s 363 词、-v8a.s 60 词、-m81.s 75 词）：498 个新词全蓝绿，r0／q0／s0 照旧。
- 打开 221 的 AMX／AVX10.2 样例（hidden/ci-0.1.221/test-highlight-amxavx10221.s）：121 个新词照旧全蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  a32_demo:
      tbb [pc, r0]
      itt eq
      moveq r0, r1
      qadd8 r0, r1, r2
      sg
      lda r0, [r1]
      aesd.8 q0, q1
      vadd.s8 q0, q1, q2
      vcvt.f16.f32 q0, q1
      vpt eq
      tbbx [pc, r0]
      bx lr
  ```
  tbb／itt／moveq／qadd8／sg／lda／aesd.8／vadd.s8／bx 蓝绿，vcvt.f16.f32／vpt／tbbx 整串黑字。
- 打开 221 的 AMX／AVX10.2 样例（hidden/ci-0.1.221/test-highlight-amxavx10221.s）：121 个新词全蓝绿，tmm0／zmm0／ymm0 照旧。
- 打开 220 的 A64 近年扩展样例（hidden/ci-0.1.220/test-highlight-a64recent220.s）：30 个新词照旧全蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  recent_demo:
      ldtilecfg [rax]
      tcmmimfp16ps tmm0, tmm1, tmm2
      tilemovrow zmm0, tmm1, eax
      vaddbf16 zmm0, zmm1, zmm2
      vcvtph2ibs zmm0, zmm1
      movrs rax, [rbx]
      bsrinit
      ttmmrlfp16ps zmm0, tmm1, tmm2
      vaddbf16x zmm0, zmm1, zmm2
      ret
  ```
  ldtilecfg／tcmmimfp16ps／tilemovrow／vaddbf16／vcvtph2ibs／movrs 蓝绿，bsrinit／ttmmrlfp16ps／vaddbf16x 整串黑字。
- 打开 220 的 A64 近年扩展样例（hidden/ci-0.1.220/test-highlight-a64recent220.s）：30 个新词全蓝绿，x0／w0 照旧。
- 打开 219 的 RISC-V 近年扩展样例（hidden/ci-0.1.219/test-highlight-riscvrecent219.s）：55 个新词照旧全蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  recent_demo:
      cbgt x0, x1, recent_demo
      cbbgt w0, w1, recent_demo
      swpp x0, x1, [x2]
      ldclrp x0, x1, [x2]
      cmlo v0.8b, v1.8b, v2.8b
      bc.eq recent_demo
      mrs x0, rndr
      autibza x0
      cbgtx x0, x1, recent_demo
      ret
  ```
  cbgt／cbbgt／swpp／ldclrp／cmlo 蓝绿，bc.eq 整段蓝绿，rndr／autibza／cbgtx 整串黑字。
- 打开 219 的 RISC-V 近年扩展样例（hidden/ci-0.1.219/test-highlight-riscvrecent219.s）：55 个新词全蓝绿，a0／fa0 照旧。
- 打开 218 的 x86 近年扩展样例（hidden/ci-0.1.218/test-highlight-x86recent218.s）：141 个新词照旧全蓝绿，r16／r31d 蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  recent_demo:
      wrs.nto
      amocas.w a0, a1, (a2)
      amocas.w.aq a0, a1, (a2)
      amoswap.b a0, a1, (a2)
      flh fa0, 0(a0)
      lb.aq a0, (a1)
      cm.push {ra}, -16
      vabs.v v1, v2
      wrs.ntox
      ret
  ```
  wrs.nto／amocas.w／amoswap.b／flh／lb.aq／cm.push 蓝绿，amocas.w.aq 只染词干那段，vabs.v／wrs.ntox 整串黑字。
- 打开 218 的 x86 近年扩展样例（hidden/ci-0.1.218/test-highlight-x86recent218.s）：141 个新词全蓝绿，r16／r31d 蓝绿，rax／rbx 照旧。
- 打开 217 的掩码寄存器样例（hidden/ci-0.1.217/test-highlight-mask217.s）：k0–k7 照旧全蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  recent_demo:
      push2 rax, rbx
      ccmpe{dfv=of} rax, rbx
      cmpexadd [rax], rbx, rcx
      aadd [rax], rbx
      mov r16, rax
      mov r32, rax
      cmpccxadd [rax], rbx, rcx
      ret
  ```
  push2／ccmpe／cmpexadd／aadd／r16 蓝绿，r32／cmpccxadd 整串黑字。
- 打开 217 的掩码寄存器样例（hidden/ci-0.1.217/test-highlight-mask217.s）：k0–k7 全蓝绿，{k1}{z} 里 k1 蓝绿，KMOVW K7 大写蓝绿，zmm／eax 照旧。
- 打开 216 的 AVX-512 第九片样例（hidden/ci-0.1.216/test-highlight-avx512216.s）：58 个词照旧蓝绿，k1 这次也蓝绿了。
- 打开一段手写的样例贴进 .s：
  ```
  mask_demo:
      kmovw k1, eax
      kaddb k1, k2, k3
      vaddps zmm0{k1}{z}, zmm1, zmm2
      kmovw k8, eax
      kmovw k00, eax
      ret
  ```
  k1／k2／k3 蓝绿，k8／k00 整串黑字。
- 打开 216 的 AVX-512 第九片样例（hidden/ci-0.1.216/test-highlight-avx512216.s）：58 个新词全蓝绿，zmm／xmm／ymm 蓝绿，k1 黑字。
- 打开一段手写的样例贴进 .s：
  ```
  avx512_demo:
      vaddph zmm0, zmm1, zmm2
      vcmpph k1, zmm1, zmm2, 0
      vfmadd132ph zmm0, zmm1, zmm2
      vfpclassph k1, zmm1, 0
      vscalefsh xmm0, xmm1, xmm2
      vaddphx zmm0, zmm1, zmm2
      vcmph k1, zmm1, zmm2, 0
      ret
  ```
  新词蓝绿，vaddphx／vcmph 整串黑字，k1 黑字。
- 打开 215 的 AVX-512 第八片样例（hidden/ci-0.1.215/test-highlight-avx512215.s）：26 个新词全蓝绿，zmm／xmm／ymm 蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  avx512_demo:
      vsha512msg1 ymm0, xmm1
      vsm3rnds2 xmm0, xmm1, xmm2, 0
      vsm4key4 zmm0, zmm1, zmm2
      vcvtph2dq zmm0, ymm1
      vcvtph2psx zmm0, ymm1
      vsha512msg1x ymm0, xmm1
      vcvtph2dqx zmm0, ymm1
      ret
  ```
  新词蓝绿，vsha512msg1x／vcvtph2dqx 整串黑字。
- 打开 214 的 AVX-512 第七片样例（hidden/ci-0.1.214/test-highlight-avx512214.s）：29 个新词全蓝绿，zmm／xmm／ymm 蓝绿。
- 打开一段手写的样例贴进 .s：
  ```
  avx512_demo:
      vprold zmm0, zmm1, 8
      vpsravw zmm0, zmm1, zmm2
      vpsraq zmm0, zmm1, 8
      vcvtps2udq zmm0, zmm1
      vcvtqq2pd zmm0, zmm1
      vproldx zmm0, zmm1, 8
      vcvtps2udqx zmm0, zmm1
      ret
  ```
  新词蓝绿，vproldx／vcvtps2udqx 整串黑字。
- 打开 213 的 AVX-512 第六片样例（hidden/ci-0.1.213/test-highlight-avx512213.s）：23 个新词全蓝绿，zmm／xmm／ymm 蓝绿，k1／k2 黑字（现状）。
- 打开一段手写的样例贴进 .s：
  ```
  avx512_demo:
      vpcmpd k1, zmm0, zmm1, 0
      vcmpps k1, zmm0, zmm1, 0
      vptestmb k1, zmm0, zmm1
      vp2intersectd k2, zmm0, zmm1
      vpmullq zmm0, zmm1, zmm2
      vpcmpdx k1, zmm0, zmm1, 0
      vpmullqx zmm0, zmm1, zmm2
      ret
  ```
  新词蓝绿，vpcmpdx／vpmullqx 整串黑字，k1／k2 黑字。
- 打开 212 的 AVX-512 第五片样例（hidden/ci-0.1.212/test-highlight-avx512212.s）：37 个新词全蓝绿，zmm／xmm／rax 蓝绿，k1／k2 黑字（现状）。
- 打开一段手写的样例贴进 .s：
  ```
  avx512_demo:
      vdpbf16ps zmm0, zmm1, zmm2
      vexp2ps zmm0, zmm1
      vgatherpf0dps (%rax,%zmm1,4){%k2}
      v4fmaddps zmm0, zmm4, [rax]
      vpdpbsud zmm0, zmm1, zmm2
      vdpbf16psx zmm0, zmm1, zmm2
      vexp2psx zmm0, zmm1
      ret
  ```
  新词蓝绿，vdpbf16psx／vexp2psx 整串黑字，k2 黑字。
- 打开 211 的 AVX-512 第四片样例（hidden/ci-0.1.211/test-highlight-avx512211.s）：26 个新词＋VNNI 4 词全蓝绿，zmm／xmm／rax 蓝绿，k1 黑字（现状）。
- 打开一段手写的样例贴进 .s：
  ```
  avx512_demo:
      vpmadd52luq zmm0, zmm1, zmm2
      vpcompressb zmm0{k1}, zmm1
      vpshldd zmm0, zmm1, zmm2, 1
      vpopcntb zmm0, zmm1
      vpdpbusd zmm0, zmm1, zmm2
      vpshld zmm0, zmm1, zmm2, 1
      vpopcntbx zmm0, zmm1
      ret
  ```
  新词和 vpdpbusd 蓝绿，vpshld／vpopcntbx 整串黑字，k1 黑字。
- 打开 210 的 AVX-512 第三片样例（hidden/ci-0.1.210/test-highlight-avx512210.s）：89 个新词全蓝绿，zmm／xmm／eax／rax 蓝绿，k1／k2／k3 黑字（现状）。
- 打开一段手写的样例贴进 .s：
  ```
  avx512_demo:
      vpconflictd zmm0, zmm1
      vrangeps zmm0, zmm1, zmm2, 0
      vreduceps zmm0, zmm1, 0
      kmovw k1, eax
      kandw k1, k2, k3
      vpconflictdx zmm0, zmm1
      vreducemps zmm0, zmm1, 0
      ret
  ```
  新词蓝绿，vpconflictdx／vreducemps 整串黑字，k1 黑字。
- 打开 209 的 AVX-512 第二片样例（本仓库 hidden/ci-0.1.209/test-highlight-avx512209.s）：34 个新词全蓝绿，8 个 gather 照旧蓝绿，zmm 寄存器蓝绿，k1 黑字（现状）。
- 打开一段手写的 AVX-512 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  avx512_demo:
      vpmovdb xmm0, zmm1
      vpmovwb ymm0, zmm1
      vexpandps zmm0{k1}, zmm1
      vpcompressd zmm0{k1}, zmm1
      vpgatherdd zmm0{k1}, [rax+zmm1*4]
      vpscatterdd [rax+zmm2*4]{k1}, zmm1
      vpmovdbx xmm0, zmm1
      ret
      .asciz "hi" // done
  ```
  34 个新词里的抽查行这版蓝绿，vpgatherdd 照旧蓝绿，vpmovdbx 整串黑字不染，k1 黑字，avx512_demo 标号蓝绿，注释灰。
- 打开 208 的 AVX-512 样例（本仓库 hidden/ci-0.1.208/test-highlight-avx512208.s）：28 个新词全蓝绿，vpermd／vpermps 照旧蓝绿，zmm 寄存器蓝绿，k1 黑字（现状）。
- 打开一段手写的 AVX-512 样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  avx512_demo:
      vpermb zmm0, zmm1, zmm2
      vpmovb2m k1, zmm1
      vpmovm2b zmm0, k1
      valignd zmm0, zmm1, zmm2, 3
      vblendmps zmm0{k1}, zmm1, zmm2
      vpternlogd zmm0, zmm1, zmm2, 3
      vpermd zmm0, zmm1, zmm2
      vpermbx zmm0, zmm1, zmm2
      ret
      .asciz "hi" // done
  ```
  28 个新词里的抽查行这版蓝绿，vpermd 照旧蓝绿，vpermbx 整串黑字不染，k1 黑字，avx512_demo 标号蓝绿，注释灰。
- 打开 207 的压缩指令样例（本仓库 hidden/ci-0.1.207/test-highlight-zcb207.s）：13 个新词全蓝绿，c.addi／c.mv／c.ld 照旧蓝绿。
- 打开 207 的 rv32 样例（本仓库 hidden/ci-0.1.207/test-highlight-zcb207-rv32.s）：rv32 专属 5 词全蓝绿，c.addi／c.lw 照旧蓝绿。
- 打开一段手写的压缩指令样例（比如下面这几行，贴进一个 .s 文件）：
  ```
  compressed_demo:
      c.lbu a0, 0(a1)
      c.mul a0, a1
      c.zext.b a0
      c.unimp
      c.jal 1f
      c.flw fa0, 0(a1)
      c.addi a0, 1
      c.lbux a0, 0(a1)
      c.lq a0, 0(a1)
      add a0, a1, a2
  1:
      ret
      .asciz "hi" // done
  ```
  18 个新词里的抽查行这版蓝绿，c.addi 照旧蓝绿，c.lbux／c.lq 整串黑字不染，add 照旧蓝绿，compressed_demo 标号蓝绿，注释灰。
- 打开 206 的伪指令样例（本仓库 hidden/ci-0.1.206/test-highlight-pseudo206.s）：6 个新词照旧蓝绿。
- 打开 205 的 CSR 样例（本仓库 hidden/ci-0.1.205/test-highlight-csr205.s）：3 个新词照旧蓝绿。
- 打开 204 的 CFI 样例（本仓库 hidden/ci-0.1.204/test-highlight-cfi204.s）：6 个词照旧蓝绿。
- 打开 203 的 hypervisor 样例（本仓库 hidden/ci-0.1.203/test-highlight-h203.s）：17 个词照旧蓝绿。
- 打开 202 的 Svinval 样例（本仓库 hidden/ci-0.1.202/test-highlight-svinval202.s）：3 个词照旧蓝绿。
- 打开 201 的 BF16 样例（本仓库 hidden/ci-0.1.201/test-highlight-bf16201.s）：6 个词照旧蓝绿。
- 打开 200 的底 V 漏网词样例（本仓库 hidden/ci-0.1.200/test-highlight-zvfh200.s）：36 个词照旧蓝绿。
- 打开 200 的 rv32 样例（本仓库 hidden/ci-0.1.200/test-highlight-zvfh200-rv32.s）：6 个抽查词照旧蓝绿。
- 打开 Zvfhmin 样例（本仓库 hidden/ci-0.1.199/test-highlight-zvfhmin.s）：11 个转换词照旧蓝绿。
- 打开 Zvfh 样例（本仓库 hidden/ci-0.1.199/test-highlight-zvfh.s）：69 个算术词这版全蓝绿了（199 那句“36 个照旧黑字”作废）。
- 打开 198 的 Zicbom 样例（本仓库 hidden/ci-0.1.198/test-highlight-zicbom.s）：3 个 cbo 词蓝绿。
- 打开 198 的 Zicboz 样例（本仓库 hidden/ci-0.1.198/test-highlight-zicboz.s）：cbo.zero 蓝绿。
- 打开 198 的 Zicbop 样例（本仓库 hidden/ci-0.1.198/test-highlight-zicbop.s）：3 个 prefetch 词蓝绿。
- 打开 198 的 Zihintntl 样例（本仓库 hidden/ci-0.1.198/test-highlight-zihintntl.s）：4 个 ntl 词蓝绿。
- 再打开 197 的 Zimop 样例（本仓库 hidden/ci-0.1.197/test-highlight-zimop.s）：40 个 mop 词照旧蓝绿。
- 打开 197 的 Zcmop 样例（本仓库 hidden/ci-0.1.197/test-highlight-zcmop.s）：8 个 c.mop 词照旧蓝绿。
- 打开 196 的 Zvknha 样例（本仓库 hidden/ci-0.1.196/test-highlight-zvknha.s）：3 个真词照旧蓝绿。
- 打开 195 的 Zvkt 样例（本仓库 hidden/ci-0.1.195/test-highlight-zvkt.s）：33 个族词照旧蓝绿。
- 打开 194 的 Zvkb 样例（本仓库 hidden/ci-0.1.194/test-highlight-zvkb.s）：3 个 Zvkb 词照旧蓝绿。
- 打开 193 的 Zvknhb 样例（本仓库 hidden/ci-0.1.193/test-highlight-zvknhb.s）：3 个 Zvknhb 词照旧蓝绿。
- 打开 192 的 Zvks 样例（本仓库 hidden/ci-0.1.192/test-highlight-zvks.s）：4 个 Zvks 词照旧蓝绿。
- 打开 191 的 Zvkn 样例（本仓库 hidden/ci-0.1.191/test-highlight-zvkn.s）：10 个 Zvkn 词照旧蓝绿。
- 打开 190 的 Zvkg 样例（本仓库 hidden/ci-0.1.190/test-highlight-zvkg.s）：2 个 Zvkg 词照旧蓝绿。
- 打开 189 的 Zvbc 样例（本仓库 hidden/ci-0.1.189/test-highlight-zvbc.s）：4 个 Zvbc 词照旧蓝绿。
- 打开 188 的 Zvbb 样例（本仓库 hidden/ci-0.1.188/test-highlight-zvbb.s）：13 个 Zvbb 词照旧蓝绿。
- 打开 187 的 Zfh 样例（本仓库 hidden/ci-0.1.187/test-highlight-zfh.s）：29 个 Zfh／Zfhmin 词照旧蓝绿。
- 打开 186 的 Zfa 样例（本仓库 hidden/ci-0.1.186/test-highlight-zfa.s）：11 个 Zfa 词照旧蓝绿。
- 打开 177 的 Zicond 样例（本仓库 hidden/ci-0.1.177/test-highlight-zicond.s）：czero.eqz／czero.nez 照旧蓝绿。
- 打开 149／150 的 RISC-V 样例（本仓库 hidden/ci-0.1.150/test-highlight-riscv.s）：颜色照旧。
**307 新记的**：打印命名类型审计补了八组打印词（Kotlin PrintManager／PrintAttributes、Java PrintManager／PrinterJob／DocFlavor、Swift UIPrintInteractionController、Dart Printing／PdfPreview、C# PrintDocument／PrintDialog、ObjC UIPrintInteractionController 等）；window／print／win32print／cups 等小写通用词、CSS print 值词、包名／模块名照旧黑字。
**308 新记的**：校验与表单命名类型审计补了十组校验／表单词（Kotlin Validator／@NotBlank、Java Validator、JS FormData／HTMLInputElement、Swift Form／SecureField、Dart TextFormField、C# ValidationContext／RequiredAttribute、ObjC NSPredicate、Python ValidationError 等）；pydantic／validators 等小写通用词、包名／模块名、HTML type 值词照旧黑字。
**309 新记的**：状态管理命名类型审计补了九组状态管理词（Kotlin ViewModel／collectAsState、Java ViewModel／LiveData、JS Store／Middleware、Swift ObservableObject／Namespace、Dart ChangeNotifier／Provider／BlocBuilder、C# ObservableObject／RelayCommand、ObjC NSKeyValueObserving 等）；attrs／create／defineStore 等小写通用词、包名／模块名照旧黑字。
**310 新记的**：导航与路由命名类型审计补了九组导航／路由词（Kotlin NavController／rememberNavController、Java NavController／Navigation、JS BrowserRouter／useNavigate、Swift NavigationLink／TabView、Dart MaterialPageRoute／GoRouter、C# NavigationManager／Shell、ObjC UINavigationController 等）；path／re_path／django／urls 等小写通用词、包名／模块名照旧黑字。
**311 新记的**：相机与媒体采集命名类型审计补了十组相机／媒体采集词（Kotlin CameraManager／PreviewView、Java CameraManager／MediaRecorder、JS MediaStream／navigator、Swift AVCaptureSession／AVAudioPlayer、Dart CameraController／XFile、C# MediaCapture／CameraCaptureUI、ObjC AVCaptureSession／UIImagePickerController、Python VideoCapture 等）；mediaDevices／cv2／pyaudio 等小写通用词、包名／模块名照旧黑字。
**312 新记的**：蓝牙与 NFC 与 USB 连接命名类型审计补了九组连接词（Kotlin BluetoothAdapter／NfcAdapter、Java BluetoothAdapter／UsbDevice、JS BluetoothDevice／navigator、Swift CBCentralManager／NWConnection、Dart FlutterBluePlus／Connectivity、C# BluetoothLEDevice／UsbDevice、ObjC CBCentralManager／NFCNDEFReaderSession 等）；bluetooth／usb／bleak／serial／nfcpy 等小写通用词、包名／模块名照旧黑字。
**313 新记的**：电池与电源与震动命名类型审计补了九组电池／电源／震动词（Kotlin BatteryManager／PowerManager、Java BatteryManager／Vibrator、JS BatteryManager／navigator、Swift UIDevice／ProcessInfo、Dart Battery／HapticFeedback、C# Battery／Gamepad、ObjC UIDevice／CHHapticEngine 等）；getBattery／vibrate／psutil／sensors_battery 等小写通用词、包名／模块名照旧黑字。
**314 新记的**：语音识别与语音合成命名类型审计补了十组语音词（Kotlin SpeechRecognizer／TextToSpeech、Java SpeechRecognizer／TextToSpeech、JS SpeechRecognition／speechSynthesis、Swift SFSpeechRecognizer／AVSpeechSynthesizer、Dart SpeechToText／FlutterTts、C# SpeechRecognizer／SpeechSynthesizer、ObjC SFSpeechRecognizer／AVSpeechSynthesizer、Python Recognizer 等）；SpeechRecognitionService／SpeechRecognizerIntent／VoiceSettings／SpeechConfig／speech_recognition／pyttsx3／whisper 等只确认形与小写通用词、包名／模块名照旧黑字。
**315 新记的**：机器学习与 AI 命名类型审计补了十组 ML／AI 词（Kotlin Interpreter／GenerativeModel、Java Interpreter／Tensor、JS Tensor／InferenceSession、Swift MLModel／VNCoreMLModel、Dart Interpreter／ImageLabeler、C# LearningModel／InferenceSession、ObjC MLModel／VNCoreMLModel、Python Tensor／Model 等）；Kotlin／Java 的 CoreMlDelegate、JS／TS 的 TensorRT／WebGPU、torch／tensorflow／sklearn／onnxruntime 等只确认形与小写通用词、包名／模块名照旧黑字。
**316 新记的**：地图命名类型审计补了十组地图词（Kotlin GoogleMap／LatLng、Java GoogleMap／Polygon、JS Marker／TileLayer、Swift MKMapView／Map、Dart GoogleMap／FlutterMap、C# MapControl／Geopoint、ObjC MKMapView／MKMapItem、Python Map／Marker 等）；JS／TS 的 MapboxMap、google、folium／leafmap 等只确认形与小写通用词、包名／模块名照旧黑字。
**317 新记的**：AR／VR 命名类型审计补了九组 AR／VR 词（Kotlin Session／Anchor、Java Session／Point、JS XRSession／XRFrame、Swift ARSession／ARView、Dart ARSessionManager／ArCoreController、C# ARSession／ARPlane、ObjC ARSession／ARWorldMap 等）；SessionConfig／InstallActivity／ARSceneUnderstanding／ARViewContent／ARFaceManager（Dart）／openxr／pyrender 等只确认形与小写通用词、包名／模块名照旧黑字。
**318 新记的**：支付／内购命名类型审计补了十组支付／内购词（Kotlin BillingClient／Purchase、Java BillingClient／PaymentData、JS PaymentRequest／ApplePaySession、Swift SKProduct／PKPayment、Dart InAppPurchase／PurchaseDetails、C# StoreContext／StoreProduct、ObjC SKProduct／PKPayment、Python PaymentIntent 等）；BillingClientBuilder／PaymentRequest（Kotlin／Java）／PaymentDataRequestBuilder／BillingClientManager／stripe 等只确认形与小写通用词、包名／模块名照旧黑字。
**319 新记的**：健康／健身命名类型审计补了八组健康／健身词（Kotlin HealthConnectClient／StepsRecord、Java HealthConnectClient／DataType、Swift HKHealthStore／HKQuantity、Dart Health／HealthDataPoint、C# Fitness／Activity、ObjC HKHealthStore／HKQuantity 等）；HealthDataCategory／StepsDelta／HKMetadataKey／HealthFactory／HealthVaultConnection／fitbit／healthkit 等只确认形与小写通用词、包名／模块名照旧黑字。
**320 新记的**：图片加载与缓存命名类型审计补了八组图片加载／缓存词（Kotlin ImageLoader／AsyncImage、Java／Scala／Groovy Glide／Picasso、Swift KFImage／ImageCache、Dart CachedNetworkImage／CacheManager、C# CachedImage／ImageService、ObjC SDWebImageManager／SDImageCache 等）；ImageLoaderBuilder／LoadStatus／Kingfisher／SDWebImage／CachedNetworkImageState／FFImageLoading／HTMLImageElement／pillow 等只确认形与小写通用词、包名／模块名照旧黑字。
**321 新记的**：依赖注入命名类型审计补了八组依赖注入词（Kotlin KoinApplication／SingletonComponent、Java／Scala／Groovy Injector／ApplicationContext、Swift Container／Resolver、Dart GetIt／ServiceLocator、Scala ZLayer、C# ServiceCollection／IServiceProvider、ObjC TyphoonComponentFactory／TyphoonAssembly 蓝绿），同名普通依赖注入词（含 Module／Component／Scope／Named／Lazy／Provider／Factory／Service／Bean／Environment／Container／Resolver／Graph／Order／Host／Request／Layer）会蓝绿；包名／模块名与 AppComponent／AppModule／DaggerAppComponent／AppContainer／Swinject／Needle／get_it／singleton／Autofac／Ninject／Unity／Typhoon／Objection／MacWire／zio／grails／Injector（JS／TS）／InjectionToken／dependency_injector／injector 等只确认形与小写通用词照旧黑字，汇编 fsin／fcos 照旧黑字。
**322 新记的**：PDF 与文档查看命名类型审计补了九组 PDF／文档词（Kotlin PdfRenderer／PDDocument、Java／Scala／Groovy PDDocument／PdfReader、JS／TS PDFDocumentProxy／navigator、Swift／ObjC PDFView／PDFDocument、Dart SfPdfViewer／PdfController、C# PdfDocument／SfPdfViewer 蓝绿），同名普通 PDF／文档词（含 PageInfo／Document／Paragraph／Table／Cell／Loader／Splitter／Overlay／Workbook／RenderTask／PdfViewer／WordDocument）会蓝绿；包名／模块名与 AppPdfViewer／pdfbox／itext／poi／pdfjsLib／pdfLib／getDocument／PDFKit／QuickLook／syncfusion_flutter_pdfviewer／pdfx／Syncfusion／PdfSharp／PdfReader（Python）／pypdf／fitz 等只确认形与小写通用词照旧黑字，汇编 fsin／fcos 照旧黑字。
**323 新记的**：响应式流命名类型审计补了九组响应式流词（Kotlin Flow／MutableStateFlow／FlowCollector、Java／Groovy Observable／Flux、JS／TS Observable／BehaviorSubject、Swift AnyPublisher／PassthroughSubject、Dart StreamController／BehaviorSubject、Scala Source／ZStream、C# IObservable／BehaviorSubject、ObjC RACSignal／RACSubject 蓝绿），同名普通响应式流词（含 Single／Subject／Scheduler／Subscriber／Publisher／Flow／Signal／Future／Driver／Stream／Pipe／Graph／Shape／Consumer／Notification／Rx）会蓝绿；包名／模块名与 AppFlow／kotlinx／reactivex／rxjs／interval／timer／merge／zip／race／pipe／Combine／RxSwift／rxdart／Reactive／ReactiveObjC／akka／zio／fs2／Observable（Python／Ruby）／Stream（Rust）等只确认形与小写通用词照旧黑字，汇编 fsin／fcos 照旧黑字。
**324 新记的**：WebView 与浏览器具名类型审计补了九组 WebView／浏览器词（Kotlin／Java／Scala／Groovy WebView／WebViewClient、JS／TS window／HTMLElement、Swift／ObjC WKWebView／SFSafariViewController、Dart WebViewController／InAppWebView、C# WebView2／CoreWebView2 蓝绿），同名普通 WebView／浏览器词（含 WebView／WebContent／LoadingState／Capabilities／SearchContext／window／Document／Window／Navigator／NavigationDelegate／ContextMenu／ConsoleMessage／PermissionRequest／FindResult）会蓝绿；包名／模块名与 AppWebView／android／webkit／selenium／By／Cookie／Actions／Alert／Element／Node／Location／History／Storage／playwright／WebKit／SafariServices／webview_flutter／flutter_inappwebview／Microsoft／WebView2Loader／OpenQA／WebDriver（Python）／sync_playwright 等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**325 新记的**：二维码与条码具名类型审计补了九组二维码／条码词（Kotlin／Java／Scala／Groovy BarcodeScanner／QRCodeWriter、JS／TS BrowserMultiFormatReader／QRCode、Swift CodeScannerView／CIFilter、Dart MobileScanner／QrImageView、C# BarcodeReader／BarcodeWriter、ObjC AVCaptureMetadataOutput／CIFilter 蓝绿），同名普通二维码／条码词（含 Barcode／Result／Writer／Reader／Detector／Decoder／ScanResult／ScanOptions／CameraPreview／InputImage／CodeScanner／QRCode／AndroidOptions／IosOptions／PayloadGenerator）会蓝绿；包名／模块名与 AppBarcode／zxing／mlkit／vision／barcode／qrcode／scan／AVFoundation／CoreImage／Vision／mobile_scanner／qr_flutter／ZXing／QRCoder／QRCode（Python）／ZBarSymbol／Decoded 等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**326 新记的**：音频播放与录音具名类型审计补了九组音频词（Kotlin／Java／Scala／Groovy MediaPlayer／ExoPlayer、JS／TS AudioContext／MediaRecorder、Swift AVAudioPlayer／AVAudioSession、Dart AudioPlayer／AudioRecorder、C# MediaPlayer／WaveOutEvent、ObjC AVAudioPlayer／AVAudioSession 蓝绿），同名普通音频词（含 Player／Format／Timeline／Tracks／Cue／Subtitle／Rating／Renderer／Equalizer／Visualizer／Audio／Audios／Metas／Playlist／Playing／LoopMode／ShuffleMode／InputDevice／AudioStream／MediaItem）会蓝绿；包名／模块名与 AppAudio／android／media／exoplayer／audio／player／AVFoundation／AudioToolbox／just_audio／audioplayers／record／audio_session／NAudio／Microsoft／Windows／Plugin／MediaPlayer（Python）／AudioSegment／PyAudio 等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**327 新记的**：通讯录与日历具名类型审计补了九组通讯录／日历词（Kotlin／Java／Scala／Groovy ContactsContract／CalendarContract、JS／TS ContactsManager／ContactInfo、Swift CNContact／EKEvent、Dart Contact／DeviceCalendarPlugin、C# Contact／Appointment、ObjC CNContact／EKEvent 蓝绿），同名普通通讯录／日历词（含 Contact／Calendar／Event／Attendee／Reminder／Phone／Email／Address／Organization／Note／Photo／Website／Title／Role／Name／Account／Group／Item／Frequency／Alarm／Todo／Journal／Contacts／Events／Calendars／Attendees／Reminders／Instances／Groups／Presence／Identity／Nickname／Birthday／Anniversary／Categories／Geo／Kind／Gender／Related／Recipients／Recipient）会蓝绿；包名／模块名与 AppContact／android／provider／contacts／calendar／event／Contacts／EventKit／ContactsUI／EventKitUI／flutter_contacts／device_calendar／add_2_calendar／table_calendar／Microsoft／Windows／Plugin／Appointments／Calendar（Python）／Contact（Python）／vCard／icalendar／vobject 等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**328 新记的**：生物识别与凭据具名类型审计补了九组生物识别／凭据词（Kotlin／Java／Scala／Groovy BiometricPrompt／CredentialManager、JS／TS PublicKeyCredential／AuthenticatorAttestationResponse、Swift LAContext／ASAuthorizationController、Dart LocalAuthentication／BiometricType、C# BiometricService／Fingerprint、ObjC LAContext／ASAuthorizationController 蓝绿），同名普通生物识别／凭据词（含 Biometric／Fingerprint／Credential／Credentials／Account／Passkey／Passkeys／Authenticator／Attestation／ResidentKey／UserVerification／RelyingParty／SecureStorage／AuthenticationOptions／AuthenticationResult／AuthenticationType／AuthenticationStatus／BiometricType／BiometricError）会蓝绿；包名／模块名与 AppBio／android／androidx／biometric／credential／credentials／LocalAuthentication（Swift／ObjC）／AuthenticationServices／local_auth／biometric_storage／passkeys／flutter_secure_storage／Microsoft／Windows／Plugin／Maui／Biometric（Python）／Credential（Python）／PublicKeyCredential（Python）／webauthn／fido2／keyring 等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**329 新记的**：文件分享与 Intent 具名类型审计补了九组文件分享／Intent 词（Kotlin／Java／Scala／Groovy ShareCompat／FileProvider、JS／TS ShareData／Share、Swift UIActivityViewController／ShareLink、Dart SharePlus／ShareResult、C# Share／DataTransferManager、ObjC UIActivityViewController／UIActivity 蓝绿），同名普通文件分享／Intent 词（含 Share／Intent／Uri／Bundle／Parcelable／ComponentName／Chooser／Social／Sharing／Transferable／Blob／File／ActivityType／ItemProvider／LinkMetadata）会蓝绿；包名／模块名与 AppShare／android／androidx／content／intent／share／canShare／UIKit／LinkPresentation／SwiftUI／share_plus／cross_file／sharing／Microsoft／Windows／Maui／Essentials／Share（Python）／Intent（Python）／FileProvider（Python）等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**330 新记的**：后台任务与 Worker 具名类型审计补了九组后台任务／Worker 词（Kotlin／Java／Scala／Groovy RxWorker／JobInfo、JS／TS Worker／SharedWorker、Swift BGTaskScheduler／BGAppRefreshTask、Dart Workmanager／BackgroundTask、C# BackgroundService／BackgroundWorker、ObjC BGTaskScheduler／BGAppRefreshTask 蓝绿），同名普通后台任务／Worker 词（含 Worker／Job／Trigger／Scheduler／Timer／Data／Configuration／State／Operation／Cache／Client／Clients／BackgroundTask／BackgroundService／BackgroundWorker）会蓝绿；包名／模块名与 AppWork／android／androidx／work／worker／background／serviceWorker／BackgroundTasks／UIKit／backgroundTask／workmanager／flutter_background_service／background_fetch／Microsoft／Windows／Extensions／Hosting／Celery（Python）／Worker（Python）／celery 等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**331 新记的**：权限具名类型审计补了九组权限词（Kotlin／Java／Scala／Groovy PermissionChecker／AppOpsManager、JS／TS PermissionStatus／PermissionDescriptor、Swift CLAuthorizationStatus／PHPhotoLibrary、Dart Permission／PermissionStatus、C# Permissions／PermissionStatus、ObjC CLAuthorizationStatus／PHPhotoLibrary 蓝绿），同名普通权限词（含 Permission／Permissions／Manifest／PackageManager／PermissionGroup／PermissionState／PermissionType／PermissionHandler／ServiceStatus／AppSettings）会蓝绿；包名／模块名与 AppPerm／android／androidx／permission／permissions／manifest／permissionStatus／CoreLocation／AVFoundation／UserNotifications／permission_handler／geolocator／Microsoft／Windows／Maui／Permission（Python）／PermissionStatus（Python）等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**332 新记的**：深链与应用链接具名类型审计补了八组深链词（Kotlin／Java／Scala／Groovy DeepLink／AppLinks、Swift NSUserActivity／UniversalLink、Dart AppLinks／DeepLink、C# AppLinkEntry／AppLinks、ObjC NSUserActivity／DeepLink 蓝绿），同名普通深链词（含 DeepLink／AppLink／AppLinks／UniversalLink／Branch／Link／Hyperlink）会蓝绿；包名／模块名与 AppDeepLink／android／androidx／navigation／deeplink／Foundation／UIKit／app_links／Microsoft／Maui／Linking（JS／TS）／DeepLink（Python／JS／TS）等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**333 新记的**：应用内更新具名类型审计补了八组应用内更新词（Kotlin／Java／Scala／Groovy AppUpdateManager／InstallState、Swift SKStoreProductViewController／SKStoreReviewController、Dart InAppUpdate／AppUpdateInfo、C# AppUpdater／UpdateManager、ObjC SKStoreProductViewController／AppUpdater 蓝绿），同名普通应用内更新词（含 UpdateManager／UpdateInfo／UpdateChecker／VersionChecker／AppUpdater／Patch／Siren／Harpy）会蓝绿；包名／模块名与 AppUpdate／android／com／google／update／StoreKit／UIKit／in_app_update／Microsoft／Windows／CodePush（JS／TS）／AppUpdater（Python）等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**334 新记的**：崩溃上报与统计具名类型审计补了九组崩溃上报词（Kotlin／Java／Scala／Groovy FirebaseCrashlytics／FirebaseAnalytics、JS／TS Sentry／BrowserTracing、Swift Crashlytics／Analytics、Dart FirebaseCrashlytics／FirebaseAnalytics、C# AppCenter／Crashes、ObjC FIRCrashlytics／FIRAnalytics 蓝绿），同名普通崩溃上报词（含 Analytics／Sentry／Breadcrumb／Hub／Tracker／Performance／Trace／Segment／Adjust／Countly／Matomo／Flurry）会蓝绿；包名／模块名与 Crash／android／com／google／crashlytics／analytics／Firebase／firebase_crashlytics／Microsoft／Sentry（Python）等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**335 新记的**：远程配置与功能开关具名类型审计补了九组远程配置词（Kotlin／Java／Scala／Groovy FirebaseRemoteConfig／RemoteConfig、JS／TS LaunchDarkly／LDClient、Swift RemoteConfig／RemoteConfigSettings、Dart FirebaseRemoteConfig／RemoteConfigSettings、C# RemoteConfig／LdClient、ObjC FIRRemoteConfig／FIRRemoteConfigSettings 蓝绿），同名普通远程配置词（含 RemoteConfig／Experiment／Variant／Treatment／Gate／Gatekeeper／FeatureFlag／FeatureToggle／DynamicConfig／FeatureGate）会蓝绿；包名／模块名与 Flag／Config／android／com／google／remoteconfig／Firebase／firebase_remote_config／Microsoft／RemoteConfig（Python）等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**336 新记的**：消息队列与发布订阅具名类型审计补了九组消息队列词（Kotlin／Java／Scala／Groovy KafkaProducer／KafkaConsumer／ProducerRecord／ConsumerRecord、JS／TS Kafka／Producer、Swift MQTTClient／MQTTSession、Dart MqttClient／MqttServerClient、C# IConnection／IModel、ObjC MQTTSession／MQTTMessage 蓝绿），同名普通消息队列词（含 Topic／Producer／Consumer／Channel／Exchange／Message／Kafka／Admin／Packet／QoS／Schema／Header／Envelope／Destination／Offset／Timestamp／Metadata／Subscription）会蓝绿；包名／模块名与 Mq／kafka／rabbitmq／mqtt／org／apache／Kafka（Swift／C#／ObjC）／mqtt_client／KafkaProducer（Python）等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**337 新记的**：搜索与全文检索具名类型审计补了九组搜索词（Kotlin／Java／Scala／Groovy SearchManager／SearchView／IndexWriter／IndexReader／QueryParser、JS／TS SearchClient／InstantSearch、Swift CSSearchableIndex／UISearchBar、Dart SearchDelegate／SearchAnchor、C# SearchHandler／IndexWriter、ObjC CSSearchableIndex／CSSearchableItem 蓝绿），同名普通搜索词（含 Query／Term／Sort／Collector／Scorer／Weight／Explanation／Lookup／Rule／Synonym／Hit／Menu／Panel／Stats／Builder／Pipeline／Dictionary／Collection／Documents）会蓝绿；包名／模块名与 Search／Index／search／index／lucene／elasticsearch／algolia／Algolia（Swift／C#／ObjC）／algoliasearch／SearchManager（Python）等只确认形与小写通用词照旧黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 照旧黑字。
**338 新记的**：视频播放具名类型审计补了九组视频词（Kotlin／Java／Scala／Groovy VideoView／MediaCodecInfo／LegacyPlayerControlView、JS／TS Hls／Plyr／TextTrack、Swift KSPlayer／AVPlayerLooper、Dart VideoPlayer／Chewie、C# MediaPlaybackItem／VideoView、ObjC AVPlayerItemTrack／ZFPlayerController 蓝绿，ExoPlayer／AVPlayer／HTMLVideoElement／VideoPlayerController／MediaElement 本来蓝绿，包名／模块名与 Video／video／player／media／exoplayer／AVFoundation／AVKit／MediaPlayer（Swift／ObjC）／video_player／chewie／ExoPlayer（Python）等只确认形与小写通用词照旧黑字）；同名普通视频词会蓝绿（含 Download／Media／Chapter／Track／Stream／Manifest／Request／Response／Storage／Component／Button／Slider／Caption／Playlist／Quality／Volume／Duration／Progress／Play／Pause／Plugin／Fullscreen／Poster／Thumbnail／Video／Player／Subtitle），记限制等 MT 截图。
**339 新记的**：登录认证与 OAuth 具名类型审计补了九组认证词（Kotlin／Java／Scala／Groovy FirebaseAuth／GoogleSignInClient／AuthState、JS／TS NextAuth／Auth0Client、Swift FirebaseAuth／GIDSignIn、Dart FirebaseAuth／GoogleSignIn、C# AuthenticationService／FirebaseAuth、ObjC FIRAuth／ASAuthorizationController 蓝绿）；同名普通认证词会蓝绿（含 User／Session／Account／Identity／Credential／Claims／State／Strategy／Configuration／Management／Auth／signIn／signOut），包名／模块名与 Auth／auth／login／oauth／AuthenticationServices／firebase_auth／google_sign_in／FirebaseAuth（Python／ObjC 模块名）等只确认形与小写通用词黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧。
**340 新记的**：云存储与同步具名类型审计补了九组云存储词（Kotlin／Java／Scala／Groovy FirebaseStorage／StorageReference／Drive、JS／TS S3Client／PutObjectCommand、Swift CKContainer／CKDatabase、Dart FirebaseStorage／Reference、C# BlobClient／BlobContainerClient、ObjC CKContainer／FIRStorage 蓝绿）；同名普通云存储词会蓝绿（含 Drive／Storage／Bucket／Blob／App／Store／Client／Reference／S3（JS）／CloudKit（Dart）／getStorage／uploadBytes／createClient），包名／模块名与 cloud／storage／sync／drive／bucket／upload／download／ref／query／CloudKit（Swift／ObjC 模块名）／FirebaseStorage（Swift／ObjC 模块名）／firebase_storage／cloud_firestore／Azure／S3（C#）等只确认形与小写通用词黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧。
**341 新记的**：本地存储与偏好设置具名类型审计补了九组本地存储词（Kotlin／Java／Scala／Groovy SharedPreferences／Editor／DataStore／Preferences、JS／TS IDBIndex／Dexie、Swift NSUserDefaults／Settings、Dart SharedPreferences／Hive／Box、C# Preferences／Registry、ObjC NSUserDefaults／MMKV 蓝绿，localStorage／UserDefaults／AppStorage／SecureStorage 本来蓝绿）；同名普通本地存储词会蓝绿（含 Editor／Preference／Settings／Table／Box／Cookie／Registry／getSharedPreferences／putString／caches／cookieStore／localforage／openBox／standardUserDefaults），包名／模块名与 prefs／settings／config／storage／cookie／shared_preferences／hive／microsoft／defaults／configparser 等只确认形与小写通用词黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧。
**348 新记的**：设备信息与系统信息具名类型审计补了九组设备词（Kotlin／Java／Scala／Groovy Build／ActivityManager／StatFs、JS／TS NavigatorUAData／userAgentData、Swift currentDevice／systemVersion、Dart WebBrowserInfo／androidInfo、C# DeviceInfo／DevicePlatform、ObjC UIScreen／currentDevice 蓝绿，BuildConfig／Environment／Navigator／UIDevice／DeviceInfoPlugin 本来蓝绿）；同名普通设备词会蓝绿（含 Build／Display／Resources／Locale／Screen／Platform／Model／currentDevice／systemVersion／batteryLevel／deviceMemory／userAgent／androidInfo／deviceModel），包名／模块名与 device／system／flutter／microsoft／maui／navigator 等只确认形与小写通用词黑字，getState／getPath／name／model／version／platform 等太通用黑字，HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧。
**349 新记的**：应用生命周期具名类型审计补了九组生命周期词（Kotlin／Java／Scala／Groovy LifecycleRegistry／ProcessLifecycleOwner、JS／TS visibilityState／visibilitychange、Swift AppDelegate／scenePhase、Dart WidgetsBindingObserver／AppLifecycleState、C# WindowLifecycle／LifecycleEvents、ObjC AppDelegate／SceneDelegate 蓝绿，Lifecycle／LifecycleOwner／useEffect／UIApplicationDelegate／RouteObserver 本来蓝绿）；同名普通生命周期词会蓝绿（含 Service／Application／AppDelegate／SceneDelegate／VisibilityState／OnInit／OnDestroy／CREATED／STARTED／onStart／onResume／onAppear／onMount／beforeUpdate／StateChanged）、包名／模块名与 lifecycle／visibility／flutter／microsoft／maui／uikit 等只确认形与小写通用词黑字、isVisible／isHidden／activate／deactivate 太通用词黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**350 新记的**：屏幕显示与亮度具名类型审计补了九组显示词（Kotlin／Java／Scala／Groovy DisplayManager／BrightnessInfo、JS／TS WakeLockSentinel／setBrightnessAsync、Swift NSScreen／brightness、Dart ScreenBrightness／setScreenBrightness、C# KeepScreenOn／DisplayBrightnessOverride、ObjC NSScreen／brightness 蓝绿，Display／DisplayMetrics／Screen／UIScreen／WakelockPlus 本来蓝绿）；同名普通显示词会蓝绿（含 DisplayManager／density／keepScreenOn／wakeLock／released／brightness／mirrored／visibleFrame／MediaQuery／refreshRate／leanBack／immersive／fullScreen／resolutions／cutouts／safeArea／Screens／WorkingArea）、包名／模块名与 display／brightness／screen／orientation／flutter／microsoft／maui／uikit 等只确认形与小写通用词黑字、isVisible／isHidden／activate／deactivate／Type／ime／getCenter／getRadius／dark／light／system／Scaling／P3／styleMask／collectionBehavior 太通用词黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**351 新记的**：国际化与本地化具名类型审计补了九组国际化词（Kotlin／Java／Scala／Groovy LocaleList／Collator、JS／TS Collator／useTranslation、Swift NSLocalizedString／LocalizedStringKey、Dart AppLocalizations／Intl、C# ResourceManager／CurrentUICulture、ObjC NSLocalizedString／preferredLanguages 蓝绿，Locale／ResourceBundle／Intl／DateTimeFormat／CultureInfo／NSLocale 本来蓝绿）；同名普通国际化词会蓝绿（含 LocaleList／MessageFormat／Currency／getString／getText／stringResource／Trans／languageCode／supportedLocales／DisplayName／BaseName／currentLocale）、包名／模块名与 locale／language／country／intl／i18n／flutter／microsoft／foundation／uikit 等只确认形与小写通用词黑字、getDefault／setDefault／getObject／FULL／LONG／MEDIUM／SHORT／normalize／lowercase／uppercase／i18next／Language／Region／Script／tr／plural／gender 太通用词黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**352 新记的**：媒体会话与锁屏控制具名类型审计补了九组媒体会话词（Kotlin／Java／Scala／Groovy MediaControllerCompat／TransportControls、JS／TS mediaSession／setActionHandler、Swift nowPlayingInfo／togglePlayPauseCommand、Dart AudioService／MediaItem、C# PlaybackStatus／DisplayUpdater、ObjC nowPlayingInfo／togglePlayPauseCommand 蓝绿，MediaSession／MediaController／PlaybackState／MediaMetadata／MPNowPlayingInfoCenter／MPRemoteCommandCenter／AudioSession／MediaPlayer／SystemMediaTransportControls 本来蓝绿）；同名普通媒体会话词会蓝绿（含 MediaControllerCompat／TransportControls／QueueItem／mediaSession／playbackState／nowPlayingInfo／togglePlayPauseCommand／mediaItem／updateQueue／PlaybackStatus／DisplayUpdater／defaultCenter）、包名／模块名与 media／session／controller／playback／metadata／navigator／flutter／windows／microsoft／foundation／uikit 等只确认形与小写通用词黑字、Player／Timeline／Tracks／getTitle／getPosition／resize／prompt／isEnabled／queue／seek／Thumbnail／PropertyChanged 太通用词黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**353 新记的**：桌面小部件具名类型审计补了八组桌面小部件词（Kotlin／Java／Scala／Groovy AppWidgetProvider／GlanceAppWidget、JS／TS WidgetDefinition／getByTag、Swift WidgetCenter／TimelineProvider、Dart HomeWidget／updateWidget、ObjC NCWidgetProviding／NCWidgetController 蓝绿，RemoteViews 本来蓝绿）；同名普通桌面小部件词会蓝绿（含 AppWidgetProvider／GlanceAppWidget／WidgetDefinition／getByTag／WidgetCenter／TimelineProvider／HomeWidget／updateWidget／NCWidgetProviding／NCWidgetController）、包名／模块名与 appwidget／remoteviews／glance／widget／widgetkit／flutter／windows／microsoft 等只确认形与小写通用词黑字、onReceive／apply／addView／matchAll／placeholder／relevance／atEnd／StatelessWidget／hasContent 太通用词黑字、C#／Python 桌面小部件词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**354 新记的**：快捷方式与启动器具名类型审计补了七组快捷方式词（Kotlin／Java／Scala／Groovy ShortcutManager／LauncherApps、Swift UIApplicationShortcutItem／INShortcut、Dart QuickActions／ShortcutItem、ObjC UIApplicationShortcutItem／INShortcut 蓝绿）；同名普通快捷方式词会蓝绿（含 ShortcutManager／LauncherApps／UIApplicationShortcutItem／INShortcut／QuickActions／ShortcutItem）、包名／模块名与 shortcut／launcher／uikit／intents／flutter／windows 等只确认形与小写通用词黑字、getId／setIntent／registerCallback／resolveActivity／type／icon／userInfo／initialize 太通用词黑字、JS／TS／C#／Python 快捷方式词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**355 新记的**：闹钟与定时具名类型审计补了八组闹钟词（Kotlin／Java／Scala／Groovy AlarmManager／setExact、Swift UNCalendarNotificationTrigger／UNTimeIntervalNotificationTrigger、Dart AndroidAlarmManager／oneShot、C# ScheduledToastNotification／ToastNotifier、ObjC UNCalendarNotificationTrigger 蓝绿）；同名普通闹钟词会蓝绿（含 AlarmManager／AlarmClockInfo／PendingIntent／UNCalendarNotificationTrigger／AndroidAlarmManager／ScheduledToastNotification）、包名／模块名与 alarm／timer／usernotifications／flutter／windows 等只确认形与小写通用词黑字、setTime／cancel／send／trigger／content／identifier／initialize／exact／Alarm／Reminder 太通用词黑字、JS／TS／Python 闹钟词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**356 新记的**：屏幕录制与投屏具名类型审计补了八组屏幕录制词（Kotlin／Java／Scala／Groovy MediaProjection／createScreenCaptureIntent、JS／TS getDisplayMedia／PresentationRequest、Swift RPScreenRecorder／startRecording、Dart FlutterScreenRecording／startRecordScreen、ObjC RPScreenRecorder／sharedRecorder 蓝绿）；同名普通屏幕录制词会蓝绿（含 MediaProjection／VirtualDisplay／RPScreenRecorder／FlutterScreenRecording／getDisplayMedia／Presentation）、包名／模块名与 screenrecord／cast／replaykit／flutter／windows 等只确认形与小写通用词黑字、registerCallback／stop／release／resize／request／start／shared／isAvailable／initialize／close／send 太通用词黑字、Python／C# 屏幕录制词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**357 新记的**：语音助手与快捷指令具名类型审计补了八组语音助手词（Kotlin／Java／Scala／Groovy VoiceInteractionService／onHandleAssist、JS／TS SpeechRecognition／getVoices、Swift AppIntent／parameterSummary、Dart SpeechToText／recognizedWords、ObjC INIntent／donateInteractionWithCompletion 蓝绿）；同名普通语音助手词会蓝绿（含 VoiceInteractor／AppIntent／INIntent／SpeechToText／SpeechRecognition／ShortcutManager）、包名／模块名与 assistant／siri／shortcut／speech／flutter 等只确认形与小写通用词黑字、onReady／finish／cancel／speak／start／stop／perform／title／donate／isAvailable／shared／initialize／listen／Intent／Action／Actions／Shortcuts 太通用词黑字、Python／C# 语音助手词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**358 新记的**：智能家居与 Matter 具名类型审计补了六组智能家居词（Kotlin／Java／Scala／Groovy MatterClient／commissionDevice、Swift HMHomeManager／addAccessory、ObjC HMHomeManager／addHomeWithName 蓝绿）；同名普通智能家居词会蓝绿（含 MatterClient／ChipDeviceController／HomeApp／HMHomeManager／HMAccessory／OnOffCluster）、包名／模块名与 home／matter／chip／homekit／flutter 等只确认形与小写通用词黑字、homes／accessories／services／characteristics／rooms／zones／users／triggers／actionSets／primaryHome／name／value／properties／metadata 太通用词黑字、Dart／JS／TS／Python／C# 智能家居词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**359 新记的**：车载与 CarPlay 具名类型审计补了六组车载词（Kotlin／Java／Scala／Groovy CarAppService／onCreateSession、Swift CPInterfaceController／setRootTemplate、ObjC CPInterfaceController／setRootTemplate 蓝绿）；同名普通车载词会蓝绿（含 CarAppService／CarContext／CarPropertyManager／CPInterfaceController／CPTemplate／ListTemplate）、包名／模块名与 car／auto／carplay／androidauto／automotive／flutter 等只确认形与小写通用词黑字、Car／session／screen／template／action／row／place／metadata／distance／toggle／section／item／name／value／properties／templates／rootTemplate／topTemplate／presentedTemplate／title／subtitle／items／sections／buttons／delegate／window／interfaceController 太通用词黑字、Dart／JS／TS／Python／C# 车载词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**360 新记的**：手表与 Wear OS 具名类型审计补了六组手表词（Kotlin／Java／Scala／Groovy WearableListenerService／onDataChanged、Swift WKInterfaceController／willActivate、ObjC WKInterfaceController／willActivate 蓝绿）；同名普通手表词会蓝绿（含 WearableListenerService／DataClient／MessageClient／WatchFaceService／WKExtension／WKInterfaceController／WCSession）、包名／模块名与 wear／watch／wearos／watchos／wearable／watchkit／flutter 等只确认形与小写通用词黑字、Watch／Tile／Chip／Status／Channel／Node／Timeline／complication／ambient／data／message／capability／session／title／text／image／controller／context／device／button／label／setTitle／setText／setImage／setHidden／setAlpha／setEnabled 太通用词黑字、Dart／JS／TS／Python／C# 手表词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**361 新记的**：电视与 TV 具名类型审计补了六组电视词（Kotlin／Java／Scala／Groovy TvInputService／onTune、Swift TVTopShelfContentProvider／loadTopShelfContent、ObjC TVTopShelfContentProvider／loadTopShelfContent 蓝绿）；同名普通电视词会蓝绿（含 TvInputService／TvContract／PlaybackSupportFragment／TVTopShelfContentProvider）、包名／模块名与 tv／television／leanback／androidtv／tvos／appletv／topshelf／flutter 等只确认形与小写通用词黑字、Television／Channel／Program／Row／ViewHolder／Session／title／text／image／channel／program／playback／TopShelf／section／item／focus／controller 太通用词黑字、Dart／JS／TS／Python／C# 电视词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**362 新记的**：折叠屏与大屏具名类型审计补了四组折叠屏词（Kotlin／Java／Scala／Groovy FoldingFeature／currentWindowAdaptiveInfo 蓝绿）；同名普通折叠屏词会蓝绿（含 FoldingFeature／ListDetailPaneScaffold／NavigationSuiteScaffold／SlidingPaneLayout）、包名／模块名与 window／foldable／androidx／adaptive／material3／ipad／splitview／flutter／windows／maui 等只确认形与小写通用词黑字、Pane／Foldable／Hinge／Posture／Compact／Medium／Expanded／Primary／Secondary／state／orientation／bounds／width／height 太通用词黑字、Swift／ObjC／Dart／JS／TS／Python／C# 折叠屏词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**363 新记的**：触控笔与手写笔具名类型审计补了八组触控笔词（Kotlin／Java／Scala／Groovy InkStrokeModeler／getToolType、Swift／ObjC PKCanvasView、JS／TS pointerrawupdate、C# InkCanvas／InkPresenter 蓝绿）；同名普通触控笔词会蓝绿（含 InkStrokeModeler／PKCanvasView／InkCanvas／InkPresenter）、包名／模块名与 androidx／ink／stylus／pencil／handwriting／pointer／pen／pencilkit／windows／flutter 等只确认形与小写通用词黑字、Ink／Stroke／Brush／Pencil／Stylus／Eraser／Canvas／Pen／Touch／Mouse／Pressure／Drawing／pressure／tilt／hover／force／record／predict 太通用词黑字、Dart／Python 触控笔词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**364 新记的**：游戏手柄具名类型审计补了九组游戏手柄词（Kotlin／Java／Scala／Groovy SOURCE_GAMEPAD／getDeviceIds、Swift／ObjC GCExtendedGamepad、JS／TS getGamepads、Dart Gamepads／gameButtonA、C# GamepadButtons／GetCurrentReading 蓝绿）；同名普通游戏手柄词会蓝绿（含 GameActivity／GCExtendedGamepad／Gamepads／GamepadEvent／RawGameController）、包名／模块名与 android／androidx／gamepad／joystick／input／navigator／controller／gamecontroller／windows／gaming／xinput／flutter／gamepads 等只确认形与小写通用词黑字、Controller／Gamepad／Joystick／Button／Axis／Trigger／Dpad／Thumbstick／Buttons／value／pressed／touched／buttons／axes／connected／mapping／timestamp／index／key／events／list／dpads／switches／touchpads／light／motion／battery／haptics／controllers／up／down／left／right 太通用词黑字（个别语言本来蓝绿的除外）、Python 游戏手柄词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**365 新记的**：文档扫描具名类型审计补了八组文档扫描词（Kotlin／Java／Scala／Groovy GmsDocumentScanner／getStartScanIntent、Swift／ObjC VNDocumentCameraViewController、Dart CunningDocumentScanner／getPictures、C# ImageScanner／ScanFilesToFolderAsync 蓝绿）；同名普通文档扫描词会蓝绿（含 GmsDocumentScanner／VNDocumentCameraViewController／CunningDocumentScanner／ImageScanner）、包名／模块名与 android／androidx／documentscanner／mlkit／vision／visionkit／windows／devices／scanners／flutter 等只确认形与小写通用词黑字、Scanner／Document／Page／Pdf／Scan／Builder／getClient／build／getUri／title／delegate／isSupported／isAvailable／images／pdf／mode／cleanCache／DeviceClass／FromIdAsync／GetDeviceSelector／Jpeg／Xps／Png／Tiff／Flatbed／Feeder／Brightness／Contrast／ColorMode／Resolution／ScanRegion／PageSize 太通用词黑字（个别语言本来蓝绿的除外）、JS／TS 与 Python 文档扫描词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**366 新记的**：钱包与通行证具名类型审计补了七组钱包与通行证词（Kotlin／Java／Scala／Groovy WalletClient／loadPaymentData、JS／TS ApplePayCancelEvent／canMakePayment、Swift／ObjC PKAddPaymentPassViewController／canMakePayments 蓝绿）；同名普通钱包与通行证词会蓝绿（含 WalletClient／PKPass／PaymentRequest／ApplePaySession）、包名／模块名与 android／androidx／wallet／payments／gms／google／passkit／windows／flutter 等只确认形与小写通用词黑字、Wallet／Payment／Card／Token／Merchant／Transaction／Address／Builder／getClient／build／amount／currencyCode／totalPrice／status／show／abort／complete／retry／begin／label／total／currency／Pass／countryCode／delegate／passes／supportsVersion／oncancel／getEmail／serialNumber／localizedDescription 太通用词黑字（个别语言本来蓝绿的除外）、Dart／Python／C# 钱包与通行证词只确认黑字、HTML script／style 内嵌不染、汇编 fsin／fcos 黑字照旧，等 MT 截图。
**367 新记的**：备份与恢复具名类型审计补了六组备份恢复词（Kotlin／Java／Scala／Groovy BackupTransport／requestBackup、Swift CKSyncEngine／ubiquityIdentityToken、ObjC defaultStore／ubiquityIdentityToken 蓝绿）；同名普通备份恢复词会蓝绿、包名／模块名与小写通用词黑字、JS／TS／Dart／Python／C# 只确认黑字（含 persist），等 MT 截图。
**368 新记的**：电话与短信具名类型审计补了六组电话短信词（Kotlin／Java／Scala／Groovy SmsManager／sendTextMessage、Swift CXCallController／canSendText、ObjC CXCallController／reportNewIncomingCallWithUUID 蓝绿）；同名普通电话短信词会蓝绿、包名／模块名与小写通用词黑字、JS／TS／Dart／Python／C# 只确认黑字，等 MT 截图。
**369 新记的**：近场分享与 Wi-Fi 直连／热点具名类型审计补了六组近场分享词（Kotlin／Java／Scala／Groovy NearbyConnections／discoverPeers、Swift MCNearbyServiceAdvertiser／startAdvertisingPeer、ObjC MCNearbyServiceAdvertiser／applyConfiguration 蓝绿）；同名普通近场分享词会蓝绿、包名／模块名与小写通用词黑字、JS／TS／Dart／Python／C# 只确认黑字，等 MT 截图。
**370 新记的**：自动填充框架具名类型审计补了六组自动填充词（Kotlin／Java／Scala／Groovy AutofillManager／requestAutofill、Swift ASAuthorizationPasswordProvider／prepareCredentialList、ObjC ASAuthorizationPasswordProvider／sharedStore 蓝绿）；同名普通自动填充词会蓝绿、包名／模块名与小写通用词黑字、JS／TS／Dart／Python／C# 只确认黑字，等 MT 截图。
**371 新记的**：壁纸与动态壁纸具名类型审计补了四组壁纸词（Kotlin／Java／Scala／Groovy WallpaperManager／getWallpaperInfo 蓝绿）；同名普通壁纸词会蓝绿、包名／模块名与小写通用词黑字、Swift／ObjC／JS／TS／Dart／Python／C# 只确认黑字，等 MT 截图。
**372 新记的**：输入设备与指针捕获具名类型审计补了七组输入词（Kotlin／Java／Scala／Groovy InputChannel／requestPointerCapture、JS／TS onmousedown、Swift／ObjC UIPointerStyle／GCMouse 蓝绿）；同名普通输入词会蓝绿、包名／模块名与小写通用词黑字、Dart／Python／C# 只确认照旧，等 MT 截图。
**373 新记的**：地理围栏与活动识别具名类型审计补了六组地理围栏词（Kotlin／Java／Scala／Groovy DetectedActivity／addGeofences、Swift／ObjC CLMonitor／didEnterRegion 蓝绿）；同名普通地理围栏词会蓝绿、包名／模块名与小写通用词黑字、JS／TS／Dart／Python／C# 只确认照旧，等 MT 截图。
**374 新记的**：VPN 服务具名类型审计补了六组 VPN 词（Kotlin／Java／Scala／Groovy VpnManager／addRoute、Swift／ObjC NEVPNManager／startVPNTunnel 蓝绿）；同名普通 VPN 词会蓝绿、包名／模块名与小写通用词黑字、JS／TS／Dart／Python／C# 只确认照旧，等 MT 截图。
**375 新记的**：使用情况统计与应用操作具名类型审计补了四组 USAGE 词（Kotlin／Java／Scala／Groovy UsageEvents／queryUsageStats／OP_GET_USAGE_STATS 蓝绿）；同名普通使用情况统计词会蓝绿、包名／模块名与小写通用词黑字、Swift／ObjC／JS／TS／Dart／Python／C# 只确认照旧，等 MT 截图。
**376 新记的**：来电拦截与电信框架具名类型审计补了六组 TELECOM 词（Kotlin／Java／Scala／Groovy CallScreeningService／onScreenCall／ROLE_CALL_SCREENING、Swift CXCallDirectoryProvider／addBlockingEntry、ObjC CXCallDirectoryProvider／addBlockingEntryWithNextSequentialPhoneNumber 蓝绿）；同名普通电信词会蓝绿（含 Conference／onScreenCall／CXCallDirectoryProvider）、包名／模块名与 android／androidx／callkit／windows／flutter 等只确认形与小写通用词黑字、call／telecom／Call／answer／hold 太通用词黑字、JS／TS／Dart／Python／C# 电信词只确认照旧黑字、HTML script／style 内嵌不染照旧，等 MT 截图。
**377 新记的**：设备管理与企业策略具名类型审计补了四组 DEVICEADMIN 词（Kotlin／Java／Scala／Groovy DeviceAdminReceiver／lockNow／ACTION_ADD_DEVICE_ADMIN 蓝绿）；同名普通设备管理词会蓝绿（含 DeviceAdminReceiver／RestrictionsManager／lockNow）、包名／模块名与 android／androidx／managedsettings／windows／flutter 等只确认形与小写通用词黑字、device／policy／Policy／Admin／Device 太通用词黑字、Swift／ObjC／JS／TS／Dart／Python／C# 设备管理词只确认照旧黑字、HTML script／style 内嵌不染照旧，等 MT 截图。
**378 新记的**：屏保与环境模式具名类型审计补了四组 DREAM 词（Kotlin／Java／Scala／Groovy DreamService／onDreamingStarted／ACTION_DREAM_SETTINGS 蓝绿）；同名普通屏保与环境模式词会蓝绿（含 DreamService／AmbientLifecycleObserver／onDreamingStarted）、包名／模块名与 android／androidx／uikit／windows／flutter 等只确认形与小写通用词黑字、dream／ambient／Dream／Ambient 太通用词黑字、Swift／ObjC／JS／TS／Dart／Python／C# 屏保与环境模式词只确认照旧黑字、HTML script／style 内嵌不染照旧，等 MT 截图。

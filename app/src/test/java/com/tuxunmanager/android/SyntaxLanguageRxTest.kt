package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageRxTest: reactive stream audit tests in
 * v0.1.323 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageRxTest {

    @Test
    fun rx323KotlinJavaJsSwift() {
        // v0.1.323 reactive stream audit: Kotlin Flow and StateFlow, Java Observable and Flux, JS Observable and navigator, Swift AnyPublisher and PassthroughSubject dye; AppFlow and Combine stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "Flow", "val", "StateFlow", "val", "SharedFlow", "val", "MutableStateFlow", "val", "MutableSharedFlow", "val", "FlowCollector", "val", "AbstractFlow", "val", "ChannelFlow", "val", "CancellableFlow", "val", "FlowPreview", "val", "ExperimentalCoroutinesApi", "val", "ReceiveChannel", "val", "SendChannel", "val", "BroadcastChannel", "val", "ConflatedBroadcastChannel", "val", "Channel", "val", "ChannelIterator", "val", "ChannelResult", "val", "callbackFlow", "val", "channelFlow", "val", "flowOf", "val", "asFlow", "val", "stateIn", "val", "shareIn", "val", "collectAsState", "val", "collectAsStateWithLifecycle", "val", "SharingStarted", "val", "SharingCommand", "val", "WhileSubscribed", "val", "Eagerly", "val", "Lazily", "val", "Observable", "val", "Flowable", "val", "Single", "val", "Maybe", "val", "Completable", "val", "Disposable", "val", "CompositeDisposable", "val", "PublishSubject", "val", "BehaviorSubject", "val", "ReplaySubject", "val", "AsyncSubject", "val", "Scheduler", "val", "Schedulers", "val", "Observer", "val", "Subscriber", "val", "Subscription", "val", "Emitter", "val", "FlowableEmitter", "val", "ObservableEmitter", "val", "SingleEmitter", "val", "MaybeEmitter", "val", "CompletableEmitter", "val", "DisposableObserver", "val", "DisposableSingleObserver", "val", "Mono", "val", "Flux", "val", "Publisher", "val", "Processor", "val", "val", "flow", "val", "val", "val", "true"),
            keywords("val a0: Flow = x; val a1: StateFlow = x; val a2: SharedFlow = x; val a3: MutableStateFlow = x; val a4: MutableSharedFlow = x; val a5: FlowCollector = x; val a6: AbstractFlow = x; val a7: ChannelFlow = x; val a8: CancellableFlow = x; val a9: FlowPreview = x; val a10: ExperimentalCoroutinesApi = x; val a11: ReceiveChannel = x; val a12: SendChannel = x; val a13: BroadcastChannel = x; val a14: ConflatedBroadcastChannel = x; val a15: Channel = x; val a16: ChannelIterator = x; val a17: ChannelResult = x; val a18: callbackFlow = x; val a19: channelFlow = x; val a20: flowOf = x; val a21: asFlow = x; val a22: stateIn = x; val a23: shareIn = x; val a24: collectAsState = x; val a25: collectAsStateWithLifecycle = x; val a26: SharingStarted = x; val a27: SharingCommand = x; val a28: WhileSubscribed = x; val a29: Eagerly = x; val a30: Lazily = x; val a31: Observable = x; val a32: Flowable = x; val a33: Single = x; val a34: Maybe = x; val a35: Completable = x; val a36: Disposable = x; val a37: CompositeDisposable = x; val a38: PublishSubject = x; val a39: BehaviorSubject = x; val a40: ReplaySubject = x; val a41: AsyncSubject = x; val a42: Scheduler = x; val a43: Schedulers = x; val a44: Observer = x; val a45: Subscriber = x; val a46: Subscription = x; val a47: Emitter = x; val a48: FlowableEmitter = x; val a49: ObservableEmitter = x; val a50: SingleEmitter = x; val a51: MaybeEmitter = x; val a52: CompletableEmitter = x; val a53: DisposableObserver = x; val a54: DisposableSingleObserver = x; val a55: Mono = x; val a56: Flux = x; val a57: Publisher = x; val a58: Processor = x; val a59: AppFlow = x; val a60: flow = x; val a61: kotlinx = x; val a62: coroutines = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Flow = x; val a1: StateFlow = x; val a2: SharedFlow = x; val a3: MutableStateFlow = x; val a4: MutableSharedFlow = x; val a5: FlowCollector = x; val a6: AbstractFlow = x; val a7: ChannelFlow = x; val a8: CancellableFlow = x; val a9: FlowPreview = x; val a10: ExperimentalCoroutinesApi = x; val a11: ReceiveChannel = x; val a12: SendChannel = x; val a13: BroadcastChannel = x; val a14: ConflatedBroadcastChannel = x; val a15: Channel = x; val a16: ChannelIterator = x; val a17: ChannelResult = x; val a18: callbackFlow = x; val a19: channelFlow = x; val a20: flowOf = x; val a21: asFlow = x; val a22: stateIn = x; val a23: shareIn = x; val a24: collectAsState = x; val a25: collectAsStateWithLifecycle = x; val a26: SharingStarted = x; val a27: SharingCommand = x; val a28: WhileSubscribed = x; val a29: Eagerly = x; val a30: Lazily = x; val a31: Observable = x; val a32: Flowable = x; val a33: Single = x; val a34: Maybe = x; val a35: Completable = x; val a36: Disposable = x; val a37: CompositeDisposable = x; val a38: PublishSubject = x; val a39: BehaviorSubject = x; val a40: ReplaySubject = x; val a41: AsyncSubject = x; val a42: Scheduler = x; val a43: Schedulers = x; val a44: Observer = x; val a45: Subscriber = x; val a46: Subscription = x; val a47: Emitter = x; val a48: FlowableEmitter = x; val a49: ObservableEmitter = x; val a50: SingleEmitter = x; val a51: MaybeEmitter = x; val a52: CompletableEmitter = x; val a53: DisposableObserver = x; val a54: DisposableSingleObserver = x; val a55: Mono = x; val a56: Flux = x; val a57: Publisher = x; val a58: Processor = x; val a59: AppFlow = x; val a60: flow = x; val a61: kotlinx = x; val a62: coroutines = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "Flow", "val", "StateFlow", "val", "val", "MutableStateFlow", "val", "true"),
            keywords("val a: Flow = f; val b: StateFlow = s; val c: AppFlow = v; val d: MutableStateFlow = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: Flow = f; val b: StateFlow = s; val c: AppFlow = v; val d: MutableStateFlow = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("Observable", "null", "Flowable", "null", "Single", "null", "Maybe", "null", "Completable", "null", "Disposable", "null", "CompositeDisposable", "null", "Mono", "null", "Flux", "null", "PublishSubject", "null", "BehaviorSubject", "null", "ReplaySubject", "null", "AsyncSubject", "null", "UnicastSubject", "null", "PublishProcessor", "null", "BehaviorProcessor", "null", "ReplayProcessor", "null", "UnicastProcessor", "null", "Emitter", "null", "FlowableEmitter", "null", "ObservableEmitter", "null", "SingleEmitter", "null", "MaybeEmitter", "null", "CompletableEmitter", "null", "Observer", "null", "Subscriber", "null", "Subscription", "null", "Scheduler", "null", "Schedulers", "null", "DisposableObserver", "null", "DisposableSingleObserver", "null", "DisposableMaybeObserver", "null", "DisposableCompletableObserver", "null", "ResourceObserver", "null", "ResourceSubscriber", "null", "FlowableSubscriber", "null", "FlowableObserver", "null", "SingleObserver", "null", "MaybeObserver", "null", "CompletableObserver", "null", "ParallelFlowable", "null", "ConnectableObservable", "null", "ConnectableFlowable", "null", "GroupedObservable", "null", "GroupedFlowable", "null", "TestObserver", "null", "TestSubscriber", "null", "TestScheduler", "null", "VirtualTimeScheduler", "null", "BackpressureStrategy", "null", "BackpressureKind", "null", "FlowableOnSubscribe", "null", "ObservableOnSubscribe", "null", "SingleOnSubscribe", "null", "MaybeOnSubscribe", "null", "CompletableOnSubscribe", "null", "DisposableContainer", "null", "Publisher", "null", "Processor", "null", "SubmissionPublisher", "null", "Hooks", "null", "Context", "null", "ContextView", "null", "Signal", "null", "SignalType", "null", "Fuseable", "null", "Scannable", "null", "CorePublisher", "null", "CoreSubscriber", "null", "Flow", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("Observable a0 = null; Flowable a1 = null; Single a2 = null; Maybe a3 = null; Completable a4 = null; Disposable a5 = null; CompositeDisposable a6 = null; Mono a7 = null; Flux a8 = null; PublishSubject a9 = null; BehaviorSubject a10 = null; ReplaySubject a11 = null; AsyncSubject a12 = null; UnicastSubject a13 = null; PublishProcessor a14 = null; BehaviorProcessor a15 = null; ReplayProcessor a16 = null; UnicastProcessor a17 = null; Emitter a18 = null; FlowableEmitter a19 = null; ObservableEmitter a20 = null; SingleEmitter a21 = null; MaybeEmitter a22 = null; CompletableEmitter a23 = null; Observer a24 = null; Subscriber a25 = null; Subscription a26 = null; Scheduler a27 = null; Schedulers a28 = null; DisposableObserver a29 = null; DisposableSingleObserver a30 = null; DisposableMaybeObserver a31 = null; DisposableCompletableObserver a32 = null; ResourceObserver a33 = null; ResourceSubscriber a34 = null; FlowableSubscriber a35 = null; FlowableObserver a36 = null; SingleObserver a37 = null; MaybeObserver a38 = null; CompletableObserver a39 = null; ParallelFlowable a40 = null; ConnectableObservable a41 = null; ConnectableFlowable a42 = null; GroupedObservable a43 = null; GroupedFlowable a44 = null; TestObserver a45 = null; TestSubscriber a46 = null; TestScheduler a47 = null; VirtualTimeScheduler a48 = null; BackpressureStrategy a49 = null; BackpressureKind a50 = null; FlowableOnSubscribe a51 = null; ObservableOnSubscribe a52 = null; SingleOnSubscribe a53 = null; MaybeOnSubscribe a54 = null; CompletableOnSubscribe a55 = null; DisposableContainer a56 = null; Publisher a57 = null; Processor a58 = null; SubmissionPublisher a59 = null; Hooks a60 = null; Context a61 = null; ContextView a62 = null; Signal a63 = null; SignalType a64 = null; Fuseable a65 = null; Scannable a66 = null; CorePublisher a67 = null; CoreSubscriber a68 = null; Flow a69 = null; AppObservable a70 = null; io a71 = null; reactivex a72 = null; reactor a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Observable a0 = null; Flowable a1 = null; Single a2 = null; Maybe a3 = null; Completable a4 = null; Disposable a5 = null; CompositeDisposable a6 = null; Mono a7 = null; Flux a8 = null; PublishSubject a9 = null; BehaviorSubject a10 = null; ReplaySubject a11 = null; AsyncSubject a12 = null; UnicastSubject a13 = null; PublishProcessor a14 = null; BehaviorProcessor a15 = null; ReplayProcessor a16 = null; UnicastProcessor a17 = null; Emitter a18 = null; FlowableEmitter a19 = null; ObservableEmitter a20 = null; SingleEmitter a21 = null; MaybeEmitter a22 = null; CompletableEmitter a23 = null; Observer a24 = null; Subscriber a25 = null; Subscription a26 = null; Scheduler a27 = null; Schedulers a28 = null; DisposableObserver a29 = null; DisposableSingleObserver a30 = null; DisposableMaybeObserver a31 = null; DisposableCompletableObserver a32 = null; ResourceObserver a33 = null; ResourceSubscriber a34 = null; FlowableSubscriber a35 = null; FlowableObserver a36 = null; SingleObserver a37 = null; MaybeObserver a38 = null; CompletableObserver a39 = null; ParallelFlowable a40 = null; ConnectableObservable a41 = null; ConnectableFlowable a42 = null; GroupedObservable a43 = null; GroupedFlowable a44 = null; TestObserver a45 = null; TestSubscriber a46 = null; TestScheduler a47 = null; VirtualTimeScheduler a48 = null; BackpressureStrategy a49 = null; BackpressureKind a50 = null; FlowableOnSubscribe a51 = null; ObservableOnSubscribe a52 = null; SingleOnSubscribe a53 = null; MaybeOnSubscribe a54 = null; CompletableOnSubscribe a55 = null; DisposableContainer a56 = null; Publisher a57 = null; Processor a58 = null; SubmissionPublisher a59 = null; Hooks a60 = null; Context a61 = null; ContextView a62 = null; Signal a63 = null; SignalType a64 = null; Fuseable a65 = null; Scannable a66 = null; CorePublisher a67 = null; CoreSubscriber a68 = null; Flow a69 = null; AppObservable a70 = null; io a71 = null; reactivex a72 = null; reactor a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("Observable", "null", "Flux", "null", "boolean", "true"),
            keywords("Observable a = null; Flux b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Observable a = null; Flux b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "Observable", "const", "Subject", "const", "BehaviorSubject", "const", "ReplaySubject", "const", "AsyncSubject", "const", "Subscription", "const", "Subscriber", "const", "Observer", "const", "Scheduler", "const", "VirtualTimeScheduler", "const", "TestScheduler", "const", "ConnectableObservable", "const", "GroupedObservable", "const", "Notification", "const", "EMPTY", "const", "NEVER", "const", "AsyncScheduler", "const", "QueueScheduler", "const", "AnimationFrameScheduler", "const", "AsapScheduler", "const", "const", "const", "combineLatest", "const", "forkJoin", "const", "throwError", "const", "const", "concat", "const", "const", "const", "const", "map", "const", "filter", "const", "switchMap", "const", "mergeMap", "const", "concatMap", "const", "debounceTime", "const", "distinctUntilChanged", "const", "takeUntil", "const", "catchError", "const", "of", "const", "from", "const", "const", "const", "const", "true"),
            keywords("const a0 = Observable; const a1 = Subject; const a2 = BehaviorSubject; const a3 = ReplaySubject; const a4 = AsyncSubject; const a5 = Subscription; const a6 = Subscriber; const a7 = Observer; const a8 = Scheduler; const a9 = VirtualTimeScheduler; const a10 = TestScheduler; const a11 = ConnectableObservable; const a12 = GroupedObservable; const a13 = Notification; const a14 = EMPTY; const a15 = NEVER; const a16 = AsyncScheduler; const a17 = QueueScheduler; const a18 = AnimationFrameScheduler; const a19 = AsapScheduler; const a20 = interval; const a21 = timer; const a22 = combineLatest; const a23 = forkJoin; const a24 = throwError; const a25 = merge; const a26 = concat; const a27 = zip; const a28 = race; const a29 = pipe; const a30 = map; const a31 = filter; const a32 = switchMap; const a33 = mergeMap; const a34 = concatMap; const a35 = debounceTime; const a36 = distinctUntilChanged; const a37 = takeUntil; const a38 = catchError; const a39 = of; const a40 = from; const a41 = rxjs; const a42 = AppObservable; const a43 = operators; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Observable; const a1 = Subject; const a2 = BehaviorSubject; const a3 = ReplaySubject; const a4 = AsyncSubject; const a5 = Subscription; const a6 = Subscriber; const a7 = Observer; const a8 = Scheduler; const a9 = VirtualTimeScheduler; const a10 = TestScheduler; const a11 = ConnectableObservable; const a12 = GroupedObservable; const a13 = Notification; const a14 = EMPTY; const a15 = NEVER; const a16 = AsyncScheduler; const a17 = QueueScheduler; const a18 = AnimationFrameScheduler; const a19 = AsapScheduler; const a20 = interval; const a21 = timer; const a22 = combineLatest; const a23 = forkJoin; const a24 = throwError; const a25 = merge; const a26 = concat; const a27 = zip; const a28 = race; const a29 = pipe; const a30 = map; const a31 = filter; const a32 = switchMap; const a33 = mergeMap; const a34 = concatMap; const a35 = debounceTime; const a36 = distinctUntilChanged; const a37 = takeUntil; const a38 = catchError; const a39 = of; const a40 = from; const a41 = rxjs; const a42 = AppObservable; const a43 = operators; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "Observable", "const", "navigator", "const", "true"),
            keywords("const a = Observable; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = Observable; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "Observable", "let", "Subject", "let", "BehaviorSubject", "let", "ReplaySubject", "let", "AsyncSubject", "let", "Subscription", "let", "Subscriber", "let", "Observer", "let", "Scheduler", "let", "VirtualTimeScheduler", "let", "TestScheduler", "let", "ConnectableObservable", "let", "GroupedObservable", "let", "Notification", "let", "EMPTY", "let", "NEVER", "let", "AsyncScheduler", "let", "QueueScheduler", "let", "AnimationFrameScheduler", "let", "AsapScheduler", "let", "let", "let", "combineLatest", "let", "forkJoin", "let", "throwError", "let", "let", "concat", "let", "let", "let", "let", "map", "let", "filter", "let", "switchMap", "let", "mergeMap", "let", "concatMap", "let", "debounceTime", "let", "distinctUntilChanged", "let", "takeUntil", "let", "catchError", "let", "of", "let", "from", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: Observable = x; let a1: Subject = x; let a2: BehaviorSubject = x; let a3: ReplaySubject = x; let a4: AsyncSubject = x; let a5: Subscription = x; let a6: Subscriber = x; let a7: Observer = x; let a8: Scheduler = x; let a9: VirtualTimeScheduler = x; let a10: TestScheduler = x; let a11: ConnectableObservable = x; let a12: GroupedObservable = x; let a13: Notification = x; let a14: EMPTY = x; let a15: NEVER = x; let a16: AsyncScheduler = x; let a17: QueueScheduler = x; let a18: AnimationFrameScheduler = x; let a19: AsapScheduler = x; let a20: interval = x; let a21: timer = x; let a22: combineLatest = x; let a23: forkJoin = x; let a24: throwError = x; let a25: merge = x; let a26: concat = x; let a27: zip = x; let a28: race = x; let a29: pipe = x; let a30: map = x; let a31: filter = x; let a32: switchMap = x; let a33: mergeMap = x; let a34: concatMap = x; let a35: debounceTime = x; let a36: distinctUntilChanged = x; let a37: takeUntil = x; let a38: catchError = x; let a39: of = x; let a40: from = x; let a41: rxjs = x; let a42: AppObservable = x; let a43: operators = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Observable = x; let a1: Subject = x; let a2: BehaviorSubject = x; let a3: ReplaySubject = x; let a4: AsyncSubject = x; let a5: Subscription = x; let a6: Subscriber = x; let a7: Observer = x; let a8: Scheduler = x; let a9: VirtualTimeScheduler = x; let a10: TestScheduler = x; let a11: ConnectableObservable = x; let a12: GroupedObservable = x; let a13: Notification = x; let a14: EMPTY = x; let a15: NEVER = x; let a16: AsyncScheduler = x; let a17: QueueScheduler = x; let a18: AnimationFrameScheduler = x; let a19: AsapScheduler = x; let a20: interval = x; let a21: timer = x; let a22: combineLatest = x; let a23: forkJoin = x; let a24: throwError = x; let a25: merge = x; let a26: concat = x; let a27: zip = x; let a28: race = x; let a29: pipe = x; let a30: map = x; let a31: filter = x; let a32: switchMap = x; let a33: mergeMap = x; let a34: concatMap = x; let a35: debounceTime = x; let a36: distinctUntilChanged = x; let a37: takeUntil = x; let a38: catchError = x; let a39: of = x; let a40: from = x; let a41: rxjs = x; let a42: AppObservable = x; let a43: operators = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "Observable", "const", "true"),
            keywords("let a: Observable = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Observable = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "Publisher", "var", "AnyPublisher", "var", "PassthroughSubject", "var", "CurrentValueSubject", "var", "AnyCancellable", "var", "Cancellable", "var", "Subscriber", "var", "Subscription", "var", "Subscribers", "var", "Publishers", "var", "Subject", "var", "ObservableObject", "var", "Published", "var", "Future", "var", "Deferred", "var", "Just", "var", "Empty", "var", "Fail", "var", "Record", "var", "Observable", "var", "BehaviorSubject", "var", "PublishSubject", "var", "ReplaySubject", "var", "AsyncSubject", "var", "Disposable", "var", "CompositeDisposable", "var", "DisposeBag", "var", "SchedulerType", "var", "MainScheduler", "var", "ConcurrentDispatchQueueScheduler", "var", "SerialDispatchQueueScheduler", "var", "OperationQueueScheduler", "var", "HistoricalScheduler", "var", "VirtualTimeScheduler", "var", "TestScheduler", "var", "AnyObserver", "var", "ObserverType", "var", "ObservableType", "var", "SubjectType", "var", "ConnectableObservable", "var", "GroupedObservable", "var", "PrimitiveSequence", "var", "Single", "var", "Maybe", "var", "Completable", "var", "Infallible", "var", "Driver", "var", "Signal", "var", "ControlProperty", "var", "ControlEvent", "var", "Binder", "var", "Reactive", "var", "CombineLatest", "var", "Zip", "var", "Merge", "var", "Map", "var", "Filter", "var", "var", "var", "let", "true"),
            keywords("var a0: Publisher = x; var a1: AnyPublisher = x; var a2: PassthroughSubject = x; var a3: CurrentValueSubject = x; var a4: AnyCancellable = x; var a5: Cancellable = x; var a6: Subscriber = x; var a7: Subscription = x; var a8: Subscribers = x; var a9: Publishers = x; var a10: Subject = x; var a11: ObservableObject = x; var a12: Published = x; var a13: Future = x; var a14: Deferred = x; var a15: Just = x; var a16: Empty = x; var a17: Fail = x; var a18: Record = x; var a19: Observable = x; var a20: BehaviorSubject = x; var a21: PublishSubject = x; var a22: ReplaySubject = x; var a23: AsyncSubject = x; var a24: Disposable = x; var a25: CompositeDisposable = x; var a26: DisposeBag = x; var a27: SchedulerType = x; var a28: MainScheduler = x; var a29: ConcurrentDispatchQueueScheduler = x; var a30: SerialDispatchQueueScheduler = x; var a31: OperationQueueScheduler = x; var a32: HistoricalScheduler = x; var a33: VirtualTimeScheduler = x; var a34: TestScheduler = x; var a35: AnyObserver = x; var a36: ObserverType = x; var a37: ObservableType = x; var a38: SubjectType = x; var a39: ConnectableObservable = x; var a40: GroupedObservable = x; var a41: PrimitiveSequence = x; var a42: Single = x; var a43: Maybe = x; var a44: Completable = x; var a45: Infallible = x; var a46: Driver = x; var a47: Signal = x; var a48: ControlProperty = x; var a49: ControlEvent = x; var a50: Binder = x; var a51: Reactive = x; var a52: CombineLatest = x; var a53: Zip = x; var a54: Merge = x; var a55: Map = x; var a56: Filter = x; var a57: Combine = x; var a58: RxSwift = x; var a59: AppPublisher = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Publisher = x; var a1: AnyPublisher = x; var a2: PassthroughSubject = x; var a3: CurrentValueSubject = x; var a4: AnyCancellable = x; var a5: Cancellable = x; var a6: Subscriber = x; var a7: Subscription = x; var a8: Subscribers = x; var a9: Publishers = x; var a10: Subject = x; var a11: ObservableObject = x; var a12: Published = x; var a13: Future = x; var a14: Deferred = x; var a15: Just = x; var a16: Empty = x; var a17: Fail = x; var a18: Record = x; var a19: Observable = x; var a20: BehaviorSubject = x; var a21: PublishSubject = x; var a22: ReplaySubject = x; var a23: AsyncSubject = x; var a24: Disposable = x; var a25: CompositeDisposable = x; var a26: DisposeBag = x; var a27: SchedulerType = x; var a28: MainScheduler = x; var a29: ConcurrentDispatchQueueScheduler = x; var a30: SerialDispatchQueueScheduler = x; var a31: OperationQueueScheduler = x; var a32: HistoricalScheduler = x; var a33: VirtualTimeScheduler = x; var a34: TestScheduler = x; var a35: AnyObserver = x; var a36: ObserverType = x; var a37: ObservableType = x; var a38: SubjectType = x; var a39: ConnectableObservable = x; var a40: GroupedObservable = x; var a41: PrimitiveSequence = x; var a42: Single = x; var a43: Maybe = x; var a44: Completable = x; var a45: Infallible = x; var a46: Driver = x; var a47: Signal = x; var a48: ControlProperty = x; var a49: ControlEvent = x; var a50: Binder = x; var a51: Reactive = x; var a52: CombineLatest = x; var a53: Zip = x; var a54: Merge = x; var a55: Map = x; var a56: Filter = x; var a57: Combine = x; var a58: RxSwift = x; var a59: AppPublisher = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "AnyPublisher", "var", "PassthroughSubject", "var", "var", "AnyCancellable", "let", "true"),
            keywords("var a: AnyPublisher = c; var b: PassthroughSubject = m; var c: Combine = k; var d: AnyCancellable = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: AnyPublisher = c; var b: PassthroughSubject = m; var c: Combine = k; var d: AnyCancellable = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun rx323DartScalaCsGroovy() {
        // v0.1.323 reactive stream audit: Dart StreamController and BehaviorSubject, Scala Source and ZStream, C# IObservable and BehaviorSubject, Groovy Observable and Flux dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Stream", "var", "StreamController", "var", "StreamSubscription", "var", "StreamSink", "var", "StreamTransformer", "var", "StreamConsumer", "var", "StreamIterator", "var", "StreamView", "var", "BehaviorSubject", "var", "PublishSubject", "var", "ReplaySubject", "var", "Subject", "var", "ValueStream", "var", "ValueConnectableStream", "var", "ConnectableStream", "var", "Rx", "var", "CompositeSubscription", "var", "StreamBuilder", "var", "MergeStream", "var", "ConcatStream", "var", "CombineLatestStream", "var", "ZipStream", "var", "RaceStream", "var", "ForkJoinStream", "var", "SwitchLatestStream", "var", "TimerStream", "var", "IntervalStream", "var", "DeferStream", "var", "NeverStream", "var", "RepeatStream", "var", "RetryStream", "var", "RangeStream", "var", "SequenceStream", "var", "UsingStream", "var", "GroupByStream", "var", "FlatMapStream", "var", "StreamProvider", "var", "Future", "var", "FutureBuilder", "var", "var", "var", "var", "true"),
            keywords("var a0: Stream = x; var a1: StreamController = x; var a2: StreamSubscription = x; var a3: StreamSink = x; var a4: StreamTransformer = x; var a5: StreamConsumer = x; var a6: StreamIterator = x; var a7: StreamView = x; var a8: BehaviorSubject = x; var a9: PublishSubject = x; var a10: ReplaySubject = x; var a11: Subject = x; var a12: ValueStream = x; var a13: ValueConnectableStream = x; var a14: ConnectableStream = x; var a15: Rx = x; var a16: CompositeSubscription = x; var a17: StreamBuilder = x; var a18: MergeStream = x; var a19: ConcatStream = x; var a20: CombineLatestStream = x; var a21: ZipStream = x; var a22: RaceStream = x; var a23: ForkJoinStream = x; var a24: SwitchLatestStream = x; var a25: TimerStream = x; var a26: IntervalStream = x; var a27: DeferStream = x; var a28: NeverStream = x; var a29: RepeatStream = x; var a30: RetryStream = x; var a31: RangeStream = x; var a32: SequenceStream = x; var a33: UsingStream = x; var a34: GroupByStream = x; var a35: FlatMapStream = x; var a36: StreamProvider = x; var a37: Future = x; var a38: FutureBuilder = x; var a39: rxdart = x; var a40: AppStream = x; var a41: stream = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Stream = x; var a1: StreamController = x; var a2: StreamSubscription = x; var a3: StreamSink = x; var a4: StreamTransformer = x; var a5: StreamConsumer = x; var a6: StreamIterator = x; var a7: StreamView = x; var a8: BehaviorSubject = x; var a9: PublishSubject = x; var a10: ReplaySubject = x; var a11: Subject = x; var a12: ValueStream = x; var a13: ValueConnectableStream = x; var a14: ConnectableStream = x; var a15: Rx = x; var a16: CompositeSubscription = x; var a17: StreamBuilder = x; var a18: MergeStream = x; var a19: ConcatStream = x; var a20: CombineLatestStream = x; var a21: ZipStream = x; var a22: RaceStream = x; var a23: ForkJoinStream = x; var a24: SwitchLatestStream = x; var a25: TimerStream = x; var a26: IntervalStream = x; var a27: DeferStream = x; var a28: NeverStream = x; var a29: RepeatStream = x; var a30: RetryStream = x; var a31: RangeStream = x; var a32: SequenceStream = x; var a33: UsingStream = x; var a34: GroupByStream = x; var a35: FlatMapStream = x; var a36: StreamProvider = x; var a37: Future = x; var a38: FutureBuilder = x; var a39: rxdart = x; var a40: AppStream = x; var a41: stream = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "StreamController", "var", "BehaviorSubject", "var", "var", "true"),
            keywords("var a: StreamController = f; var b: BehaviorSubject = c; var c: AppStream = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: StreamController = f; var b: BehaviorSubject = c; var c: AppStream = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "Source", "null", "val", "Sink", "null", "val", "Flow", "null", "val", "ZStream", "null", "val", "ZSink", "null", "val", "ZChannel", "null", "val", "ZPipeline", "null", "val", "ZTransducer", "null", "val", "RunnableGraph", "null", "val", "Graph", "null", "val", "GraphDSL", "null", "val", "BidiFlow", "null", "val", "FanOutShape", "null", "val", "FanInShape", "null", "val", "UniformFanInShape", "null", "val", "UniformFanOutShape", "null", "val", "Merge", "null", "val", "Broadcast", "null", "val", "Balance", "null", "val", "Zip", "null", "val", "Unzip", "null", "val", "Concat", "null", "val", "Partition", "null", "val", "KillSwitch", "null", "val", "UniqueKillSwitch", "null", "val", "SharedKillSwitch", "null", "val", "KillSwitches", "null", "val", "Materializer", "null", "val", "ActorMaterializer", "null", "val", "SystemMaterializer", "null", "val", "StreamRefs", "null", "val", "SourceRef", "null", "val", "SinkRef", "null", "val", "FlowShape", "null", "val", "SourceShape", "null", "val", "SinkShape", "null", "val", "Shape", "null", "val", "Inlet", "null", "val", "Outlet", "null", "val", "Attributes", "null", "val", "ActorAttributes", "null", "val", "Supervision", "null", "val", "RestartSource", "null", "val", "RestartSink", "null", "val", "RestartFlow", "null", "val", "SourceQueueWithComplete", "null", "val", "SinkQueueWithCancel", "null", "val", "QueueOfferResult", "null", "val", "Stream", "null", "val", "Pipe", "null", "val", "Signal", "null", "val", "Topic", "null", "val", "Channel", "null", "val", "Pull", "null", "val", "Chunk", "null", "val", "Observable", "null", "val", "Observer", "null", "val", "Subscriber", "null", "val", "Subscription", "null", "val", "Subject", "null", "val", "PublishSubject", "null", "val", "BehaviorSubject", "null", "val", "ReplaySubject", "null", "val", "AsyncSubject", "null", "val", "Scheduler", "null", "val", "CompositeSubscription", "null", "val", "SerialSubscription", "null", "val", "MultipleAssignmentSubscription", "null", "val", "BooleanSubscription", "null", "val", "Cancelable", "null", "val", "Ack", "null", "val", "Consumer", "null", "val", "Producer", "null", "val", "ZQueue", "null", "val", "Queue", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: Source = null; val a1: Sink = null; val a2: Flow = null; val a3: ZStream = null; val a4: ZSink = null; val a5: ZChannel = null; val a6: ZPipeline = null; val a7: ZTransducer = null; val a8: RunnableGraph = null; val a9: Graph = null; val a10: GraphDSL = null; val a11: BidiFlow = null; val a12: FanOutShape = null; val a13: FanInShape = null; val a14: UniformFanInShape = null; val a15: UniformFanOutShape = null; val a16: Merge = null; val a17: Broadcast = null; val a18: Balance = null; val a19: Zip = null; val a20: Unzip = null; val a21: Concat = null; val a22: Partition = null; val a23: KillSwitch = null; val a24: UniqueKillSwitch = null; val a25: SharedKillSwitch = null; val a26: KillSwitches = null; val a27: Materializer = null; val a28: ActorMaterializer = null; val a29: SystemMaterializer = null; val a30: StreamRefs = null; val a31: SourceRef = null; val a32: SinkRef = null; val a33: FlowShape = null; val a34: SourceShape = null; val a35: SinkShape = null; val a36: Shape = null; val a37: Inlet = null; val a38: Outlet = null; val a39: Attributes = null; val a40: ActorAttributes = null; val a41: Supervision = null; val a42: RestartSource = null; val a43: RestartSink = null; val a44: RestartFlow = null; val a45: SourceQueueWithComplete = null; val a46: SinkQueueWithCancel = null; val a47: QueueOfferResult = null; val a48: Stream = null; val a49: Pipe = null; val a50: Signal = null; val a51: Topic = null; val a52: Channel = null; val a53: Pull = null; val a54: Chunk = null; val a55: Observable = null; val a56: Observer = null; val a57: Subscriber = null; val a58: Subscription = null; val a59: Subject = null; val a60: PublishSubject = null; val a61: BehaviorSubject = null; val a62: ReplaySubject = null; val a63: AsyncSubject = null; val a64: Scheduler = null; val a65: CompositeSubscription = null; val a66: SerialSubscription = null; val a67: MultipleAssignmentSubscription = null; val a68: BooleanSubscription = null; val a69: Cancelable = null; val a70: Ack = null; val a71: Consumer = null; val a72: Producer = null; val a73: ZQueue = null; val a74: Queue = null; val a75: akka = null; val a76: zio = null; val a77: fs2 = null; val a78: AppSource = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Source = null; val a1: Sink = null; val a2: Flow = null; val a3: ZStream = null; val a4: ZSink = null; val a5: ZChannel = null; val a6: ZPipeline = null; val a7: ZTransducer = null; val a8: RunnableGraph = null; val a9: Graph = null; val a10: GraphDSL = null; val a11: BidiFlow = null; val a12: FanOutShape = null; val a13: FanInShape = null; val a14: UniformFanInShape = null; val a15: UniformFanOutShape = null; val a16: Merge = null; val a17: Broadcast = null; val a18: Balance = null; val a19: Zip = null; val a20: Unzip = null; val a21: Concat = null; val a22: Partition = null; val a23: KillSwitch = null; val a24: UniqueKillSwitch = null; val a25: SharedKillSwitch = null; val a26: KillSwitches = null; val a27: Materializer = null; val a28: ActorMaterializer = null; val a29: SystemMaterializer = null; val a30: StreamRefs = null; val a31: SourceRef = null; val a32: SinkRef = null; val a33: FlowShape = null; val a34: SourceShape = null; val a35: SinkShape = null; val a36: Shape = null; val a37: Inlet = null; val a38: Outlet = null; val a39: Attributes = null; val a40: ActorAttributes = null; val a41: Supervision = null; val a42: RestartSource = null; val a43: RestartSink = null; val a44: RestartFlow = null; val a45: SourceQueueWithComplete = null; val a46: SinkQueueWithCancel = null; val a47: QueueOfferResult = null; val a48: Stream = null; val a49: Pipe = null; val a50: Signal = null; val a51: Topic = null; val a52: Channel = null; val a53: Pull = null; val a54: Chunk = null; val a55: Observable = null; val a56: Observer = null; val a57: Subscriber = null; val a58: Subscription = null; val a59: Subject = null; val a60: PublishSubject = null; val a61: BehaviorSubject = null; val a62: ReplaySubject = null; val a63: AsyncSubject = null; val a64: Scheduler = null; val a65: CompositeSubscription = null; val a66: SerialSubscription = null; val a67: MultipleAssignmentSubscription = null; val a68: BooleanSubscription = null; val a69: Cancelable = null; val a70: Ack = null; val a71: Consumer = null; val a72: Producer = null; val a73: ZQueue = null; val a74: Queue = null; val a75: akka = null; val a76: zio = null; val a77: fs2 = null; val a78: AppSource = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "Source", "null", "val", "ZStream", "null", "val", "true"),
            keywords("val a: Source = null; val b: ZStream = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: Source = null; val b: ZStream = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("IObservable", "null", "IObserver", "null", "Subject", "null", "BehaviorSubject", "null", "ReplaySubject", "null", "AsyncSubject", "null", "ConnectableObservable", "null", "GroupedObservable", "null", "IConnectableObservable", "null", "IGroupedObservable", "null", "IDisposable", "null", "Disposable", "null", "CompositeDisposable", "null", "SerialDisposable", "null", "SingleAssignmentDisposable", "null", "MultipleAssignmentDisposable", "null", "CancellationDisposable", "null", "BooleanDisposable", "null", "ScheduledDisposable", "null", "RefCountDisposable", "null", "StableCompositeDisposable", "null", "IScheduler", "null", "Scheduler", "null", "ImmediateScheduler", "null", "CurrentThreadScheduler", "null", "DefaultScheduler", "null", "ThreadPoolScheduler", "null", "TaskPoolScheduler", "null", "NewThreadScheduler", "null", "EventLoopScheduler", "null", "HistoricalScheduler", "null", "VirtualTimeScheduler", "null", "TestScheduler", "null", "Observer", "null", "Observable", "null", "Notification", "null", "ISubject", "null", "IAsyncEnumerable", "null", "IAsyncEnumerator", "null", "null", "null", "null", "bool", "true"),
            keywords("IObservable a0 = null; IObserver a1 = null; Subject a2 = null; BehaviorSubject a3 = null; ReplaySubject a4 = null; AsyncSubject a5 = null; ConnectableObservable a6 = null; GroupedObservable a7 = null; IConnectableObservable a8 = null; IGroupedObservable a9 = null; IDisposable a10 = null; Disposable a11 = null; CompositeDisposable a12 = null; SerialDisposable a13 = null; SingleAssignmentDisposable a14 = null; MultipleAssignmentDisposable a15 = null; CancellationDisposable a16 = null; BooleanDisposable a17 = null; ScheduledDisposable a18 = null; RefCountDisposable a19 = null; StableCompositeDisposable a20 = null; IScheduler a21 = null; Scheduler a22 = null; ImmediateScheduler a23 = null; CurrentThreadScheduler a24 = null; DefaultScheduler a25 = null; ThreadPoolScheduler a26 = null; TaskPoolScheduler a27 = null; NewThreadScheduler a28 = null; EventLoopScheduler a29 = null; HistoricalScheduler a30 = null; VirtualTimeScheduler a31 = null; TestScheduler a32 = null; Observer a33 = null; Observable a34 = null; Notification a35 = null; ISubject a36 = null; IAsyncEnumerable a37 = null; IAsyncEnumerator a38 = null; System a39 = null; Reactive a40 = null; AppObservable a41 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IObservable a0 = null; IObserver a1 = null; Subject a2 = null; BehaviorSubject a3 = null; ReplaySubject a4 = null; AsyncSubject a5 = null; ConnectableObservable a6 = null; GroupedObservable a7 = null; IConnectableObservable a8 = null; IGroupedObservable a9 = null; IDisposable a10 = null; Disposable a11 = null; CompositeDisposable a12 = null; SerialDisposable a13 = null; SingleAssignmentDisposable a14 = null; MultipleAssignmentDisposable a15 = null; CancellationDisposable a16 = null; BooleanDisposable a17 = null; ScheduledDisposable a18 = null; RefCountDisposable a19 = null; StableCompositeDisposable a20 = null; IScheduler a21 = null; Scheduler a22 = null; ImmediateScheduler a23 = null; CurrentThreadScheduler a24 = null; DefaultScheduler a25 = null; ThreadPoolScheduler a26 = null; TaskPoolScheduler a27 = null; NewThreadScheduler a28 = null; EventLoopScheduler a29 = null; HistoricalScheduler a30 = null; VirtualTimeScheduler a31 = null; TestScheduler a32 = null; Observer a33 = null; Observable a34 = null; Notification a35 = null; ISubject a36 = null; IAsyncEnumerable a37 = null; IAsyncEnumerator a38 = null; System a39 = null; Reactive a40 = null; AppObservable a41 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("IObservable", "null", "BehaviorSubject", "null", "bool", "true"),
            keywords("IObservable a = null; BehaviorSubject b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IObservable a = null; BehaviorSubject b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Observable", "null", "Flowable", "null", "Single", "null", "Maybe", "null", "Completable", "null", "Disposable", "null", "CompositeDisposable", "null", "Mono", "null", "Flux", "null", "PublishSubject", "null", "BehaviorSubject", "null", "ReplaySubject", "null", "AsyncSubject", "null", "UnicastSubject", "null", "PublishProcessor", "null", "BehaviorProcessor", "null", "ReplayProcessor", "null", "UnicastProcessor", "null", "Emitter", "null", "FlowableEmitter", "null", "ObservableEmitter", "null", "SingleEmitter", "null", "MaybeEmitter", "null", "CompletableEmitter", "null", "Observer", "null", "Subscriber", "null", "Subscription", "null", "Scheduler", "null", "Schedulers", "null", "DisposableObserver", "null", "DisposableSingleObserver", "null", "DisposableMaybeObserver", "null", "DisposableCompletableObserver", "null", "ResourceObserver", "null", "ResourceSubscriber", "null", "FlowableSubscriber", "null", "FlowableObserver", "null", "SingleObserver", "null", "MaybeObserver", "null", "CompletableObserver", "null", "ParallelFlowable", "null", "ConnectableObservable", "null", "ConnectableFlowable", "null", "GroupedObservable", "null", "GroupedFlowable", "null", "TestObserver", "null", "TestSubscriber", "null", "TestScheduler", "null", "VirtualTimeScheduler", "null", "BackpressureStrategy", "null", "BackpressureKind", "null", "FlowableOnSubscribe", "null", "ObservableOnSubscribe", "null", "SingleOnSubscribe", "null", "MaybeOnSubscribe", "null", "CompletableOnSubscribe", "null", "DisposableContainer", "null", "Publisher", "null", "Processor", "null", "SubmissionPublisher", "null", "Hooks", "null", "Context", "null", "ContextView", "null", "Signal", "null", "SignalType", "null", "Fuseable", "null", "Scannable", "null", "CorePublisher", "null", "CoreSubscriber", "null", "Flow", "null", "null", "null", "null", "def", "true"),
            keywords("Observable a0 = null; Flowable a1 = null; Single a2 = null; Maybe a3 = null; Completable a4 = null; Disposable a5 = null; CompositeDisposable a6 = null; Mono a7 = null; Flux a8 = null; PublishSubject a9 = null; BehaviorSubject a10 = null; ReplaySubject a11 = null; AsyncSubject a12 = null; UnicastSubject a13 = null; PublishProcessor a14 = null; BehaviorProcessor a15 = null; ReplayProcessor a16 = null; UnicastProcessor a17 = null; Emitter a18 = null; FlowableEmitter a19 = null; ObservableEmitter a20 = null; SingleEmitter a21 = null; MaybeEmitter a22 = null; CompletableEmitter a23 = null; Observer a24 = null; Subscriber a25 = null; Subscription a26 = null; Scheduler a27 = null; Schedulers a28 = null; DisposableObserver a29 = null; DisposableSingleObserver a30 = null; DisposableMaybeObserver a31 = null; DisposableCompletableObserver a32 = null; ResourceObserver a33 = null; ResourceSubscriber a34 = null; FlowableSubscriber a35 = null; FlowableObserver a36 = null; SingleObserver a37 = null; MaybeObserver a38 = null; CompletableObserver a39 = null; ParallelFlowable a40 = null; ConnectableObservable a41 = null; ConnectableFlowable a42 = null; GroupedObservable a43 = null; GroupedFlowable a44 = null; TestObserver a45 = null; TestSubscriber a46 = null; TestScheduler a47 = null; VirtualTimeScheduler a48 = null; BackpressureStrategy a49 = null; BackpressureKind a50 = null; FlowableOnSubscribe a51 = null; ObservableOnSubscribe a52 = null; SingleOnSubscribe a53 = null; MaybeOnSubscribe a54 = null; CompletableOnSubscribe a55 = null; DisposableContainer a56 = null; Publisher a57 = null; Processor a58 = null; SubmissionPublisher a59 = null; Hooks a60 = null; Context a61 = null; ContextView a62 = null; Signal a63 = null; SignalType a64 = null; Fuseable a65 = null; Scannable a66 = null; CorePublisher a67 = null; CoreSubscriber a68 = null; Flow a69 = null; AppObservable a70 = null; io a71 = null; reactivex a72 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Observable a0 = null; Flowable a1 = null; Single a2 = null; Maybe a3 = null; Completable a4 = null; Disposable a5 = null; CompositeDisposable a6 = null; Mono a7 = null; Flux a8 = null; PublishSubject a9 = null; BehaviorSubject a10 = null; ReplaySubject a11 = null; AsyncSubject a12 = null; UnicastSubject a13 = null; PublishProcessor a14 = null; BehaviorProcessor a15 = null; ReplayProcessor a16 = null; UnicastProcessor a17 = null; Emitter a18 = null; FlowableEmitter a19 = null; ObservableEmitter a20 = null; SingleEmitter a21 = null; MaybeEmitter a22 = null; CompletableEmitter a23 = null; Observer a24 = null; Subscriber a25 = null; Subscription a26 = null; Scheduler a27 = null; Schedulers a28 = null; DisposableObserver a29 = null; DisposableSingleObserver a30 = null; DisposableMaybeObserver a31 = null; DisposableCompletableObserver a32 = null; ResourceObserver a33 = null; ResourceSubscriber a34 = null; FlowableSubscriber a35 = null; FlowableObserver a36 = null; SingleObserver a37 = null; MaybeObserver a38 = null; CompletableObserver a39 = null; ParallelFlowable a40 = null; ConnectableObservable a41 = null; ConnectableFlowable a42 = null; GroupedObservable a43 = null; GroupedFlowable a44 = null; TestObserver a45 = null; TestSubscriber a46 = null; TestScheduler a47 = null; VirtualTimeScheduler a48 = null; BackpressureStrategy a49 = null; BackpressureKind a50 = null; FlowableOnSubscribe a51 = null; ObservableOnSubscribe a52 = null; SingleOnSubscribe a53 = null; MaybeOnSubscribe a54 = null; CompletableOnSubscribe a55 = null; DisposableContainer a56 = null; Publisher a57 = null; Processor a58 = null; SubmissionPublisher a59 = null; Hooks a60 = null; Context a61 = null; ContextView a62 = null; Signal a63 = null; SignalType a64 = null; Fuseable a65 = null; Scannable a66 = null; CorePublisher a67 = null; CoreSubscriber a68 = null; Flow a69 = null; AppObservable a70 = null; io a71 = null; reactivex a72 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("Observable", "null", "Flux", "null", "def", "true"),
            keywords("Observable a = null; Flux b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Observable a = null; Flux b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun rx323ObjcHtmlPythonConfirm() {
        // v0.1.323 reactive stream audit: ObjC RACSignal and RACSubject dye; HTML embed and object and type dye as before, Python Observable stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("RACSignal", "nil", "RACSubject", "nil", "RACDisposable", "nil", "RACCompoundDisposable", "nil", "RACScheduler", "nil", "RACSubscriber", "nil", "RACStream", "nil", "RACSequence", "nil", "RACMulticastConnection", "nil", "RACGroupedSignal", "nil", "RACCommand", "nil", "RACChannel", "nil", "RACChannelTerminal", "nil", "RACTuple", "nil", "RACKVOChannel", "nil", "RACEvent", "nil", "RACDelegateProxy", "nil", "RACBacktrace", "nil", "RACReplaySubject", "nil", "RACSerialDisposable", "nil", "RACScopedDisposable", "nil", "RACUnit", "nil", "RACSignalProvider", "nil", "RACSchedulerProtocol", "nil", "RACSubscriberProtocol", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("RACSignal *a0 = nil; RACSubject *a1 = nil; RACDisposable *a2 = nil; RACCompoundDisposable *a3 = nil; RACScheduler *a4 = nil; RACSubscriber *a5 = nil; RACStream *a6 = nil; RACSequence *a7 = nil; RACMulticastConnection *a8 = nil; RACGroupedSignal *a9 = nil; RACCommand *a10 = nil; RACChannel *a11 = nil; RACChannelTerminal *a12 = nil; RACTuple *a13 = nil; RACKVOChannel *a14 = nil; RACEvent *a15 = nil; RACDelegateProxy *a16 = nil; RACBacktrace *a17 = nil; RACReplaySubject *a18 = nil; RACSerialDisposable *a19 = nil; RACScopedDisposable *a20 = nil; RACUnit *a21 = nil; RACSignalProvider *a22 = nil; RACSchedulerProtocol *a23 = nil; RACSubscriberProtocol *a24 = nil; ReactiveObjC *a25 = nil; AppSignal *a26 = nil; RAC *a27 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("RACSignal *a0 = nil; RACSubject *a1 = nil; RACDisposable *a2 = nil; RACCompoundDisposable *a3 = nil; RACScheduler *a4 = nil; RACSubscriber *a5 = nil; RACStream *a6 = nil; RACSequence *a7 = nil; RACMulticastConnection *a8 = nil; RACGroupedSignal *a9 = nil; RACCommand *a10 = nil; RACChannel *a11 = nil; RACChannelTerminal *a12 = nil; RACTuple *a13 = nil; RACKVOChannel *a14 = nil; RACEvent *a15 = nil; RACDelegateProxy *a16 = nil; RACBacktrace *a17 = nil; RACReplaySubject *a18 = nil; RACSerialDisposable *a19 = nil; RACScopedDisposable *a20 = nil; RACUnit *a21 = nil; RACSignalProvider *a22 = nil; RACSchedulerProtocol *a23 = nil; RACSubscriberProtocol *a24 = nil; ReactiveObjC *a25 = nil; AppSignal *a26 = nil; RAC *a27 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("RACSignal", "nil", "RACSubject", "nil", "BOOL", "YES"),
            keywords("RACSignal *a = nil; RACSubject *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("RACSignal *a = nil; RACSubject *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<embed", "type", "<object", "data", "</object"),
            keywords("<embed type=\"application/pdf\"><object data=\"x.pdf\"></object>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"application/pdf\"", "\"x.pdf\""),
            strings("<embed type=\"application/pdf\"><object data=\"x.pdf\"></object>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<embed", "type"),
            keywords("<embed type=\"application/pdf\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"application/pdf\""),
            strings("<embed type=\"application/pdf\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("from", "import", "import", "True"),
            keywords("from reactivex import Observable, Subject\nimport rx\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("from reactivex import Observable, Subject\nimport rx\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("from", "import", "True"),
            keywords("from reactivex import Observable\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("from reactivex import Observable\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "let", "true"),
            keywords("let a: Stream = x; let b: Sink = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Stream = x; let b: Sink = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 323\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 323\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 323\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 323\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = Observable\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Observable\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 323; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 323; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 323\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 323\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 323\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 323\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 323; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 323; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 323; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 323; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf("SELECT", "FROM", "WHERE", "TRUE"),
            keywords("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf<String>(),
            strings("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf("printf"),
            keywords("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("\"x\""),
            strings("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("a", "color"),
            keywords("a { color: black; }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf<String>(),
            strings("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("true"),
            keywords("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("\"label\"", "\"x\"", "\"flag\""),
            strings("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("<config", "label", "</config"),
            keywords("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("**bold**"),
            keywords("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf<String>(),
            strings("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf("--- a/src/Main.kt", "+++ b/src/Main.kt"),
            keywords("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf<String>(),
            strings("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf<String>(),
            strings("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("Flow true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Flow true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("Flow true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Flow true", SyntaxLanguage.PLAIN)
        )
    }
}

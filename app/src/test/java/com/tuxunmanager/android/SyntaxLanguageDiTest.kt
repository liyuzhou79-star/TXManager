package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageDiTest: dependency injection audit tests in
 * v0.1.321 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageDiTest {

    @Test
    fun di321KotlinJavaJsSwift() {
        // v0.1.321 dependency injection audit: Kotlin KoinApplication and SingletonComponent, Java Injector and ApplicationContext, JS navigator, Swift Container and Resolver dye; AppModule and Swinject stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "HiltAndroidApp", "val", "AndroidEntryPoint", "val", "HiltViewModel", "val", "InstallIn", "val", "SingletonComponent", "val", "ActivityComponent", "val", "FragmentComponent", "val", "ViewModelComponent", "val", "ServiceComponent", "val", "ActivityRetainedComponent", "val", "Singleton", "val", "Provides", "val", "Binds", "val", "Module", "val", "Component", "val", "Subcomponent", "val", "Inject", "val", "Named", "val", "Qualifier", "val", "Scope", "val", "EntryPoint", "val", "EntryPoints", "val", "EntryPointAccessors", "val", "AssistedInject", "val", "AssistedFactory", "val", "Assisted", "val", "BindsInstance", "val", "Multibinds", "val", "IntoSet", "val", "IntoMap", "val", "StringKey", "val", "ClassKey", "val", "IntKey", "val", "LongKey", "val", "MapKey", "val", "Lazy", "val", "Provider", "val", "MembersInjector", "val", "Produces", "val", "ProductionComponent", "val", "ProductionSubcomponent", "val", "ProductionModule", "val", "ObjectGraph", "val", "HiltAndroidTest", "val", "UninstallModules", "val", "TestInstallIn", "val", "BindValue", "val", "HiltTestApplication", "val", "CustomTestApplication", "val", "KoinApplication", "val", "Koin", "val", "KoinComponent", "val", "KoinJavaComponent", "val", "GlobalContext", "val", "KoinPlatform", "val", "startKoin", "val", "koinApplication", "val", "loadKoinModules", "val", "unloadKoinModules", "val", "getKoin", "val", "KoinAppDeclaration", "val", "KoinApplicationDeclaration", "val", "Definition", "val", "InstanceFactory", "val", "SingleInstanceFactory", "val", "FactoryInstanceFactory", "val", "ScopedInstanceFactory", "val", "ParametersHolder", "val", "ParameterDefinition", "val", "StringQualifier", "val", "TypeQualifier", "val", "Single", "val", "Factory", "val", "Scoped", "val", "ComponentScan", "val", "InjectedParam", "val", "PropertyValue", "val", "ServiceLocator", "val", "Injector", "val", "DependencyGraph", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: HiltAndroidApp = x; val a1: AndroidEntryPoint = x; val a2: HiltViewModel = x; val a3: InstallIn = x; val a4: SingletonComponent = x; val a5: ActivityComponent = x; val a6: FragmentComponent = x; val a7: ViewModelComponent = x; val a8: ServiceComponent = x; val a9: ActivityRetainedComponent = x; val a10: Singleton = x; val a11: Provides = x; val a12: Binds = x; val a13: Module = x; val a14: Component = x; val a15: Subcomponent = x; val a16: Inject = x; val a17: Named = x; val a18: Qualifier = x; val a19: Scope = x; val a20: EntryPoint = x; val a21: EntryPoints = x; val a22: EntryPointAccessors = x; val a23: AssistedInject = x; val a24: AssistedFactory = x; val a25: Assisted = x; val a26: BindsInstance = x; val a27: Multibinds = x; val a28: IntoSet = x; val a29: IntoMap = x; val a30: StringKey = x; val a31: ClassKey = x; val a32: IntKey = x; val a33: LongKey = x; val a34: MapKey = x; val a35: Lazy = x; val a36: Provider = x; val a37: MembersInjector = x; val a38: Produces = x; val a39: ProductionComponent = x; val a40: ProductionSubcomponent = x; val a41: ProductionModule = x; val a42: ObjectGraph = x; val a43: HiltAndroidTest = x; val a44: UninstallModules = x; val a45: TestInstallIn = x; val a46: BindValue = x; val a47: HiltTestApplication = x; val a48: CustomTestApplication = x; val a49: KoinApplication = x; val a50: Koin = x; val a51: KoinComponent = x; val a52: KoinJavaComponent = x; val a53: GlobalContext = x; val a54: KoinPlatform = x; val a55: startKoin = x; val a56: koinApplication = x; val a57: loadKoinModules = x; val a58: unloadKoinModules = x; val a59: getKoin = x; val a60: KoinAppDeclaration = x; val a61: KoinApplicationDeclaration = x; val a62: Definition = x; val a63: InstanceFactory = x; val a64: SingleInstanceFactory = x; val a65: FactoryInstanceFactory = x; val a66: ScopedInstanceFactory = x; val a67: ParametersHolder = x; val a68: ParameterDefinition = x; val a69: StringQualifier = x; val a70: TypeQualifier = x; val a71: Single = x; val a72: Factory = x; val a73: Scoped = x; val a74: ComponentScan = x; val a75: InjectedParam = x; val a76: PropertyValue = x; val a77: ServiceLocator = x; val a78: Injector = x; val a79: DependencyGraph = x; val a80: AppComponent = x; val a81: AppModule = x; val a82: NetworkModule = x; val a83: DaggerAppComponent = x; val a84: dagger = x; val a85: hilt = x; val a86: koin = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: HiltAndroidApp = x; val a1: AndroidEntryPoint = x; val a2: HiltViewModel = x; val a3: InstallIn = x; val a4: SingletonComponent = x; val a5: ActivityComponent = x; val a6: FragmentComponent = x; val a7: ViewModelComponent = x; val a8: ServiceComponent = x; val a9: ActivityRetainedComponent = x; val a10: Singleton = x; val a11: Provides = x; val a12: Binds = x; val a13: Module = x; val a14: Component = x; val a15: Subcomponent = x; val a16: Inject = x; val a17: Named = x; val a18: Qualifier = x; val a19: Scope = x; val a20: EntryPoint = x; val a21: EntryPoints = x; val a22: EntryPointAccessors = x; val a23: AssistedInject = x; val a24: AssistedFactory = x; val a25: Assisted = x; val a26: BindsInstance = x; val a27: Multibinds = x; val a28: IntoSet = x; val a29: IntoMap = x; val a30: StringKey = x; val a31: ClassKey = x; val a32: IntKey = x; val a33: LongKey = x; val a34: MapKey = x; val a35: Lazy = x; val a36: Provider = x; val a37: MembersInjector = x; val a38: Produces = x; val a39: ProductionComponent = x; val a40: ProductionSubcomponent = x; val a41: ProductionModule = x; val a42: ObjectGraph = x; val a43: HiltAndroidTest = x; val a44: UninstallModules = x; val a45: TestInstallIn = x; val a46: BindValue = x; val a47: HiltTestApplication = x; val a48: CustomTestApplication = x; val a49: KoinApplication = x; val a50: Koin = x; val a51: KoinComponent = x; val a52: KoinJavaComponent = x; val a53: GlobalContext = x; val a54: KoinPlatform = x; val a55: startKoin = x; val a56: koinApplication = x; val a57: loadKoinModules = x; val a58: unloadKoinModules = x; val a59: getKoin = x; val a60: KoinAppDeclaration = x; val a61: KoinApplicationDeclaration = x; val a62: Definition = x; val a63: InstanceFactory = x; val a64: SingleInstanceFactory = x; val a65: FactoryInstanceFactory = x; val a66: ScopedInstanceFactory = x; val a67: ParametersHolder = x; val a68: ParameterDefinition = x; val a69: StringQualifier = x; val a70: TypeQualifier = x; val a71: Single = x; val a72: Factory = x; val a73: Scoped = x; val a74: ComponentScan = x; val a75: InjectedParam = x; val a76: PropertyValue = x; val a77: ServiceLocator = x; val a78: Injector = x; val a79: DependencyGraph = x; val a80: AppComponent = x; val a81: AppModule = x; val a82: NetworkModule = x; val a83: DaggerAppComponent = x; val a84: dagger = x; val a85: hilt = x; val a86: koin = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("@Inject", "val", "KoinApplication", "@Singleton", "val", "SingletonComponent", "val", "val", "Module", "val", "true"),
            keywords("@Inject val a: KoinApplication = ba; @Singleton val b: SingletonComponent = pm; val c: AppModule = v; val d: Module = wm; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("@Inject val a: KoinApplication = ba; @Singleton val b: SingletonComponent = pm; val c: AppModule = v; val d: Module = wm; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("Inject", "null", "Singleton", "null", "Named", "null", "Qualifier", "null", "Scope", "null", "Provides", "null", "Binds", "null", "Module", "null", "Component", "null", "Subcomponent", "null", "MembersInjector", "null", "Lazy", "null", "Provider", "null", "BindsInstance", "null", "Multibinds", "null", "IntoSet", "null", "IntoMap", "null", "StringKey", "null", "ClassKey", "null", "IntKey", "null", "LongKey", "null", "MapKey", "null", "AssistedInject", "null", "AssistedFactory", "null", "Assisted", "null", "EntryPoint", "null", "Produces", "null", "ProductionComponent", "null", "ProductionModule", "null", "ObjectGraph", "null", "Injector", "null", "AbstractModule", "null", "PrivateModule", "null", "Binder", "null", "Binding", "null", "Key", "null", "TypeLiteral", "null", "ServletModule", "null", "RequestScoped", "null", "SessionScoped", "null", "ApplicationScoped", "null", "ConversationScoped", "null", "Dependent", "null", "NormalScope", "null", "Stereotype", "null", "Alternative", "null", "Specializes", "null", "Producer", "null", "Disposes", "null", "Observes", "null", "Instance", "null", "BeanManager", "null", "CDI", "null", "FactoryModuleBuilder", "null", "Multibinder", "null", "MapBinder", "null", "OptionalBinder", "null", "ProvisionException", "null", "ConfigurationException", "null", "CreationException", "null", "Stage", "null", "InjectionPoint", "null", "Dependency", "null", "Scopes", "null", "Matcher", "null", "Matchers", "null", "TypeConverter", "null", "TypeListener", "null", "InjectionListener", "null", "ProvisionListener", "null", "ApplicationContext", "null", "BeanFactory", "null", "BeanDefinition", "null", "BeanDefinitionRegistry", "null", "BeanFactoryPostProcessor", "null", "BeanPostProcessor", "null", "ApplicationContextAware", "null", "BeanFactoryAware", "null", "BeanNameAware", "null", "InitializingBean", "null", "DisposableBean", "null", "FactoryBean", "null", "ObjectProvider", "null", "ObjectFactory", "null", "Autowired", "null", "Service", "null", "Repository", "null", "Controller", "null", "RestController", "null", "Configuration", "null", "Bean", "null", "Primary", "null", "Value", "null", "DependsOn", "null", "Conditional", "null", "Profile", "null", "Import", "null", "ComponentScan", "null", "EnableAutoConfiguration", "null", "SpringBootApplication", "null", "SpringApplication", "null", "ApplicationContextInitializer", "null", "ConfigurableApplicationContext", "null", "GenericApplicationContext", "null", "AnnotationConfigApplicationContext", "null", "ClassPathXmlApplicationContext", "null", "FileSystemXmlApplicationContext", "null", "WebApplicationContext", "null", "ConfigurableListableBeanFactory", "null", "ListableBeanFactory", "null", "HierarchicalBeanFactory", "null", "AutowireCapableBeanFactory", "null", "DefaultListableBeanFactory", "null", "BeanWrapper", "null", "BeanWrapperImpl", "null", "PropertyValue", "null", "PropertyValues", "null", "MutablePropertyValues", "null", "ConstructorArgumentValues", "null", "BeanDefinitionBuilder", "null", "BeanDefinitionHolder", "null", "RootBeanDefinition", "null", "GenericBeanDefinition", "null", "AnnotatedBeanDefinition", "null", "ScannedGenericBeanDefinition", "null", "BeanExpressionResolver", "null", "Environment", "null", "ApplicationEventPublisher", "null", "ResourceLoader", "null", "MessageSource", "null", "ServiceLocator", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("Inject a0 = null; Singleton a1 = null; Named a2 = null; Qualifier a3 = null; Scope a4 = null; Provides a5 = null; Binds a6 = null; Module a7 = null; Component a8 = null; Subcomponent a9 = null; MembersInjector a10 = null; Lazy a11 = null; Provider a12 = null; BindsInstance a13 = null; Multibinds a14 = null; IntoSet a15 = null; IntoMap a16 = null; StringKey a17 = null; ClassKey a18 = null; IntKey a19 = null; LongKey a20 = null; MapKey a21 = null; AssistedInject a22 = null; AssistedFactory a23 = null; Assisted a24 = null; EntryPoint a25 = null; Produces a26 = null; ProductionComponent a27 = null; ProductionModule a28 = null; ObjectGraph a29 = null; Injector a30 = null; AbstractModule a31 = null; PrivateModule a32 = null; Binder a33 = null; Binding a34 = null; Key a35 = null; TypeLiteral a36 = null; ServletModule a37 = null; RequestScoped a38 = null; SessionScoped a39 = null; ApplicationScoped a40 = null; ConversationScoped a41 = null; Dependent a42 = null; NormalScope a43 = null; Stereotype a44 = null; Alternative a45 = null; Specializes a46 = null; Producer a47 = null; Disposes a48 = null; Observes a49 = null; Instance a50 = null; BeanManager a51 = null; CDI a52 = null; FactoryModuleBuilder a53 = null; Multibinder a54 = null; MapBinder a55 = null; OptionalBinder a56 = null; ProvisionException a57 = null; ConfigurationException a58 = null; CreationException a59 = null; Stage a60 = null; InjectionPoint a61 = null; Dependency a62 = null; Scopes a63 = null; Matcher a64 = null; Matchers a65 = null; TypeConverter a66 = null; TypeListener a67 = null; InjectionListener a68 = null; ProvisionListener a69 = null; ApplicationContext a70 = null; BeanFactory a71 = null; BeanDefinition a72 = null; BeanDefinitionRegistry a73 = null; BeanFactoryPostProcessor a74 = null; BeanPostProcessor a75 = null; ApplicationContextAware a76 = null; BeanFactoryAware a77 = null; BeanNameAware a78 = null; InitializingBean a79 = null; DisposableBean a80 = null; FactoryBean a81 = null; ObjectProvider a82 = null; ObjectFactory a83 = null; Autowired a84 = null; Service a85 = null; Repository a86 = null; Controller a87 = null; RestController a88 = null; Configuration a89 = null; Bean a90 = null; Primary a91 = null; Value a92 = null; DependsOn a93 = null; Conditional a94 = null; Profile a95 = null; Import a96 = null; ComponentScan a97 = null; EnableAutoConfiguration a98 = null; SpringBootApplication a99 = null; SpringApplication a100 = null; ApplicationContextInitializer a101 = null; ConfigurableApplicationContext a102 = null; GenericApplicationContext a103 = null; AnnotationConfigApplicationContext a104 = null; ClassPathXmlApplicationContext a105 = null; FileSystemXmlApplicationContext a106 = null; WebApplicationContext a107 = null; ConfigurableListableBeanFactory a108 = null; ListableBeanFactory a109 = null; HierarchicalBeanFactory a110 = null; AutowireCapableBeanFactory a111 = null; DefaultListableBeanFactory a112 = null; BeanWrapper a113 = null; BeanWrapperImpl a114 = null; PropertyValue a115 = null; PropertyValues a116 = null; MutablePropertyValues a117 = null; ConstructorArgumentValues a118 = null; BeanDefinitionBuilder a119 = null; BeanDefinitionHolder a120 = null; RootBeanDefinition a121 = null; GenericBeanDefinition a122 = null; AnnotatedBeanDefinition a123 = null; ScannedGenericBeanDefinition a124 = null; BeanExpressionResolver a125 = null; Environment a126 = null; ApplicationEventPublisher a127 = null; ResourceLoader a128 = null; MessageSource a129 = null; ServiceLocator a130 = null; AppComponent a131 = null; AppModule a132 = null; ApplicationModule a133 = null; NetworkModule a134 = null; DaggerAppComponent a135 = null; guice a136 = null; springframework a137 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Inject a0 = null; Singleton a1 = null; Named a2 = null; Qualifier a3 = null; Scope a4 = null; Provides a5 = null; Binds a6 = null; Module a7 = null; Component a8 = null; Subcomponent a9 = null; MembersInjector a10 = null; Lazy a11 = null; Provider a12 = null; BindsInstance a13 = null; Multibinds a14 = null; IntoSet a15 = null; IntoMap a16 = null; StringKey a17 = null; ClassKey a18 = null; IntKey a19 = null; LongKey a20 = null; MapKey a21 = null; AssistedInject a22 = null; AssistedFactory a23 = null; Assisted a24 = null; EntryPoint a25 = null; Produces a26 = null; ProductionComponent a27 = null; ProductionModule a28 = null; ObjectGraph a29 = null; Injector a30 = null; AbstractModule a31 = null; PrivateModule a32 = null; Binder a33 = null; Binding a34 = null; Key a35 = null; TypeLiteral a36 = null; ServletModule a37 = null; RequestScoped a38 = null; SessionScoped a39 = null; ApplicationScoped a40 = null; ConversationScoped a41 = null; Dependent a42 = null; NormalScope a43 = null; Stereotype a44 = null; Alternative a45 = null; Specializes a46 = null; Producer a47 = null; Disposes a48 = null; Observes a49 = null; Instance a50 = null; BeanManager a51 = null; CDI a52 = null; FactoryModuleBuilder a53 = null; Multibinder a54 = null; MapBinder a55 = null; OptionalBinder a56 = null; ProvisionException a57 = null; ConfigurationException a58 = null; CreationException a59 = null; Stage a60 = null; InjectionPoint a61 = null; Dependency a62 = null; Scopes a63 = null; Matcher a64 = null; Matchers a65 = null; TypeConverter a66 = null; TypeListener a67 = null; InjectionListener a68 = null; ProvisionListener a69 = null; ApplicationContext a70 = null; BeanFactory a71 = null; BeanDefinition a72 = null; BeanDefinitionRegistry a73 = null; BeanFactoryPostProcessor a74 = null; BeanPostProcessor a75 = null; ApplicationContextAware a76 = null; BeanFactoryAware a77 = null; BeanNameAware a78 = null; InitializingBean a79 = null; DisposableBean a80 = null; FactoryBean a81 = null; ObjectProvider a82 = null; ObjectFactory a83 = null; Autowired a84 = null; Service a85 = null; Repository a86 = null; Controller a87 = null; RestController a88 = null; Configuration a89 = null; Bean a90 = null; Primary a91 = null; Value a92 = null; DependsOn a93 = null; Conditional a94 = null; Profile a95 = null; Import a96 = null; ComponentScan a97 = null; EnableAutoConfiguration a98 = null; SpringBootApplication a99 = null; SpringApplication a100 = null; ApplicationContextInitializer a101 = null; ConfigurableApplicationContext a102 = null; GenericApplicationContext a103 = null; AnnotationConfigApplicationContext a104 = null; ClassPathXmlApplicationContext a105 = null; FileSystemXmlApplicationContext a106 = null; WebApplicationContext a107 = null; ConfigurableListableBeanFactory a108 = null; ListableBeanFactory a109 = null; HierarchicalBeanFactory a110 = null; AutowireCapableBeanFactory a111 = null; DefaultListableBeanFactory a112 = null; BeanWrapper a113 = null; BeanWrapperImpl a114 = null; PropertyValue a115 = null; PropertyValues a116 = null; MutablePropertyValues a117 = null; ConstructorArgumentValues a118 = null; BeanDefinitionBuilder a119 = null; BeanDefinitionHolder a120 = null; RootBeanDefinition a121 = null; GenericBeanDefinition a122 = null; AnnotatedBeanDefinition a123 = null; ScannedGenericBeanDefinition a124 = null; BeanExpressionResolver a125 = null; Environment a126 = null; ApplicationEventPublisher a127 = null; ResourceLoader a128 = null; MessageSource a129 = null; ServiceLocator a130 = null; AppComponent a131 = null; AppModule a132 = null; ApplicationModule a133 = null; NetworkModule a134 = null; DaggerAppComponent a135 = null; guice a136 = null; springframework a137 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("@Inject", "Injector", "null", "@Singleton", "ApplicationContext", "null", "boolean", "true"),
            keywords("@Inject Injector a = null; @Singleton ApplicationContext b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("@Inject Injector a = null; @Singleton ApplicationContext b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "const", "const", "navigator", "const", "true"),
            keywords("const a = Injector; const b = InjectionToken; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = Injector; const b = InjectionToken; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "navigator", "const", "true"),
            keywords("const a = Injector; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = Injector; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "const", "navigator", "const", "boolean", "true"),
            keywords("let a: Injector = x; let b: InjectionToken = y; const n = navigator; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Injector = x; let b: InjectionToken = y; const n = navigator; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "const", "true"),
            keywords("let a: Injector = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Injector = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "Container", "var", "Resolver", "var", "ServiceEntry", "var", "ObjectScope", "var", "Assembler", "var", "Assembly", "var", "AutoRegistration", "var", "Synchronization", "var", "ServiceKey", "var", "Factory", "var", "ParameterFactory", "var", "Scope", "var", "Cached", "var", "Shared", "var", "Unique", "var", "Graph", "var", "Singleton", "var", "Injected", "var", "LazyInjected", "var", "WeakLazyInjected", "var", "InjectedObject", "var", "ResolverRegistering", "var", "ResolverOptions", "var", "ResolverScope", "var", "ResolverScopeCache", "var", "ResolverScopeGraph", "var", "ResolverScopeShared", "var", "ResolverScopeApplication", "var", "ResolverScopeUnique", "var", "ResolverScopeContainer", "var", "Resolving", "var", "OptionalResolving", "var", "BootstrapComponent", "var", "DependencyProvider", "var", "NeedleFoundation", "var", "PluginizedComponent", "var", "PluginizedBootstrapComponent", "var", "PluginExtensionProvider", "var", "ServiceLocator", "var", "DependencyInjector", "var", "InjectionContainer", "var", "ServiceContainer", "var", "SwinjectStoryboard", "var", "EnvironmentObject", "var", "StateObject", "var", "ObservedObject", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: Container = x; var a1: Resolver = x; var a2: ServiceEntry = x; var a3: ObjectScope = x; var a4: Assembler = x; var a5: Assembly = x; var a6: AutoRegistration = x; var a7: Synchronization = x; var a8: ServiceKey = x; var a9: Factory = x; var a10: ParameterFactory = x; var a11: Scope = x; var a12: Cached = x; var a13: Shared = x; var a14: Unique = x; var a15: Graph = x; var a16: Singleton = x; var a17: Injected = x; var a18: LazyInjected = x; var a19: WeakLazyInjected = x; var a20: InjectedObject = x; var a21: ResolverRegistering = x; var a22: ResolverOptions = x; var a23: ResolverScope = x; var a24: ResolverScopeCache = x; var a25: ResolverScopeGraph = x; var a26: ResolverScopeShared = x; var a27: ResolverScopeApplication = x; var a28: ResolverScopeUnique = x; var a29: ResolverScopeContainer = x; var a30: Resolving = x; var a31: OptionalResolving = x; var a32: BootstrapComponent = x; var a33: DependencyProvider = x; var a34: NeedleFoundation = x; var a35: PluginizedComponent = x; var a36: PluginizedBootstrapComponent = x; var a37: PluginExtensionProvider = x; var a38: ServiceLocator = x; var a39: DependencyInjector = x; var a40: InjectionContainer = x; var a41: ServiceContainer = x; var a42: SwinjectStoryboard = x; var a43: EnvironmentObject = x; var a44: StateObject = x; var a45: ObservedObject = x; var a46: AppContainer = x; var a47: AppAssembly = x; var a48: Swinject = x; var a49: Needle = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Container = x; var a1: Resolver = x; var a2: ServiceEntry = x; var a3: ObjectScope = x; var a4: Assembler = x; var a5: Assembly = x; var a6: AutoRegistration = x; var a7: Synchronization = x; var a8: ServiceKey = x; var a9: Factory = x; var a10: ParameterFactory = x; var a11: Scope = x; var a12: Cached = x; var a13: Shared = x; var a14: Unique = x; var a15: Graph = x; var a16: Singleton = x; var a17: Injected = x; var a18: LazyInjected = x; var a19: WeakLazyInjected = x; var a20: InjectedObject = x; var a21: ResolverRegistering = x; var a22: ResolverOptions = x; var a23: ResolverScope = x; var a24: ResolverScopeCache = x; var a25: ResolverScopeGraph = x; var a26: ResolverScopeShared = x; var a27: ResolverScopeApplication = x; var a28: ResolverScopeUnique = x; var a29: ResolverScopeContainer = x; var a30: Resolving = x; var a31: OptionalResolving = x; var a32: BootstrapComponent = x; var a33: DependencyProvider = x; var a34: NeedleFoundation = x; var a35: PluginizedComponent = x; var a36: PluginizedBootstrapComponent = x; var a37: PluginExtensionProvider = x; var a38: ServiceLocator = x; var a39: DependencyInjector = x; var a40: InjectionContainer = x; var a41: ServiceContainer = x; var a42: SwinjectStoryboard = x; var a43: EnvironmentObject = x; var a44: StateObject = x; var a45: ObservedObject = x; var a46: AppContainer = x; var a47: AppAssembly = x; var a48: Swinject = x; var a49: Needle = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "Container", "var", "Resolver", "var", "var", "ObjectScope", "let", "true"),
            keywords("var a: Container = c; var b: Resolver = m; var c: Swinject = k; var d: ObjectScope = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: Container = c; var b: Resolver = m; var c: Swinject = k; var d: ObjectScope = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun di321DartScalaCsGroovy() {
        // v0.1.321 dependency injection audit: Dart GetIt and ServiceLocator, Scala ZLayer and Injector, C# ServiceCollection and IServiceProvider, Groovy ApplicationContext and BeanFactory dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "GetIt", "var", "ServiceLocator", "var", "GetItHelper", "var", "Injectable", "var", "Inject", "var", "LazySingleton", "var", "Singleton", "var", "FactoryMethod", "var", "Module", "var", "Environment", "var", "Named", "var", "PreResolve", "var", "PostConstruct", "var", "DisposeMethod", "var", "Order", "var", "RegistrationType", "var", "InstanceRegistration", "var", "FactoryRegistration", "var", "SingletonRegistration", "var", "LazySingletonRegistration", "var", "lazySingleton", "var", "injectable", "var", "factoryMethod", "var", "KiwiContainer", "var", "Injector", "var", "Bind", "var", "Modular", "var", "Disposable", "var", "Provider", "var", "MultiProvider", "var", "ChangeNotifierProvider", "var", "FutureProvider", "var", "StreamProvider", "var", "ListenableProvider", "var", "ValueListenableProvider", "var", "ProxyProvider", "var", "InheritedProvider", "var", "ProviderScope", "var", "ProviderContainer", "var", "WidgetRef", "var", "Consumer", "var", "ConsumerWidget", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: GetIt = x; var a1: ServiceLocator = x; var a2: GetItHelper = x; var a3: Injectable = x; var a4: Inject = x; var a5: LazySingleton = x; var a6: Singleton = x; var a7: FactoryMethod = x; var a8: Module = x; var a9: Environment = x; var a10: Named = x; var a11: PreResolve = x; var a12: PostConstruct = x; var a13: DisposeMethod = x; var a14: Order = x; var a15: RegistrationType = x; var a16: InstanceRegistration = x; var a17: FactoryRegistration = x; var a18: SingletonRegistration = x; var a19: LazySingletonRegistration = x; var a20: lazySingleton = x; var a21: injectable = x; var a22: factoryMethod = x; var a23: KiwiContainer = x; var a24: Injector = x; var a25: Bind = x; var a26: Modular = x; var a27: Disposable = x; var a28: Provider = x; var a29: MultiProvider = x; var a30: ChangeNotifierProvider = x; var a31: FutureProvider = x; var a32: StreamProvider = x; var a33: ListenableProvider = x; var a34: ValueListenableProvider = x; var a35: ProxyProvider = x; var a36: InheritedProvider = x; var a37: ProviderScope = x; var a38: ProviderContainer = x; var a39: WidgetRef = x; var a40: Consumer = x; var a41: ConsumerWidget = x; var a42: AppModule = x; var a43: get_it = x; var a44: InjectableConfig = x; var a45: singleton = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GetIt = x; var a1: ServiceLocator = x; var a2: GetItHelper = x; var a3: Injectable = x; var a4: Inject = x; var a5: LazySingleton = x; var a6: Singleton = x; var a7: FactoryMethod = x; var a8: Module = x; var a9: Environment = x; var a10: Named = x; var a11: PreResolve = x; var a12: PostConstruct = x; var a13: DisposeMethod = x; var a14: Order = x; var a15: RegistrationType = x; var a16: InstanceRegistration = x; var a17: FactoryRegistration = x; var a18: SingletonRegistration = x; var a19: LazySingletonRegistration = x; var a20: lazySingleton = x; var a21: injectable = x; var a22: factoryMethod = x; var a23: KiwiContainer = x; var a24: Injector = x; var a25: Bind = x; var a26: Modular = x; var a27: Disposable = x; var a28: Provider = x; var a29: MultiProvider = x; var a30: ChangeNotifierProvider = x; var a31: FutureProvider = x; var a32: StreamProvider = x; var a33: ListenableProvider = x; var a34: ValueListenableProvider = x; var a35: ProxyProvider = x; var a36: InheritedProvider = x; var a37: ProviderScope = x; var a38: ProviderContainer = x; var a39: WidgetRef = x; var a40: Consumer = x; var a41: ConsumerWidget = x; var a42: AppModule = x; var a43: get_it = x; var a44: InjectableConfig = x; var a45: singleton = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "GetIt", "var", "ServiceLocator", "var", "var", "true"),
            keywords("var a: GetIt = f; var b: ServiceLocator = c; var c: AppModule = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: GetIt = f; var b: ServiceLocator = c; var c: AppModule = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "Inject", "null", "val", "Singleton", "null", "val", "Named", "null", "val", "Qualifier", "null", "val", "Scope", "null", "val", "Provides", "null", "val", "Binds", "null", "val", "Module", "null", "val", "Component", "null", "val", "Subcomponent", "null", "val", "MembersInjector", "null", "val", "Lazy", "null", "val", "Provider", "null", "val", "BindsInstance", "null", "val", "Multibinds", "null", "val", "IntoSet", "null", "val", "IntoMap", "null", "val", "StringKey", "null", "val", "ClassKey", "null", "val", "IntKey", "null", "val", "LongKey", "null", "val", "MapKey", "null", "val", "AssistedInject", "null", "val", "AssistedFactory", "null", "val", "Assisted", "null", "val", "EntryPoint", "null", "val", "Produces", "null", "val", "ProductionComponent", "null", "val", "ProductionModule", "null", "val", "ObjectGraph", "null", "val", "Injector", "null", "val", "AbstractModule", "null", "val", "PrivateModule", "null", "val", "Binder", "null", "val", "Binding", "null", "val", "Key", "null", "val", "TypeLiteral", "null", "val", "ServletModule", "null", "val", "RequestScoped", "null", "val", "SessionScoped", "null", "val", "ApplicationScoped", "null", "val", "ConversationScoped", "null", "val", "Dependent", "null", "val", "NormalScope", "null", "val", "Stereotype", "null", "val", "Alternative", "null", "val", "Specializes", "null", "val", "Producer", "null", "val", "Disposes", "null", "val", "Observes", "null", "val", "Instance", "null", "val", "BeanManager", "null", "val", "CDI", "null", "val", "FactoryModuleBuilder", "null", "val", "Multibinder", "null", "val", "MapBinder", "null", "val", "OptionalBinder", "null", "val", "ProvisionException", "null", "val", "ConfigurationException", "null", "val", "CreationException", "null", "val", "Stage", "null", "val", "InjectionPoint", "null", "val", "Dependency", "null", "val", "Scopes", "null", "val", "Matcher", "null", "val", "Matchers", "null", "val", "TypeConverter", "null", "val", "TypeListener", "null", "val", "InjectionListener", "null", "val", "ProvisionListener", "null", "val", "ApplicationContext", "null", "val", "BeanFactory", "null", "val", "BeanDefinition", "null", "val", "BeanDefinitionRegistry", "null", "val", "BeanFactoryPostProcessor", "null", "val", "BeanPostProcessor", "null", "val", "ApplicationContextAware", "null", "val", "BeanFactoryAware", "null", "val", "BeanNameAware", "null", "val", "InitializingBean", "null", "val", "DisposableBean", "null", "val", "FactoryBean", "null", "val", "ObjectProvider", "null", "val", "ObjectFactory", "null", "val", "Autowired", "null", "val", "Service", "null", "val", "Repository", "null", "val", "Controller", "null", "val", "RestController", "null", "val", "Configuration", "null", "val", "Bean", "null", "val", "Primary", "null", "val", "Value", "null", "val", "DependsOn", "null", "val", "Conditional", "null", "val", "Profile", "null", "val", "Import", "null", "val", "ComponentScan", "null", "val", "EnableAutoConfiguration", "null", "val", "SpringBootApplication", "null", "val", "SpringApplication", "null", "val", "ApplicationContextInitializer", "null", "val", "ConfigurableApplicationContext", "null", "val", "GenericApplicationContext", "null", "val", "AnnotationConfigApplicationContext", "null", "val", "ClassPathXmlApplicationContext", "null", "val", "FileSystemXmlApplicationContext", "null", "val", "WebApplicationContext", "null", "val", "ConfigurableListableBeanFactory", "null", "val", "ListableBeanFactory", "null", "val", "HierarchicalBeanFactory", "null", "val", "AutowireCapableBeanFactory", "null", "val", "DefaultListableBeanFactory", "null", "val", "BeanWrapper", "null", "val", "BeanWrapperImpl", "null", "val", "PropertyValue", "null", "val", "PropertyValues", "null", "val", "MutablePropertyValues", "null", "val", "ConstructorArgumentValues", "null", "val", "BeanDefinitionBuilder", "null", "val", "BeanDefinitionHolder", "null", "val", "RootBeanDefinition", "null", "val", "GenericBeanDefinition", "null", "val", "AnnotatedBeanDefinition", "null", "val", "ScannedGenericBeanDefinition", "null", "val", "BeanExpressionResolver", "null", "val", "Environment", "null", "val", "ApplicationEventPublisher", "null", "val", "ResourceLoader", "null", "val", "MessageSource", "null", "val", "ServiceLocator", "null", "val", "ZLayer", "null", "val", "ZEnvironment", "null", "val", "ZIO", "null", "val", "ULayer", "null", "val", "RLayer", "null", "val", "URLayer", "null", "val", "Tag", "null", "val", "Wire", "null", "val", "Wired", "null", "val", "Wiring", "null", "val", "ScalaModule", "null", "val", "GuiceApplicationBuilder", "null", "val", "GuiceApplicationLoader", "null", "val", "ApplicationLoader", "null", "val", "BuiltInComponents", "null", "val", "BuiltInComponentsFromContext", "null", "val", "NoHttpFiltersComponents", "null", "val", "AssetsComponents", "null", "val", "Layer", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: Inject = null; val a1: Singleton = null; val a2: Named = null; val a3: Qualifier = null; val a4: Scope = null; val a5: Provides = null; val a6: Binds = null; val a7: Module = null; val a8: Component = null; val a9: Subcomponent = null; val a10: MembersInjector = null; val a11: Lazy = null; val a12: Provider = null; val a13: BindsInstance = null; val a14: Multibinds = null; val a15: IntoSet = null; val a16: IntoMap = null; val a17: StringKey = null; val a18: ClassKey = null; val a19: IntKey = null; val a20: LongKey = null; val a21: MapKey = null; val a22: AssistedInject = null; val a23: AssistedFactory = null; val a24: Assisted = null; val a25: EntryPoint = null; val a26: Produces = null; val a27: ProductionComponent = null; val a28: ProductionModule = null; val a29: ObjectGraph = null; val a30: Injector = null; val a31: AbstractModule = null; val a32: PrivateModule = null; val a33: Binder = null; val a34: Binding = null; val a35: Key = null; val a36: TypeLiteral = null; val a37: ServletModule = null; val a38: RequestScoped = null; val a39: SessionScoped = null; val a40: ApplicationScoped = null; val a41: ConversationScoped = null; val a42: Dependent = null; val a43: NormalScope = null; val a44: Stereotype = null; val a45: Alternative = null; val a46: Specializes = null; val a47: Producer = null; val a48: Disposes = null; val a49: Observes = null; val a50: Instance = null; val a51: BeanManager = null; val a52: CDI = null; val a53: FactoryModuleBuilder = null; val a54: Multibinder = null; val a55: MapBinder = null; val a56: OptionalBinder = null; val a57: ProvisionException = null; val a58: ConfigurationException = null; val a59: CreationException = null; val a60: Stage = null; val a61: InjectionPoint = null; val a62: Dependency = null; val a63: Scopes = null; val a64: Matcher = null; val a65: Matchers = null; val a66: TypeConverter = null; val a67: TypeListener = null; val a68: InjectionListener = null; val a69: ProvisionListener = null; val a70: ApplicationContext = null; val a71: BeanFactory = null; val a72: BeanDefinition = null; val a73: BeanDefinitionRegistry = null; val a74: BeanFactoryPostProcessor = null; val a75: BeanPostProcessor = null; val a76: ApplicationContextAware = null; val a77: BeanFactoryAware = null; val a78: BeanNameAware = null; val a79: InitializingBean = null; val a80: DisposableBean = null; val a81: FactoryBean = null; val a82: ObjectProvider = null; val a83: ObjectFactory = null; val a84: Autowired = null; val a85: Service = null; val a86: Repository = null; val a87: Controller = null; val a88: RestController = null; val a89: Configuration = null; val a90: Bean = null; val a91: Primary = null; val a92: Value = null; val a93: DependsOn = null; val a94: Conditional = null; val a95: Profile = null; val a96: Import = null; val a97: ComponentScan = null; val a98: EnableAutoConfiguration = null; val a99: SpringBootApplication = null; val a100: SpringApplication = null; val a101: ApplicationContextInitializer = null; val a102: ConfigurableApplicationContext = null; val a103: GenericApplicationContext = null; val a104: AnnotationConfigApplicationContext = null; val a105: ClassPathXmlApplicationContext = null; val a106: FileSystemXmlApplicationContext = null; val a107: WebApplicationContext = null; val a108: ConfigurableListableBeanFactory = null; val a109: ListableBeanFactory = null; val a110: HierarchicalBeanFactory = null; val a111: AutowireCapableBeanFactory = null; val a112: DefaultListableBeanFactory = null; val a113: BeanWrapper = null; val a114: BeanWrapperImpl = null; val a115: PropertyValue = null; val a116: PropertyValues = null; val a117: MutablePropertyValues = null; val a118: ConstructorArgumentValues = null; val a119: BeanDefinitionBuilder = null; val a120: BeanDefinitionHolder = null; val a121: RootBeanDefinition = null; val a122: GenericBeanDefinition = null; val a123: AnnotatedBeanDefinition = null; val a124: ScannedGenericBeanDefinition = null; val a125: BeanExpressionResolver = null; val a126: Environment = null; val a127: ApplicationEventPublisher = null; val a128: ResourceLoader = null; val a129: MessageSource = null; val a130: ServiceLocator = null; val a131: ZLayer = null; val a132: ZEnvironment = null; val a133: ZIO = null; val a134: ULayer = null; val a135: RLayer = null; val a136: URLayer = null; val a137: Tag = null; val a138: Wire = null; val a139: Wired = null; val a140: Wiring = null; val a141: ScalaModule = null; val a142: GuiceApplicationBuilder = null; val a143: GuiceApplicationLoader = null; val a144: ApplicationLoader = null; val a145: BuiltInComponents = null; val a146: BuiltInComponentsFromContext = null; val a147: NoHttpFiltersComponents = null; val a148: AssetsComponents = null; val a149: Layer = null; val a150: AppModule = null; val a151: MacWire = null; val a152: zio = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Inject = null; val a1: Singleton = null; val a2: Named = null; val a3: Qualifier = null; val a4: Scope = null; val a5: Provides = null; val a6: Binds = null; val a7: Module = null; val a8: Component = null; val a9: Subcomponent = null; val a10: MembersInjector = null; val a11: Lazy = null; val a12: Provider = null; val a13: BindsInstance = null; val a14: Multibinds = null; val a15: IntoSet = null; val a16: IntoMap = null; val a17: StringKey = null; val a18: ClassKey = null; val a19: IntKey = null; val a20: LongKey = null; val a21: MapKey = null; val a22: AssistedInject = null; val a23: AssistedFactory = null; val a24: Assisted = null; val a25: EntryPoint = null; val a26: Produces = null; val a27: ProductionComponent = null; val a28: ProductionModule = null; val a29: ObjectGraph = null; val a30: Injector = null; val a31: AbstractModule = null; val a32: PrivateModule = null; val a33: Binder = null; val a34: Binding = null; val a35: Key = null; val a36: TypeLiteral = null; val a37: ServletModule = null; val a38: RequestScoped = null; val a39: SessionScoped = null; val a40: ApplicationScoped = null; val a41: ConversationScoped = null; val a42: Dependent = null; val a43: NormalScope = null; val a44: Stereotype = null; val a45: Alternative = null; val a46: Specializes = null; val a47: Producer = null; val a48: Disposes = null; val a49: Observes = null; val a50: Instance = null; val a51: BeanManager = null; val a52: CDI = null; val a53: FactoryModuleBuilder = null; val a54: Multibinder = null; val a55: MapBinder = null; val a56: OptionalBinder = null; val a57: ProvisionException = null; val a58: ConfigurationException = null; val a59: CreationException = null; val a60: Stage = null; val a61: InjectionPoint = null; val a62: Dependency = null; val a63: Scopes = null; val a64: Matcher = null; val a65: Matchers = null; val a66: TypeConverter = null; val a67: TypeListener = null; val a68: InjectionListener = null; val a69: ProvisionListener = null; val a70: ApplicationContext = null; val a71: BeanFactory = null; val a72: BeanDefinition = null; val a73: BeanDefinitionRegistry = null; val a74: BeanFactoryPostProcessor = null; val a75: BeanPostProcessor = null; val a76: ApplicationContextAware = null; val a77: BeanFactoryAware = null; val a78: BeanNameAware = null; val a79: InitializingBean = null; val a80: DisposableBean = null; val a81: FactoryBean = null; val a82: ObjectProvider = null; val a83: ObjectFactory = null; val a84: Autowired = null; val a85: Service = null; val a86: Repository = null; val a87: Controller = null; val a88: RestController = null; val a89: Configuration = null; val a90: Bean = null; val a91: Primary = null; val a92: Value = null; val a93: DependsOn = null; val a94: Conditional = null; val a95: Profile = null; val a96: Import = null; val a97: ComponentScan = null; val a98: EnableAutoConfiguration = null; val a99: SpringBootApplication = null; val a100: SpringApplication = null; val a101: ApplicationContextInitializer = null; val a102: ConfigurableApplicationContext = null; val a103: GenericApplicationContext = null; val a104: AnnotationConfigApplicationContext = null; val a105: ClassPathXmlApplicationContext = null; val a106: FileSystemXmlApplicationContext = null; val a107: WebApplicationContext = null; val a108: ConfigurableListableBeanFactory = null; val a109: ListableBeanFactory = null; val a110: HierarchicalBeanFactory = null; val a111: AutowireCapableBeanFactory = null; val a112: DefaultListableBeanFactory = null; val a113: BeanWrapper = null; val a114: BeanWrapperImpl = null; val a115: PropertyValue = null; val a116: PropertyValues = null; val a117: MutablePropertyValues = null; val a118: ConstructorArgumentValues = null; val a119: BeanDefinitionBuilder = null; val a120: BeanDefinitionHolder = null; val a121: RootBeanDefinition = null; val a122: GenericBeanDefinition = null; val a123: AnnotatedBeanDefinition = null; val a124: ScannedGenericBeanDefinition = null; val a125: BeanExpressionResolver = null; val a126: Environment = null; val a127: ApplicationEventPublisher = null; val a128: ResourceLoader = null; val a129: MessageSource = null; val a130: ServiceLocator = null; val a131: ZLayer = null; val a132: ZEnvironment = null; val a133: ZIO = null; val a134: ULayer = null; val a135: RLayer = null; val a136: URLayer = null; val a137: Tag = null; val a138: Wire = null; val a139: Wired = null; val a140: Wiring = null; val a141: ScalaModule = null; val a142: GuiceApplicationBuilder = null; val a143: GuiceApplicationLoader = null; val a144: ApplicationLoader = null; val a145: BuiltInComponents = null; val a146: BuiltInComponentsFromContext = null; val a147: NoHttpFiltersComponents = null; val a148: AssetsComponents = null; val a149: Layer = null; val a150: AppModule = null; val a151: MacWire = null; val a152: zio = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "ZLayer", "null", "val", "Injector", "null", "val", "true"),
            keywords("val a: ZLayer = null; val b: Injector = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: ZLayer = null; val b: Injector = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("ServiceCollection", "null", "ServiceProvider", "null", "IServiceCollection", "null", "IServiceProvider", "null", "ServiceDescriptor", "null", "ServiceLifetime", "null", "ServiceScope", "null", "IServiceScope", "null", "IServiceScopeFactory", "null", "ServiceProviderOptions", "null", "ServiceProviderServiceExtensions", "null", "ServiceCollectionServiceExtensions", "null", "ActivatorUtilities", "null", "ObjectFactory", "null", "IHost", "null", "Host", "null", "HostBuilder", "null", "IHostBuilder", "null", "HostApplicationBuilder", "null", "WebApplicationBuilder", "null", "WebApplication", "null", "IServiceProviderFactory", "null", "DefaultServiceProviderFactory", "null", "ContainerBuilder", "null", "IContainer", "null", "ILifetimeScope", "null", "LifetimeScope", "null", "IComponentContext", "null", "ComponentContext", "null", "Module", "null", "IRegistrationBuilder", "null", "RegistrationBuilder", "null", "IActivator", "null", "InstanceActivator", "null", "ISharingLifetimeScope", "null", "IResolveOperation", "null", "ResolveRequest", "null", "TypedService", "null", "KeyedService", "null", "UniqueService", "null", "Parameter", "null", "NamedParameter", "null", "TypedParameter", "null", "PositionalParameter", "null", "ResolvedParameter", "null", "Owned", "null", "Meta", "null", "StandardKernel", "null", "IKernel", "null", "KernelBase", "null", "NinjectModule", "null", "Binding", "null", "IBinding", "null", "BindingConfiguration", "null", "IBindingConfiguration", "null", "ActivationContext", "null", "IContext", "null", "Request", "null", "IRequest", "null", "UnityContainer", "null", "IUnityContainer", "null", "InjectionMember", "null", "InjectionConstructor", "null", "InjectionMethod", "null", "InjectionProperty", "null", "InjectionFactory", "null", "LifetimeManager", "null", "TransientLifetimeManager", "null", "SingletonLifetimeManager", "null", "HierarchicalLifetimeManager", "null", "PerThreadLifetimeManager", "null", "ContainerControlledLifetimeManager", "null", "ExternallyControlledLifetimeManager", "null", "Inject", "null", "Dependency", "null", "OptionalDependency", "null", "ServiceLocator", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ServiceCollection a0 = null; ServiceProvider a1 = null; IServiceCollection a2 = null; IServiceProvider a3 = null; ServiceDescriptor a4 = null; ServiceLifetime a5 = null; ServiceScope a6 = null; IServiceScope a7 = null; IServiceScopeFactory a8 = null; ServiceProviderOptions a9 = null; ServiceProviderServiceExtensions a10 = null; ServiceCollectionServiceExtensions a11 = null; ActivatorUtilities a12 = null; ObjectFactory a13 = null; IHost a14 = null; Host a15 = null; HostBuilder a16 = null; IHostBuilder a17 = null; HostApplicationBuilder a18 = null; WebApplicationBuilder a19 = null; WebApplication a20 = null; IServiceProviderFactory a21 = null; DefaultServiceProviderFactory a22 = null; ContainerBuilder a23 = null; IContainer a24 = null; ILifetimeScope a25 = null; LifetimeScope a26 = null; IComponentContext a27 = null; ComponentContext a28 = null; Module a29 = null; IRegistrationBuilder a30 = null; RegistrationBuilder a31 = null; IActivator a32 = null; InstanceActivator a33 = null; ISharingLifetimeScope a34 = null; IResolveOperation a35 = null; ResolveRequest a36 = null; TypedService a37 = null; KeyedService a38 = null; UniqueService a39 = null; Parameter a40 = null; NamedParameter a41 = null; TypedParameter a42 = null; PositionalParameter a43 = null; ResolvedParameter a44 = null; Owned a45 = null; Meta a46 = null; StandardKernel a47 = null; IKernel a48 = null; KernelBase a49 = null; NinjectModule a50 = null; Binding a51 = null; IBinding a52 = null; BindingConfiguration a53 = null; IBindingConfiguration a54 = null; ActivationContext a55 = null; IContext a56 = null; Request a57 = null; IRequest a58 = null; UnityContainer a59 = null; IUnityContainer a60 = null; InjectionMember a61 = null; InjectionConstructor a62 = null; InjectionMethod a63 = null; InjectionProperty a64 = null; InjectionFactory a65 = null; LifetimeManager a66 = null; TransientLifetimeManager a67 = null; SingletonLifetimeManager a68 = null; HierarchicalLifetimeManager a69 = null; PerThreadLifetimeManager a70 = null; ContainerControlledLifetimeManager a71 = null; ExternallyControlledLifetimeManager a72 = null; Inject a73 = null; Dependency a74 = null; OptionalDependency a75 = null; ServiceLocator a76 = null; Autofac a77 = null; Ninject a78 = null; Unity a79 = null; DependencyInjection a80 = null; AppModule a81 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ServiceCollection a0 = null; ServiceProvider a1 = null; IServiceCollection a2 = null; IServiceProvider a3 = null; ServiceDescriptor a4 = null; ServiceLifetime a5 = null; ServiceScope a6 = null; IServiceScope a7 = null; IServiceScopeFactory a8 = null; ServiceProviderOptions a9 = null; ServiceProviderServiceExtensions a10 = null; ServiceCollectionServiceExtensions a11 = null; ActivatorUtilities a12 = null; ObjectFactory a13 = null; IHost a14 = null; Host a15 = null; HostBuilder a16 = null; IHostBuilder a17 = null; HostApplicationBuilder a18 = null; WebApplicationBuilder a19 = null; WebApplication a20 = null; IServiceProviderFactory a21 = null; DefaultServiceProviderFactory a22 = null; ContainerBuilder a23 = null; IContainer a24 = null; ILifetimeScope a25 = null; LifetimeScope a26 = null; IComponentContext a27 = null; ComponentContext a28 = null; Module a29 = null; IRegistrationBuilder a30 = null; RegistrationBuilder a31 = null; IActivator a32 = null; InstanceActivator a33 = null; ISharingLifetimeScope a34 = null; IResolveOperation a35 = null; ResolveRequest a36 = null; TypedService a37 = null; KeyedService a38 = null; UniqueService a39 = null; Parameter a40 = null; NamedParameter a41 = null; TypedParameter a42 = null; PositionalParameter a43 = null; ResolvedParameter a44 = null; Owned a45 = null; Meta a46 = null; StandardKernel a47 = null; IKernel a48 = null; KernelBase a49 = null; NinjectModule a50 = null; Binding a51 = null; IBinding a52 = null; BindingConfiguration a53 = null; IBindingConfiguration a54 = null; ActivationContext a55 = null; IContext a56 = null; Request a57 = null; IRequest a58 = null; UnityContainer a59 = null; IUnityContainer a60 = null; InjectionMember a61 = null; InjectionConstructor a62 = null; InjectionMethod a63 = null; InjectionProperty a64 = null; InjectionFactory a65 = null; LifetimeManager a66 = null; TransientLifetimeManager a67 = null; SingletonLifetimeManager a68 = null; HierarchicalLifetimeManager a69 = null; PerThreadLifetimeManager a70 = null; ContainerControlledLifetimeManager a71 = null; ExternallyControlledLifetimeManager a72 = null; Inject a73 = null; Dependency a74 = null; OptionalDependency a75 = null; ServiceLocator a76 = null; Autofac a77 = null; Ninject a78 = null; Unity a79 = null; DependencyInjection a80 = null; AppModule a81 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ServiceCollection", "null", "IServiceProvider", "null", "bool", "true"),
            keywords("ServiceCollection a = null; IServiceProvider b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ServiceCollection a = null; IServiceProvider b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Inject", "null", "Singleton", "null", "Named", "null", "Qualifier", "null", "Scope", "null", "Provides", "null", "Binds", "null", "Module", "null", "Component", "null", "Subcomponent", "null", "MembersInjector", "null", "Lazy", "null", "Provider", "null", "BindsInstance", "null", "Multibinds", "null", "IntoSet", "null", "IntoMap", "null", "StringKey", "null", "ClassKey", "null", "IntKey", "null", "LongKey", "null", "MapKey", "null", "AssistedInject", "null", "AssistedFactory", "null", "Assisted", "null", "EntryPoint", "null", "Produces", "null", "ProductionComponent", "null", "ProductionModule", "null", "ObjectGraph", "null", "Injector", "null", "AbstractModule", "null", "PrivateModule", "null", "Binder", "null", "Binding", "null", "Key", "null", "TypeLiteral", "null", "ServletModule", "null", "RequestScoped", "null", "SessionScoped", "null", "ApplicationScoped", "null", "ConversationScoped", "null", "Dependent", "null", "NormalScope", "null", "Stereotype", "null", "Alternative", "null", "Specializes", "null", "Producer", "null", "Disposes", "null", "Observes", "null", "Instance", "null", "BeanManager", "null", "CDI", "null", "FactoryModuleBuilder", "null", "Multibinder", "null", "MapBinder", "null", "OptionalBinder", "null", "ProvisionException", "null", "ConfigurationException", "null", "CreationException", "null", "Stage", "null", "InjectionPoint", "null", "Dependency", "null", "Scopes", "null", "Matcher", "null", "Matchers", "null", "TypeConverter", "null", "TypeListener", "null", "InjectionListener", "null", "ProvisionListener", "null", "ApplicationContext", "null", "BeanFactory", "null", "BeanDefinition", "null", "BeanDefinitionRegistry", "null", "BeanFactoryPostProcessor", "null", "BeanPostProcessor", "null", "ApplicationContextAware", "null", "BeanFactoryAware", "null", "BeanNameAware", "null", "InitializingBean", "null", "DisposableBean", "null", "FactoryBean", "null", "ObjectProvider", "null", "ObjectFactory", "null", "Autowired", "null", "Service", "null", "Repository", "null", "Controller", "null", "RestController", "null", "Configuration", "null", "Bean", "null", "Primary", "null", "Value", "null", "DependsOn", "null", "Conditional", "null", "Profile", "null", "Import", "null", "ComponentScan", "null", "EnableAutoConfiguration", "null", "SpringBootApplication", "null", "SpringApplication", "null", "ApplicationContextInitializer", "null", "ConfigurableApplicationContext", "null", "GenericApplicationContext", "null", "AnnotationConfigApplicationContext", "null", "ClassPathXmlApplicationContext", "null", "FileSystemXmlApplicationContext", "null", "WebApplicationContext", "null", "ConfigurableListableBeanFactory", "null", "ListableBeanFactory", "null", "HierarchicalBeanFactory", "null", "AutowireCapableBeanFactory", "null", "DefaultListableBeanFactory", "null", "BeanWrapper", "null", "BeanWrapperImpl", "null", "PropertyValue", "null", "PropertyValues", "null", "MutablePropertyValues", "null", "ConstructorArgumentValues", "null", "BeanDefinitionBuilder", "null", "BeanDefinitionHolder", "null", "RootBeanDefinition", "null", "GenericBeanDefinition", "null", "AnnotatedBeanDefinition", "null", "ScannedGenericBeanDefinition", "null", "BeanExpressionResolver", "null", "Environment", "null", "ApplicationEventPublisher", "null", "ResourceLoader", "null", "MessageSource", "null", "ServiceLocator", "null", "BeanBuilder", "null", "RuntimeSpringConfiguration", "null", "GrailsApplication", "null", "GrailsApplicationContext", "null", "SpringConfig", "null", "null", "null", "def", "true"),
            keywords("Inject a0 = null; Singleton a1 = null; Named a2 = null; Qualifier a3 = null; Scope a4 = null; Provides a5 = null; Binds a6 = null; Module a7 = null; Component a8 = null; Subcomponent a9 = null; MembersInjector a10 = null; Lazy a11 = null; Provider a12 = null; BindsInstance a13 = null; Multibinds a14 = null; IntoSet a15 = null; IntoMap a16 = null; StringKey a17 = null; ClassKey a18 = null; IntKey a19 = null; LongKey a20 = null; MapKey a21 = null; AssistedInject a22 = null; AssistedFactory a23 = null; Assisted a24 = null; EntryPoint a25 = null; Produces a26 = null; ProductionComponent a27 = null; ProductionModule a28 = null; ObjectGraph a29 = null; Injector a30 = null; AbstractModule a31 = null; PrivateModule a32 = null; Binder a33 = null; Binding a34 = null; Key a35 = null; TypeLiteral a36 = null; ServletModule a37 = null; RequestScoped a38 = null; SessionScoped a39 = null; ApplicationScoped a40 = null; ConversationScoped a41 = null; Dependent a42 = null; NormalScope a43 = null; Stereotype a44 = null; Alternative a45 = null; Specializes a46 = null; Producer a47 = null; Disposes a48 = null; Observes a49 = null; Instance a50 = null; BeanManager a51 = null; CDI a52 = null; FactoryModuleBuilder a53 = null; Multibinder a54 = null; MapBinder a55 = null; OptionalBinder a56 = null; ProvisionException a57 = null; ConfigurationException a58 = null; CreationException a59 = null; Stage a60 = null; InjectionPoint a61 = null; Dependency a62 = null; Scopes a63 = null; Matcher a64 = null; Matchers a65 = null; TypeConverter a66 = null; TypeListener a67 = null; InjectionListener a68 = null; ProvisionListener a69 = null; ApplicationContext a70 = null; BeanFactory a71 = null; BeanDefinition a72 = null; BeanDefinitionRegistry a73 = null; BeanFactoryPostProcessor a74 = null; BeanPostProcessor a75 = null; ApplicationContextAware a76 = null; BeanFactoryAware a77 = null; BeanNameAware a78 = null; InitializingBean a79 = null; DisposableBean a80 = null; FactoryBean a81 = null; ObjectProvider a82 = null; ObjectFactory a83 = null; Autowired a84 = null; Service a85 = null; Repository a86 = null; Controller a87 = null; RestController a88 = null; Configuration a89 = null; Bean a90 = null; Primary a91 = null; Value a92 = null; DependsOn a93 = null; Conditional a94 = null; Profile a95 = null; Import a96 = null; ComponentScan a97 = null; EnableAutoConfiguration a98 = null; SpringBootApplication a99 = null; SpringApplication a100 = null; ApplicationContextInitializer a101 = null; ConfigurableApplicationContext a102 = null; GenericApplicationContext a103 = null; AnnotationConfigApplicationContext a104 = null; ClassPathXmlApplicationContext a105 = null; FileSystemXmlApplicationContext a106 = null; WebApplicationContext a107 = null; ConfigurableListableBeanFactory a108 = null; ListableBeanFactory a109 = null; HierarchicalBeanFactory a110 = null; AutowireCapableBeanFactory a111 = null; DefaultListableBeanFactory a112 = null; BeanWrapper a113 = null; BeanWrapperImpl a114 = null; PropertyValue a115 = null; PropertyValues a116 = null; MutablePropertyValues a117 = null; ConstructorArgumentValues a118 = null; BeanDefinitionBuilder a119 = null; BeanDefinitionHolder a120 = null; RootBeanDefinition a121 = null; GenericBeanDefinition a122 = null; AnnotatedBeanDefinition a123 = null; ScannedGenericBeanDefinition a124 = null; BeanExpressionResolver a125 = null; Environment a126 = null; ApplicationEventPublisher a127 = null; ResourceLoader a128 = null; MessageSource a129 = null; ServiceLocator a130 = null; BeanBuilder a131 = null; RuntimeSpringConfiguration a132 = null; GrailsApplication a133 = null; GrailsApplicationContext a134 = null; SpringConfig a135 = null; AppModule a136 = null; grails a137 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Inject a0 = null; Singleton a1 = null; Named a2 = null; Qualifier a3 = null; Scope a4 = null; Provides a5 = null; Binds a6 = null; Module a7 = null; Component a8 = null; Subcomponent a9 = null; MembersInjector a10 = null; Lazy a11 = null; Provider a12 = null; BindsInstance a13 = null; Multibinds a14 = null; IntoSet a15 = null; IntoMap a16 = null; StringKey a17 = null; ClassKey a18 = null; IntKey a19 = null; LongKey a20 = null; MapKey a21 = null; AssistedInject a22 = null; AssistedFactory a23 = null; Assisted a24 = null; EntryPoint a25 = null; Produces a26 = null; ProductionComponent a27 = null; ProductionModule a28 = null; ObjectGraph a29 = null; Injector a30 = null; AbstractModule a31 = null; PrivateModule a32 = null; Binder a33 = null; Binding a34 = null; Key a35 = null; TypeLiteral a36 = null; ServletModule a37 = null; RequestScoped a38 = null; SessionScoped a39 = null; ApplicationScoped a40 = null; ConversationScoped a41 = null; Dependent a42 = null; NormalScope a43 = null; Stereotype a44 = null; Alternative a45 = null; Specializes a46 = null; Producer a47 = null; Disposes a48 = null; Observes a49 = null; Instance a50 = null; BeanManager a51 = null; CDI a52 = null; FactoryModuleBuilder a53 = null; Multibinder a54 = null; MapBinder a55 = null; OptionalBinder a56 = null; ProvisionException a57 = null; ConfigurationException a58 = null; CreationException a59 = null; Stage a60 = null; InjectionPoint a61 = null; Dependency a62 = null; Scopes a63 = null; Matcher a64 = null; Matchers a65 = null; TypeConverter a66 = null; TypeListener a67 = null; InjectionListener a68 = null; ProvisionListener a69 = null; ApplicationContext a70 = null; BeanFactory a71 = null; BeanDefinition a72 = null; BeanDefinitionRegistry a73 = null; BeanFactoryPostProcessor a74 = null; BeanPostProcessor a75 = null; ApplicationContextAware a76 = null; BeanFactoryAware a77 = null; BeanNameAware a78 = null; InitializingBean a79 = null; DisposableBean a80 = null; FactoryBean a81 = null; ObjectProvider a82 = null; ObjectFactory a83 = null; Autowired a84 = null; Service a85 = null; Repository a86 = null; Controller a87 = null; RestController a88 = null; Configuration a89 = null; Bean a90 = null; Primary a91 = null; Value a92 = null; DependsOn a93 = null; Conditional a94 = null; Profile a95 = null; Import a96 = null; ComponentScan a97 = null; EnableAutoConfiguration a98 = null; SpringBootApplication a99 = null; SpringApplication a100 = null; ApplicationContextInitializer a101 = null; ConfigurableApplicationContext a102 = null; GenericApplicationContext a103 = null; AnnotationConfigApplicationContext a104 = null; ClassPathXmlApplicationContext a105 = null; FileSystemXmlApplicationContext a106 = null; WebApplicationContext a107 = null; ConfigurableListableBeanFactory a108 = null; ListableBeanFactory a109 = null; HierarchicalBeanFactory a110 = null; AutowireCapableBeanFactory a111 = null; DefaultListableBeanFactory a112 = null; BeanWrapper a113 = null; BeanWrapperImpl a114 = null; PropertyValue a115 = null; PropertyValues a116 = null; MutablePropertyValues a117 = null; ConstructorArgumentValues a118 = null; BeanDefinitionBuilder a119 = null; BeanDefinitionHolder a120 = null; RootBeanDefinition a121 = null; GenericBeanDefinition a122 = null; AnnotatedBeanDefinition a123 = null; ScannedGenericBeanDefinition a124 = null; BeanExpressionResolver a125 = null; Environment a126 = null; ApplicationEventPublisher a127 = null; ResourceLoader a128 = null; MessageSource a129 = null; ServiceLocator a130 = null; BeanBuilder a131 = null; RuntimeSpringConfiguration a132 = null; GrailsApplication a133 = null; GrailsApplicationContext a134 = null; SpringConfig a135 = null; AppModule a136 = null; grails a137 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("ApplicationContext", "null", "BeanFactory", "null", "def", "true"),
            keywords("ApplicationContext a = null; BeanFactory b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ApplicationContext a = null; BeanFactory b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun di321ObjcHtmlPythonConfirm() {
        // v0.1.321 dependency injection audit: ObjC TyphoonComponentFactory and TyphoonAssembly dye; HTML form and input and required dye as before, Python injector stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("TyphoonComponentFactory", "nil", "TyphoonBlockComponentFactory", "nil", "TyphoonDefinition", "nil", "TyphoonAssembly", "nil", "TyphoonAssemblyActivator", "nil", "TyphoonFactoryProvider", "nil", "TyphoonInjection", "nil", "TyphoonInjectionByType", "nil", "TyphoonInjectionByName", "nil", "TyphoonInjectionByReference", "nil", "TyphoonInjectionByFactoryReference", "nil", "TyphoonInjectionByCollection", "nil", "TyphoonInjectionByDictionary", "nil", "TyphoonInjectionByObjectInstance", "nil", "TyphoonInjectionByObjectFromString", "nil", "TyphoonInjectionByRuntimeArgument", "nil", "TyphoonInjectionByConfig", "nil", "TyphoonInjectionContext", "nil", "TyphoonMethod", "nil", "TyphoonParameter", "nil", "TyphoonScope", "nil", "TyphoonDefinitionRegisterer", "nil", "TyphoonBlockDefinition", "nil", "TyphoonOptionDefinition", "nil", "TyphoonPatcher", "nil", "TyphoonCollaboratingAssembliesCollector", "nil", "TyphoonTypeDescriptor", "nil", "TyphoonIntrospectionUtils", "nil", "TyphoonStartup", "nil", "TyphoonAutoInjectionPostProcessor", "nil", "TyphoonInjectedProtocol", "nil", "TyphoonInjectedClass", "nil", "TyphoonConfig", "nil", "TyphoonConfigPostProcessor", "nil", "JSObjection", "nil", "JSObjectionInjector", "nil", "JSObjectionModule", "nil", "JSObjectionBindingEntry", "nil", "JSObjectionProviderEntry", "nil", "JSObjectionEntry", "nil", "JSObjectionUtils", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("TyphoonComponentFactory *a0 = nil; TyphoonBlockComponentFactory *a1 = nil; TyphoonDefinition *a2 = nil; TyphoonAssembly *a3 = nil; TyphoonAssemblyActivator *a4 = nil; TyphoonFactoryProvider *a5 = nil; TyphoonInjection *a6 = nil; TyphoonInjectionByType *a7 = nil; TyphoonInjectionByName *a8 = nil; TyphoonInjectionByReference *a9 = nil; TyphoonInjectionByFactoryReference *a10 = nil; TyphoonInjectionByCollection *a11 = nil; TyphoonInjectionByDictionary *a12 = nil; TyphoonInjectionByObjectInstance *a13 = nil; TyphoonInjectionByObjectFromString *a14 = nil; TyphoonInjectionByRuntimeArgument *a15 = nil; TyphoonInjectionByConfig *a16 = nil; TyphoonInjectionContext *a17 = nil; TyphoonMethod *a18 = nil; TyphoonParameter *a19 = nil; TyphoonScope *a20 = nil; TyphoonDefinitionRegisterer *a21 = nil; TyphoonBlockDefinition *a22 = nil; TyphoonOptionDefinition *a23 = nil; TyphoonPatcher *a24 = nil; TyphoonCollaboratingAssembliesCollector *a25 = nil; TyphoonTypeDescriptor *a26 = nil; TyphoonIntrospectionUtils *a27 = nil; TyphoonStartup *a28 = nil; TyphoonAutoInjectionPostProcessor *a29 = nil; TyphoonInjectedProtocol *a30 = nil; TyphoonInjectedClass *a31 = nil; TyphoonConfig *a32 = nil; TyphoonConfigPostProcessor *a33 = nil; JSObjection *a34 = nil; JSObjectionInjector *a35 = nil; JSObjectionModule *a36 = nil; JSObjectionBindingEntry *a37 = nil; JSObjectionProviderEntry *a38 = nil; JSObjectionEntry *a39 = nil; JSObjectionUtils *a40 = nil; Typhoon *a41 = nil; Objection *a42 = nil; AppAssembly *a43 = nil; AppComponentFactory *a44 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("TyphoonComponentFactory *a0 = nil; TyphoonBlockComponentFactory *a1 = nil; TyphoonDefinition *a2 = nil; TyphoonAssembly *a3 = nil; TyphoonAssemblyActivator *a4 = nil; TyphoonFactoryProvider *a5 = nil; TyphoonInjection *a6 = nil; TyphoonInjectionByType *a7 = nil; TyphoonInjectionByName *a8 = nil; TyphoonInjectionByReference *a9 = nil; TyphoonInjectionByFactoryReference *a10 = nil; TyphoonInjectionByCollection *a11 = nil; TyphoonInjectionByDictionary *a12 = nil; TyphoonInjectionByObjectInstance *a13 = nil; TyphoonInjectionByObjectFromString *a14 = nil; TyphoonInjectionByRuntimeArgument *a15 = nil; TyphoonInjectionByConfig *a16 = nil; TyphoonInjectionContext *a17 = nil; TyphoonMethod *a18 = nil; TyphoonParameter *a19 = nil; TyphoonScope *a20 = nil; TyphoonDefinitionRegisterer *a21 = nil; TyphoonBlockDefinition *a22 = nil; TyphoonOptionDefinition *a23 = nil; TyphoonPatcher *a24 = nil; TyphoonCollaboratingAssembliesCollector *a25 = nil; TyphoonTypeDescriptor *a26 = nil; TyphoonIntrospectionUtils *a27 = nil; TyphoonStartup *a28 = nil; TyphoonAutoInjectionPostProcessor *a29 = nil; TyphoonInjectedProtocol *a30 = nil; TyphoonInjectedClass *a31 = nil; TyphoonConfig *a32 = nil; TyphoonConfigPostProcessor *a33 = nil; JSObjection *a34 = nil; JSObjectionInjector *a35 = nil; JSObjectionModule *a36 = nil; JSObjectionBindingEntry *a37 = nil; JSObjectionProviderEntry *a38 = nil; JSObjectionEntry *a39 = nil; JSObjectionUtils *a40 = nil; Typhoon *a41 = nil; Objection *a42 = nil; AppAssembly *a43 = nil; AppComponentFactory *a44 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("TyphoonComponentFactory", "nil", "TyphoonAssembly", "nil", "BOOL", "YES"),
            keywords("TyphoonComponentFactory *a = nil; TyphoonAssembly *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("TyphoonComponentFactory *a = nil; TyphoonAssembly *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<form", "<input", "required", "</form"),
            keywords("<form><input required></form>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf<String>(),
            strings("<form><input required></form>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<form", "<input", "required", "</form"),
            keywords("<form><input required></form>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf<String>(),
            strings("<form><input required></form>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("from", "import", "import", "True"),
            keywords("from dependency_injector import containers\nimport injector\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("from dependency_injector import containers\nimport injector\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("import", "True"),
            keywords("import injector\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("import injector\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a = 321; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a = 321; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 321\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 321\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 321\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 321\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 321\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 321\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 321; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 321; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 321\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 321\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 321\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 321\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 321; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 321; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 321; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 321; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("KoinApplication true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("KoinApplication true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("KoinApplication true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("KoinApplication true", SyntaxLanguage.PLAIN)
        )
    }
}

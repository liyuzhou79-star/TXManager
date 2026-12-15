package com.tuxunmanager.android

/**
 * v0.1.259 collection audit word additions, kept in their own
 * file: SyntaxHighlight.kt has grown so many keyword tables
 * that its class initializer hit the JVM method size limit,
 * so new word groups land here and the tables in
 * SyntaxHighlight.kt union them in. Same colors, same
 * lookup — only the storage moved.
 */

/** C allocation family beside malloc and free. (v0.1.262 memory audit). */
internal val C_MEM_WORDS = setOf(
    "alloca", "aligned_alloc", "reallocarray", "memalign",
    "strdup", "strndup"
)

/** C++ smart pointers, move and forward, addressof and allocator; std itself stays plain. (v0.1.262 memory audit). */
internal val CPLUSPLUS_MEM_WORDS = setOf(
    "unique_ptr", "shared_ptr", "weak_ptr", "make_unique",
    "make_shared", "move", "forward", "addressof",
    "allocator", "alloca"
)

/** Objective-C allocation and reference counting methods beside the __weak family; Nil, the copy and retain property attributes and C++-only new stay plain. (v0.1.262 memory audit). */
internal val OBJECTIVE_C_MEM_WORDS = setOf(
    "alloc", "init", "release", "autorelease",
    "dealloc", "mutableCopy"
)

/** Rust NonNull and Weak, drop, and the mem size family; ptr read and write stay plain. (v0.1.262 memory audit). */
internal val RUST_MEM_WORDS = setOf(
    "NonNull", "Weak", "drop", "forget",
    "size_of", "align_of"
)

/** Go unsafe pointer type and its size functions, GC and finalizer; runtime stays plain. (v0.1.262 memory audit). */
internal val GO_MEM_WORDS = setOf(
    "unsafe", "Pointer", "GC", "SetFinalizer",
    "Sizeof", "Alignof", "Offsetof"
)

/** Java reference types, Cleaner and gc beside List and Pattern; System stays plain. (v0.1.262 memory audit). */
internal val JAVA_MEM_WORDS = setOf(
    "WeakReference", "SoftReference", "PhantomReference", "ReferenceQueue",
    "Cleaner", "gc"
)

/** Kotlin weak and soft references beside lateinit and lazy. (v0.1.262 memory audit). */
internal val KOTLIN_MEM_WORDS = setOf(
    "WeakReference", "SoftReference"
)

/** C# pointer types, GC, Dispose and the Span and Memory family beside List and Regex. (v0.1.262 memory audit). */
internal val CSHARP_MEM_WORDS = setOf(
    "IntPtr", "UIntPtr", "GC", "Collect",
    "Dispose", "IDisposable", "Span", "Memory",
    "ReadOnlySpan", "ReadOnlyMemory", "WeakReference"
)

/** Swift unsafe pointer family, ManagedBuffer and Unmanaged beside weak and deinit. (v0.1.262 memory audit). */
internal val SWIFT_MEM_WORDS = setOf(
    "withUnsafePointer", "withUnsafeMutablePointer", "withUnsafeBytes", "withUnsafeMutableBytes",
    "withUnsafeBufferPointer", "ManagedBuffer", "Unmanaged", "UnsafePointer",
    "UnsafeMutablePointer", "UnsafeRawPointer", "UnsafeMutableRawPointer", "UnsafeBufferPointer",
    "UnsafeMutableBufferPointer", "UnsafeRawBufferPointer", "UnsafeMutableRawBufferPointer"
)

/** JavaScript weak collections, WeakRef, FinalizationRegistry and the ArrayBuffer family beside Map and Symbol; TypeScript inherits. (v0.1.262 memory audit). */
internal val JAVASCRIPT_MEM_WORDS = setOf(
    "WeakMap", "WeakSet", "WeakRef", "FinalizationRegistry",
    "ArrayBuffer", "SharedArrayBuffer", "DataView"
)

/** Python destructor and allocator dunders beside None and del; module names stay plain. (v0.1.262 memory audit). */
internal val PYTHON_MEM_WORDS = setOf(
    "__del__", "__new__"
)

/** PHP weak reference and weak map beside new and unset; stored lower case, matching is case-insensitive. (v0.1.262 memory audit). */
internal val PHP_MEM_WORDS = setOf(
    "weakreference", "weakmap"
)

/** Ruby new, freeze, dup and clone, ObjectSpace, GC and WeakRef beside nil; the question mark stays plain. (v0.1.262 memory audit). */
internal val RUBY_MEM_WORDS = setOf(
    "new", "freeze", "frozen", "dup",
    "clone", "ObjectSpace", "GC", "WeakRef"
)

/** Lua weak table and garbage collection metamethods beside collectgarbage. (v0.1.262 memory audit). */
internal val LUA_MEM_WORDS = setOf(
    "__mode", "__gc"
)

/** Dart weak reference, finalizer and expando beside late. (v0.1.262 memory audit). */
internal val DART_MEM_WORDS = setOf(
    "WeakReference", "Finalizer", "Expando"
)

/** Scala weak and soft references beside List and Regex. (v0.1.262 memory audit). */
internal val SCALA_MEM_WORDS = setOf(
    "WeakReference", "SoftReference", "WeakHashMap"
)

/** Groovy weak and soft references beside Pattern. (v0.1.262 memory audit). */
internal val GROOVY_MEM_WORDS = setOf(
    "WeakReference", "SoftReference", "WeakHashMap"
)

/** Haskell reference and MVar family, unsafePerformIO and the Foreign pointer family beside read and show; Foreign stays plain. (v0.1.262 memory audit). */
internal val HASKELL_MEM_WORDS = setOf(
    "IORef", "STRef", "MVar", "newIORef",
    "readIORef", "writeIORef", "modifyIORef", "newSTRef",
    "readSTRef", "writeSTRef", "newMVar", "takeMVar",
    "putMVar", "unsafePerformIO", "nullPtr", "malloc",
    "free", "Ptr", "FunPtr", "castPtr",
    "plusPtr", "mkWeak"
)

/** Elixir make_ref beside is_reference. (v0.1.262 memory audit). */
internal val ELIXIR_MEM_WORDS = setOf(
    "make_ref"
)


/** Kotlin primitive array and concrete collection
 * constructors, the same class as listOf and arrayOf. */
internal val KOTLIN_COLLECTION_WORDS = setOf(
    "byteArrayOf", "shortArrayOf", "intArrayOf",
    "longArrayOf", "floatArrayOf", "doubleArrayOf",
    "booleanArrayOf", "charArrayOf", "ubyteArrayOf",
    "ushortArrayOf", "uintArrayOf", "ulongArrayOf",
    "hashMapOf", "hashSetOf", "linkedMapOf",
    "linkedSetOf", "linkedHashMapOf", "linkedHashSetOf",
    "sortedMapOf", "sortedSetOf", "arrayListOf",
    "buildList", "buildMap", "buildSet"
)

/** C++ standard collection type names, the same class as
 * List and Map in the Java table; std itself stays plain. */
internal val CPLUSPLUS_COLLECTION_WORDS = setOf(
    "vector", "map", "set", "unordered_map",
    "unordered_set", "multimap", "multiset", "string",
    "array", "list", "deque", "queue", "stack",
    "priority_queue", "pair", "tuple"
)

/** SQL array literal constructor, the same class as
 * VALUES in the keyword table. */
internal val SQL_COLLECTION_WORDS = setOf(
    "ARRAY"
)

/** SQL array aggregate and expansion, the same class as
 * GROUP_CONCAT in the function table. */
internal val SQL_COLLECTION_FUNCTIONS = setOf(
    "ARRAY_AGG", "UNNEST"
)

/** Java concrete collection types and the two utility
 * heads, the same class as List, Map and Set. */
internal val JAVA_COLLECTION_WORDS = setOf(
    "ArrayList", "HashMap", "HashSet", "LinkedList",
    "TreeMap", "TreeSet", "Arrays", "Collections"
)

/** C# remaining common collection types, the same class
 * as List, Dictionary and HashSet. */
internal val CSHARP_COLLECTION_WORDS = setOf(
    "Queue", "Stack", "LinkedList",
    "SortedDictionary", "SortedSet"
)

/** TypeScript readonly collection types, the same class
 * as Readonly. */
internal val TYPESCRIPT_COLLECTION_WORDS = setOf(
    "ReadonlyArray", "ReadonlyMap", "ReadonlySet"
)

/** Elixir collection module heads; their function names
 * stay plain. */
internal val ELIXIR_COLLECTION_WORDS = setOf(
    "Map", "MapSet", "Enum", "Keyword"
)

/** Lua library heads, the same class as coroutine; their
 * fields stay plain. */
internal val LUA_COLLECTION_WORDS = setOf(
    "table", "string", "math", "os", "io", "utf8",
    "debug", "package"
)

/** Kotlin regex type and its match result, the same
 * class as List and Map (v0.1.260 regex audit). */
internal val KOTLIN_REGEX_WORDS = setOf(
    "Regex", "MatchResult"
)

/** Java regex types, the same class as List and Map. */
internal val JAVA_REGEX_WORDS = setOf(
    "Pattern", "Matcher"
)

/** C# regex types, the same class as List and
 * Dictionary. */
internal val CSHARP_REGEX_WORDS = setOf(
    "Regex", "Match", "MatchCollection"
)

/** Swift regex type, the same class as Array and
 * Dictionary. */
internal val SWIFT_REGEX_WORDS = setOf(
    "Regex"
)

/** Scala regex type, the same class as List and Map. */
internal val SCALA_REGEX_WORDS = setOf(
    "Regex"
)

/** Dart regex type, the same class as List and Map. */
internal val DART_REGEX_WORDS = setOf(
    "RegExp"
)

/** Ruby regex types, the same class as Array and Hash. */
internal val RUBY_REGEX_TYPE_WORDS = setOf(
    "Regexp", "MatchData"
)

/** Elixir regex module head; its function names stay
 * plain, like Map and Enum. */
internal val ELIXIR_REGEX_WORDS = setOf(
    "Regex"
)

/** PHP preg family beside preg_match and preg_replace. */
internal val PHP_REGEX_WORDS = setOf(
    "preg_match_all", "preg_replace_callback",
    "preg_replace_callback_array", "preg_quote",
    "preg_grep", "preg_last_error", "preg_last_error_msg"
)

/** SQL similar-to operator word, the same class as
 * LIKE and REGEXP. */
internal val SQL_REGEX_WORDS = setOf(
    "SIMILAR"
)

/** SQL regexp functions, the same class as
 * GROUP_CONCAT in the function table. */
internal val SQL_REGEX_FUNCTIONS = setOf(
    "REGEXP_LIKE", "REGEXP_REPLACE", "REGEXP_SUBSTR",
    "REGEXP_INSTR", "REGEXP_COUNT"
)

/** C++ standard regex type and functions, the same
 * class as the collection types; std stays plain. */
internal val CPLUSPLUS_REGEX_WORDS = setOf(
    "regex", "smatch", "cmatch", "regex_match",
    "regex_search", "regex_replace"
)

/** Objective-C regex class, the same Foundation class
 * as NSString and NSArray. */
internal val OBJECTIVE_C_REGEX_WORDS = setOf(
    "NSRegularExpression"
)

/** Groovy regex types, the same class as List and Map;
 * Groovy imports java.util.regex by default. */
internal val GROOVY_REGEX_WORDS = setOf(
    "Pattern", "Matcher"
)

/** Kotlin conversion methods and the null-check casts, the same class as listOf and Regex. (v0.1.261 cast audit). */
internal val KOTLIN_CAST_WORDS = KOTLIN_MEM_WORDS + setOf(
    "toByte", "toShort", "toInt", "toLong", "toFloat", "toDouble",
    "toChar", "toBoolean", "toString", "toUByte", "toUShort", "toUInt",
    "toULong", "toByteOrNull", "toShortOrNull", "toIntOrNull",
    "toLongOrNull", "toFloatOrNull", "toDoubleOrNull",
    "toBooleanStrict", "toBooleanStrictOrNull", "unsafeCast",
    "checkNotNull", "requireNotNull"
)

/** Java valueOf and parse family, the Number value family and Class.cast, the same class as List and Pattern. (v0.1.261 cast audit). */
internal val JAVA_CAST_WORDS = JAVA_MEM_WORDS + setOf(
    "valueOf", "parseInt", "parseLong", "parseDouble", "parseFloat",
    "parseBoolean", "parseByte", "parseShort", "toString", "intValue",
    "longValue", "doubleValue", "floatValue", "byteValue",
    "shortValue", "booleanValue", "charValue", "cast"
)

/** C string-to-number family beside atoi and atof. (v0.1.261 cast audit). */
internal val C_CAST_WORDS = C_MEM_WORDS + setOf(
    "atol", "atoll", "strtol", "strtoll", "strtoul", "strtoull",
    "strtod", "strtof", "strtold"
)

/** C++ string conversion family; std itself stays plain. (v0.1.261 cast audit). */
internal val CPLUSPLUS_CAST_WORDS = CPLUSPLUS_MEM_WORDS + setOf(
    "stoi", "stol", "stoll", "stoul", "stoull", "stof", "stod",
    "stold", "to_string", "to_wstring"
)

/** Objective-C bridge casts, the NSNumber value family and the class checks, the same Foundation class as NSString. (v0.1.261 cast audit). */
internal val OBJECTIVE_C_CAST_WORDS = OBJECTIVE_C_MEM_WORDS + setOf(
    "__bridge", "__bridge_retained", "__bridge_transfer", "intValue",
    "longValue", "doubleValue", "floatValue", "boolValue",
    "stringValue", "integerValue", "unsignedIntValue",
    "unsignedLongValue", "isKindOfClass", "isMemberOfClass"
)

/** JavaScript conversion methods beside Number and parseInt. (v0.1.261 cast audit). */
internal val JAVASCRIPT_CAST_WORDS = JAVASCRIPT_MEM_WORDS + setOf(
    "toString", "valueOf"
)

/** Python typing.cast beside int and isinstance. (v0.1.261 cast audit). */
internal val PYTHON_CAST_WORDS = PYTHON_MEM_WORDS + setOf(
    "cast"
)

/** Rust From and Into method names, parse, to_string and transmute; the trait names stay plain. (v0.1.261 cast audit). */
internal val RUST_CAST_WORDS = RUST_MEM_WORDS + setOf(
    "from", "into", "try_from", "try_into", "parse", "to_string",
    "transmute", "from_str", "as_ref", "as_str"
)

/** Go strconv package head and its conversion functions; other package names stay plain. (v0.1.261 cast audit). */
internal val GO_CAST_WORDS = GO_MEM_WORDS + setOf(
    "strconv", "Atoi", "Itoa", "ParseInt", "ParseUint", "ParseFloat",
    "ParseBool", "FormatInt", "FormatUint", "FormatFloat",
    "FormatBool", "Quote", "Unquote"
)

/** Swift Foundation bridge types, the same class as NSString in the Objective-C table, and the NSNumber value family. (v0.1.261 cast audit). */
internal val SWIFT_CAST_WORDS = SWIFT_MEM_WORDS + setOf(
    "NSString", "NSNumber", "NSArray", "NSDictionary", "NSData",
    "NSDate", "NSURL", "NSError", "NSObject", "NSSet", "intValue",
    "doubleValue", "floatValue", "boolValue", "stringValue"
)

/** C# Convert class, its To family, and Parse and TryParse, the same class as List and Regex. (v0.1.261 cast audit). */
internal val CSHARP_CAST_WORDS = CSHARP_MEM_WORDS + setOf(
    "Convert", "ToString", "ToInt32", "ToInt64", "ToInt16", "ToDouble",
    "ToSingle", "ToDecimal", "ToBoolean", "ToByte", "ToChar",
    "ToDateTime", "Parse", "TryParse"
)

/** PHP settype and the val family beside intval and strval. (v0.1.261 cast audit). */
internal val PHP_CAST_WORDS = PHP_MEM_WORDS + setOf(
    "settype", "gettype", "boolval", "doubleval"
)

/** Ruby to conversion methods and class checks; the question mark stays plain, like block_given. Rational joins Integer and Float. (v0.1.261 cast audit). */
internal val RUBY_CAST_WORDS = RUBY_MEM_WORDS + setOf(
    "to_i", "to_s", "to_f", "to_a", "to_h", "to_sym", "to_r", "to_c",
    "to_int", "to_str", "to_ary", "to_hash", "is_a", "kind_of",
    "instance_of", "Rational"
)

/** Lua math.tointeger beside tonumber and tostring. (v0.1.261 cast audit). */
internal val LUA_CAST_WORDS = LUA_MEM_WORDS + setOf(
    "tointeger"
)

/** Dart parse and conversion methods beside RegExp. (v0.1.261 cast audit). */
internal val DART_CAST_WORDS = DART_MEM_WORDS + setOf(
    "parse", "tryParse", "toString", "toInt", "toDouble"
)

/** Scala cast methods and the to conversion family beside List and Regex. (v0.1.261 cast audit). */
internal val SCALA_CAST_WORDS = SCALA_MEM_WORDS + setOf(
    "asInstanceOf", "isInstanceOf", "toInt", "toLong", "toDouble",
    "toFloat", "toChar", "toByte", "toShort", "toBoolean", "toString"
)

/** Groovy to conversion family and coerce beside Pattern. (v0.1.261 cast audit). */
internal val GROOVY_CAST_WORDS = GROOVY_MEM_WORDS + setOf(
    "toInteger", "toLong", "toDouble", "toFloat", "toBoolean",
    "toBigDecimal", "toBigInteger", "toShort", "toByte", "toCharacter",
    "coerce", "toString"
)

/** Haskell numeric conversion functions beside read and show. (v0.1.261 cast audit). */
internal val HASKELL_CAST_WORDS = HASKELL_MEM_WORDS + setOf(
    "fromIntegral", "coerce", "unsafeCoerce", "realToFrac",
    "toRational", "fromRational", "floor", "ceiling", "round",
    "truncate", "properFraction"
)

/** Elixir conversion functions and module heads; their other function names stay plain, like Map and Enum. (v0.1.261 cast audit). */
internal val ELIXIR_CAST_WORDS = ELIXIR_MEM_WORDS + setOf(
    "String", "Integer", "Float", "Atom", "List", "inspect",
    "to_string", "to_charlist", "to_integer", "to_float", "to_atom"
)

/** SQL convert family beside CAST in the keyword table. (v0.1.261 cast audit). */
internal val SQL_CAST_FUNCTIONS = setOf(
    "CONVERT", "TRY_CAST", "TRY_CONVERT"
)

/** Kotlin assert itself beside check and require, the kotlin.test family, MockK and Turbine awaitItem. (v0.1.263 test audit). */
internal val KOTLIN_TEST_WORDS = KOTLIN_CAST_WORDS + setOf(
    "assert", "assertEquals", "assertNotEquals", "assertTrue",
    "assertFalse", "assertNull", "assertNotNull", "assertFails",
    "assertFailsWith", "assertContentEquals", "assertIs", "assertIsNot",
    "assertSame", "assertNotSame", "fail", "Assertions", "mockk", "every",
    "verify", "coEvery", "coVerify", "runTest", "awaitItem",
    "cancelAndIgnoreRemainingEvents"
)

/** JUnit Assertions family, Mockito mock and verify beside when, AssertJ assertThat. (v0.1.263 test audit). */
internal val JAVA_TEST_WORDS = JAVA_CAST_WORDS + setOf(
    "Assertions", "assertEquals", "assertNotEquals", "assertTrue",
    "assertFalse", "assertNull", "assertNotNull", "assertSame",
    "assertNotSame", "assertArrayEquals", "assertIterableEquals",
    "assertLinesMatch", "assertThrows", "assertDoesNotThrow", "assertAll",
    "assertTimeout", "assertTimeoutPreemptively", "fail", "mock", "verify",
    "spy", "doReturn", "doThrow", "doNothing", "thenReturn", "thenThrow",
    "assertThat", "assertThatThrownBy", "assertThatCode"
)

/** C assert macro beside static_assert. (v0.1.263 test audit). */
internal val C_TEST_WORDS = C_CAST_WORDS + setOf(
    "assert"
)

/** C++ assert, gtest and gmock macros, Catch2 and doctest macros. (v0.1.263 test audit). */
internal val CPLUSPLUS_TEST_WORDS = CPLUSPLUS_CAST_WORDS + setOf(
    "assert", "TEST", "TEST_F", "TEST_P", "TYPED_TEST", "EXPECT_EQ",
    "EXPECT_NE", "EXPECT_LT", "EXPECT_LE", "EXPECT_GT", "EXPECT_GE",
    "EXPECT_TRUE", "EXPECT_FALSE", "EXPECT_FLOAT_EQ", "EXPECT_DOUBLE_EQ",
    "EXPECT_NEAR", "EXPECT_THROW", "EXPECT_NO_THROW", "EXPECT_ANY_THROW",
    "EXPECT_CALL", "ASSERT_EQ", "ASSERT_NE", "ASSERT_LT", "ASSERT_LE",
    "ASSERT_GT", "ASSERT_GE", "ASSERT_TRUE", "ASSERT_FALSE",
    "ASSERT_FLOAT_EQ", "ASSERT_DOUBLE_EQ", "ASSERT_NEAR", "ASSERT_THROW",
    "ASSERT_NO_THROW", "ASSERT_ANY_THROW", "FAIL", "SUCCEED", "TEST_CASE",
    "SECTION", "REQUIRE", "CHECK", "REQUIRE_FALSE", "CHECK_FALSE",
    "REQUIRE_THROWS", "CHECK_THROWS", "REQUIRE_NOTHROW", "CHECK_NOTHROW",
    "REQUIRE_EQ", "CHECK_EQ", "REQUIRE_NE", "CHECK_NE", "CHECK_MESSAGE",
    "REQUIRE_MESSAGE", "ON_CALL"
)

/** NSAssert family and the XCTest assertion family beside NSString. (v0.1.263 test audit). */
internal val OBJECTIVE_C_TEST_WORDS = OBJECTIVE_C_CAST_WORDS + setOf(
    "NSAssert", "NSCAssert", "NSParameterAssert", "NSCParameterAssert",
    "XCTAssert", "XCTAssertEqual", "XCTAssertEqualObjects",
    "XCTAssertNotEqual", "XCTAssertNotEqualObjects", "XCTAssertTrue",
    "XCTAssertFalse", "XCTAssertNil", "XCTAssertNotNil", "XCTAssertThrows",
    "XCTAssertThrowsSpecific", "XCTAssertNoThrow", "XCTFail", "XCTestCase"
)

/** testing.T methods and the testify assert and require heads; Example and Benchmark are name prefixes and stay plain. (v0.1.263 test audit). */
internal val GO_TEST_WORDS = GO_CAST_WORDS + setOf(
    "Error", "Errorf", "Fatal", "Fatalf", "Fail", "FailNow", "Failed",
    "Skip", "Skipf", "SkipNow", "Log", "Logf", "Run", "Helper", "Parallel",
    "Cleanup", "Setenv", "TempDir", "assert", "require", "Equal",
    "NotEqual", "NoError"
)

/** pytest raises and fixture family and the unittest assertion family beside assert; module names stay plain. (v0.1.263 test audit). */
internal val PYTHON_TEST_WORDS = PYTHON_CAST_WORDS + setOf(
    "raises", "approx", "fixture", "mark", "parametrize", "assertEqual",
    "assertNotEqual", "assertTrue", "assertFalse", "assertIs",
    "assertIsNot", "assertIsNone", "assertIsNotNone", "assertIn",
    "assertNotIn", "assertIsInstance", "assertNotIsInstance",
    "assertAlmostEqual", "assertNotAlmostEqual", "assertGreater",
    "assertGreaterEqual", "assertLess", "assertLessEqual", "assertRaises",
    "assertRaisesRegex", "assertWarns", "assertLogs", "assertRegex",
    "assertNotRegex", "assertCountEqual", "assertListEqual",
    "assertDictEqual", "assertSetEqual", "assertTupleEqual", "fail",
    "subTest", "setUp", "tearDown", "setUpClass", "tearDownClass",
    "TestCase", "MagicMock", "Mock", "patch"
)

/** console, the Jest and Vitest DSL and matchers, Node assert and Chai should; TypeScript inherits. (v0.1.263 test audit). */
internal val JAVASCRIPT_TEST_WORDS = JAVASCRIPT_CAST_WORDS + setOf(
    "console", "describe", "it", "test", "expect", "beforeEach",
    "afterEach", "beforeAll", "afterAll", "jest", "vi", "mock", "spyOn",
    "should", "assert", "strictEqual", "deepStrictEqual", "notStrictEqual",
    "toBe", "toEqual", "toStrictEqual", "toBeNull", "toBeUndefined",
    "toBeDefined", "toBeTruthy", "toBeFalsy", "toContain", "toThrow",
    "toHaveBeenCalled", "toHaveBeenCalledWith", "toMatch", "toHaveLength"
)

/** Debug and Trace Assert, xUnit Fact and Theory, NUnit and MSTest attributes and assertion families; the attribute brackets stay plain. (v0.1.263 test audit). */
internal val CSHARP_TEST_WORDS = CSHARP_CAST_WORDS + setOf(
    "Debug", "Trace", "Assert", "Fact", "Theory", "InlineData",
    "MemberData", "ClassData", "Equal", "NotEqual", "True", "False",
    "Null", "NotNull", "Same", "NotSame", "Throws", "ThrowsAsync",
    "Contains", "DoesNotContain", "Empty", "NotEmpty", "InRange", "IsType",
    "That", "Test", "TestCase", "TestFixture", "SetUp", "TearDown",
    "OneTimeSetUp", "OneTimeTearDown", "TestClass", "TestMethod",
    "TestInitialize", "TestCleanup", "ClassInitialize", "ClassCleanup",
    "AreEqual", "AreNotEqual", "IsTrue", "IsFalse", "IsNull", "IsNotNull",
    "AreSame", "Fail", "Inconclusive"
)

/** XCTest assertion family beside assert and precondition; the @Test and #expect forms already dye whole. (v0.1.263 test audit). */
internal val SWIFT_TEST_WORDS = SWIFT_CAST_WORDS + setOf(
    "XCTAssert", "XCTAssertEqual", "XCTAssertNotEqual", "XCTAssertTrue",
    "XCTAssertFalse", "XCTAssertNil", "XCTAssertNotNil",
    "XCTAssertThrowsError", "XCTAssertNoThrow", "XCTFail", "XCTestCase",
    "XCTUnwrap"
)

/** PHP assert, the PHPUnit assertion family and Pest expect and test; stored lower case, matching is case-insensitive. (v0.1.263 test audit). */
internal val PHP_TEST_WORDS = PHP_CAST_WORDS + setOf(
    "assert", "assertequals", "assertnotequals", "asserttrue",
    "assertfalse", "assertnull", "assertnotnull", "assertcount",
    "assertsame", "assertnotsame", "assertcontains",
    "assertstringcontainsstring", "expectexception", "expect", "test",
    "testcase", "setup", "teardown"
)

/** Minitest assertion and refute families and the RSpec DSL beside raise. (v0.1.263 test audit). */
internal val RUBY_TEST_WORDS = RUBY_CAST_WORDS + setOf(
    "assert", "assert_equal", "assert_not_equal", "assert_nil",
    "assert_not_nil", "assert_raises", "assert_includes", "assert_match",
    "assert_empty", "assert_kind_of", "assert_instance_of",
    "assert_respond_to", "assert_same", "assert_operator",
    "assert_predicate", "assert_output", "assert_throws",
    "assert_in_delta", "assert_in_epsilon", "refute", "refute_equal",
    "refute_nil", "refute_includes", "refute_match", "refute_empty",
    "describe", "it", "expect", "let", "before", "after", "context",
    "subject", "setup", "teardown"
)

/** busted DSL and the luassert spy, stub and mock beside assert and pcall. (v0.1.263 test audit). */
internal val LUA_TEST_WORDS = LUA_CAST_WORDS + setOf(
    "describe", "it", "before_each", "after_each", "setup", "teardown",
    "spy", "stub", "mock", "pending"
)

/** package:test DSL and matchers beside assert. (v0.1.263 test audit). */
internal val DART_TEST_WORDS = DART_CAST_WORDS + setOf(
    "test", "group", "expect", "expectLater", "setUp", "tearDown",
    "setUpAll", "tearDownAll", "equals", "isNull", "isNotNull", "isTrue",
    "isFalse", "throwsA", "throwsException", "completion", "contains",
    "isA", "isEmpty", "isNotEmpty", "hasLength"
)

/** ScalaTest suites, DSL and shouldBe beside assert and require. (v0.1.263 test audit). */
internal val SCALA_TEST_WORDS = SCALA_CAST_WORDS + setOf(
    "assertThrows", "assertDoesNotThrow", "intercept", "assertResult",
    "FunSuite", "AnyFunSuite", "AnyFlatSpec", "AnyWordSpec", "AnyFreeSpec",
    "AnyFunSpec", "describe", "it", "test", "shouldBe", "shouldEqual",
    "shouldThrow", "before", "after", "BeforeAndAfter", "Matchers",
    "Assertions"
)

/** Spock Specification, block labels and Mock, Stub and Spy beside assert. (v0.1.263 test audit). */
internal val GROOVY_TEST_WORDS = GROOVY_CAST_WORDS + setOf(
    "Specification", "given", "when", "then", "expect", "cleanup", "where",
    "setup", "Mock", "Stub", "Spy"
)

/** Hspec DSL, QuickCheck property and forAll, and Control.Exception assert beside read and show. (v0.1.263 test audit). */
internal val HASKELL_TEST_WORDS = HASKELL_CAST_WORDS + setOf(
    "describe", "it", "shouldBe", "shouldReturn", "shouldThrow",
    "shouldSatisfy", "shouldNotBe", "property", "forAll", "quickCheck",
    "verboseCheck", "assert", "hspec", "expectFailure", "before", "after",
    "around"
)

/** ExUnit assert and refute family and DSL beside make_ref; module heads dye like Map and Enum. (v0.1.263 test audit). */
internal val ELIXIR_TEST_WORDS = ELIXIR_CAST_WORDS + setOf(
    "ExUnit", "assert", "refute", "assert_raise", "assert_receive",
    "assert_received", "refute_receive", "refute_received",
    "assert_in_delta", "describe", "test", "setup", "setup_all", "doctest",
    "on_exit"
)

/** SQL ASSERT beside RAISE and CHECK, dyed like the functions. (v0.1.263 test audit). */
internal val SQL_TEST_FUNCTIONS = SQL_CAST_FUNCTIONS + setOf(
    "ASSERT"
)

/** java.time family, kotlin.time unit extensions, currentTimeMillis and nanoTime, old Date and Calendar; now and today stay plain. (v0.1.264 time audit). */
internal val KOTLIN_TIME_WORDS = KOTLIN_TEST_WORDS + setOf(
    "LocalDate", "LocalDateTime", "LocalTime", "Instant", "ZonedDateTime",
    "OffsetDateTime", "OffsetTime", "Duration", "Period", "ZoneId",
    "ZoneOffset", "DateTimeFormatter", "ChronoUnit", "Clock", "Year",
    "YearMonth", "MonthDay", "DayOfWeek", "Month", "seconds", "minutes",
    "hours", "days", "milliseconds", "microseconds", "nanoseconds",
    "currentTimeMillis", "nanoTime", "Date", "Calendar"
)

/** java.time family, currentTimeMillis and nanoTime, old Date and Calendar; System stays plain. (v0.1.264 time audit). */
internal val JAVA_TIME_WORDS = JAVA_TEST_WORDS + setOf(
    "LocalDate", "LocalDateTime", "LocalTime", "Instant", "ZonedDateTime",
    "OffsetDateTime", "OffsetTime", "Duration", "Period", "ZoneId",
    "ZoneOffset", "DateTimeFormatter", "ChronoUnit", "Clock", "Year",
    "YearMonth", "MonthDay", "DayOfWeek", "Month", "Temporal",
    "currentTimeMillis", "nanoTime", "Date", "Calendar"
)

/** Temporal, Intl date formats and performance beside Date and console; TypeScript inherits. (v0.1.264 time audit). */
internal val JAVASCRIPT_TIME_WORDS = JAVASCRIPT_TEST_WORDS + setOf(
    "Temporal", "Intl", "DateTimeFormat", "RelativeTimeFormat",
    "PlainDate", "PlainTime", "PlainDateTime", "ZonedDateTime",
    "performance"
)

/** datetime class names, monotonic and perf_counter, strftime and strptime; now, today and sleep stay plain. (v0.1.264 time audit). */
internal val PYTHON_TIME_WORDS = PYTHON_TEST_WORDS + setOf(
    "datetime", "date", "time", "timedelta", "timezone", "tzinfo",
    "monotonic", "perf_counter", "process_time", "strftime", "strptime"
)

/** std::time types, chrono naive and zoned types, time crate offset types, UNIX_EPOCH; module names stay plain. (v0.1.264 time audit). */
internal val RUST_TIME_WORDS = RUST_CAST_WORDS + setOf(
    "Duration", "Instant", "SystemTime", "NaiveDate", "NaiveTime",
    "NaiveDateTime", "DateTime", "Utc", "Local", "TimeDelta",
    "FixedOffset", "OffsetDateTime", "PrimitiveDateTime", "UNIX_EPOCH"
)

/** time types, Now and Parse, unit constants, Timer and Ticker; the time package name stays plain. (v0.1.264 time audit). */
internal val GO_TIME_WORDS = GO_TEST_WORDS + setOf(
    "Time", "Duration", "Now", "Parse", "Unix", "Since", "Until", "Sleep",
    "Nanosecond", "Microsecond", "Millisecond", "Second", "Minute", "Hour",
    "Date", "UTC", "Local", "Month", "Weekday", "Timer", "Ticker",
    "NewTimer", "NewTicker", "After", "Tick"
)

/** time_t and clock_t family, strftime and clock_gettime beside NULL; the 1s literal form is C++ only and stays plain there. (v0.1.264 time audit). */
internal val C_TIME_WORDS = C_TEST_WORDS + setOf(
    "time_t", "clock_t", "timespec", "timeval", "tm", "time", "clock",
    "strftime", "strptime", "difftime", "mktime", "localtime", "gmtime",
    "ctime", "asctime", "clock_gettime", "gettimeofday", "nanosleep",
    "usleep", "sleep", "CLOCK_REALTIME", "CLOCK_MONOTONIC",
    "CLOCKS_PER_SEC"
)

/** chrono clocks, duration and time_point, unit types, sleep_for and sleep_until; std stays plain and 1s suffixes stay plain. (v0.1.264 time audit). */
internal val CPLUSPLUS_TIME_WORDS = CPLUSPLUS_TEST_WORDS + setOf(
    "chrono", "steady_clock", "system_clock", "high_resolution_clock",
    "duration", "time_point", "seconds", "minutes", "hours",
    "milliseconds", "microseconds", "nanoseconds", "days", "weeks",
    "months", "years", "sleep_for", "sleep_until", "time_t", "clock_t",
    "timespec", "strftime", "difftime", "mktime", "localtime", "gmtime"
)

/** NSDateFormatter, NSCalendar, NSTimeInterval and NSTimeZone beside NSDate. (v0.1.264 time audit). */
internal val OBJECTIVE_C_TIME_WORDS = OBJECTIVE_C_TEST_WORDS + setOf(
    "NSDateFormatter", "NSCalendar", "NSTimeInterval", "NSTimeZone",
    "NSDateComponents"
)

/** DateFormatter, Calendar, TimeInterval, DispatchTime and TimeZone beside Date. (v0.1.264 time audit). */
internal val SWIFT_TIME_WORDS = SWIFT_TEST_WORDS + setOf(
    "DateFormatter", "Calendar", "TimeInterval", "DispatchTime",
    "DateComponents", "TimeZone"
)

/** DateTimeOffset, TimeSpan, DateOnly and TimeOnly, Stopwatch and TimeProvider beside DateTime. (v0.1.264 time audit). */
internal val CSHARP_TIME_WORDS = CSHARP_TEST_WORDS + setOf(
    "DateTimeOffset", "TimeSpan", "DateOnly", "TimeOnly", "Stopwatch",
    "TimeZoneInfo", "TimeProvider", "Now", "UtcNow"
)

/** DateTime family and microtime beside time and date; stored lower case, matching is case-insensitive. (v0.1.264 time audit). */
internal val PHP_TIME_WORDS = PHP_TEST_WORDS + setOf(
    "datetime", "dateinterval", "datetimeimmutable", "datetimezone",
    "datetimeinterface", "microtime", "gmdate", "date_create",
    "date_format", "checkdate", "getdate"
)

/** Time, Date and DateTime, ActiveSupport unit words; now and today stay plain. (v0.1.264 time audit). */
internal val RUBY_TIME_WORDS = RUBY_TEST_WORDS + setOf(
    "Time", "Date", "DateTime", "second", "seconds", "minute", "minutes",
    "hour", "hours", "day", "days", "week", "weeks", "month", "months",
    "year", "years"
)

/** os time, date, clock and difftime methods beside the os head. (v0.1.264 time audit). */
internal val LUA_TIME_WORDS = LUA_TEST_WORDS + setOf(
    "time", "date", "clock", "difftime"
)

/** Stopwatch and Timer beside DateTime and Duration. (v0.1.264 time audit). */
internal val DART_TIME_WORDS = DART_TEST_WORDS + setOf(
    "Stopwatch", "Timer"
)

/** java.time family, FiniteDuration and Deadline, duration unit words and TimeUnit constants. (v0.1.264 time audit). */
internal val SCALA_TIME_WORDS = SCALA_TEST_WORDS + setOf(
    "LocalDate", "LocalDateTime", "LocalTime", "Instant", "ZonedDateTime",
    "OffsetDateTime", "OffsetTime", "Duration", "Period", "ZoneId",
    "ZoneOffset", "DateTimeFormatter", "ChronoUnit", "Clock", "Year",
    "YearMonth", "MonthDay", "DayOfWeek", "Month", "FiniteDuration",
    "Deadline", "seconds", "minutes", "hours", "days", "millis", "micros",
    "nanos", "SECONDS", "MINUTES", "HOURS", "DAYS", "MILLISECONDS"
)

/** Calendar, TimeCategory, unit words and java.time heads beside Date. (v0.1.264 time audit). */
internal val GROOVY_TIME_WORDS = GROOVY_TEST_WORDS + setOf(
    "Calendar", "TimeCategory", "LocalDate", "LocalDateTime", "Instant",
    "Duration", "second", "seconds", "minute", "minutes", "hour", "hours",
    "day", "days", "week", "weeks", "month", "months", "year", "years"
)

/** Data.Time types and getCurrentTime family beside read and show; module names stay plain. (v0.1.264 time audit). */
internal val HASKELL_TIME_WORDS = HASKELL_TEST_WORDS + setOf(
    "UTCTime", "Day", "TimeOfDay", "LocalTime", "ZonedTime",
    "NominalDiffTime", "DiffTime", "TimeZone", "TimeLocale",
    "getCurrentTime", "getZonedTime", "parseTimeM", "formatTime",
    "addUTCTime", "diffUTCTime", "defaultTimeLocale", "utcToLocalTime",
    "localTimeToUTC"
)

/** Date, Time, DateTime and NaiveDateTime module heads and utc_today beside ExUnit; the sigil forms already dye whole. (v0.1.264 time audit). */
internal val ELIXIR_TIME_WORDS = ELIXIR_TEST_WORDS + setOf(
    "Date", "Time", "DateTime", "NaiveDateTime", "Calendar", "Duration",
    "utc_today", "utc_now"
)

/** SQL date functions and AT TIME ZONE beside NOW and CURDATE, dyed like the functions. (v0.1.264 time audit). */
internal val SQL_TIME_FUNCTIONS = SQL_TEST_FUNCTIONS + setOf(
    "EXTRACT", "DATE_TRUNC", "DATEADD", "DATEDIFF", "DATE_ADD", "DATE_SUB",
    "TO_DATE", "TO_TIMESTAMP", "STR_TO_DATE", "UNIX_TIMESTAMP",
    "FROM_UNIXTIME", "SYSDATE", "GETDATE", "DATEPART", "DATENAME",
    "LOCALTIMESTAMP", "LOCALTIME", "CLOCK_TIMESTAMP",
    "STATEMENT_TIMESTAMP", "MAKE_DATE", "MAKE_TIME", "MAKE_TIMESTAMP",
    "DATE_FORMAT", "TIME_FORMAT", "ADDDATE", "SUBDATE", "ADDTIME",
    "SUBTIME", "TIMEDIFF", "TIMESTAMPADD", "TIMESTAMPDIFF",
    "UTC_TIMESTAMP", "UTC_DATE", "UTC_TIME", "AT", "ZONE"
)

/** File, Path and Files, reader and writer types, readText and bufferedReader family, use; print and println already dye. (v0.1.266 file and IO audit). */
internal val KOTLIN_IO_WORDS = KOTLIN_TIME_WORDS + setOf(
    "File", "Path", "Paths", "Files", "BufferedReader", "BufferedWriter",
    "InputStream", "OutputStream", "FileInputStream", "FileOutputStream",
    "InputStreamReader", "OutputStreamWriter", "PrintWriter", "PrintStream",
    "Reader", "Writer", "readText", "writeText", "readLines", "readBytes",
    "writeBytes", "appendText", "bufferedReader", "bufferedWriter",
    "inputStream", "outputStream", "use", "readLine", "readString",
    "writeString"
)

/** File, Path and Files, reader and writer types, Scanner, println and readString family; System stays plain. (v0.1.266 file and IO audit). */
internal val JAVA_IO_WORDS = JAVA_TIME_WORDS + setOf(
    "File", "Path", "Paths", "Files", "BufferedReader", "BufferedWriter",
    "InputStream", "OutputStream", "FileReader", "FileWriter",
    "FileInputStream", "FileOutputStream", "InputStreamReader",
    "OutputStreamWriter", "PrintWriter", "PrintStream", "Reader", "Writer",
    "Scanner", "RandomAccessFile", "ByteArrayInputStream",
    "ByteArrayOutputStream", "println", "print", "printf", "readLine",
    "readString", "writeString", "readAllBytes", "newBufferedReader",
    "newBufferedWriter"
)

/** fs and process heads, stream constructors and the sync file family beside console; log and error method names stay plain, TypeScript inherits. (v0.1.266 file and IO audit). */
internal val JAVASCRIPT_IO_WORDS = JAVASCRIPT_TIME_WORDS + setOf(
    "fs", "process", "stdin", "stdout", "stderr", "readFile", "writeFile",
    "readFileSync", "writeFileSync", "appendFile", "appendFileSync",
    "createReadStream", "createWriteStream", "existsSync", "mkdirSync",
    "readdirSync", "statSync", "unlinkSync"
)

/** Path and its read_text family, stdin and stdout beside open and print; sys and pathlib module names stay plain. (v0.1.266 file and IO audit). */
internal val PYTHON_IO_WORDS = PYTHON_TIME_WORDS + setOf(
    "Path", "stdin", "stdout", "stderr", "read_text", "write_text",
    "read_bytes", "write_bytes", "readline", "readlines"
)

/** File and BufReader family, Read and Write traits, read_to_string and stdin beside the print macros; module names stay plain. (v0.1.266 file and IO audit). */
internal val RUST_IO_WORDS = RUST_TIME_WORDS + setOf(
    "File", "BufReader", "BufWriter", "BufRead", "Read", "Write",
    "read_to_string", "read_to_end", "read_line", "write_all",
    "stdin", "stdout", "stderr"
)

/** Open and ReadFile, Reader and Writer types, Println family and Stdin beside the time words; package names stay plain. (v0.1.266 file and IO audit). */
internal val GO_IO_WORDS = GO_TIME_WORDS + setOf(
    "Open", "Create", "ReadFile", "WriteFile", "ReadDir", "Reader",
    "Writer", "ReadWriter", "Closer", "Scanner", "NewReader", "NewWriter",
    "NewScanner", "Println", "Printf", "Print", "Fprintln", "Fprintf",
    "Sprintf", "Stdin", "Stdout", "Stderr", "Copy", "ReadAll", "Stat",
    "Mkdir"
)

/** stdin, stdout and stderr, freopen and the fputs family beside fopen and printf. (v0.1.266 file and IO audit). */
internal val C_IO_WORDS = C_TIME_WORDS + setOf(
    "stdin", "stdout", "stderr", "freopen", "fputs", "fputc", "fgetc",
    "fflush", "feof", "ferror", "ungetc"
)

/** fstream and stringstream family, istream and ostream, filesystem and getline beside cout and cin; std stays plain. (v0.1.266 file and IO audit). */
internal val CPLUSPLUS_IO_WORDS = CPLUSPLUS_TIME_WORDS + setOf(
    "ifstream", "ofstream", "fstream", "stringstream", "istringstream",
    "ostringstream", "istream", "ostream", "iostream", "ios", "filesystem",
    "getline", "wcout", "wcin", "wcerr", "streambuf"
)

/** NSFileManager and NSFileHandle, stream types and writeToFile family beside NSData and NSLog. (v0.1.266 file and IO audit). */
internal val OBJECTIVE_C_IO_WORDS = OBJECTIVE_C_TIME_WORDS + setOf(
    "NSFileManager", "NSFileHandle", "NSInputStream", "NSOutputStream",
    "writeToFile", "dataWithContentsOfFile", "stringWithContentsOfFile",
    "contentsOfDirectoryAtPath", "fileHandleForReadingAtPath",
    "fileHandleForWritingAtPath"
)

/** FileManager and FileHandle, contentsOf and the standard streams beside Data and print. (v0.1.266 file and IO audit). */
internal val SWIFT_IO_WORDS = SWIFT_TIME_WORDS + setOf(
    "FileManager", "FileHandle", "contentsOf", "contentsOfDirectory",
    "standardInput", "standardOutput", "standardError"
)

/** File, Directory and Path, stream reader and writer types, Console and ReadAllText family beside using. (v0.1.266 file and IO audit). */
internal val CSHARP_IO_WORDS = CSHARP_TIME_WORDS + setOf(
    "File", "Directory", "Path", "StreamReader", "StreamWriter",
    "FileStream", "MemoryStream", "BinaryReader", "BinaryWriter",
    "DirectoryInfo", "FileInfo", "Console", "ReadAllText", "WriteAllText",
    "ReadAllLines", "WriteAllLines", "ReadLine", "WriteLine",
    "CreateDirectory"
)

/** mkdir, unlink and scandir, stdin and stdout beside fopen and echo; stored lower case, matching is case-insensitive. (v0.1.266 file and IO audit). */
internal val PHP_IO_WORDS = PHP_TIME_WORDS + setOf(
    "mkdir", "unlink", "scandir", "rmdir", "stdin", "stdout", "stderr"
)

/** File, Dir and IO module heads, STDIN family and each_line beside puts and gets. (v0.1.266 file and IO audit). */
internal val RUBY_IO_WORDS = RUBY_TIME_WORDS + setOf(
    "File", "Dir", "IO", "STDIN", "STDOUT", "STDERR", "each_line",
    "readline"
)

/** io open, read, write and close methods and the standard streams beside the io head and print. (v0.1.266 file and IO audit). */
internal val LUA_IO_WORDS = LUA_TIME_WORDS + setOf(
    "open", "read", "write", "close", "lines", "flush",
    "stdin", "stdout", "stderr"
)

/** File and Directory, stdin and stdout, readAsString family beside print. (v0.1.266 file and IO audit). */
internal val DART_IO_WORDS = DART_TIME_WORDS + setOf(
    "File", "Directory", "stdin", "stdout", "stderr", "readAsString",
    "writeAsString", "readAsBytes", "writeAsBytes", "readLineSync"
)

/** Source and fromFile, PrintWriter, File and StdIn beside println. (v0.1.266 file and IO audit). */
internal val SCALA_IO_WORDS = SCALA_TIME_WORDS + setOf(
    "Source", "BufferedSource", "fromFile", "PrintWriter", "File",
    "StdIn", "getLines"
)

/** File, eachLine and withReader family beside println and print. (v0.1.266 file and IO audit). */
internal val GROOVY_IO_WORDS = GROOVY_TIME_WORDS + setOf(
    "File", "eachLine", "withReader", "withWriter", "readLines"
)

/** readFile and writeFile, openFile and hPutStrLn family, Handle and IOMode beside putStrLn; module names stay plain. (v0.1.266 file and IO audit). */
internal val HASKELL_IO_WORDS = HASKELL_TIME_WORDS + setOf(
    "readFile", "writeFile", "appendFile", "openFile", "hClose",
    "hGetContents", "hPutStrLn", "hPutStr", "stdin", "stdout", "stderr",
    "Handle", "IOMode", "ReadMode", "WriteMode", "AppendMode", "withFile"
)

/** File and IO module heads, puts, gets and binwrite beside inspect; read and write stay plain. (v0.1.266 file and IO audit). */
internal val ELIXIR_IO_WORDS = ELIXIR_TIME_WORDS + setOf(
    "File", "IO", "puts", "gets", "binwrite"
)

/** OkHttp and Retrofit heads, URL and URI, socket types and the java.net.http family beside File; annotations already dye. (v0.1.267 network and HTTP audit). */
internal val KOTLIN_NET_WORDS = KOTLIN_IO_WORDS + setOf(
    "OkHttpClient", "Request", "Response", "HttpURLConnection",
    "URLConnection", "URL", "URI", "Socket", "ServerSocket",
    "DatagramSocket", "InetAddress", "HttpClient", "HttpRequest",
    "HttpResponse", "Retrofit", "openConnection"
)

/** OkHttp and Retrofit heads, URL and URI, socket types and the java.net.http family beside File; annotations already dye. (v0.1.267 network and HTTP audit). */
internal val JAVA_NET_WORDS = JAVA_IO_WORDS + setOf(
    "OkHttpClient", "Request", "Response", "HttpURLConnection",
    "URLConnection", "URL", "URI", "Socket", "ServerSocket",
    "DatagramSocket", "InetAddress", "HttpClient", "HttpRequest",
    "HttpResponse", "Retrofit", "openConnection"
)

/** fetch, XMLHttpRequest and WebSocket, URL and Headers family, axios and navigator beside console; TypeScript inherits. (v0.1.267 network and HTTP audit). */
internal val JAVASCRIPT_NET_WORDS = JAVASCRIPT_IO_WORDS + setOf(
    "fetch", "XMLHttpRequest", "WebSocket", "EventSource", "URL",
    "URLSearchParams", "Headers", "Request", "Response", "axios",
    "navigator", "sendBeacon"
)

/** requests, urllib and urlopen, socket, httpx and aiohttp heads beside open and print; get and post stay plain. (v0.1.267 network and HTTP audit). */
internal val PYTHON_NET_WORDS = PYTHON_IO_WORDS + setOf(
    "requests", "urllib", "urlopen", "socket", "httpx", "aiohttp",
    "urlparse", "HTTPConnection", "HTTPSConnection", "HTTPServer",
    "ClientSession"
)

/** TcpStream and TcpListener, UdpSocket, SocketAddr and reqwest beside File; module names stay plain. (v0.1.267 network and HTTP audit). */
internal val RUST_NET_WORDS = RUST_IO_WORDS + setOf(
    "TcpStream", "TcpListener", "UdpSocket", "SocketAddr", "IpAddr",
    "reqwest"
)

/** http Get and ListenAndServe, Handler and ResponseWriter, net Dial and Listen beside ReadFile; package names stay plain. (v0.1.267 network and HTTP audit). */
internal val GO_NET_WORDS = GO_IO_WORDS + setOf(
    "Get", "Post", "Head", "ListenAndServe", "HandleFunc", "Handle",
    "NewRequest", "NewServeMux", "ServeMux", "Handler", "HandlerFunc",
    "Request", "Response", "ResponseWriter", "WriteHeader", "Dial",
    "Listen", "StatusOK", "StatusCreated", "StatusBadRequest",
    "StatusNotFound", "StatusInternalServerError"
)

/** socket, connect and bind family, getaddrinfo and htons, CURL and curl_easy family beside fopen. (v0.1.267 network and HTTP audit). */
internal val C_NET_WORDS = C_IO_WORDS + setOf(
    "socket", "connect", "bind", "listen", "accept", "send", "recv",
    "sendto", "recvfrom", "setsockopt", "getsockname", "shutdown",
    "getaddrinfo", "gethostbyname", "htons", "ntohs", "htonl", "ntohl",
    "inet_addr", "inet_ntoa", "inet_pton", "inet_ntop", "sockaddr",
    "sockaddr_in", "sockaddr_in6", "addrinfo", "CURL", "curl_easy_init",
    "curl_easy_setopt", "curl_easy_perform", "curl_easy_cleanup",
    "curl_easy_getinfo", "curl_global_init", "curl_global_cleanup",
    "CURLOPT_URL"
)

/** socket and curl_easy family, asio io_context and acceptor beside ifstream; std stays plain. (v0.1.267 network and HTTP audit). */
internal val CPLUSPLUS_NET_WORDS = CPLUSPLUS_IO_WORDS + setOf(
    "socket", "connect", "bind", "listen", "accept", "send", "recv",
    "sendto", "recvfrom", "setsockopt", "getsockname", "shutdown",
    "getaddrinfo", "gethostbyname", "htons", "ntohs", "htonl", "ntohl",
    "inet_addr", "inet_ntoa", "inet_pton", "inet_ntop", "sockaddr",
    "sockaddr_in", "sockaddr_in6", "addrinfo", "CURL", "curl_easy_init",
    "curl_easy_setopt", "curl_easy_perform", "curl_easy_cleanup",
    "curl_easy_getinfo", "curl_global_init", "curl_global_cleanup",
    "CURLOPT_URL", "io_context", "acceptor"
)

/** NSURLSession and NSURLRequest family, dataTaskWithRequest beside NSData and NSURL. (v0.1.267 network and HTTP audit). */
internal val OBJECTIVE_C_NET_WORDS = OBJECTIVE_C_IO_WORDS + setOf(
    "NSURLSession", "NSURLRequest", "NSMutableURLRequest",
    "NSURLSessionDataTask", "NSURLSessionUploadTask",
    "NSURLSessionDownloadTask", "NSURLSessionConfiguration",
    "NSURLResponse", "NSHTTPURLResponse", "dataTaskWithRequest",
    "dataTaskWithURL", "sharedSession", "requestWithURL", "URLWithString"
)

/** URLSession and URLRequest, dataTask, NWConnection and NWListener beside Data and print. (v0.1.267 network and HTTP audit). */
internal val SWIFT_NET_WORDS = SWIFT_IO_WORDS + setOf(
    "URLSession", "URLRequest", "URLResponse", "HTTPURLResponse",
    "URLSessionConfiguration", "dataTask", "NWConnection", "NWListener",
    "NWEndpoint"
)

/** HttpClient and HttpRequestMessage family, TcpClient, ClientWebSocket and Uri beside File and Console. (v0.1.267 network and HTTP audit). */
internal val CSHARP_NET_WORDS = CSHARP_IO_WORDS + setOf(
    "HttpClient", "HttpRequestMessage", "HttpResponseMessage",
    "HttpListener", "TcpClient", "TcpListener", "UdpClient",
    "ClientWebSocket", "WebSocket", "Uri", "IPAddress", "Socket",
    "GetAsync", "PostAsync", "SendAsync"
)

/** curl_init and curl_exec family, fsockopen and header beside file_get_contents; stored lower case, matching is case-insensitive. (v0.1.267 network and HTTP audit). */
internal val PHP_NET_WORDS = PHP_IO_WORDS + setOf(
    "curl_init", "curl_setopt", "curl_setopt_array", "curl_exec",
    "curl_close", "curl_getinfo", "curl_error", "fsockopen", "header",
    "http_response_code", "get_headers"
)

/** Net and HTTP, URI, TCPSocket family and Faraday beside File and puts; open and read stay plain. (v0.1.267 network and HTTP audit). */
internal val RUBY_NET_WORDS = RUBY_IO_WORDS + setOf(
    "Net", "HTTP", "URI", "TCPSocket", "TCPServer", "UDPSocket",
    "Faraday", "get_response"
)

/** socket head, tcp, udp and dns beside the io head and print; request stays plain. (v0.1.267 network and HTTP audit). */
internal val LUA_NET_WORDS = LUA_IO_WORDS + setOf(
    "socket", "tcp", "udp", "dns", "toip"
)

/** HttpClient and HttpServer, WebSocket and Socket, getUrl beside File and print; Uri and parse already dye. (v0.1.267 network and HTTP audit). */
internal val DART_NET_WORDS = DART_IO_WORDS + setOf(
    "HttpClient", "HttpServer", "WebSocket", "Socket", "getUrl",
    "postUrl"
)

/** URL and Socket family, HttpClient and fromURL beside Source and println; package segments stay plain. (v0.1.267 network and HTTP audit). */
internal val SCALA_NET_WORDS = SCALA_IO_WORDS + setOf(
    "URL", "URI", "Socket", "ServerSocket", "HttpURLConnection",
    "URLConnection", "HttpClient", "HttpRequest", "HttpResponse",
    "fromURL", "openConnection", "InetAddress"
)

/** HTTPBuilder, URL and Socket family, HttpClient beside File and println; package segments stay plain. (v0.1.267 network and HTTP audit). */
internal val GROOVY_NET_WORDS = GROOVY_IO_WORDS + setOf(
    "HTTPBuilder", "URL", "URI", "Socket", "ServerSocket",
    "HttpURLConnection", "URLConnection", "HttpClient", "HttpRequest",
    "HttpResponse", "openConnection", "InetAddress"
)

/** simpleHTTP, getRequest and httpLBS family beside readFile; module names stay plain. (v0.1.267 network and HTTP audit). */
internal val HASKELL_NET_WORDS = HASKELL_IO_WORDS + setOf(
    "simpleHTTP", "getRequest", "postRequest", "getResponseBody",
    "httpLBS", "parseRequest"
)

/** HTTPoison and Finch module heads beside File and IO; the atom forms already dye, Req stays plain. (v0.1.267 network and HTTP audit). */
internal val ELIXIR_NET_WORDS = ELIXIR_IO_WORDS + setOf(
    "HTTPoison", "Finch"
)

/** Json and encodeToString, Gson, ObjectMapper and JSONObject beside OkHttpClient; annotation heads dye bare too. (v0.1.268 serialization and JSON audit). */
internal val KOTLIN_SER_WORDS = KOTLIN_NET_WORDS + setOf(
    "Serializable", "SerialName", "Transient", "Json",
    "JsonObject", "JsonArray", "JsonElement", "JsonPrimitive",
    "encodeToString", "decodeFromString", "parseToJsonElement", "buildJsonObject",
    "buildJsonArray", "Gson", "toJson", "fromJson",
    "ObjectMapper", "writeValueAsString", "readValue", "JSONObject",
    "JSONArray", "Moshi"
)

/** ObjectMapper and writeValueAsString, Gson, JSONObject and Serializable beside HttpClient. (v0.1.268 serialization and JSON audit). */
internal val JAVA_SER_WORDS = JAVA_NET_WORDS + setOf(
    "Serializable", "serialVersionUID", "Gson", "toJson",
    "fromJson", "ObjectMapper", "writeValueAsString", "readValue",
    "readTree", "JsonNode", "JsonProperty", "JsonIgnore",
    "JsonCreator", "JsonValue", "JSONObject", "JSONArray"
)

/** JSON and stringify, structuredClone, TextEncoder and Buffer beside fetch; parse stays plain. (v0.1.268 serialization and JSON audit). */
internal val JAVASCRIPT_SER_WORDS = JAVASCRIPT_NET_WORDS + setOf(
    "JSON", "stringify", "structuredClone", "TextEncoder",
    "TextDecoder", "atob", "btoa", "Buffer"
)

/** json and dumps, pickle, yaml and base64 heads beside requests; dump and load stay plain. (v0.1.268 serialization and JSON audit). */
internal val PYTHON_SER_WORDS = PYTHON_NET_WORDS + setOf(
    "json", "dumps", "loads", "pickle",
    "yaml", "safe_load", "safe_dump", "base64",
    "b64encode", "b64decode", "dataclasses", "asdict",
    "dataclass", "marshal", "tomllib"
)

/** Marshal and Unmarshal family, Encoder and Decoder beside ListenAndServe; package names stay plain. (v0.1.268 serialization and JSON audit). */
internal val GO_SER_WORDS = GO_NET_WORDS + setOf(
    "Marshal", "Unmarshal", "MarshalIndent", "NewEncoder",
    "NewDecoder", "Encoder", "Decoder"
)

/** Serialize and Deserialize, serde and serde_json beside TcpStream; attribute forms already dye. (v0.1.268 serialization and JSON audit). */
internal val RUST_SER_WORDS = RUST_NET_WORDS + setOf(
    "Serialize", "Deserialize", "serde", "serde_json",
    "to_vec", "from_slice", "from_reader", "to_writer"
)

/** cJSON family and jansson json_loads beside socket. (v0.1.268 serialization and JSON audit). */
internal val C_SER_WORDS = C_NET_WORDS + setOf(
    "cJSON", "cJSON_Parse", "cJSON_Print", "cJSON_Delete",
    "cJSON_CreateObject", "cJSON_CreateArray", "cJSON_AddItemToObject", "json_t",
    "json_loads", "json_dumps"
)

/** nlohmann json type and rapidjson beside socket; Document and Writer stay plain. (v0.1.268 serialization and JSON audit). */
internal val CPLUSPLUS_SER_WORDS = CPLUSPLUS_NET_WORDS + setOf(
    "json", "nlohmann", "rapidjson", "cJSON",
    "cJSON_Parse", "cJSON_Print", "cJSON_Delete"
)

/** NSJSONSerialization family and keyed archiver beside NSURLSession. (v0.1.268 serialization and JSON audit). */
internal val OBJECTIVE_C_SER_WORDS = OBJECTIVE_C_NET_WORDS + setOf(
    "NSJSONSerialization", "dataWithJSONObject", "JSONObjectWithData", "isValidJSONObject",
    "NSKeyedArchiver", "NSKeyedUnarchiver"
)

/** Codable family, JSONEncoder and CodingKeys beside URLSession; encode and decode stay plain. (v0.1.268 serialization and JSON audit). */
internal val SWIFT_SER_WORDS = SWIFT_NET_WORDS + setOf(
    "Codable", "Encodable", "Decodable", "JSONEncoder",
    "JSONDecoder", "CodingKeys", "CodingKey", "PropertyListEncoder",
    "PropertyListDecoder"
)

/** JsonSerializer, JsonConvert and XmlSerializer beside HttpClient; Serialize and Deserialize stay plain. (v0.1.268 serialization and JSON audit). */
internal val CSHARP_SER_WORDS = CSHARP_NET_WORDS + setOf(
    "JsonSerializer", "JsonPropertyName", "JsonIgnore", "JsonConvert",
    "SerializeObject", "DeserializeObject", "XmlSerializer", "JsonNode",
    "JsonDocument", "JsonElement", "JsonSerializerOptions", "Serializable"
)

/** serialize and base64_encode family beside curl_init; stored lower case, matching is case-insensitive. (v0.1.268 serialization and JSON audit). */
internal val PHP_SER_WORDS = PHP_NET_WORDS + setOf(
    "serialize", "unserialize", "base64_encode", "base64_decode",
    "json_last_error", "json_last_error_msg", "json_pretty_print"
)

/** JSON, Marshal, YAML and Base64 heads beside Net; generate and dump stay plain. (v0.1.268 serialization and JSON audit). */
internal val RUBY_SER_WORDS = RUBY_NET_WORDS + setOf(
    "JSON", "Marshal", "YAML", "Base64",
    "pretty_generate", "safe_load", "encode64", "decode64",
    "strict_encode64", "strict_decode64"
)

/** cjson and dkjson heads beside socket; pack and unpack stay plain. (v0.1.268 serialization and JSON audit). */
internal val LUA_SER_WORDS = LUA_NET_WORDS + setOf(
    "cjson", "dkjson"
)

/** jsonEncode, fromJson and toJson beside HttpClient; annotation form already dyes. (v0.1.268 serialization and JSON audit). */
internal val DART_SER_WORDS = DART_NET_WORDS + setOf(
    "jsonEncode", "jsonDecode", "JsonSerializable", "JsonKey",
    "fromJson", "toJson", "utf8", "base64Encode",
    "base64Decode"
)

/** ujson, asJson and deriveEncoder beside Socket; write and read stay plain. (v0.1.268 serialization and JSON audit). */
internal val SCALA_SER_WORDS = SCALA_NET_WORDS + setOf(
    "ujson", "asJson", "noSpaces", "deriveEncoder",
    "deriveDecoder", "Json"
)

/** JsonSlurper, JsonOutput and XmlSlurper beside HTTPBuilder. (v0.1.268 serialization and JSON audit). */
internal val GROOVY_SER_WORDS = GROOVY_NET_WORDS + setOf(
    "JsonSlurper", "JsonBuilder", "JsonOutput", "XmlSlurper",
    "XmlParser", "toJson", "prettyPrint", "parseText"
)

/** aeson encode and decode, ToJSON and deriveJSON beside simpleHTTP. (v0.1.268 serialization and JSON audit). */
internal val HASKELL_SER_WORDS = HASKELL_NET_WORDS + setOf(
    "encode", "decode", "eitherDecode", "ToJSON",
    "FromJSON", "deriveJSON", "encodeFile", "decodeFileStrict"
)

/** Jason and Poison heads, term_to_binary and Base beside HTTPoison; encode bang stays plain. (v0.1.268 serialization and JSON audit). */
internal val ELIXIR_SER_WORDS = ELIXIR_NET_WORDS + setOf(
    "Jason", "Poison", "term_to_binary", "binary_to_term",
    "Base", "encode64", "decode64"
)

/** SQL JSON and XML functions beside EXTRACT; the arrow operators stay plain. (v0.1.268 serialization and JSON audit). */
internal val SQL_SER_FUNCTIONS = SQL_TIME_FUNCTIONS + setOf(
    "JSON_EXTRACT", "JSON_OBJECT", "JSON_ARRAY", "JSON_VALUE",
    "JSON_QUERY", "TO_JSON", "JSON_PARSE", "JSON_SERIALIZE",
    "XMLPARSE", "XMLSERIALIZE"
)

/** MessageDigest and Cipher, SecureRandom and Mac beside Json; getInstance stays plain. (v0.1.269 crypto and hash audit). */
internal val KOTLIN_CRYPTO_WORDS = KOTLIN_SER_WORDS + setOf(
    "MessageDigest", "Cipher", "KeyGenerator", "KeyPairGenerator",
    "SecretKeySpec", "SecureRandom", "Mac", "Signature",
    "IvParameterSpec", "GCMParameterSpec", "PBEKeySpec", "SecretKeyFactory",
    "KeyAgreement", "KeyStore", "PrivateKey", "PublicKey",
    "KeyPair", "SecretKey", "X509EncodedKeySpec", "PKCS8EncodedKeySpec"
)

/** MessageDigest and Cipher, SecureRandom and Signature beside ObjectMapper. (v0.1.269 crypto and hash audit). */
internal val JAVA_CRYPTO_WORDS = JAVA_SER_WORDS + setOf(
    "MessageDigest", "Cipher", "KeyGenerator", "KeyPairGenerator",
    "SecretKeySpec", "SecureRandom", "Mac", "Signature",
    "IvParameterSpec", "GCMParameterSpec", "PBEKeySpec", "SecretKeyFactory",
    "KeyAgreement", "KeyStore", "PrivateKey", "PublicKey",
    "KeyPair", "SecretKey", "X509EncodedKeySpec", "PKCS8EncodedKeySpec"
)

/** crypto and subtle, getRandomValues and createHash beside JSON; digest and encrypt stay plain. (v0.1.269 crypto and hash audit). */
internal val JAVASCRIPT_CRYPTO_WORDS = JAVASCRIPT_SER_WORDS + setOf(
    "crypto", "subtle", "getRandomValues", "randomUUID",
    "createHash", "createCipheriv", "createDecipheriv", "createHmac",
    "createSign", "createVerify", "randomBytes", "randomInt",
    "pbkdf2", "scrypt", "timingSafeEqual"
)

/** hashlib, hmac and secrets heads, sha256 and token_hex beside json; cryptography and Fernet stay plain. (v0.1.269 crypto and hash audit). */
internal val PYTHON_CRYPTO_WORDS = PYTHON_SER_WORDS + setOf(
    "hashlib", "hmac", "secrets", "md5",
    "sha1", "sha224", "sha256", "sha384",
    "sha512", "pbkdf2_hmac", "scrypt", "compare_digest",
    "token_hex", "token_bytes", "token_urlsafe", "randbelow",
    "randbits"
)

/** Sum256 and NewCipher, NewGCM beside Marshal; package names and Read stay plain. (v0.1.269 crypto and hash audit). */
internal val GO_CRYPTO_WORDS = GO_SER_WORDS + setOf(
    "Sum224", "Sum256", "Sum384", "Sum512",
    "NewCipher", "NewGCM", "NewCBCEncrypter", "NewCBCDecrypter",
    "NewCTR", "NewCFBEncrypter", "NewCFBDecrypter", "NewOFB"
)

/** Sha256 and Digest, thread_rng and crate heads beside Serialize; update and finalize stay plain. (v0.1.269 crypto and hash audit). */
internal val RUST_CRYPTO_WORDS = RUST_SER_WORDS + setOf(
    "Sha224", "Sha256", "Sha384", "Sha512",
    "Sha1", "Md5", "Digest", "thread_rng",
    "OsRng", "StdRng", "SmallRng", "Rng",
    "RngCore", "sha2", "sha1", "md5",
    "rand", "ring"
)

/** OpenSSL EVP family, SHA256 and RAND_bytes beside cJSON; libsodium forms stay plain. (v0.1.269 crypto and hash audit). */
internal val C_CRYPTO_WORDS = C_SER_WORDS + setOf(
    "EVP_MD_CTX", "EVP_CIPHER_CTX", "EVP_MD", "EVP_CIPHER",
    "EVP_DigestInit_ex", "EVP_DigestUpdate", "EVP_DigestFinal_ex", "EVP_EncryptInit_ex",
    "EVP_EncryptUpdate", "EVP_EncryptFinal_ex", "EVP_DecryptInit_ex", "EVP_DecryptUpdate",
    "EVP_DecryptFinal_ex", "EVP_sha1", "EVP_sha256", "EVP_sha512",
    "EVP_md5", "EVP_aes_128_cbc", "EVP_aes_256_cbc", "EVP_aes_128_gcm",
    "EVP_aes_256_gcm", "SHA1", "SHA256", "SHA512",
    "MD5", "RAND_bytes", "HMAC", "PKCS5_PBKDF2_HMAC"
)

/** OpenSSL EVP family and SHA256 beside nlohmann json. (v0.1.269 crypto and hash audit). */
internal val CPLUSPLUS_CRYPTO_WORDS = CPLUSPLUS_SER_WORDS + setOf(
    "EVP_MD_CTX", "EVP_CIPHER_CTX", "EVP_MD", "EVP_CIPHER",
    "EVP_DigestInit_ex", "EVP_DigestUpdate", "EVP_DigestFinal_ex", "EVP_EncryptInit_ex",
    "EVP_EncryptUpdate", "EVP_EncryptFinal_ex", "EVP_DecryptInit_ex", "EVP_DecryptUpdate",
    "EVP_DecryptFinal_ex", "EVP_sha1", "EVP_sha256", "EVP_sha512",
    "EVP_md5", "EVP_aes_128_cbc", "EVP_aes_256_cbc", "EVP_aes_128_gcm",
    "EVP_aes_256_gcm", "SHA1", "SHA256", "SHA512",
    "MD5", "RAND_bytes", "HMAC", "PKCS5_PBKDF2_HMAC"
)

/** CommonCrypto CC_SHA256 and CCCrypt, SecRandomCopyBytes beside NSJSONSerialization. (v0.1.269 crypto and hash audit). */
internal val OBJECTIVE_C_CRYPTO_WORDS = OBJECTIVE_C_SER_WORDS + setOf(
    "CC_SHA1", "CC_SHA256", "CC_SHA512", "CC_MD5",
    "CCCrypt", "CCHmac", "SecRandomCopyBytes", "kSecRandomDefault"
)

/** CryptoKit SHA256, HMAC, AES and SymmetricKey beside Codable; hash and seal stay plain. (v0.1.269 crypto and hash audit). */
internal val SWIFT_CRYPTO_WORDS = SWIFT_SER_WORDS + setOf(
    "SHA256", "SHA384", "SHA512", "SHA1",
    "MD5", "HMAC", "AES", "GCM",
    "SymmetricKey", "ChaChaPoly", "Curve25519", "P256",
    "P384", "P521", "SecRandomCopyBytes", "kSecRandomDefault"
)

/** SHA256, HMACSHA256, Aes and RandomNumberGenerator beside JsonSerializer; Create and GetBytes stay plain. (v0.1.269 crypto and hash audit). */
internal val CSHARP_CRYPTO_WORDS = CSHARP_SER_WORDS + setOf(
    "SHA1", "SHA256", "SHA384", "SHA512",
    "MD5", "HMACSHA1", "HMACSHA256", "HMACSHA384",
    "HMACSHA512", "HMACMD5", "Aes", "DES",
    "TripleDES", "RSA", "ECDsa", "DSA",
    "RandomNumberGenerator", "Rfc2898DeriveBytes", "HashData", "IncrementalHash"
)

/** hash and hash_hmac, openssl_encrypt and password_hash beside serialize; stored lower case, matching is case-insensitive. (v0.1.269 crypto and hash audit). */
internal val PHP_CRYPTO_WORDS = PHP_SER_WORDS + setOf(
    "hash", "md5", "sha1", "hash_hmac",
    "hash_equals", "hash_pbkdf2", "openssl_encrypt", "openssl_decrypt",
    "openssl_digest", "openssl_random_pseudo_bytes", "password_hash", "password_verify",
    "password_needs_rehash", "random_bytes", "random_int"
)

/** Digest and OpenSSL heads, SecureRandom and hexdigest beside JSON; BCrypt stays plain. (v0.1.269 crypto and hash audit). */
internal val RUBY_CRYPTO_WORDS = RUBY_SER_WORDS + setOf(
    "Digest", "SHA1", "SHA256", "SHA512",
    "MD5", "OpenSSL", "Cipher", "HMAC",
    "PKey", "SecureRandom", "hexdigest"
)

/** md5 and sha2 library heads beside cjson; sum and random stay plain. (v0.1.269 crypto and hash audit). */
internal val LUA_CRYPTO_WORDS = LUA_SER_WORDS + setOf(
    "md5", "sha2"
)

/** crypto package sha256 and md5 heads, Random beside jsonEncode; convert and secure stay plain. (v0.1.269 crypto and hash audit). */
internal val DART_CRYPTO_WORDS = DART_SER_WORDS + setOf(
    "md5", "sha1", "sha224", "sha256",
    "sha384", "sha512", "Random"
)

/** MessageDigest and Cipher, SecureRandom beside ujson. (v0.1.269 crypto and hash audit). */
internal val SCALA_CRYPTO_WORDS = SCALA_SER_WORDS + setOf(
    "MessageDigest", "Cipher", "KeyGenerator", "KeyPairGenerator",
    "SecretKeySpec", "SecureRandom", "Mac", "Signature",
    "IvParameterSpec", "GCMParameterSpec", "PBEKeySpec", "SecretKeyFactory",
    "KeyAgreement", "KeyStore", "PrivateKey", "PublicKey",
    "KeyPair", "SecretKey", "X509EncodedKeySpec", "PKCS8EncodedKeySpec"
)

/** MessageDigest and Cipher beside JsonSlurper; digest stays plain. (v0.1.269 crypto and hash audit). */
internal val GROOVY_CRYPTO_WORDS = GROOVY_SER_WORDS + setOf(
    "MessageDigest", "Cipher", "KeyGenerator", "KeyPairGenerator",
    "SecretKeySpec", "SecureRandom", "Mac", "Signature",
    "IvParameterSpec", "GCMParameterSpec", "PBEKeySpec", "SecretKeyFactory",
    "KeyAgreement", "KeyStore", "PrivateKey", "PublicKey",
    "KeyPair", "SecretKey", "X509EncodedKeySpec", "PKCS8EncodedKeySpec"
)

/** hashWith and SHA256 type family beside encode. (v0.1.269 crypto and hash audit). */
internal val HASKELL_CRYPTO_WORDS = HASKELL_SER_WORDS + setOf(
    "hashWith", "SHA1", "SHA224", "SHA256",
    "SHA384", "SHA512", "MD5", "Digest",
    "HashAlgorithm"
)

/** strong_rand_bytes and crypto_one_time beside Jason; the atom form already dyes, Plug.Crypto stays plain. (v0.1.269 crypto and hash audit). */
internal val ELIXIR_CRYPTO_WORDS = ELIXIR_SER_WORDS + setOf(
    "strong_rand_bytes", "crypto_one_time", "crypto_one_time_aead"
)

/** SQL hash functions beside JSON_EXTRACT; ENCRYPT and DECRYPT stay plain. (v0.1.269 crypto and hash audit). */
internal val SQL_CRYPTO_FUNCTIONS = SQL_SER_FUNCTIONS + setOf(
    "MD5", "SHA1", "SHA2"
)

/** Math and StrictMath, sin and sqrt, BigDecimal beside MessageDigest; Random and E stay plain. (v0.1.270 math function audit). */
internal val KOTLIN_MATH_WORDS = KOTLIN_CRYPTO_WORDS + setOf(
    "Math", "StrictMath", "BigDecimal", "BigInteger",
    "PI", "sin", "cos", "tan",
    "asin", "acos", "atan", "atan2",
    "sinh", "cosh", "tanh", "sqrt",
    "cbrt", "hypot", "abs", "floor",
    "ceil", "round", "truncate", "sign",
    "ln", "log", "log2", "log10",
    "exp", "expm1", "pow", "minOf",
    "maxOf"
)

/** Math and StrictMath, sin and sqrt, BigDecimal beside MessageDigest; Random and E stay plain. (v0.1.270 math function audit). */
internal val JAVA_MATH_WORDS = JAVA_CRYPTO_WORDS + setOf(
    "Math", "StrictMath", "BigDecimal", "BigInteger",
    "PI", "sin", "cos", "tan",
    "asin", "acos", "atan", "atan2",
    "sinh", "cosh", "tanh", "sqrt",
    "cbrt", "pow", "abs", "floor",
    "ceil", "round", "rint", "signum",
    "log", "log10", "exp", "hypot",
    "max", "min"
)

/** Math head, sin and sqrt, MAX_SAFE_INTEGER beside crypto; random and E stay plain. (v0.1.270 math function audit). */
internal val JAVASCRIPT_MATH_WORDS = JAVASCRIPT_CRYPTO_WORDS + setOf(
    "Math", "PI", "MAX_SAFE_INTEGER", "MIN_SAFE_INTEGER",
    "MAX_VALUE", "MIN_VALUE", "EPSILON", "POSITIVE_INFINITY",
    "NEGATIVE_INFINITY", "sin", "cos", "tan",
    "asin", "acos", "atan", "atan2",
    "sinh", "cosh", "tanh", "sqrt",
    "cbrt", "pow", "abs", "floor",
    "ceil", "round", "trunc", "sign",
    "log", "log2", "log10", "exp",
    "hypot", "max", "min"
)

/** math, cmath and statistics heads, sin and pi, Decimal and Fraction beside hashlib; e stays plain. (v0.1.270 math function audit). */
internal val PYTHON_MATH_WORDS = PYTHON_CRYPTO_WORDS + setOf(
    "math", "cmath", "decimal", "fractions",
    "statistics", "Decimal", "Fraction", "pi",
    "tau", "inf", "nan", "sin",
    "cos", "tan", "asin", "acos",
    "atan", "atan2", "sqrt", "floor",
    "ceil", "trunc", "fabs", "log",
    "log2", "log10", "exp", "hypot",
    "gcd", "lcm", "factorial", "isqrt",
    "degrees", "radians", "mean", "median",
    "stdev", "pstdev", "variance"
)

/** Sin and Sqrt, Pi and NewInt beside Sum256; package names and E stay plain. (v0.1.270 math function audit). */
internal val GO_MATH_WORDS = GO_CRYPTO_WORDS + setOf(
    "Sin", "Cos", "Tan", "Asin",
    "Acos", "Atan", "Atan2", "Sinh",
    "Cosh", "Tanh", "Sqrt", "Cbrt",
    "Pow", "Abs", "Floor", "Ceil",
    "Round", "Trunc", "Exp", "Log2",
    "Log10", "Hypot", "Max", "Min",
    "Pi", "Inf", "NaN", "NewInt",
    "NewFloat", "NewRat"
)

/** sin and sqrt method forms, powi and consts PI beside Sha256; std and E stay plain. (v0.1.270 math function audit). */
internal val RUST_MATH_WORDS = RUST_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "atan2", "sinh",
    "cosh", "tanh", "sqrt", "cbrt",
    "powi", "powf", "abs", "floor",
    "ceil", "round", "trunc", "signum",
    "ln", "log2", "log10", "exp",
    "hypot", "consts", "PI", "TAU"
)

/** sin and sqrt, fabs and M_PI, csin beside EVP_sha256. (v0.1.270 math function audit). */
internal val C_MATH_WORDS = C_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "atan2", "sinh",
    "cosh", "tanh", "sqrt", "cbrt",
    "pow", "fabs", "floor", "ceil",
    "round", "trunc", "log", "log2",
    "log10", "exp", "hypot", "fmod",
    "remainder", "M_PI", "M_E", "M_PI_2",
    "M_SQRT2", "INFINITY", "NAN", "csin",
    "ccos", "ctan", "csqrt", "cexp",
    "clog", "cpow", "cabs", "carg",
    "creal", "cimag", "conj"
)

/** std sin and sqrt, numbers pi and complex beside EVP_sha256; std and e stay plain. (v0.1.270 math function audit). */
internal val CPLUSPLUS_MATH_WORDS = CPLUSPLUS_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "atan2", "sinh",
    "cosh", "tanh", "sqrt", "cbrt",
    "pow", "fabs", "abs", "floor",
    "ceil", "round", "trunc", "log",
    "log2", "log10", "exp", "hypot",
    "fmod", "remainder", "numbers", "pi",
    "complex", "M_PI", "M_E", "INFINITY",
    "NAN"
)

/** sin and sqrt, M_PI and NSDecimalNumber beside CC_SHA256; simd forms stay plain. (v0.1.270 math function audit). */
internal val OBJECTIVE_C_MATH_WORDS = OBJECTIVE_C_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "atan2", "sinh",
    "cosh", "tanh", "sqrt", "cbrt",
    "pow", "fabs", "floor", "ceil",
    "round", "trunc", "log", "log2",
    "log10", "exp", "hypot", "fmod",
    "M_PI", "M_E", "NSDecimalNumber"
)

/** sin and sqrt, Double pi and NSDecimalNumber beside SHA256; simd forms stay plain. (v0.1.270 math function audit). */
internal val SWIFT_MATH_WORDS = SWIFT_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "atan2", "sqrt",
    "pow", "floor", "ceil", "round",
    "log", "log2", "log10", "exp",
    "hypot", "pi", "NSDecimalNumber"
)

/** Math and MathF, Sin and Sqrt, BigInteger beside SHA256; E stays plain. (v0.1.270 math function audit). */
internal val CSHARP_MATH_WORDS = CSHARP_CRYPTO_WORDS + setOf(
    "Math", "MathF", "BigInteger", "PI",
    "Sin", "Cos", "Tan", "Asin",
    "Acos", "Atan", "Atan2", "Sinh",
    "Cosh", "Tanh", "Sqrt", "Cbrt",
    "Pow", "Abs", "Floor", "Ceiling",
    "Round", "Truncate", "Sign", "Log",
    "Log2", "Log10", "Exp", "Max",
    "Min"
)

/** sin and sqrt, intdiv and M_PI beside hash_hmac; stored lower case, matching is case-insensitive, number_format stays plain. (v0.1.270 math function audit). */
internal val PHP_MATH_WORDS = PHP_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "atan2", "sinh",
    "cosh", "tanh", "sqrt", "pow",
    "abs", "floor", "ceil", "round",
    "log", "log10", "exp", "hypot",
    "intdiv", "fmod", "max", "min",
    "pi", "m_pi", "m_e"
)

/** Math head, sin and sqrt, PI and BigDecimal beside Digest; E and method forms stay plain. (v0.1.270 math function audit). */
internal val RUBY_MATH_WORDS = RUBY_CRYPTO_WORDS + setOf(
    "Math", "PI", "BigDecimal", "sin",
    "cos", "tan", "asin", "acos",
    "atan", "atan2", "sinh", "cosh",
    "tanh", "sqrt", "log", "log2",
    "log10", "exp", "hypot"
)

/** sin and sqrt, pi and huge beside md5; random stays plain. (v0.1.270 math function audit). */
internal val LUA_MATH_WORDS = LUA_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "sqrt", "abs",
    "floor", "ceil", "log", "exp",
    "pi", "huge", "maxinteger", "mininteger",
    "max", "min", "fmod"
)

/** sin and sqrt, pi and pow beside sha256; e and method forms stay plain. (v0.1.270 math function audit). */
internal val DART_MATH_WORDS = DART_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "atan2", "sqrt",
    "pow", "log", "exp", "pi",
    "min", "max"
)

/** Math head, sin and sqrt, Pi beside MessageDigest; package segments stay plain. (v0.1.270 math function audit). */
internal val SCALA_MATH_WORDS = SCALA_CRYPTO_WORDS + setOf(
    "Math", "Pi", "PI", "sin",
    "cos", "tan", "asin", "acos",
    "atan", "atan2", "sinh", "cosh",
    "tanh", "sqrt", "cbrt", "pow",
    "abs", "floor", "ceil", "round",
    "log", "log10", "exp", "hypot",
    "max", "min"
)

/** Math head, sin and sqrt, PI beside Cipher. (v0.1.270 math function audit). */
internal val GROOVY_MATH_WORDS = GROOVY_CRYPTO_WORDS + setOf(
    "Math", "PI", "sin", "cos",
    "tan", "asin", "acos", "atan",
    "atan2", "sqrt", "pow", "abs",
    "floor", "ceil", "round", "log",
    "log10", "exp", "hypot", "max",
    "min"
)

/** sin and sqrt, pi and Complex, Ratio beside hashWith. (v0.1.270 math function audit). */
internal val HASKELL_MATH_WORDS = HASKELL_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "atan2", "sinh",
    "cosh", "tanh", "sqrt", "exp",
    "log", "logBase", "pi", "abs",
    "signum", "Complex", "Ratio"
)

/** sin and sqrt, pi and pow beside strong_rand_bytes; the atom form already dyes. (v0.1.270 math function audit). */
internal val ELIXIR_MATH_WORDS = ELIXIR_CRYPTO_WORDS + setOf(
    "sin", "cos", "tan", "asin",
    "acos", "atan", "atan2", "sqrt",
    "pow", "log", "exp", "pi"
)

/** SQL math functions beside MD5; RAND stays plain. (v0.1.270 math function audit). */
internal val SQL_MATH_FUNCTIONS = SQL_CRYPTO_FUNCTIONS + setOf(
    "SIN", "COS", "TAN", "ASIN",
    "ACOS", "ATAN", "ATAN2", "SINH",
    "COSH", "TANH", "SQRT", "POWER",
    "FLOOR", "CEILING", "CEIL", "PI",
    "LOG", "LOG2", "LOG10", "EXP",
    "MOD"
)

/** trim and split, StringBuilder and joinToString beside sin; repeat already dyes. (v0.1.271 string function audit). */
internal val KOTLIN_STR_WORDS = KOTLIN_MATH_WORDS + setOf(
    "StringBuilder", "StringBuffer", "trim", "split",
    "replace", "substring", "uppercase", "lowercase",
    "contains", "startsWith", "endsWith", "format",
    "joinToString", "padStart", "padEnd", "lines",
    "trimIndent", "trimMargin", "buildString", "removePrefix",
    "removeSuffix", "indexOf", "lastIndexOf"
)

/** trim and split, StringBuilder and String.format beside Math; String already dyes. (v0.1.271 string function audit). */
internal val JAVA_STR_WORDS = JAVA_MATH_WORDS + setOf(
    "StringBuilder", "StringBuffer", "trim", "split",
    "replace", "substring", "toUpperCase", "toLowerCase",
    "contains", "startsWith", "endsWith", "format",
    "join", "repeat", "isBlank", "indexOf",
    "lastIndexOf", "strip"
)

/** trim and split, replaceAll and fromCharCode beside Math; at stays plain, TypeScript inherits. (v0.1.271 string function audit). */
internal val JAVASCRIPT_STR_WORDS = JAVASCRIPT_MATH_WORDS + setOf(
    "trim", "split", "replace", "replaceAll",
    "slice", "substring", "includes", "startsWith",
    "endsWith", "padStart", "padEnd", "repeat",
    "fromCharCode", "fromCodePoint", "normalize", "localeCompare",
    "toUpperCase", "toLowerCase", "trimStart", "trimEnd",
    "charAt", "charCodeAt", "indexOf", "lastIndexOf"
)

/** strip and split, removeprefix and zfill beside math; format and len already dye. (v0.1.271 string function audit). */
internal val PYTHON_STR_WORDS = PYTHON_MATH_WORDS + setOf(
    "strip", "split", "rsplit", "splitlines",
    "join", "replace", "format_map", "upper",
    "lower", "title", "capitalize", "startswith",
    "endswith", "find", "index", "count",
    "zfill", "center", "ljust", "rjust",
    "partition", "removeprefix", "removesuffix", "swapcase",
    "casefold"
)

/** Contains and TrimSpace beside Sin; the strings package name and Builder stay plain. (v0.1.271 string function audit). */
internal val GO_STR_WORDS = GO_MATH_WORDS + setOf(
    "Contains", "Split", "Join", "ReplaceAll",
    "Replace", "TrimSpace", "Trim", "ToUpper",
    "ToLower", "HasPrefix", "HasSuffix", "Repeat",
    "Index", "LastIndex"
)

/** trim and to_uppercase, push_str and chars beside sin; len and bytes stay plain. (v0.1.271 string function audit). */
internal val RUST_STR_WORDS = RUST_MATH_WORDS + setOf(
    "trim", "trim_start", "trim_end", "split",
    "replace", "to_uppercase", "to_lowercase", "contains",
    "starts_with", "ends_with", "push_str", "chars",
    "split_whitespace"
)

/** strstr and strtok beside sin; strlen and strcpy already dye. (v0.1.271 string function audit). */
internal val C_STR_WORDS = C_MATH_WORDS + setOf(
    "strstr", "strchr", "strrchr", "strtok",
    "strnlen", "strncpy", "strncat", "strcasecmp"
)

/** substr and c_str, string_view beside sin; length and size stay plain. (v0.1.271 string function audit). */
internal val CPLUSPLUS_STR_WORDS = CPLUSPLUS_MATH_WORDS + setOf(
    "substr", "find", "rfind", "append",
    "replace", "c_str", "string_view", "starts_with",
    "ends_with"
)

/** stringByAppendingString and NSMutableString beside sin; NSString already dyes. (v0.1.271 string function audit). */
internal val OBJECTIVE_C_STR_WORDS = OBJECTIVE_C_MATH_WORDS + setOf(
    "NSMutableString", "stringByAppendingString", "uppercaseString", "lowercaseString",
    "componentsSeparatedByString", "hasPrefix", "hasSuffix", "containsString",
    "stringWithFormat", "substringFromIndex", "substringToIndex", "rangeOfString",
    "stringByReplacingOccurrencesOfString"
)

/** trimmingCharacters and Substring beside sin; String and prefix already dye. (v0.1.271 string function audit). */
internal val SWIFT_STR_WORDS = SWIFT_MATH_WORDS + setOf(
    "Substring", "trimmingCharacters", "split", "replacingOccurrences",
    "uppercased", "lowercased", "hasPrefix", "hasSuffix",
    "contains"
)

/** Trim and Split, StringBuilder and IsNullOrEmpty beside Math; Contains already dyes. (v0.1.271 string function audit). */
internal val CSHARP_STR_WORDS = CSHARP_MATH_WORDS + setOf(
    "Trim", "Split", "Replace", "Substring",
    "ToUpper", "ToLower", "Format", "Join",
    "StringBuilder", "IsNullOrEmpty", "IsNullOrWhiteSpace", "StartsWith",
    "EndsWith", "IndexOf", "TrimStart", "TrimEnd",
    "PadLeft", "PadRight"
)

/** mb_strlen and str_contains beside sin; strlen and trim already dye, stored lower-case. (v0.1.271 string function audit). */
internal val PHP_STR_WORDS = PHP_MATH_WORDS + setOf(
    "mb_strlen", "mb_substr", "mb_strtolower", "mb_strtoupper",
    "mb_strpos", "str_contains", "str_starts_with", "str_ends_with"
)

/** strip and gsub, upcase beside Math; include and freeze already dye, length stays plain. (v0.1.271 string function audit). */
internal val RUBY_STR_WORDS = RUBY_MATH_WORDS + setOf(
    "strip", "split", "gsub", "sub",
    "upcase", "downcase", "start_with", "end_with"
)

/** string format and gsub, utf8 codepoint beside sin; the string and utf8 heads already dye, len stays plain. (v0.1.271 string function audit). */
internal val LUA_STR_WORDS = LUA_MATH_WORDS + setOf(
    "format", "find", "sub", "gsub",
    "upper", "lower", "rep", "reverse",
    "byte", "codepoint"
)

/** trim and StringBuffer, padLeft beside sin; contains already dyes, length stays plain. (v0.1.271 string function audit). */
internal val DART_STR_WORDS = DART_MATH_WORDS + setOf(
    "StringBuffer", "trim", "split", "replaceAll",
    "substring", "toUpperCase", "toLowerCase", "padLeft",
    "padRight", "startsWith", "endsWith", "indexOf"
)

/** trim and stripMargin beside Math; package segments stay plain. (v0.1.271 string function audit). */
internal val SCALA_STR_WORDS = SCALA_MATH_WORDS + setOf(
    "trim", "split", "replace", "toUpperCase",
    "toLowerCase", "contains", "startsWith", "endsWith",
    "stripMargin", "substring", "indexOf"
)

/** trim and padLeft, center beside Math; the GString form already dyes whole. (v0.1.271 string function audit). */
internal val GROOVY_STR_WORDS = GROOVY_MATH_WORDS + setOf(
    "trim", "split", "replace", "toUpperCase",
    "toLowerCase", "contains", "startsWith", "endsWith",
    "padLeft", "padRight", "center", "substring",
    "indexOf"
)

/** Text pack and printf beside sin; words and show already dye, module segments stay plain. (v0.1.271 string function audit). */
internal val HASKELL_STR_WORDS = HASKELL_MATH_WORDS + setOf(
    "Text", "pack", "unpack", "strip",
    "splitOn", "replace", "toUpper", "toLower",
    "isPrefixOf", "isSuffixOf", "printf"
)

/** String trim and upcase beside sin; the String head and length already dye. (v0.1.271 string function audit). */
internal val ELIXIR_STR_WORDS = ELIXIR_MATH_WORDS + setOf(
    "trim", "split", "replace", "upcase",
    "downcase", "contains", "starts_with", "ends_with",
    "slice", "pad_leading", "pad_trailing"
)

/** CHARINDEX and LPAD beside SIN; CONCAT and TRIM already dye. (v0.1.271 string function audit). */
internal val SQL_STR_FUNCTIONS = SQL_MATH_FUNCTIONS + setOf(
    "CHARINDEX", "POSITION", "LPAD", "RPAD",
    "INITCAP"
)

/** ProcessBuilder and System.getenv, exitProcess beside trim; Files already dyes. (v0.1.272 process and system audit). */
internal val KOTLIN_PROC_WORDS = KOTLIN_STR_WORDS + setOf(
    "ProcessBuilder", "Process", "Runtime", "getRuntime",
    "exec", "System", "getenv", "getProperty",
    "exit", "exitProcess", "Thread"
)

/** ProcessBuilder and Runtime exec, System.getenv beside trim; Thread already dyes. (v0.1.272 process and system audit). */
internal val JAVA_PROC_WORDS = JAVA_STR_WORDS + setOf(
    "ProcessBuilder", "Process", "Runtime", "getRuntime",
    "exec", "System", "getenv", "getProperty",
    "exit"
)

/** argv and cwd, spawn and os.platform beside trim; the process head already dyes, env stays plain, TypeScript inherits. (v0.1.272 process and system audit). */
internal val JAVASCRIPT_PROC_WORDS = JAVASCRIPT_STR_WORDS + setOf(
    "argv", "cwd", "exit", "exec",
    "spawn", "fork", "execSync", "spawnSync",
    "execFile", "os", "platform", "arch",
    "homedir", "tmpdir", "hostname", "cpus",
    "totalmem", "freemem"
)

/** os environ and sys.argv, subprocess Popen beside strip; run and call stay plain. (v0.1.272 process and system audit). */
internal val PYTHON_PROC_WORDS = PYTHON_STR_WORDS + setOf(
    "os", "sys", "environ", "getenv",
    "getcwd", "chdir", "system", "argv",
    "exit", "platform", "subprocess", "Popen",
    "check_output", "check_call", "getoutput", "signal",
    "SIGINT", "SIGTERM", "getpid", "kill"
)

/** Getenv and Command, GOOS and NumCPU beside Contains; package names stay plain. (v0.1.272 process and system audit). */
internal val GO_PROC_WORDS = GO_STR_WORDS + setOf(
    "Getenv", "Setenv", "LookupEnv", "Environ",
    "Args", "Exit", "Getwd", "Chdir",
    "Command", "GOOS", "GOARCH", "NumCPU",
    "Notify", "Getpid", "Executable", "Hostname"
)

/** Command and current_dir, spawn beside trim; module segments, args and var stay plain. (v0.1.272 process and system audit). */
internal val RUST_PROC_WORDS = RUST_STR_WORDS + setOf(
    "Command", "exit", "current_dir", "set_current_dir",
    "spawn", "current_exe", "temp_dir"
)

/** getenv and fork, waitpid and sigaction beside strstr; signal and exit already dye. (v0.1.272 process and system audit). */
internal val C_PROC_WORDS = C_STR_WORDS + setOf(
    "getenv", "setenv", "unsetenv", "system",
    "execl", "execv", "execvp", "execlp",
    "execve", "fork", "waitpid", "wait",
    "getpid", "getppid", "kill", "sigaction",
    "SIGINT", "SIGTERM", "SIGKILL", "pid_t"
)

/** getenv and current_path beside substr; filesystem already dyes, std stays plain. (v0.1.272 process and system audit). */
internal val CPLUSPLUS_PROC_WORDS = CPLUSPLUS_STR_WORDS + setOf(
    "getenv", "system", "exit", "current_path",
    "temp_directory_path", "is_directory", "is_regular_file", "directory_iterator",
    "recursive_directory_iterator"
)

/** NSProcessInfo and NSTask beside NSMutableString; NSFileManager already dyes. (v0.1.272 process and system audit). */
internal val OBJECTIVE_C_PROC_WORDS = OBJECTIVE_C_STR_WORDS + setOf(
    "NSProcessInfo", "processInfo", "operatingSystemVersionString", "NSTask",
    "getenv", "exit", "processIdentifier"
)

/** ProcessInfo and Process beside Substring; FileManager already dyes. (v0.1.272 process and system audit). */
internal val SWIFT_PROC_WORDS = SWIFT_STR_WORDS + setOf(
    "ProcessInfo", "processInfo", "Process", "getenv",
    "exit", "operatingSystemVersion"
)

/** Environment and Process.Start beside Trim; Directory already dyes. (v0.1.272 process and system audit). */
internal val CSHARP_PROC_WORDS = CSHARP_STR_WORDS + setOf(
    "Environment", "GetEnvironmentVariable", "SetEnvironmentVariable", "Exit",
    "CurrentDirectory", "Process", "Start", "GetCurrentDirectory",
    "MachineName", "OSVersion", "ProcessorCount"
)

/** getenv and shell_exec, proc_open beside mb_strlen; the superglobals and exit already dye, stored lower-case. (v0.1.272 process and system audit). */
internal val PHP_PROC_WORDS = PHP_STR_WORDS + setOf(
    "getenv", "putenv", "exec", "shell_exec",
    "system", "passthru", "proc_open", "proc_close",
    "php_uname", "getmypid"
)

/** ENV and ARGV, Process pid beside strip; system, exec, spawn, fork and Dir already dye. (v0.1.272 process and system audit). */
internal val RUBY_PROC_WORDS = RUBY_STR_WORDS + setOf(
    "ENV", "ARGV", "Process", "pid",
    "pwd"
)

/** os getenv and execute beside format; the os head already dyes, arg stays plain. (v0.1.272 process and system audit). */
internal val LUA_PROC_WORDS = LUA_STR_WORDS + setOf(
    "getenv", "execute", "exit"
)

/** Platform environment and Process beside trim; run and start stay plain. (v0.1.272 process and system audit). */
internal val DART_PROC_WORDS = DART_STR_WORDS + setOf(
    "Platform", "environment", "operatingSystem", "operatingSystemVersion",
    "Process", "exit", "resolvedExecutable", "numberOfProcessors",
    "localHostname"
)

/** sys props and System.getenv beside trim; env stays plain. (v0.1.272 process and system audit). */
internal val SCALA_PROC_WORDS = SCALA_STR_WORDS + setOf(
    "sys", "props", "System", "getenv",
    "getProperty", "ProcessBuilder", "Process", "exit"
)

/** System.getenv and execute beside trim; the GString form already dyes whole. (v0.1.272 process and system audit). */
internal val GROOVY_PROC_WORDS = GROOVY_STR_WORDS + setOf(
    "System", "getenv", "getProperty", "ProcessBuilder",
    "Process", "execute", "exit"
)

/** getEnv and callProcess, exitSuccess beside Text; module segments stay plain. (v0.1.272 process and system audit). */
internal val HASKELL_PROC_WORDS = HASKELL_STR_WORDS + setOf(
    "getEnv", "setEnv", "lookupEnv", "getArgs",
    "callProcess", "readProcess", "createProcess", "exitSuccess",
    "exitFailure", "exitWith", "getExecutablePath", "getCurrentDirectory",
    "setCurrentDirectory"
)

/** System get_env and halt, Port and Node beside trim; the os atom and self already dye, open and cmd stay plain. (v0.1.272 process and system audit). */
internal val ELIXIR_PROC_WORDS = ELIXIR_STR_WORDS + setOf(
    "System", "get_env", "put_env", "argv",
    "halt", "Port", "Node"
)

/** map and filter, groupBy and chunked beside contains; add and remove stay plain. (v0.1.273 collection method audit). */
internal val KOTLIN_COLLM_WORDS = KOTLIN_PROC_WORDS + setOf(
    "map", "filter", "fold", "reduce",
    "forEach", "any", "all", "none",
    "find", "first", "last", "groupBy",
    "sortedBy", "distinct", "flatten", "flatMap",
    "zip", "chunked", "windowed", "sorted",
    "reversed", "sum", "count", "take",
    "drop", "partition", "associate", "zipWithNext",
    "keys", "values"
)

/** stream and collect, binarySearch beside Arrays; add and remove stay plain. (v0.1.273 collection method audit). */
internal val JAVA_COLLM_WORDS = JAVA_PROC_WORDS + setOf(
    "stream", "filter", "map", "collect",
    "toList", "sort", "binarySearch", "forEach",
    "distinct", "limit", "skip", "sorted",
    "count", "anyMatch", "allMatch", "findFirst"
)

/** map and filter, Object keys and isArray beside includes; at stays plain, TypeScript inherits. (v0.1.273 collection method audit). */
internal val JAVASCRIPT_COLLM_WORDS = JAVASCRIPT_PROC_WORDS + setOf(
    "map", "filter", "reduce", "forEach",
    "find", "findIndex", "some", "every",
    "flat", "flatMap", "sort", "reverse",
    "splice", "concat", "join", "keys",
    "values", "entries", "fromEntries", "isArray",
    "push", "pop", "shift", "unshift"
)

/** append and setdefault, union beside sorted; map and filter already dye. (v0.1.273 collection method audit). */
internal val PYTHON_COLLM_WORDS = PYTHON_PROC_WORDS + setOf(
    "append", "extend", "insert", "remove",
    "pop", "sort", "reverse", "get",
    "keys", "values", "items", "update",
    "setdefault", "union", "intersection", "difference",
    "clear", "copy"
)

/** slices Sort and Clone, maps Keys beside Contains; package names stay plain. (v0.1.273 collection method audit). */
internal val GO_COLLM_WORDS = GO_PROC_WORDS + setOf(
    "Sort", "Clone", "Keys", "Values",
    "Delete", "Insert", "BinarySearch", "Reverse",
    "Compact", "Concat"
)

/** iter and collect, entry and or_insert beside contains; get and len stay plain. (v0.1.273 collection method audit). */
internal val RUST_COLLM_WORDS = RUST_PROC_WORDS + setOf(
    "iter", "into_iter", "map", "filter",
    "fold", "collect", "sort", "dedup",
    "push", "pop", "insert", "remove",
    "entry", "or_insert", "contains_key", "retain",
    "swap_remove", "clear", "is_empty"
)

/** qsort and bsearch beside getenv. (v0.1.273 collection method audit). */
internal val C_COLLM_WORDS = C_PROC_WORDS + setOf(
    "qsort", "bsearch"
)

/** sort and accumulate, push_back beside find; std and size stay plain. (v0.1.273 collection method audit). */
internal val CPLUSPLUS_COLLM_WORDS = CPLUSPLUS_PROC_WORDS + setOf(
    "sort", "count", "accumulate", "transform",
    "push_back", "pop_back", "emplace_back", "insert",
    "erase", "begin", "end", "clear",
    "push_front", "pop_front"
)

/** NSMutableArray and addObject, allKeys beside NSArray; array, dictionary and count stay plain. (v0.1.273 collection method audit). */
internal val OBJECTIVE_C_COLLM_WORDS = OBJECTIVE_C_PROC_WORDS + setOf(
    "NSMutableArray", "NSMutableDictionary", "arrayWithObjects", "addObject",
    "removeObject", "allKeys", "allValues", "setObject",
    "forKey", "objectForKey", "firstObject", "lastObject"
)

/** map and sorted, keys and first beside contains; length stays plain. (v0.1.273 collection method audit). */
internal val SWIFT_COLLM_WORDS = SWIFT_PROC_WORDS + setOf(
    "map", "filter", "reduce", "sorted",
    "first", "last", "keys", "values",
    "append", "remove", "count", "insert",
    "isEmpty"
)

/** Select and Where, ToList and Array.Sort beside Contains. (v0.1.273 collection method audit). */
internal val CSHARP_COLLM_WORDS = CSHARP_PROC_WORDS + setOf(
    "Select", "Where", "OrderBy", "GroupBy",
    "ToList", "ToDictionary", "FirstOrDefault", "Any",
    "All", "Count", "Sum", "Average",
    "Add", "Remove", "Sort", "Array",
    "ToArray", "Distinct", "Take", "Skip",
    "First", "Last"
)

/** array_slice and shuffle, krsort beside array_map; stored lower-case. (v0.1.273 collection method audit). */
internal val PHP_COLLM_WORDS = PHP_PROC_WORDS + setOf(
    "array_slice", "array_unique", "array_reverse", "krsort",
    "shuffle", "array_chunk", "array_combine", "array_fill",
    "range", "array_search", "array_splice"
)

/** map and sort_by, fetch and merge beside include; length stays plain. (v0.1.273 collection method audit). */
internal val RUBY_COLLM_WORDS = RUBY_PROC_WORDS + setOf(
    "map", "select", "reject", "reduce",
    "each", "sort", "sort_by", "uniq",
    "flatten", "compact", "zip", "keys",
    "values", "fetch", "merge", "push",
    "pop", "shift", "unshift", "count"
)

/** table insert and concat, unpack beside pairs; the table head already dyes. (v0.1.273 collection method audit). */
internal val LUA_COLLM_WORDS = LUA_PROC_WORDS + setOf(
    "insert", "remove", "sort", "concat",
    "pack", "unpack", "move"
)

/** map and where, firstWhere and entries beside contains. (v0.1.273 collection method audit). */
internal val DART_COLLM_WORDS = DART_PROC_WORDS + setOf(
    "map", "where", "fold", "reduce",
    "forEach", "any", "every", "firstWhere",
    "sort", "add", "remove", "keys",
    "values", "entries", "toList", "toSet",
    "expand", "take", "skip"
)

/** map and foldLeft, groupBy and distinct beside contains. (v0.1.273 collection method audit). */
internal val SCALA_COLLM_WORDS = SCALA_PROC_WORDS + setOf(
    "map", "filter", "foldLeft", "reduce",
    "groupBy", "sorted", "distinct", "flatten",
    "foreach", "take", "drop", "zip",
    "head", "tail"
)

/** collect and findAll, inject and groupBy beside execute. (v0.1.273 collection method audit). */
internal val GROOVY_COLLM_WORDS = GROOVY_PROC_WORDS + setOf(
    "collect", "findAll", "inject", "each",
    "sort", "unique", "find", "collectEntries",
    "groupBy", "flatten"
)

/** sort and group, nub and keys beside map; module segments stay plain. (v0.1.273 collection method audit). */
internal val HASKELL_COLLM_WORDS = HASKELL_PROC_WORDS + setOf(
    "sort", "group", "nub", "keys"
)

/** Enum map and group_by, Map fetch beside the Enum head; the question mark dyes with the stem. (v0.1.273 collection method audit). */
internal val ELIXIR_COLLM_WORDS = ELIXIR_PROC_WORDS + setOf(
    "map", "filter", "reduce", "sort",
    "uniq", "group_by", "find", "any?",
    "all?", "keys", "values", "merge",
    "fetch", "flatten", "count", "member?",
    "take", "drop", "chunk_every"
)

/** STRING_AGG and CARDINALITY, JSON_ARRAYAGG beside ARRAY_AGG. (v0.1.273 collection method audit). */
internal val SQL_COLLM_FUNCTIONS = SQL_STR_FUNCTIONS + setOf(
    "STRING_AGG", "CARDINALITY", "ARRAY_LENGTH", "JSON_ARRAYAGG"
)

/** SharedFlow and callbackFlow, observe and OnClickListener beside Flow; collect and emit already dye. (v0.1.274 event and callback audit). */
internal val KOTLIN_EVENT_WORDS = KOTLIN_COLLM_WORDS + setOf(
    "SharedFlow", "StateFlow", "MutableSharedFlow", "MutableStateFlow",
    "flowOf", "observe", "callbackFlow", "trySend",
    "setOnClickListener", "OnClickListener", "onClick"
)

/** observe and emit, OnClickListener beside collect. (v0.1.274 event and callback audit). */
internal val JAVA_EVENT_WORDS = JAVA_COLLM_WORDS + setOf(
    "observe", "emit", "setOnClickListener", "OnClickListener",
    "onClick"
)

/** addEventListener and CustomEvent, AbortController and MutationObserver beside catch; signal stays plain, TypeScript inherits. (v0.1.274 event and callback audit). */
internal val JAVASCRIPT_EVENT_WORDS = JAVASCRIPT_COLLM_WORDS + setOf(
    "addEventListener", "removeEventListener", "dispatchEvent", "CustomEvent",
    "EventTarget", "Event", "on", "off",
    "once", "emit", "then", "AbortController",
    "AbortSignal", "MutationObserver", "IntersectionObserver", "ResizeObserver"
)

/** Event and Queue, finalize beside signal; module names and register stay plain. (v0.1.274 event and callback audit). */
internal val PYTHON_EVENT_WORDS = PYTHON_COLLM_WORDS + setOf(
    "Event", "Queue", "finalize"
)

/** WithCancel and WaitGroup, Mutex and Once beside After; package names stay plain. (v0.1.274 event and callback audit). */
internal val GO_EVENT_WORDS = GO_COLLM_WORDS + setOf(
    "WithCancel", "WithTimeout", "WaitGroup", "Mutex",
    "Once", "Add", "Done", "Wait",
    "Lock", "Unlock", "Ticker", "Timer"
)

/** mpsc channel and Poll, Waker and wake beside Future; Arc and Mutex already dye. (v0.1.274 event and callback audit). */
internal val RUST_EVENT_WORDS = RUST_COLLM_WORDS + setOf(
    "mpsc", "channel", "poll", "Poll",
    "Context", "Waker", "waker", "wake",
    "Pending", "Ready"
)

/** function and thread, condition_variable and future beside bind; std stays plain. (v0.1.274 event and callback audit). */
internal val CPLUSPLUS_EVENT_WORDS = CPLUSPLUS_COLLM_WORDS + setOf(
    "function", "thread", "mutex", "condition_variable",
    "notify_one", "notify_all", "wait", "future",
    "promise", "async", "set_value"
)

/** NSNotificationCenter and addObserver, postNotificationName beside NSArray. (v0.1.274 event and callback audit). */
internal val OBJECTIVE_C_EVENT_WORDS = OBJECTIVE_C_COLLM_WORDS + setOf(
    "NSNotificationCenter", "defaultCenter", "addObserver", "postNotificationName",
    "removeObserver"
)

/** NotificationCenter and PassthroughSubject, DispatchQueue and asyncAfter beside async. (v0.1.274 event and callback audit). */
internal val SWIFT_EVENT_WORDS = SWIFT_COLLM_WORDS + setOf(
    "NotificationCenter", "addObserver", "removeObserver", "PassthroughSubject",
    "CurrentValueSubject", "Publisher", "send", "DispatchQueue",
    "asyncAfter"
)

/** EventHandler and EventArgs, WhenAll and CancellationToken beside event and Task. (v0.1.274 event and callback audit). */
internal val CSHARP_EVENT_WORDS = CSHARP_COLLM_WORDS + setOf(
    "EventHandler", "EventArgs", "WhenAll", "WhenAny",
    "CancellationToken"
)

/** register_shutdown_function and set_error_handler beside array_map; stored lower-case. (v0.1.274 event and callback audit). */
internal val PHP_EVENT_WORDS = PHP_COLLM_WORDS + setOf(
    "register_shutdown_function", "set_error_handler", "set_exception_handler"
)

/** Signal trap beside at_exit and Queue. (v0.1.274 event and callback audit). */
internal val RUBY_EVENT_WORDS = RUBY_COLLM_WORDS + setOf(
    "Signal", "trap"
)

/** coroutine create and resume, yield and wrap beside the coroutine head. (v0.1.274 event and callback audit). */
internal val LUA_EVENT_WORDS = LUA_COLLM_WORDS + setOf(
    "create", "resume", "yield", "wrap"
)

/** listen and catchError, runZoned beside Stream and Timer; the stream property stays plain. (v0.1.274 event and callback audit). */
internal val DART_EVENT_WORDS = DART_COLLM_WORDS + setOf(
    "listen", "then", "catchError", "whenComplete",
    "Zone", "runZoned"
)

/** Observable and Actor beside Future and Promise. (v0.1.274 event and callback audit). */
internal val SCALA_EVENT_WORDS = SCALA_COLLM_WORDS + setOf(
    "Observable", "Actor"
)

/** Promise and Observable beside collect. (v0.1.274 event and callback audit). */
internal val GROOVY_EVENT_WORDS = GROOVY_COLLM_WORDS + setOf(
    "Promise", "Observable"
)

/** newChan and async, TVar and STM beside forkIO and atomically. (v0.1.274 event and callback audit). */
internal val HASKELL_EVENT_WORDS = HASKELL_COLLM_WORDS + setOf(
    "newChan", "writeChan", "readChan", "async",
    "wait", "newTVarIO", "TVar", "STM",
    "Chan", "MVar"
)

/** GenServer and handle_call, Process monitor beside send and receive. (v0.1.274 event and callback audit). */
internal val ELIXIR_EVENT_WORDS = ELIXIR_COLLM_WORDS + setOf(
    "GenServer", "handle_call", "handle_cast", "handle_info",
    "Process", "monitor", "Task", "async"
)

/** NOTIFY and LISTEN beside TRIGGER. (v0.1.274 event and callback audit). */
internal val SQL_EVENT_FUNCTIONS = SQL_COLLM_FUNCTIONS + setOf(
    "NOTIFY", "LISTEN"
)

/** SQLiteDatabase and Cursor, Connection and PreparedStatement beside SharedFlow; annotations already dye. (v0.1.275 database audit). */
internal val KOTLIN_DB_WORDS = KOTLIN_EVENT_WORDS + setOf(
    "SQLiteDatabase", "Cursor", "ContentValues", "RoomDatabase",
    "Connection", "PreparedStatement", "ResultSet", "DriverManager",
    "getConnection", "prepareStatement", "executeQuery", "rawQuery",
    "getWritableDatabase", "writableDatabase"
)

/** SQLiteDatabase and Cursor, Connection and PreparedStatement beside observe; annotations already dye. (v0.1.275 database audit). */
internal val JAVA_DB_WORDS = JAVA_EVENT_WORDS + setOf(
    "SQLiteDatabase", "Cursor", "ContentValues", "RoomDatabase",
    "Connection", "PreparedStatement", "ResultSet", "DriverManager",
    "getConnection", "prepareStatement", "executeQuery", "rawQuery",
    "getWritableDatabase"
)

/** indexedDB and IDBDatabase, localStorage and setItem beside addEventListener; TypeScript inherits. (v0.1.275 database audit). */
internal val JAVASCRIPT_DB_WORDS = JAVASCRIPT_EVENT_WORDS + setOf(
    "indexedDB", "IDBDatabase", "IDBTransaction", "IDBObjectStore",
    "IDBRequest", "localStorage", "sessionStorage", "setItem",
    "getItem", "removeItem"
)

/** connect and cursor, execute and commit beside Event; module names stay plain. (v0.1.275 database audit). */
internal val PYTHON_DB_WORDS = PYTHON_EVENT_WORDS + setOf(
    "connect", "cursor", "execute", "executemany",
    "commit", "fetchone", "fetchall"
)

/** DB and Rows, Query and Exec beside WithCancel; package names stay plain. (v0.1.275 database audit). */
internal val GO_DB_WORDS = GO_EVENT_WORDS + setOf(
    "DB", "Rows", "Row", "Query",
    "QueryRow", "Exec", "Prepare", "Scan"
)

/** Connection and Statement, prepare and query_map beside channel; module names stay plain. (v0.1.275 database audit). */
internal val RUST_DB_WORDS = RUST_EVENT_WORDS + setOf(
    "Connection", "Statement", "prepare", "query_map",
    "query_row", "execute_batch"
)

/** sqlite3_open and sqlite3_step, sqlite3_column_int beside the collection words. (v0.1.275 database audit). */
internal val C_DB_WORDS = C_COLLM_WORDS + setOf(
    "sqlite3", "sqlite3_open", "sqlite3_prepare_v2", "sqlite3_step",
    "sqlite3_column_int", "sqlite3_column_text", "sqlite3_bind_int", "sqlite3_bind_text",
    "sqlite3_exec", "sqlite3_finalize", "sqlite3_close"
)

/** sqlite3_open and sqlite3_step, sqlite3_column_int beside function; std stays plain. (v0.1.275 database audit). */
internal val CPLUSPLUS_DB_WORDS = CPLUSPLUS_EVENT_WORDS + setOf(
    "sqlite3", "sqlite3_open", "sqlite3_prepare_v2", "sqlite3_step",
    "sqlite3_column_int", "sqlite3_column_text", "sqlite3_bind_int", "sqlite3_bind_text",
    "sqlite3_exec", "sqlite3_finalize", "sqlite3_close"
)

/** NSManagedObject and NSFetchRequest, NSEntityDescription beside NSNotificationCenter. (v0.1.275 database audit). */
internal val OBJECTIVE_C_DB_WORDS = OBJECTIVE_C_EVENT_WORDS + setOf(
    "NSManagedObject", "NSManagedObjectContext", "NSFetchRequest", "NSEntityDescription",
    "fetchRequestWithEntityName", "insertNewObjectForEntityForName"
)

/** NSManagedObjectContext and NSFetchRequest, ModelContext beside NotificationCenter; annotations already dye. (v0.1.275 database audit). */
internal val SWIFT_DB_WORDS = SWIFT_EVENT_WORDS + setOf(
    "NSManagedObject", "NSManagedObjectContext", "NSFetchRequest", "ModelContext",
    "FetchDescriptor"
)

/** SqlConnection and SqlCommand, DbContext and DbSet beside EventHandler. (v0.1.275 database audit). */
internal val CSHARP_DB_WORDS = CSHARP_EVENT_WORDS + setOf(
    "SqlConnection", "SqlCommand", "SqlDataReader", "DbContext",
    "DbSet", "SQLiteConnection", "ExecuteReader", "CreateCommand"
)

/** PDO and mysqli, prepare and fetchAll beside register_shutdown_function; stored lower-case. (v0.1.275 database audit). */
internal val PHP_DB_WORDS = PHP_EVENT_WORDS + setOf(
    "pdo", "pdostatement", "mysqli", "prepare",
    "execute", "fetch", "fetchall", "fetch_assoc",
    "bindvalue", "query"
)

/** ApplicationRecord and has_many, SQLite3 and transaction beside Signal. (v0.1.275 database audit). */
internal val RUBY_DB_WORDS = RUBY_EVENT_WORDS + setOf(
    "ApplicationRecord", "has_many", "has_one", "belongs_to",
    "validates", "SQLite3", "execute", "transaction"
)

/** openDatabase and Database, rawQuery beside listen; query and insert stay plain. (v0.1.275 database audit). */
internal val DART_DB_WORDS = DART_EVENT_WORDS + setOf(
    "openDatabase", "Database", "rawQuery", "rawInsert"
)

/** Connection and PreparedStatement, executeQuery beside Observable. (v0.1.275 database audit). */
internal val SCALA_DB_WORDS = SCALA_EVENT_WORDS + setOf(
    "Connection", "PreparedStatement", "ResultSet", "DriverManager",
    "getConnection", "prepareStatement", "executeQuery"
)

/** Sql and eachRow, Connection and PreparedStatement beside Promise; execute already dyes. (v0.1.275 database audit). */
internal val GROOVY_DB_WORDS = GROOVY_EVENT_WORDS + setOf(
    "Sql", "newInstance", "eachRow", "Connection",
    "PreparedStatement", "DriverManager", "getConnection"
)

/** Database and SQLite, query_ and execute beside newChan; open and close stay plain. (v0.1.275 database audit). */
internal val HASKELL_DB_WORDS = HASKELL_EVENT_WORDS + setOf(
    "Database", "SQLite", "query_", "query",
    "execute", "execute_"
)

/** Ecto and Repo, Schema and schema beside GenServer. (v0.1.275 database audit). */
internal val ELIXIR_DB_WORDS = ELIXIR_EVENT_WORDS + setOf(
    "Ecto", "Repo", "Schema", "schema"
)

/** ROW_NUMBER and RANK, DUPLICATE beside NOTIFY. (v0.1.275 database audit). */
internal val SQL_DB_FUNCTIONS = SQL_EVENT_FUNCTIONS + setOf(
    "ROW_NUMBER", "RANK", "DENSE_RANK", "DUPLICATE"
)

/** remember and mutableStateOf, Column and Scaffold beside SQLiteDatabase; annotations already dye. (v0.1.276 UI and framework audit). */
internal val KOTLIN_UI_WORDS = KOTLIN_DB_WORDS + setOf(
    "remember", "mutableStateOf", "mutableIntStateOf", "mutableLongStateOf",
    "mutableFloatStateOf", "mutableDoubleStateOf", "derivedStateOf", "LaunchedEffect",
    "DisposableEffect", "SideEffect", "rememberCoroutineScope", "rememberSaveable",
    "onDispose", "Column", "Row", "Box",
    "Text", "Button", "Scaffold", "Modifier",
    "MaterialTheme", "Surface", "Card", "Icon",
    "Spacer", "LazyColumn", "LazyRow", "TextField",
    "OutlinedTextField", "TopAppBar", "IconButton", "TextButton",
    "AlertDialog", "CircularProgressIndicator", "LinearProgressIndicator", "ComponentActivity",
    "AppCompatActivity", "Activity", "Fragment", "View",
    "TextView", "RecyclerView", "Intent", "Bundle",
    "Context", "Toast", "setContent", "setContentView",
    "findViewById", "startActivity", "onCreate"
)

/** Activity and Fragment, TextView and findViewById beside SQLiteDatabase. (v0.1.276 UI and framework audit). */
internal val JAVA_UI_WORDS = JAVA_DB_WORDS + setOf(
    "Activity", "AppCompatActivity", "Fragment", "View",
    "ViewGroup", "TextView", "Button", "RecyclerView",
    "ImageView", "EditText", "CheckBox", "RadioButton",
    "Spinner", "LinearLayout", "FrameLayout", "RelativeLayout",
    "ConstraintLayout", "ScrollView", "Intent", "Bundle",
    "Context", "Toast", "AlertDialog", "LayoutInflater",
    "setContentView", "findViewById", "startActivity", "onCreate",
    "onCreateView", "onViewCreated"
)

/** useState and useEffect, document and querySelector beside indexedDB; TypeScript inherits, window and Vue forms stay plain. (v0.1.276 UI and framework audit). */
internal val JAVASCRIPT_UI_WORDS = JAVASCRIPT_DB_WORDS + setOf(
    "useState", "useEffect", "useRef", "useMemo",
    "useCallback", "useContext", "useReducer", "useLayoutEffect",
    "useTransition", "useId", "document", "querySelector",
    "querySelectorAll", "getElementById", "getElementsByClassName", "createElement",
    "appendChild", "removeChild"
)

/** Tk and Label, Button and mainloop beside connect; module names stay plain. (v0.1.276 UI and framework audit). */
internal val PYTHON_UI_WORDS = PYTHON_DB_WORDS + setOf(
    "Tk", "Toplevel", "Frame", "Label",
    "Button", "Entry", "Canvas", "Menu",
    "Scrollbar", "Listbox", "Text", "Checkbutton",
    "Radiobutton", "StringVar", "IntVar", "BooleanVar",
    "DoubleVar", "mainloop", "pack", "grid"
)

/** HWND and CreateWindowEx, MessageBox beside the sqlite3 words; GTK forms stay plain. (v0.1.276 UI and framework audit). */
internal val C_UI_WORDS = C_DB_WORDS + setOf(
    "HWND", "HINSTANCE", "WPARAM", "LPARAM",
    "LRESULT", "UINT", "CALLBACK", "CreateWindow",
    "CreateWindowEx", "MessageBox", "DefWindowProc", "RegisterClass",
    "RegisterClassEx", "ShowWindow", "UpdateWindow", "GetMessage",
    "TranslateMessage", "DispatchMessage", "PostQuitMessage"
)

/** QWidget and QApplication, QPushButton and SIGNAL beside the sqlite3 words; std stays plain. (v0.1.276 UI and framework audit). */
internal val CPLUSPLUS_UI_WORDS = CPLUSPLUS_DB_WORDS + setOf(
    "QWidget", "QApplication", "QMainWindow", "QPushButton",
    "QLabel", "QLineEdit", "QTextEdit", "QVBoxLayout",
    "QHBoxLayout", "QGridLayout", "QDialog", "QMessageBox",
    "QCheckBox", "QComboBox", "QListWidget", "QTableWidget",
    "SIGNAL", "SLOT", "emit", "HWND",
    "CreateWindow", "CreateWindowEx", "MessageBox", "DefWindowProc",
    "ShowWindow", "DispatchMessage"
)

/** UIViewController and UILabel, viewDidLoad beside NSManagedObject; AppKit forms stay plain. (v0.1.276 UI and framework audit). */
internal val OBJECTIVE_C_UI_WORDS = OBJECTIVE_C_DB_WORDS + setOf(
    "UIViewController", "UIView", "UILabel", "UIButton",
    "UITableView", "UICollectionView", "UITextField", "UIImageView",
    "UIScrollView", "UIStackView", "UIWindow", "UIApplication",
    "viewDidLoad", "viewWillAppear", "viewDidAppear", "addSubview",
    "presentViewController"
)

/** View and VStack, Text and Button beside NSManagedObjectContext; annotations already dye, body stays plain. (v0.1.276 UI and framework audit). */
internal val SWIFT_UI_WORDS = SWIFT_DB_WORDS + setOf(
    "View", "VStack", "HStack", "ZStack",
    "Text", "Button", "Image", "List",
    "NavigationStack", "NavigationView", "ScrollView", "TextField",
    "Toggle", "Picker", "Spacer", "Divider",
    "State", "Binding", "StateObject", "ObservedObject",
    "EnvironmentObject", "Published", "Environment", "FocusState",
    "UIViewController", "UIView", "UILabel", "UIButton",
    "viewDidLoad", "addSubview"
)

/** Form and TextBox, InitializeComponent and StackPanel beside SqlConnection; MAUI and Blazor forms stay plain. (v0.1.276 UI and framework audit). */
internal val CSHARP_UI_WORDS = CSHARP_DB_WORDS + setOf(
    "Form", "Button", "TextBox", "Label",
    "Panel", "CheckBox", "RadioButton", "ComboBox",
    "ListBox", "PictureBox", "MenuStrip", "ToolStrip",
    "StatusStrip", "InitializeComponent", "MessageBox", "Application",
    "Control", "UserControl", "Window", "Grid",
    "StackPanel", "TextBlock", "Canvas", "Border",
    "DockPanel", "WrapPanel"
)

/** Widget and StatelessWidget, MaterialApp and Scaffold beside openDatabase. (v0.1.276 UI and framework audit). */
internal val DART_UI_WORDS = DART_DB_WORDS + setOf(
    "Widget", "StatelessWidget", "StatefulWidget", "State",
    "BuildContext", "MaterialApp", "Scaffold", "AppBar",
    "Text", "Container", "Column", "Row",
    "Center", "Padding", "SizedBox", "ListView",
    "GridView", "Icon", "Image", "TextField",
    "ElevatedButton", "TextButton", "IconButton", "FloatingActionButton",
    "Drawer", "Card", "ListTile", "ThemeData",
    "Colors", "EdgeInsets", "BoxDecoration", "Navigator",
    "build", "setState", "initState", "dispose",
    "didChangeDependencies", "runApp", "showDialog", "createState"
)

/** Stage and Scene, VBox and BorderPane beside Connection. (v0.1.276 UI and framework audit). */
internal val SCALA_UI_WORDS = SCALA_DB_WORDS + setOf(
    "Stage", "Scene", "PrimaryStage", "JFXApp",
    "JFXApp3", "Button", "Label", "TextField",
    "TextArea", "CheckBox", "ComboBox", "ListView",
    "TableView", "VBox", "HBox", "BorderPane",
    "StackPane", "GridPane", "AnchorPane", "FlowPane",
    "TilePane", "ScrollPane", "TabPane"
)

/** Log and Timber, LoggerFactory and getLogger beside remember; single-letter methods stay plain. (v0.1.277 logging audit). */
internal val KOTLIN_LOG_WORDS = KOTLIN_UI_WORDS + setOf(
    "Log", "Timber", "LoggerFactory", "getLogger",
    "Logger", "info", "debug", "warn",
    "trace", "warning", "severe", "fine"
)

/** Log and LoggerFactory, getLogger and info beside Activity; LogManager stays plain. (v0.1.277 logging audit). */
internal val JAVA_LOG_WORDS = JAVA_UI_WORDS + setOf(
    "Log", "Timber", "LoggerFactory", "getLogger",
    "Logger", "info", "debug", "warn",
    "trace", "warning", "severe", "fine"
)

/** info and warn, table and timeEnd beside console; TypeScript inherits, winston and pino forms stay plain. (v0.1.277 logging audit). */
internal val JAVASCRIPT_LOG_WORDS = JAVASCRIPT_UI_WORDS + setOf(
    "info", "warn", "error", "debug",
    "trace", "table", "time", "timeEnd",
    "count", "group", "groupEnd"
)

/** getLogger and basicConfig, critical and exception beside Tk; module names stay plain. (v0.1.277 logging audit). */
internal val PYTHON_LOG_WORDS = PYTHON_UI_WORDS + setOf(
    "getLogger", "basicConfig", "debug", "info",
    "warning", "error", "critical", "exception",
    "set_trace", "warn"
)

/** Panic and slog, Info and Warn beside Query; New stays plain. (v0.1.277 logging audit). */
internal val GO_LOG_WORDS = GO_DB_WORDS + setOf(
    "Panic", "Panicf", "Print", "slog",
    "Info", "Warn", "Debug"
)

/** syslog and openlog, closelog beside printf; level constants stay plain. (v0.1.277 logging audit). */
internal val C_LOG_WORDS = C_UI_WORDS + setOf(
    "syslog", "openlog", "closelog"
)

/** spdlog and info, warn and critical beside QWidget; glog forms stay plain. (v0.1.277 logging audit). */
internal val CPLUSPLUS_LOG_WORDS = CPLUSPLUS_UI_WORDS + setOf(
    "spdlog", "info", "warn", "error",
    "debug", "trace", "critical"
)

/** os_log and os_log_error beside NSLog. (v0.1.277 logging audit). */
internal val OBJECTIVE_C_LOG_WORDS = OBJECTIVE_C_UI_WORDS + setOf(
    "os_log", "os_log_info", "os_log_debug", "os_log_error",
    "os_log_fault"
)

/** dump and NSLog, Logger and os_log beside VStack; labels stay plain. (v0.1.277 logging audit). */
internal val SWIFT_LOG_WORDS = SWIFT_UI_WORDS + setOf(
    "dump", "NSLog", "Logger", "info",
    "debug", "error", "warning", "os_log"
)

/** LogInformation and ILogger beside Form; Serilog forms stay plain. (v0.1.277 logging audit). */
internal val CSHARP_LOG_WORDS = CSHARP_UI_WORDS + setOf(
    "LogInformation", "LogWarning", "LogError", "LogDebug",
    "LogTrace", "LogCritical", "ILogger"
)

/** error_log and var_export, trigger_error beside PDO; Monolog forms stay plain. (v0.1.277 logging audit). */
internal val PHP_LOG_WORDS = PHP_DB_WORDS + setOf(
    "error_log", "var_export", "trigger_error"
)

/** Logger and pp, info and debug beside ApplicationRecord; Rails forms stay plain. (v0.1.277 logging audit). */
internal val RUBY_LOG_WORDS = RUBY_DB_WORDS + setOf(
    "Logger", "info", "error", "debug",
    "pp"
)

/** traceback and getinfo beside coroutine words. (v0.1.277 logging audit). */
internal val LUA_LOG_WORDS = LUA_EVENT_WORDS + setOf(
    "traceback", "getinfo"
)

/** debugPrint beside print; Logger forms stay plain. (v0.1.277 logging audit). */
internal val DART_LOG_WORDS = DART_UI_WORDS + setOf(
    "debugPrint"
)

/** trace and traceShow, Debug and Trace beside query_. (v0.1.277 logging audit). */
internal val HASKELL_LOG_WORDS = HASKELL_DB_WORDS + setOf(
    "trace", "traceShow", "traceM", "traceId",
    "Debug", "Trace"
)

/** Logger and warning, info and debug beside Ecto; dbg stays plain. (v0.1.277 logging audit). */
internal val ELIXIR_LOG_WORDS = ELIXIR_DB_WORDS + setOf(
    "Logger", "info", "warning", "error",
    "debug"
)

/** KClass and javaClass, getDeclaredMethod and Proxy beside Log; package names stay plain. (v0.1.278 reflection audit). */
internal val KOTLIN_REFL_WORDS = KOTLIN_LOG_WORDS + setOf(
    "Class", "KClass", "javaClass", "forName",
    "getDeclaredMethod", "getDeclaredField", "getDeclaredConstructor", "getMethod",
    "getField", "getConstructor", "invoke", "Method",
    "Field", "Constructor", "Proxy", "newProxyInstance",
    "members", "declaredMembers", "primaryConstructor", "annotations",
    "memberProperties", "memberFunctions"
)

/** forName and getDeclaredMethod, invoke and Proxy beside Log. (v0.1.278 reflection audit). */
internal val JAVA_REFL_WORDS = JAVA_LOG_WORDS + setOf(
    "forName", "getClass", "getDeclaredMethod", "getDeclaredField",
    "getDeclaredConstructor", "getMethod", "getField", "getConstructor",
    "invoke", "newInstance", "Method", "Field",
    "Constructor", "Proxy", "newProxyInstance", "isInstance"
)

/** Reflect and Proxy, ownKeys and freeze beside console; TypeScript inherits. (v0.1.278 reflection audit). */
internal val JAVASCRIPT_REFL_WORDS = JAVASCRIPT_LOG_WORDS + setOf(
    "Reflect", "Proxy", "has", "apply",
    "construct", "ownKeys", "getOwnPropertyDescriptor", "defineProperty",
    "defineProperties", "freeze", "seal", "isFrozen",
    "isSealed", "preventExtensions", "getPrototypeOf", "setPrototypeOf",
    "getOwnPropertyNames", "getOwnPropertySymbols"
)

/** signature and getmembers, ismodule beside getLogger; module and dunder forms stay plain. (v0.1.278 reflection audit). */
internal val PYTHON_REFL_WORDS = PYTHON_LOG_WORDS + setOf(
    "signature", "getmembers", "ismodule", "isclass",
    "isfunction", "ismethod", "getsource", "getfullargspec"
)

/** ValueOf and TypeOf, Kind and Call beside slog; package name and New stay plain. (v0.1.278 reflection audit). */
internal val GO_REFL_WORDS = GO_LOG_WORDS + setOf(
    "ValueOf", "TypeOf", "Kind", "Method",
    "Field", "Call", "Elem", "NumField",
    "NumMethod", "CanSet", "MethodByName", "FieldByName"
)

/** TypeId and Any, type_name beside Connection; is stays plain. (v0.1.278 reflection audit). */
internal val RUST_REFL_WORDS = RUST_DB_WORDS + setOf(
    "TypeId", "Any", "type_name", "downcast_ref",
    "downcast"
)

/** type_info beside spdlog and typeid. (v0.1.278 reflection audit). */
internal val CPLUSPLUS_REFL_WORDS = CPLUSPLUS_LOG_WORDS + setOf(
    "type_info"
)

/** NSClassFromString and respondsToSelector, performSelector beside NSLog. (v0.1.278 reflection audit). */
internal val OBJECTIVE_C_REFL_WORDS = OBJECTIVE_C_LOG_WORDS + setOf(
    "NSClassFromString", "NSSelectorFromString", "respondsToSelector", "performSelector",
    "performSelectorOnMainThread", "NSStringFromClass", "NSStringFromSelector", "class_getInstanceMethod"
)

/** Mirror and children, subjectType beside Logger; type form stays plain. (v0.1.278 reflection audit). */
internal val SWIFT_REFL_WORDS = SWIFT_LOG_WORDS + setOf(
    "Mirror", "children", "displayStyle", "subjectType",
    "superclassMirror", "NSClassFromString", "NSSelectorFromString", "responds"
)

/** GetType and Activator, MethodInfo and Assembly beside LogInformation. (v0.1.278 reflection audit). */
internal val CSHARP_REFL_WORDS = CSHARP_LOG_WORDS + setOf(
    "GetType", "GetMethod", "GetProperty", "GetField",
    "GetConstructor", "GetMethods", "GetProperties", "GetFields",
    "Activator", "CreateInstance", "MethodInfo", "PropertyInfo",
    "FieldInfo", "ConstructorInfo", "Assembly", "GetExecutingAssembly",
    "Invoke", "MemberInfo", "BindingFlags"
)

/** ReflectionClass and get_class, method_exists beside error_log; stored lowercase. (v0.1.278 reflection audit). */
internal val PHP_REFL_WORDS = PHP_LOG_WORDS + setOf(
    "reflectionclass", "reflectionmethod", "reflectionproperty", "reflectionfunction",
    "reflectionobject", "reflectionparameter", "get_class", "get_parent_class",
    "method_exists", "property_exists", "call_user_func", "call_user_func_array",
    "class_exists", "function_exists"
)

/** send and public_send, method_missing and const_get beside Logger. (v0.1.278 reflection audit). */
internal val RUBY_REFL_WORDS = RUBY_LOG_WORDS + setOf(
    "send", "public_send", "respond_to", "methods",
    "instance_variables", "method_missing", "const_get", "const_defined",
    "instance_variable_get", "instance_variable_set", "define_singleton_method", "singleton_methods",
    "class_eval", "instance_eval"
)

/** runtimeType and noSuchMethod beside debugPrint; mirrors forms stay plain. (v0.1.278 reflection audit). */
internal val DART_REFL_WORDS = DART_LOG_WORDS + setOf(
    "runtimeType", "noSuchMethod", "Invocation"
)

/** metaClass and GroovyObject, invokeMethod beside Sql. (v0.1.278 reflection audit). */
internal val GROOVY_REFL_WORDS = GROOVY_DB_WORDS + setOf(
    "metaClass", "GroovyObject", "invokeMethod", "getMetaClass",
    "setMetaClass", "ExpandoMetaClass", "Class", "forName"
)

/** Typeable and typeOf beside trace; cast and Template Haskell forms stay plain. (v0.1.278 reflection audit). */
internal val HASKELL_REFL_WORDS = HASKELL_LOG_WORDS + setOf(
    "Typeable", "typeOf", "typeRep"
)

/** apply and eval_string, Macro and Code beside Logger; expand stays plain. (v0.1.278 reflection audit). */
internal val ELIXIR_REFL_WORDS = ELIXIR_LOG_WORDS + setOf(
    "apply", "eval_string", "eval_quoted", "function_exported",
    "Macro", "Code"
)

/** Canvas and Paint, BitmapFactory and drawRect beside KClass; DrawScope stays plain. (v0.1.279 graphics audit). */
internal val KOTLIN_GFX_WORDS = KOTLIN_REFL_WORDS + setOf(
    "Canvas", "Paint", "Rect", "RectF",
    "Bitmap", "BitmapFactory", "Color", "drawRect",
    "drawCircle", "drawText", "drawLine", "drawBitmap",
    "drawPath", "drawOval", "drawArc", "parseColor",
    "decodeFile", "decodeResource", "decodeStream"
)

/** Canvas and Paint, BitmapFactory and drawRect beside forName. (v0.1.279 graphics audit). */
internal val JAVA_GFX_WORDS = JAVA_REFL_WORDS + setOf(
    "Canvas", "Paint", "Rect", "RectF",
    "Bitmap", "BitmapFactory", "Color", "drawRect",
    "drawCircle", "drawText", "drawLine", "drawBitmap",
    "drawPath", "drawOval", "drawArc", "parseColor",
    "decodeFile", "decodeResource", "decodeStream"
)

/** getContext and fillRect, Image and requestAnimationFrame beside Reflect; TypeScript inherits. (v0.1.279 graphics audit). */
internal val JAVASCRIPT_GFX_WORDS = JAVASCRIPT_REFL_WORDS + setOf(
    "CanvasRenderingContext2D", "WebGLRenderingContext", "OffscreenCanvas", "HTMLCanvasElement",
    "HTMLVideoElement", "HTMLAudioElement", "Image", "Audio",
    "getContext", "fillRect", "strokeRect", "clearRect",
    "beginPath", "closePath", "moveTo", "lineTo",
    "arc", "stroke", "fill", "fillText",
    "drawImage", "clearColor", "drawArrays", "requestAnimationFrame",
    "createLinearGradient", "measureText"
)

/** Image and ImageDraw beside signature; matplotlib and pygame forms stay plain. (v0.1.279 graphics audit). */
internal val PYTHON_GFX_WORDS = PYTHON_REFL_WORDS + setOf(
    "Image", "ImageDraw", "ImageFont", "ImageFilter",
    "ImageOps"
)

/** NewRGBA and RGBA, Point and Draw beside ValueOf; package names and gg forms stay plain. (v0.1.279 graphics audit). */
internal val GO_GFX_WORDS = GO_REFL_WORDS + setOf(
    "NewRGBA", "NewNRGBA", "NewGray", "NewPaletted",
    "RGBA", "NRGBA", "RGBA64", "Gray",
    "Paletted", "Point", "Rectangle", "Draw",
    "RGBAModel", "GrayModel", "Bounds"
)

/** glBegin and glDrawArrays, SDL_Init beside syslog; cairo and stb forms stay plain. (v0.1.279 graphics audit). */
internal val C_GFX_WORDS = C_LOG_WORDS + setOf(
    "glBegin", "glEnd", "glVertex2f", "glVertex3f",
    "glVertex2i", "glClear", "glClearColor", "glDrawArrays",
    "glDrawElements", "glViewport", "glColor3f", "glColor4f",
    "glMatrixMode", "glLoadIdentity", "glGenBuffers", "glBindBuffer",
    "glEnable", "glDisable", "SDL_Init", "SDL_Quit",
    "SDL_CreateWindow", "SDL_CreateRenderer", "SDL_Window", "SDL_Renderer",
    "SDL_Surface", "SDL_Texture", "SDL_Event", "SDL_PollEvent",
    "SDL_RenderClear", "SDL_RenderPresent", "SDL_Delay"
)

/** glBegin and glDrawArrays, SDL_Init beside type_info; cairo and stb forms stay plain. (v0.1.279 graphics audit). */
internal val CPLUSPLUS_GFX_WORDS = CPLUSPLUS_REFL_WORDS + setOf(
    "glBegin", "glEnd", "glVertex2f", "glVertex3f",
    "glVertex2i", "glClear", "glClearColor", "glDrawArrays",
    "glDrawElements", "glViewport", "glColor3f", "glColor4f",
    "glMatrixMode", "glLoadIdentity", "glGenBuffers", "glBindBuffer",
    "glEnable", "glDisable", "SDL_Init", "SDL_Quit",
    "SDL_CreateWindow", "SDL_CreateRenderer", "SDL_Window", "SDL_Renderer",
    "SDL_Surface", "SDL_Texture", "SDL_Event", "SDL_PollEvent",
    "SDL_RenderClear", "SDL_RenderPresent", "SDL_Delay"
)

/** CGContextRef and UIImage, MTLDevice and AVPlayer beside NSClassFromString. (v0.1.279 graphics audit). */
internal val OBJECTIVE_C_GFX_WORDS = OBJECTIVE_C_REFL_WORDS + setOf(
    "CGContext", "CGContextRef", "CGPath", "CGPathRef",
    "CGContextFillRect", "CGContextSetFillColorWithColor", "CGPathCreateMutable", "UIGraphicsGetCurrentContext",
    "UIImage", "NSImage", "MTLDevice", "MTLCreateSystemDefaultDevice",
    "AVPlayer", "AVAudioPlayer", "imageNamed", "playerWithURL"
)

/** CGContext and CGPath, UIImage and AVPlayer beside Mirror. (v0.1.279 graphics audit). */
internal val SWIFT_GFX_WORDS = SWIFT_REFL_WORDS + setOf(
    "CGContext", "CGPath", "UIImage", "NSImage",
    "MTLDevice", "AVPlayer", "AVAudioPlayer"
)

/** Graphics and Bitmap, SKCanvas and SKPaint beside GetType; MediaPlayer stays plain. (v0.1.279 graphics audit). */
internal val CSHARP_GFX_WORDS = CSHARP_REFL_WORDS + setOf(
    "Graphics", "Bitmap", "Pen", "Brush",
    "Brushes", "FromImage", "DrawRectangle", "FillRectangle",
    "DrawLine", "FillEllipse", "DrawString", "SKCanvas",
    "SKPaint", "SKBitmap", "SKColor", "SKPath",
    "SKRect", "DrawRect", "DrawCircle"
)

/** imagecreate and imagepng, imagick beside reflectionclass; stored lowercase. (v0.1.279 graphics audit). */
internal val PHP_GFX_WORDS = PHP_REFL_WORDS + setOf(
    "imagecreate", "imagecreatetruecolor", "imagepng", "imagejpeg",
    "imagegif", "imagestring", "imagecolorallocate", "imagefilledrectangle",
    "imagedestroy", "imagick", "imagickdraw", "resizeimage",
    "writeimage", "cropimage", "thumbnailimage"
)

/** Canvas and Paint, CustomPaint and Color beside runtimeType. (v0.1.279 graphics audit). */
internal val DART_GFX_WORDS = DART_REFL_WORDS + setOf(
    "Canvas", "Paint", "Path", "Rect",
    "RRect", "Color", "CustomPaint", "CustomPainter",
    "drawRect", "drawCircle", "drawPath", "drawLine",
    "fromLTWH"
)

/** orEmpty and isNullOrEmpty beside Canvas; let stays plain. (v0.1.281 null-safety audit). */
internal val KOTLIN_OPT_WORDS = KOTLIN_GFX_WORDS + setOf(
    "orEmpty", "isNullOrEmpty", "isNullOrBlank"
)

/** ofNullable and orElse, Objects and requireNonNull beside Canvas; of and empty stay plain. (v0.1.281 null-safety audit). */
internal val JAVA_OPT_WORDS = JAVA_GFX_WORDS + setOf(
    "ofNullable", "orElse", "orElseGet", "orElseThrow",
    "isPresent", "isEmpty", "ifPresent", "ifPresentOrElse",
    "Objects", "requireNonNull", "nonNull", "isNull"
)

/** NonNullable and Awaited, ReturnType and Parameters beside ReadonlyArray. (v0.1.281 null-safety audit). */
internal val TYPESCRIPT_OPT_WORDS = TYPESCRIPT_COLLECTION_WORDS + setOf(
    "NonNullable", "Exclude", "Extract", "Awaited",
    "ReturnType", "Parameters", "ConstructorParameters", "InstanceType",
    "Uppercase", "Lowercase", "Capitalize", "Uncapitalize",
    "ThisType", "NoInfer"
)

/** unwrap and expect, is_some and unwrap_or beside TypeId. (v0.1.281 null-safety audit). */
internal val RUST_OPT_WORDS = RUST_REFL_WORDS + setOf(
    "unwrap", "expect", "is_some", "is_none",
    "unwrap_or", "unwrap_or_else", "ok_or", "is_ok",
    "is_err"
)

/** getOrElse and orElse, isDefined and Null beside Stage. (v0.1.281 null-safety audit). */
internal val SCALA_OPT_WORDS = SCALA_UI_WORDS + setOf(
    "getOrElse", "orElse", "isDefined", "isEmpty",
    "Null"
)

/** fromMaybe and isJust, catMaybes and mapMaybe beside Typeable. (v0.1.281 null-safety audit). */
internal val HASKELL_OPT_WORDS = HASKELL_REFL_WORDS + setOf(
    "fromMaybe", "isJust", "isNothing", "catMaybes",
    "mapMaybe", "listToMaybe", "maybeToList"
)

/** success and failure, none beside CGContext. (v0.1.281 null-safety audit). */
internal val SWIFT_OPT_WORDS = SWIFT_GFX_WORDS + setOf(
    "success", "failure", "none"
)

/** Nullable and HasValue, GetValueOrDefault and DBNull beside Graphics; Value stays plain. (v0.1.281 null-safety audit). */
internal val CSHARP_OPT_WORDS = CSHARP_GFX_WORDS + setOf(
    "Nullable", "HasValue", "GetValueOrDefault", "DBNull"
)

/** optional and nullopt, expected and has_value beside glBegin; value stays plain. (v0.1.281 null-safety audit). */
internal val CPLUSPLUS_OPT_WORDS = CPLUSPLUS_GFX_WORDS + setOf(
    "optional", "nullopt", "expected", "unexpected",
    "variant", "any", "monostate", "has_value",
    "value_or", "holds_alternative", "get_if"
)

/** Nil and NSNull beside CGContextRef; null stays plain. (v0.1.281 null-safety audit). */
internal val OBJECTIVE_C_OPT_WORDS = OBJECTIVE_C_GFX_WORDS + setOf(
    "Nil", "NSNull"
)

/** presence and blank, NilClass and dig beside send; itself stays plain. (v0.1.281 null-safety audit). */
internal val RUBY_OPT_WORDS = RUBY_REFL_WORDS + setOf(
    "presence", "blank", "present", "empty",
    "NilClass", "dig"
)

/** ISNULL and NVL, DECODE and NULLS beside ROW_NUMBER. (v0.1.281 null-safety audit). */
internal val SQL_OPT_FUNCTIONS = SQL_DB_FUNCTIONS + setOf(
    "ISNULL", "NVL", "NVL2", "DECODE",
    "NULLS"
)

/** CSS-wide keywords in declaration values; ordinary values stay plain. (v0.1.281 null-safety audit). */
internal val CSS_OPT_WORDS = setOf(
    "none", "initial", "inherit", "unset",
    "revert", "revert-layer"
)

/** sequence and yield, asSequence and Iterator beside orEmpty. (v0.1.283 functional audit). */
internal val KOTLIN_FN_WORDS = KOTLIN_OPT_WORDS + setOf(
    "sequence", "yield", "yieldAll", "asSequence",
    "iterator", "Iterator", "asIterable", "generateSequence",
    "emptySequence", "withIndex", "associateBy", "MutableIterator",
    "ListIterator", "hasNext", "next", "listIterator"
)

/** Iterator and hasNext, Collectors and IntStream beside ofNullable; sum stays plain. (v0.1.283 functional audit). */
internal val JAVA_FN_WORDS = JAVA_OPT_WORDS + setOf(
    "Iterator", "iterator", "hasNext", "next",
    "Collectors", "IntStream", "LongStream", "DoubleStream",
    "Spliterator", "spliterator", "forEachRemaining", "reduce",
    "groupingBy", "joining", "toMap", "toSet",
    "counting", "summingInt", "range"
)

/** iterator and next beside getContext; done and value stay plain. (v0.1.283 functional audit). */
internal val JAVASCRIPT_FN_WORDS = JAVASCRIPT_GFX_WORDS + setOf(
    "iterator", "next", "asyncIterator"
)

/** Iterator and Iterable, IteratorResult beside NonNullable. (v0.1.283 functional audit). */
internal val TYPESCRIPT_FN_WORDS = TYPESCRIPT_OPT_WORDS + setOf(
    "Iterator", "Iterable", "IteratorResult", "AsyncIterator",
    "AsyncIterable"
)

/** chain and islice, groupby and accumulate beside Image; module names stay plain. (v0.1.283 functional audit). */
internal val PYTHON_FN_WORDS = PYTHON_GFX_WORDS + setOf(
    "chain", "islice", "groupby", "accumulate",
    "permutations", "combinations", "product", "cycle",
    "repeat", "partial", "reduce"
)

/** iter_mut and enumerate, zip and chain beside unwrap; empty stays plain. (v0.1.283 functional audit). */
internal val RUST_FN_WORDS = RUST_OPT_WORDS + setOf(
    "iter_mut", "enumerate", "zip", "chain",
    "take", "skip", "count", "sum",
    "any", "all", "find", "flat_map",
    "rev", "cloned", "copied", "Iterator",
    "next", "peekable", "step_by", "partition",
    "min", "max", "position", "nth",
    "last", "once", "repeat"
)

/** flatMap and foldRight, zipWithIndex and LazyList beside getOrElse; view stays plain. (v0.1.283 functional audit). */
internal val SCALA_FN_WORDS = SCALA_OPT_WORDS + setOf(
    "flatMap", "foldRight", "zipWithIndex", "iterator",
    "Iterator", "sortBy", "LazyList", "continually",
    "unfold"
)

/** cycle and unfoldr, scanl1 and zip3 beside fromMaybe. (v0.1.283 functional audit). */
internal val HASKELL_FN_WORDS = HASKELL_OPT_WORDS + setOf(
    "cycle", "unfoldr", "scanl1", "zip3",
    "intersperse", "intercalate"
)

/** inject and each_with_index, flat_map and Enumerator beside presence. (v0.1.283 functional audit). */
internal val RUBY_FN_WORDS = RUBY_OPT_WORDS + setOf(
    "inject", "each_with_index", "each_with_object", "flat_map",
    "group_by", "any", "all", "find",
    "collect", "each_slice", "each_cons", "lazy",
    "to_enum", "Enumerator", "sum", "min_by",
    "max_by"
)

/** compactMap and flatMap, forEach and enumerated beside success. (v0.1.283 functional audit). */
internal val SWIFT_FN_WORDS = SWIFT_OPT_WORDS + setOf(
    "compactMap", "flatMap", "forEach", "reversed",
    "enumerated", "dropFirst", "makeIterator", "next",
    "AnySequence"
)

/** iterator and Iterator, whereType and followedBy beside Canvas. (v0.1.283 functional audit). */
internal val DART_FN_WORDS = DART_GFX_WORDS + setOf(
    "iterator", "Iterator", "whereType", "followedBy",
    "cast"
)

/** Aggregate and IEnumerator, MoveNext and SelectMany beside Nullable. (v0.1.283 functional audit). */
internal val CSHARP_FN_WORDS = CSHARP_OPT_WORDS + setOf(
    "Aggregate", "IEnumerator", "GetEnumerator", "MoveNext",
    "SelectMany", "Enumerable", "Range", "Zip",
    "GetAsyncEnumerator", "MoveNextAsync", "Cast", "OfType"
)

/** iterator_to_array and array_walk, iterator and traversable beside imagecreate; stored lowercase. (v0.1.283 functional audit). */
internal val PHP_FN_WORDS = PHP_GFX_WORDS + setOf(
    "iterator_to_array", "array_walk", "array_column", "iterator",
    "traversable", "iteratoraggregate", "arrayiterator"
)

/** Stream and each, with_index and flat_map beside apply. (v0.1.283 functional audit). */
internal val ELIXIR_FN_WORDS = ELIXIR_REFL_WORDS + setOf(
    "Stream", "each", "zip", "with_index",
    "flat_map", "into", "iterate", "cycle",
    "repeatedly", "unfold", "frequencies"
)

/** eachWithIndex and any, every and sum beside metaClass. (v0.1.283 functional audit). */
internal val GROOVY_FN_WORDS = GROOVY_REFL_WORDS + setOf(
    "eachWithIndex", "any", "every", "sum"
)

/** cbegin and cend, advance and distance beside optional. (v0.1.283 functional audit). */
internal val CPLUSPLUS_FN_WORDS = CPLUSPLUS_OPT_WORDS + setOf(
    "cbegin", "cend", "rbegin", "rend",
    "advance", "distance", "for_each", "copy",
    "views", "iterator", "const_iterator", "back_inserter",
    "make_move_iterator", "ranges"
)

/** enumerateObjectsUsingBlock and NSEnumerator beside Nil. (v0.1.283 functional audit). */
internal val OBJECTIVE_C_FN_WORDS = OBJECTIVE_C_OPT_WORDS + setOf(
    "enumerateObjectsUsingBlock", "enumerateKeysAndObjectsUsingBlock", "NSEnumerator", "objectEnumerator",
    "nextObject", "reverseObjectEnumerator"
)

/** vsprintf and vprintf, asprintf and dprintf beside printf. (v0.1.284 formatting audit). */
internal val C_FMT_WORDS = C_GFX_WORDS + setOf(
    "vsprintf", "vprintf", "vsnprintf", "vfprintf",
    "vscanf", "vfscanf", "vsscanf", "asprintf",
    "dprintf"
)

/** setw and setprecision, fixed and format beside cbegin; std stays plain. (v0.1.284 formatting audit). */
internal val CPLUSPLUS_FMT_WORDS = CPLUSPLUS_FN_WORDS + setOf(
    "sscanf", "vsprintf", "vprintf", "vsnprintf",
    "vfprintf", "format", "vformat", "format_to",
    "print", "println", "to_chars", "setw",
    "setprecision", "setfill", "fixed", "scientific",
    "hex", "dec", "oct", "left",
    "right", "internal", "boolalpha", "noboolalpha",
    "showpoint", "noshowpoint", "showpos", "noshowpos",
    "showbase", "noshowbase", "uppercase", "nouppercase",
    "skipws", "noskipws", "unitbuf", "nounitbuf",
    "flush", "ends", "ws"
)

/** Formatter and formatted, MessageFormat beside Iterator. (v0.1.284 formatting audit). */
internal val JAVA_FMT_WORDS = JAVA_FN_WORDS + setOf(
    "Formatter", "formatted", "MessageFormat", "NumberFormat",
    "DecimalFormat", "ofPattern"
)

/** toFixed and toPrecision, toLocaleString beside iterator; format stays plain. (v0.1.284 formatting audit). */
internal val JAVASCRIPT_FMT_WORDS = JAVASCRIPT_FN_WORDS + setOf(
    "toFixed", "toPrecision", "toExponential", "toLocaleString",
    "toLocaleDateString", "toLocaleTimeString", "NumberFormat"
)

/** Sprint and Appendf, Scanf beside Sprintf; fmt stays plain. (v0.1.284 formatting audit). */
internal val GO_FMT_WORDS = GO_GFX_WORDS + setOf(
    "Sprint", "Sprintln", "Fprint", "Appendf",
    "Scanf", "Sscanf", "Fscanf"
)

/** localizedStringWithFormat and NumberFormatter beside compactMap; format label stays plain. (v0.1.284 formatting audit). */
internal val SWIFT_FMT_WORDS = SWIFT_FN_WORDS + setOf(
    "localizedStringWithFormat", "NumberFormatter", "MeasurementFormatter", "ByteCountFormatter"
)

/** FormattableString and CultureInfo, AppendFormat beside Aggregate. (v0.1.284 formatting audit). */
internal val CSHARP_FMT_WORDS = CSHARP_FN_WORDS + setOf(
    "FormattableString", "Invariant", "CultureInfo", "InvariantCulture",
    "AppendFormat"
)

/** vsprintf and number_format, fprintf beside sprintf; stored lowercase. (v0.1.284 formatting audit). */
internal val PHP_FMT_WORDS = PHP_FN_WORDS + setOf(
    "vsprintf", "vprintf", "number_format", "money_format",
    "fprintf"
)

/** format beside inject; Kernel stays plain. (v0.1.284 formatting audit). */
internal val RUBY_FMT_WORDS = RUBY_FN_WORDS + setOf(
    "format"
)

/** format beside Stream. (v0.1.284 formatting audit). */
internal val ELIXIR_FMT_WORDS = ELIXIR_FN_WORDS + setOf(
    "format"
)

/** toStringAsFixed and toRadixString beside iterator; NumberFormat stays plain. (v0.1.284 formatting audit). */
internal val DART_FMT_WORDS = DART_FN_WORDS + setOf(
    "toStringAsFixed", "toStringAsPrecision", "toStringAsExponential", "toRadixString"
)

/** format and formatted beside flatMap. (v0.1.284 formatting audit). */
internal val SCALA_FMT_WORDS = SCALA_FN_WORDS + setOf(
    "format", "formatted"
)

/** hPrintf beside cycle; Printf module stays plain. (v0.1.284 formatting audit). */
internal val HASKELL_FMT_WORDS = HASKELL_FN_WORDS + setOf(
    "hPrintf"
)

/** sprintf and format beside eachWithIndex. (v0.1.284 formatting audit). */
internal val GROOVY_FMT_WORDS = GROOVY_FN_WORDS + setOf(
    "sprintf", "format"
)

/** initWithFormat and NSNumberFormatter beside enumerateObjectsUsingBlock. (v0.1.284 formatting audit). */
internal val OBJECTIVE_C_FMT_WORDS = OBJECTIVE_C_FN_WORDS + setOf(
    "initWithFormat", "localizedStringWithFormat", "NSNumberFormatter"
)

/** FORMAT and TO_CHAR, FORMATMESSAGE beside ISNULL. (v0.1.284 formatting audit). */
internal val SQL_FMT_FUNCTIONS = SQL_OPT_FUNCTIONS + setOf(
    "FORMAT", "TO_CHAR", "FORMATMESSAGE"
)

/** Comparable and compareTo, sortedDescending and binarySearch beside sorted. (v0.1.285 ordering audit). */
internal val KOTLIN_ORD_WORDS = KOTLIN_FN_WORDS + setOf(
    "Comparable", "compareTo", "compareBy", "compareByDescending",
    "sortedDescending", "sortedByDescending", "shuffled", "shuffle",
    "binarySearch", "coerceIn", "coerceAtLeast", "coerceAtMost",
    "minBy", "maxBy", "minWith", "maxWith",
    "minOrNull", "maxOrNull", "minByOrNull", "maxByOrNull"
)

/** Comparable and Comparator, reverse and shuffle beside Collections. (v0.1.285 ordering audit). */
internal val JAVA_ORD_WORDS = JAVA_FMT_WORDS + setOf(
    "Comparable", "Comparator", "compareTo", "compare",
    "comparing", "reverse", "shuffle", "naturalOrder",
    "reverseOrder", "nullsFirst", "nullsLast"
)

/** cmp_to_key beside sorted; functools stays plain. (v0.1.285 ordering audit). */
internal val PYTHON_ORD_WORDS = PYTHON_FN_WORDS + setOf(
    "cmp_to_key"
)

/** Ord and cmp, sort_unstable and binary_search beside sort. (v0.1.285 ordering audit). */
internal val RUST_ORD_WORDS = RUST_FN_WORDS + setOf(
    "Ord", "PartialOrd", "Ordering", "cmp",
    "partial_cmp", "total_cmp", "sort_by", "sort_by_key",
    "sort_unstable", "sort_unstable_by", "sort_unstable_by_key", "reverse",
    "binary_search", "clamp", "is_sorted"
)

/** Ordering and Ordered, sortWith and reverse beside sorted. (v0.1.285 ordering audit). */
internal val SCALA_ORD_WORDS = SCALA_FMT_WORDS + setOf(
    "Ordering", "Ordered", "compare", "sortWith",
    "reverse", "reverseIterator"
)

/** Ord and compare, sortBy and sortOn beside sort. (v0.1.285 ordering audit). */
internal val HASKELL_ORD_WORDS = HASKELL_FMT_WORDS + setOf(
    "Ord", "compare", "comparing", "sortBy",
    "sortOn", "min", "max"
)

/** reverse and shuffle, min and max beside sort. (v0.1.285 ordering audit). */
internal val RUBY_ORD_WORDS = RUBY_FMT_WORDS + setOf(
    "reverse", "min", "max", "shuffle"
)

/** Comparable and sort, shuffled and reverse beside sorted. (v0.1.285 ordering audit). */
internal val SWIFT_ORD_WORDS = SWIFT_FMT_WORDS + setOf(
    "Comparable", "sort", "shuffled", "shuffle",
    "reverse"
)

/** IComparable and IComparer, Reverse and BinarySearch beside Sort. (v0.1.285 ordering audit). */
internal val CSHARP_ORD_WORDS = CSHARP_FMT_WORDS + setOf(
    "IComparable", "IComparer", "Comparer", "StringComparer",
    "CompareTo", "Compare", "Reverse", "BinarySearch"
)

/** uasort and uksort, natsort beside sort; stored lowercase. (v0.1.285 ordering audit). */
internal val PHP_ORD_WORDS = PHP_FMT_WORDS + setOf(
    "uasort", "uksort", "natsort", "natcasesort",
    "array_multisort"
)

/** sort_by and reverse, shuffle beside Enum sort. (v0.1.285 ordering audit). */
internal val ELIXIR_ORD_WORDS = ELIXIR_FMT_WORDS + setOf(
    "sort_by", "reverse", "shuffle", "min_by",
    "max_by"
)

/** Comparable and compareTo, shuffle and reversed beside sort. (v0.1.285 ordering audit). */
internal val DART_ORD_WORDS = DART_FMT_WORDS + setOf(
    "Comparable", "compareTo", "compare", "shuffle",
    "reversed"
)

/** reverse and toSorted, shuffled beside sort. (v0.1.285 ordering audit). */
internal val GROOVY_ORD_WORDS = GROOVY_FMT_WORDS + setOf(
    "reverse", "toSorted", "shuffled"
)

/** Slice and Search, Ints and Stable beside Sort; sort package stays plain. (v0.1.285 ordering audit). */
internal val GO_ORD_WORDS = GO_FMT_WORDS + setOf(
    "Slice", "SliceStable", "SliceIsSorted", "Search",
    "SearchInts", "SearchStrings", "Ints", "Strings",
    "Float64s", "Stable", "IsSorted"
)

/** qsort_r beside qsort. (v0.1.285 ordering audit). */
internal val C_ORD_WORDS = C_FMT_WORDS + setOf(
    "qsort_r"
)

/** stable_sort and lower_bound, clamp and min beside sort; std stays plain. (v0.1.285 ordering audit). */
internal val CPLUSPLUS_ORD_WORDS = CPLUSPLUS_FMT_WORDS + setOf(
    "stable_sort", "partial_sort", "nth_element", "binary_search",
    "lower_bound", "upper_bound", "reverse", "shuffle",
    "min", "max", "clamp", "is_sorted",
    "min_element", "max_element", "minmax"
)

/** sortedArrayUsingComparator and compare beside NSArray. (v0.1.285 ordering audit). */
internal val OBJECTIVE_C_ORD_WORDS = OBJECTIVE_C_FMT_WORDS + setOf(
    "NSComparisonResult", "sortedArrayUsingComparator", "sortedArrayUsingSelector", "sortUsingComparator",
    "sortUsingSelector", "compare"
)

/** Random and UUID, nextInt and randomOrNull beside shuffled. (v0.1.286 random audit). */
internal val KOTLIN_RND_WORDS = KOTLIN_ORD_WORDS + setOf(
    "Random", "UUID", "nextInt", "nextDouble",
    "nextFloat", "nextBoolean", "nextLong", "nextBytes",
    "nextBits", "random", "randomOrNull", "randomUUID"
)

/** Random and ThreadLocalRandom, UUID and nextInt beside SecureRandom. (v0.1.286 random audit). */
internal val JAVA_RND_WORDS = JAVA_ORD_WORDS + setOf(
    "Random", "ThreadLocalRandom", "UUID", "randomUUID",
    "nextInt", "nextDouble", "nextBoolean", "nextFloat",
    "nextLong", "nextGaussian", "SplittableRandom", "nameUUIDFromBytes", "random"
)

/** randint and choice, uuid4 and UUID beside sorted; random and uuid modules stay plain. (v0.1.286 random audit). */
internal val PYTHON_RND_WORDS = PYTHON_ORD_WORDS + setOf(
    "randint", "randrange", "choice", "choices",
    "shuffle", "seed", "uniform", "sample",
    "uuid4", "uuid1", "uuid3", "uuid5",
    "UUID", "getrandbits", "randbytes", "gauss",
    "Random", "SystemRandom"
)

/** Math.random beside crypto randomUUID; TypeScript inherits. (v0.1.286 random audit). */
internal val JAVASCRIPT_RND_WORDS = JAVASCRIPT_FMT_WORDS + setOf(
    "random"
)

/** gen_range and choose, Uuid new_v4 beside thread_rng. (v0.1.286 random audit). */
internal val RUST_RND_WORDS = RUST_ORD_WORDS + setOf(
    "gen_range", "choose", "shuffle", "Uuid",
    "new_v4", "gen_bool", "gen_ratio", "choose_multiple",
    "from_entropy", "seed_from_u64"
)

/** Intn and Shuffle, Perm and Seed beside Sort; rand package stays plain. (v0.1.286 random audit). */
internal val GO_RND_WORDS = GO_ORD_WORDS + setOf(
    "Intn", "Float64", "Shuffle", "Int",
    "Perm", "NewSource", "Int31",
    "Int63", "Uint32", "Float32", "ExpFloat64",
    "NormFloat64", "Seed"
)

/** random and randomElement, UUID beside shuffled. (v0.1.286 random audit). */
internal val SWIFT_RND_WORDS = SWIFT_ORD_WORDS + setOf(
    "random", "randomElement", "UUID", "uuidString",
    "SystemRandomNumberGenerator", "arc4random", "arc4random_uniform"
)

/** nextInt and nextBool beside Random. (v0.1.286 random audit). */
internal val DART_RND_WORDS = DART_ORD_WORDS + setOf(
    "nextInt", "nextDouble", "nextBool"
)

/** Random and shuffle, UUID and alphanumeric beside sorted. (v0.1.286 random audit). */
internal val SCALA_RND_WORDS = SCALA_ORD_WORDS + setOf(
    "Random", "UUID", "randomUUID", "nextInt",
    "nextDouble", "shuffle", "alphanumeric", "nextBoolean",
    "nextFloat", "nextLong", "nextGaussian", "between"
)

/** randomRIO and newStdGen, StdGen beside sort. (v0.1.286 random audit). */
internal val HASKELL_RND_WORDS = HASKELL_ORD_WORDS + setOf(
    "randomRIO", "randomIO", "newStdGen", "mkStdGen",
    "getStdGen", "randomR", "uniformR", "randoms",
    "split", "StdGen"
)

/** sample and uuid, Random beside rand and SecureRandom. (v0.1.286 random audit). */
internal val RUBY_RND_WORDS = RUBY_ORD_WORDS + setOf(
    "sample", "uuid", "hex", "base64",
    "random_number", "Random"
)

/** Random and NewGuid, Next beside Guid. (v0.1.286 random audit). */
internal val CSHARP_RND_WORDS = CSHARP_ORD_WORDS + setOf(
    "Random", "NewGuid", "Next", "NextDouble",
    "Shared", "NextInt64", "NextSingle", "NextBytes",
    "GetInt32"
)

/** rand and mt_rand, uniqid beside random_int; stored lowercase. (v0.1.286 random audit). */
internal val PHP_RND_WORDS = PHP_ORD_WORDS + setOf(
    "rand", "mt_rand", "uniqid", "mt_srand",
    "srand", "array_rand", "lcg_value", "mt_getrandmax",
    "getrandmax"
)

/** math.random and randomseed beside math. (v0.1.286 random audit). */
internal val LUA_RND_WORDS = LUA_LOG_WORDS + setOf(
    "random", "randomseed"
)

/** uniform and random, seed beside Enum shuffle. (v0.1.286 random audit). */
internal val ELIXIR_RND_WORDS = ELIXIR_ORD_WORDS + setOf(
    "uniform", "random", "seed", "normal"
)

/** Random and UUID, nextInt and random beside SecureRandom. (v0.1.286 random audit). */
internal val GROOVY_RND_WORDS = GROOVY_ORD_WORDS + setOf(
    "Random", "UUID", "randomUUID", "nextInt",
    "nextDouble", "random"
)

/** rand and srand, RAND_MAX and arc4random beside qsort. (v0.1.286 random audit). */
internal val C_RND_WORDS = C_ORD_WORDS + setOf(
    "rand", "srand", "random", "srandom",
    "RAND_MAX", "arc4random", "arc4random_uniform"
)

/** mt19937 and random_device, distributions beside shuffle; std stays plain. (v0.1.286 random audit). */
internal val CPLUSPLUS_RND_WORDS = CPLUSPLUS_ORD_WORDS + setOf(
    "mt19937", "random_device", "uniform_int_distribution", "uniform_real_distribution",
    "default_random_engine", "seed_seq", "minstd_rand", "ranlux24",
    "ranlux48", "knuth_b", "bernoulli_distribution", "normal_distribution",
    "binomial_distribution", "poisson_distribution", "exponential_distribution", "generate_canonical"
)

/** arc4random and NSUUID, UUIDString beside NSArray. (v0.1.286 random audit). */
internal val OBJECTIVE_C_RND_WORDS = OBJECTIVE_C_ORD_WORDS + setOf(
    "arc4random", "arc4random_uniform", "NSUUID", "UUID",
    "UUIDString", "initWithUUIDString"
)

/** RAND and NEWID beside UUID and RANDOM. (v0.1.286 random audit). */
internal val SQL_RND_FUNCTIONS = SQL_FMT_FUNCTIONS + setOf(
    "RAND", "NEWID", "NEWSEQUENTIALID", "UUID_SHORT"
)

/** toPath and absolutePath, canonicalPath beside File and Path. (v0.1.287 path audit). */
internal val KOTLIN_PATH_WORDS = KOTLIN_RND_WORDS + setOf(
    "toPath", "absolutePath", "canonicalPath", "parentFile",
    "absoluteFile", "canonicalFile", "nameWithoutExtension", "extension",
    "resolve", "relativize", "toUri", "createTempFile",
    "createTempDirectory", "fileName"
)

/** URLEncoder and getFileName, toAbsolutePath beside Paths and Files. (v0.1.287 path audit). */
internal val JAVA_PATH_WORDS = JAVA_RND_WORDS + setOf(
    "URLEncoder", "URLDecoder", "getFileName", "getParent",
    "toAbsolutePath", "normalize", "resolve", "relativize",
    "toUri", "toFile", "getNameCount", "isAbsolute",
    "createTempFile", "createTempDirectory", "getHost", "getPath",
    "getPort", "getProtocol"
)

/** PurePath and quote, joinpath and suffix beside Path and urlparse; pathlib and urllib modules stay plain. (v0.1.287 path audit). */
internal val PYTHON_PATH_WORDS = PYTHON_RND_WORDS + setOf(
    "PurePath", "PurePosixPath", "quote", "unquote",
    "cwd", "joinpath", "with_suffix", "with_name",
    "suffix", "stem", "parts", "parents",
    "as_posix", "is_absolute", "relative_to", "resolve",
    "basename", "dirname", "abspath", "expanduser",
    "urljoin", "parse_qs", "parse_qsl", "urlencode",
    "urlunparse"
)

/** pathname and searchParams beside URL; TypeScript inherits. (v0.1.287 path audit). */
internal val JAVASCRIPT_PATH_WORDS = JAVASCRIPT_RND_WORDS + setOf(
    "pathname", "searchParams", "hostname"
)

/** canonicalize and file_name, with_extension beside Path and PathBuf. (v0.1.287 path audit). */
internal val RUST_PATH_WORDS = RUST_RND_WORDS + setOf(
    "canonicalize", "extension", "file_name", "file_stem",
    "with_extension", "with_file_name", "is_absolute", "is_relative",
    "strip_prefix", "to_path_buf", "read_dir", "ancestors",
    "components"
)

/** Clean and Ext, QueryEscape beside Join and Parse; filepath and url packages stay plain. (v0.1.287 path audit). */
internal val GO_PATH_WORDS = GO_RND_WORDS + setOf(
    "Clean", "Ext", "Base", "Dir",
    "Rel", "IsAbs", "VolumeName", "Glob",
    "WalkDir", "EvalSymlinks", "QueryEscape", "PathEscape",
    "QueryUnescape", "PathUnescape", "ParseRequestURI"
)

/** URLComponents and appendingPathComponent, pathExtension beside URL and FileManager. (v0.1.287 path audit). */
internal val SWIFT_PATH_WORDS = SWIFT_RND_WORDS + setOf(
    "URLComponents", "appendingPathComponent", "deletingLastPathComponent", "pathExtension",
    "lastPathComponent", "fileURLWithPath", "deletingPathExtension", "appendingPathExtension",
    "currentDirectoryPath", "homeDirectoryForCurrentUser", "temporaryDirectory"
)

/** pathSegments and toFilePath beside Uri and Directory. (v0.1.287 path audit). */
internal val DART_PATH_WORDS = DART_RND_WORDS + setOf(
    "pathSegments", "toFilePath", "queryParameters", "systemTemp"
)

/** Paths and Files, toAbsolutePath beside URI and File. (v0.1.287 path audit). */
internal val SCALA_PATH_WORDS = SCALA_RND_WORDS + setOf(
    "Paths", "Files", "toAbsolutePath", "normalize",
    "resolve", "getFileName", "getParent", "getCanonicalPath",
    "getAbsolutePath"
)

/** takeExtension and joinPath, normalise beside FilePath. (v0.1.287 path audit). */
internal val HASKELL_PATH_WORDS = HASKELL_RND_WORDS + setOf(
    "takeExtension", "takeDirectory", "joinPath", "takeFileName",
    "dropExtension", "replaceExtension", "splitPath", "normalise",
    "takeBaseName", "splitExtension", "takeDrive", "splitDirectories",
    "hasExtension", "isAbsolute", "isRelative", "makeRelative",
    "equalFilePath", "pathSeparator", "getHomeDirectory"
)

/** expand_path and basename, Pathname beside File and URI. (v0.1.287 path audit). */
internal val RUBY_PATH_WORDS = RUBY_RND_WORDS + setOf(
    "expand_path", "basename", "extname", "dirname",
    "absolute_path", "realpath", "getwd", "encode_www_form_component",
    "decode_www_form_component", "encode_www_form", "Pathname"
)

/** Combine and GetFileName, GetFullPath beside Path and Uri. (v0.1.287 path audit). */
internal val CSHARP_PATH_WORDS = CSHARP_RND_WORDS + setOf(
    "Combine", "GetFileName", "GetExtension", "GetDirectoryName",
    "GetFullPath", "GetFileNameWithoutExtension", "GetTempPath", "GetTempFileName",
    "ChangeExtension", "HasExtension", "IsPathRooted", "GetPathRoot",
    "GetParent", "AbsolutePath"
)

/** basename and parse_url, rawurlencode beside count; stored lowercase. (v0.1.287 path audit). */
internal val PHP_PATH_WORDS = PHP_RND_WORDS + setOf(
    "basename", "dirname", "pathinfo", "parse_url",
    "urlencode", "rawurlencode", "rawurldecode", "urldecode",
    "realpath", "parse_str", "http_build_query", "getcwd",
    "chdir", "directory_separator"
)

/** Path and URI, expand and basename beside File. (v0.1.287 path audit). */
internal val ELIXIR_PATH_WORDS = ELIXIR_RND_WORDS + setOf(
    "Path", "URI", "expand", "basename",
    "extname", "dirname", "absname", "relative_to",
    "wildcard", "encode_query", "cwd"
)

/** Paths and Files, canonicalPath beside File and URI. (v0.1.287 path audit). */
internal val GROOVY_PATH_WORDS = GROOVY_RND_WORDS + setOf(
    "Paths", "Files", "canonicalPath", "absolutePath",
    "parentFile", "fileName", "toAbsolutePath"
)

/** realpath and basename, PATH_MAX beside getenv. (v0.1.287 path audit). */
internal val C_PATH_WORDS = C_RND_WORDS + setOf(
    "realpath", "basename", "dirname", "PATH_MAX",
    "getcwd", "chdir"
)

/** path and canonical, parent_path beside filesystem; std stays plain. (v0.1.287 path audit). */
internal val CPLUSPLUS_PATH_WORDS = CPLUSPLUS_RND_WORDS + setOf(
    "path", "canonical", "absolute", "extension",
    "filename", "parent_path", "weakly_canonical", "relative",
    "proximate", "root_path", "relative_path", "is_absolute",
    "lexically_normal", "replace_extension", "stem"
)

/** fileURLWithPath and pathExtension, lastPathComponent beside NSURL. (v0.1.287 path audit). */
internal val OBJECTIVE_C_PATH_WORDS = OBJECTIVE_C_RND_WORDS + setOf(
    "fileURLWithPath", "pathExtension", "lastPathComponent", "stringByAppendingPathComponent",
    "stringByDeletingLastPathComponent", "stringByDeletingPathExtension", "stringByAppendingPathExtension", "NSHomeDirectory",
    "NSTemporaryDirectory"
)

/** Base64 and Charsets, UTF_8 beside encodeToString. (v0.1.288 encoding audit). */
internal val KOTLIN_ENC_WORDS = KOTLIN_PATH_WORDS + setOf(
    "Base64", "decode", "encode", "Charsets",
    "UTF_8", "UTF_16", "US_ASCII", "ISO_8859_1",
    "encodeToByteArray", "decodeToString", "toHexString", "hexToByteArray",
    "HexFormat", "UrlSafe", "Mime", "toByteArray"
)

/** Base64 and StandardCharsets, HexFormat beside forName. (v0.1.288 encoding audit). */
internal val JAVA_ENC_WORDS = JAVA_PATH_WORDS + setOf(
    "Base64", "getEncoder", "getDecoder", "getUrlEncoder",
    "getUrlDecoder", "getMimeEncoder", "getMimeDecoder", "encodeToString",
    "decode", "StandardCharsets", "UTF_8", "US_ASCII",
    "ISO_8859_1", "Charset", "HexFormat", "formatHex",
    "parseHex", "defaultCharset"
)

/** urlsafe_b64encode and hexlify, codecs beside b64encode; binascii module stays plain. (v0.1.288 encoding audit). */
internal val PYTHON_ENC_WORDS = PYTHON_PATH_WORDS + setOf(
    "urlsafe_b64encode", "urlsafe_b64decode", "hexlify", "unhexlify",
    "codecs", "encode", "decode", "b32encode",
    "b32decode", "b16encode", "b16decode", "a85encode",
    "a85decode", "standard_b64encode", "a2b_base64", "b2a_base64"
)

/** TextEncoder encode and decode beside btoa; TypeScript inherits. (v0.1.288 encoding audit). */
internal val JAVASCRIPT_ENC_WORDS = JAVASCRIPT_PATH_WORDS + setOf(
    "encode", "decode"
)

/** STANDARD encode and from_utf8 beside String; base64 and hex modules stay plain. (v0.1.288 encoding audit). */
internal val RUST_ENC_WORDS = RUST_PATH_WORDS + setOf(
    "encode", "decode", "STANDARD", "STANDARD_NO_PAD",
    "URL_SAFE", "from_utf8", "as_bytes", "from_utf8_lossy",
    "encode_hex"
)

/** StdEncoding and EncodeToString beside Join; base64 and hex packages stay plain. (v0.1.288 encoding audit). */
internal val GO_ENC_WORDS = GO_PATH_WORDS + setOf(
    "StdEncoding", "RawURLEncoding", "URLEncoding", "RawStdEncoding",
    "EncodeToString", "DecodeString", "Encode", "Decode",
    "Dump", "WithPadding", "EncodedLen", "DecodedLen"
)

/** base64EncodedString and utf8 beside Data and String. (v0.1.288 encoding audit). */
internal val SWIFT_ENC_WORDS = SWIFT_PATH_WORDS + setOf(
    "base64EncodedString", "base64EncodedData", "base64Encoded", "utf8",
    "addingPercentEncoding", "UTF8"
)

/** ascii and latin1, base64Url beside base64Encode and utf8. (v0.1.288 encoding audit). */
internal val DART_ENC_WORDS = DART_PATH_WORDS + setOf(
    "encode", "decode", "ascii", "latin1",
    "base64Url", "base64", "Encoding", "getByName"
)

/** Base64 and StandardCharsets, forName beside Paths. (v0.1.288 encoding audit). */
internal val SCALA_ENC_WORDS = SCALA_PATH_WORDS + setOf(
    "Base64", "getEncoder", "getDecoder", "getUrlEncoder",
    "encodeToString", "decode", "StandardCharsets", "UTF_8",
    "US_ASCII", "Charset", "forName", "getBytes"
)

/** encodeUtf8 and encodeBase64 beside encode and pack. (v0.1.288 encoding audit). */
internal val HASKELL_ENC_WORDS = HASKELL_PATH_WORDS + setOf(
    "encodeUtf8", "decodeUtf8", "encodeBase64", "decodeBase64"
)

/** urlsafe_encode64 and Encoding, force_encoding beside Base64. (v0.1.288 encoding audit). */
internal val RUBY_ENC_WORDS = RUBY_PATH_WORDS + setOf(
    "urlsafe_encode64", "urlsafe_decode64", "encode", "Encoding",
    "UTF_8", "force_encoding", "default_external", "unpack1",
    "pack", "unpack"
)

/** ToBase64String and Encoding UTF8 beside Convert. (v0.1.288 encoding audit). */
internal val CSHARP_ENC_WORDS = CSHARP_PATH_WORDS + setOf(
    "ToBase64String", "FromBase64String", "Encoding", "UTF8",
    "ASCII", "Unicode", "GetBytes", "GetString",
    "ToHexString", "FromHexString", "ToBase64CharArray", "FromBase64CharArray"
)

/** bin2hex and mb_convert_encoding, iconv beside base64_encode; stored lowercase. (v0.1.288 encoding audit). */
internal val PHP_ENC_WORDS = PHP_PATH_WORDS + setOf(
    "bin2hex", "hex2bin", "mb_convert_encoding", "mb_detect_encoding",
    "iconv", "utf8_encode", "utf8_decode", "mb_internal_encoding"
)

/** encode16 and url_encode64 beside Base encode64. (v0.1.288 encoding audit). */
internal val ELIXIR_ENC_WORDS = ELIXIR_PATH_WORDS + setOf(
    "encode16", "decode16", "url_encode64", "url_decode64",
    "encode32", "decode32"
)

/** encodeBase64 and encodeHex, Base64 beside Paths. (v0.1.288 encoding audit). */
internal val GROOVY_ENC_WORDS = GROOVY_PATH_WORDS + setOf(
    "encodeBase64", "decodeBase64", "encodeHex", "decodeHex",
    "Base64", "getEncoder", "encodeToString", "StandardCharsets",
    "UTF_8", "getBytes"
)

/** base64EncodedStringWithOptions and NSUTF8StringEncoding beside NSString. (v0.1.288 encoding audit). */
internal val OBJECTIVE_C_ENC_WORDS = OBJECTIVE_C_PATH_WORDS + setOf(
    "base64EncodedStringWithOptions", "initWithBase64EncodedString", "NSUTF8StringEncoding", "NSASCIIStringEncoding",
    "dataUsingEncoding", "stringByAddingPercentEncodingWithAllowedCharacters", "base64EncodedDataWithOptions"
)

/** TO_BASE64 and CHARSET beside HEX and UNHEX. (v0.1.288 encoding audit). */
internal val SQL_ENC_FUNCTIONS = SQL_RND_FUNCTIONS + setOf(
    "TO_BASE64", "FROM_BASE64", "CHARSET", "COLLATION"
)

/** setProperty and getProperties, environment beside getenv. (v0.1.289 environment audit). */
internal val KOTLIN_ENV_WORDS = KOTLIN_ENC_WORDS + setOf(
    "setProperty", "clearProperty", "getProperties", "environment",
    "Properties"
)

/** Properties and environment, setProperty beside getenv. (v0.1.289 environment audit). */
internal val JAVA_ENV_WORDS = JAVA_ENC_WORDS + setOf(
    "setProperty", "clearProperty", "getProperties", "setProperties",
    "Properties", "environment"
)

/** ArgumentParser and ConfigParser beside environ and argv; argparse module stays plain. (v0.1.289 environment audit). */
internal val PYTHON_ENV_WORDS = PYTHON_ENC_WORDS + setOf(
    "ArgumentParser", "add_argument", "parse_args", "putenv",
    "unsetenv", "ConfigParser"
)

/** process env beside process and argv; TypeScript inherits. (v0.1.289 environment audit). */
internal val JAVASCRIPT_ENV_WORDS = JAVASCRIPT_ENC_WORDS + setOf(
    "env"
)

/** env var and args_os beside String; std and env modules stay plain. (v0.1.289 environment audit). */
internal val RUST_ENV_WORDS = RUST_ENC_WORDS + setOf(
    "var", "var_os", "vars", "vars_os",
    "args", "args_os", "set_var", "remove_var"
)

/** Unsetenv and flag String beside Getenv; os and flag packages stay plain. (v0.1.289 environment audit). */
internal val GO_ENV_WORDS = GO_ENC_WORDS + setOf(
    "Unsetenv", "ExpandEnv", "Clearenv", "String",
    "Bool", "Float64", "NArg", "Arg",
    "Usage", "PrintDefaults", "Var"
)

/** CommandLine arguments and UserDefaults beside ProcessInfo. (v0.1.289 environment audit). */
internal val SWIFT_ENV_WORDS = SWIFT_ENC_WORDS + setOf(
    "environment", "arguments", "CommandLine", "UserDefaults",
    "infoDictionary"
)

/** executableArguments and fromEnvironment beside Platform environment. (v0.1.289 environment audit). */
internal val DART_ENV_WORDS = DART_ENC_WORDS + setOf(
    "executableArguments", "fromEnvironment"
)

/** sys env and Properties envOrElse beside props. (v0.1.289 environment audit). */
internal val SCALA_ENV_WORDS = SCALA_ENC_WORDS + setOf(
    "env", "Properties", "envOrElse", "propOrElse"
)

/** getEnvironment and withArgs beside getEnv and getArgs. (v0.1.289 environment audit). */
internal val HASKELL_ENV_WORDS = HASKELL_ENC_WORDS + setOf(
    "getEnvironment", "unsetEnv", "withArgs"
)

/** GetCommandLineArgs and ConfigurationManager beside Environment. (v0.1.289 environment audit). */
internal val CSHARP_ENV_WORDS = CSHARP_ENC_WORDS + setOf(
    "GetCommandLineArgs", "ConfigurationManager", "AppSettings", "GetEnvironmentVariables",
    "CommandLine", "ExpandEnvironmentVariables", "EnvironmentVariableTarget"
)

/** ini_get and get_cfg_var beside getenv; stored lowercase. (v0.1.289 environment audit). */
internal val PHP_ENV_WORDS = PHP_ENC_WORDS + setOf(
    "ini_get", "ini_set", "get_cfg_var"
)

/** delete_env and Application beside System get_env. (v0.1.289 environment audit). */
internal val ELIXIR_ENV_WORDS = ELIXIR_ENC_WORDS + setOf(
    "delete_env", "Application"
)

/** getProperties and environment beside getenv. (v0.1.289 environment audit). */
internal val GROOVY_ENV_WORDS = GROOVY_ENC_WORDS + setOf(
    "setProperty", "clearProperty", "getProperties", "setProperties",
    "Properties", "environment"
)

/** putenv and clearenv, argc and argv beside getenv. (v0.1.289 environment audit). */
internal val C_ENV_WORDS = C_PATH_WORDS + setOf(
    "putenv", "clearenv", "argc", "argv"
)

/** setenv and unsetenv, argc and argv beside getenv; std stays plain. (v0.1.289 environment audit). */
internal val CPLUSPLUS_ENV_WORDS = CPLUSPLUS_PATH_WORDS + setOf(
    "setenv", "unsetenv", "putenv", "clearenv",
    "argc", "argv"
)

/** environment and arguments beside NSProcessInfo. (v0.1.289 environment audit). */
internal val OBJECTIVE_C_ENV_WORDS = OBJECTIVE_C_ENC_WORDS + setOf(
    "environment", "arguments"
)

/** AtomicInteger and withLock, Semaphore beside Mutex. (v0.1.290 atomic and lock audit). */
internal val KOTLIN_LOCK_WORDS = KOTLIN_ENV_WORDS + setOf(
    "AtomicInteger", "AtomicReference", "AtomicLong", "AtomicBoolean",
    "Semaphore", "synchronized", "withLock"
)

/** AtomicInteger and ReentrantLock, CountDownLatch beside volatile. (v0.1.290 atomic and lock audit). */
internal val JAVA_LOCK_WORDS = JAVA_ENV_WORDS + setOf(
    "AtomicInteger", "AtomicLong", "LongAdder", "ReentrantLock",
    "ReentrantReadWriteLock", "CountDownLatch", "CyclicBarrier", "Semaphore"
)

/** threading Lock and Condition beside Event and Queue; threading module stays plain. (v0.1.290 atomic and lock audit). */
internal val PYTHON_LOCK_WORDS = PYTHON_ENV_WORDS + setOf(
    "Lock", "RLock", "Semaphore", "Condition",
    "Barrier"
)

/** Atomics beside SharedArrayBuffer; TypeScript inherits. (v0.1.290 atomic and lock audit). */
internal val JAVASCRIPT_LOCK_WORDS = JAVASCRIPT_ENV_WORDS + setOf(
    "Atomics"
)

/** AtomicUsize and SeqCst beside Mutex and Ordering. (v0.1.290 atomic and lock audit). */
internal val RUST_LOCK_WORDS = RUST_ENV_WORDS + setOf(
    "AtomicUsize", "AtomicBool", "AtomicI64", "AtomicU32",
    "SeqCst", "Acquire", "Release", "fetch_add"
)

/** RWMutex and AddInt64 beside Mutex; sync and atomic packages stay plain. (v0.1.290 atomic and lock audit). */
internal val GO_LOCK_WORDS = GO_ENV_WORDS + setOf(
    "RWMutex", "AddInt64", "LoadInt64", "StoreInt64",
    "RLock", "RUnlock"
)

/** NSLock and DispatchSemaphore beside actor. (v0.1.290 atomic and lock audit). */
internal val SWIFT_LOCK_WORDS = SWIFT_ENV_WORDS + setOf(
    "NSLock", "DispatchSemaphore", "NSRecursiveLock"
)

/** Isolate and ReceivePort, SendPort beside Platform. (v0.1.290 atomic and lock audit). */
internal val DART_LOCK_WORDS = DART_ENV_WORDS + setOf(
    "Isolate", "ReceivePort", "SendPort"
)

/** AtomicReference and synchronized, ReentrantLock beside sys env. (v0.1.290 atomic and lock audit). */
internal val SCALA_LOCK_WORDS = SCALA_ENV_WORDS + setOf(
    "AtomicReference", "synchronized", "AtomicInteger", "ReentrantLock",
    "CountDownLatch"
)

/** newTVar and readMVar beside newMVar and atomically. (v0.1.290 atomic and lock audit). */
internal val HASKELL_LOCK_WORDS = HASKELL_ENV_WORDS + setOf(
    "newTVar", "readTVar", "writeTVar", "readMVar"
)

/** SizedQueue and synchronize beside Mutex and Queue. (v0.1.290 atomic and lock audit). */
internal val RUBY_LOCK_WORDS = RUBY_ENC_WORDS + setOf(
    "SizedQueue", "synchronize"
)

/** Interlocked and SemaphoreSlim, Monitor beside lock. (v0.1.290 atomic and lock audit). */
internal val CSHARP_LOCK_WORDS = CSHARP_ENV_WORDS + setOf(
    "Interlocked", "Increment", "SemaphoreSlim", "Mutex",
    "Monitor", "Enter", "Exchange"
)

/** flock and LOCK_EX beside getenv; stored lowercase. (v0.1.290 atomic and lock audit). */
internal val PHP_LOCK_WORDS = PHP_ENV_WORDS + setOf(
    "flock", "lock_ex", "lock_un"
)

/** Agent and start_link beside GenServer. (v0.1.290 atomic and lock audit). */
internal val ELIXIR_LOCK_WORDS = ELIXIR_ENV_WORDS + setOf(
    "Agent", "start_link"
)

/** AtomicInteger and ReentrantLock beside synchronized. (v0.1.290 atomic and lock audit). */
internal val GROOVY_LOCK_WORDS = GROOVY_ENV_WORDS + setOf(
    "AtomicInteger", "AtomicLong", "ReentrantLock", "CountDownLatch"
)

/** atomic_fetch_add and mtx_lock beside _Atomic. (v0.1.290 atomic and lock audit). */
internal val C_LOCK_WORDS = C_ENV_WORDS + setOf(
    "atomic_fetch_add", "mtx_lock", "atomic_store", "atomic_load",
    "mtx_unlock", "mtx_init", "mtx_plain", "cnd_wait",
    "thrd_create"
)

/** atomic and lock_guard, shared_mutex beside mutex; std stays plain. (v0.1.290 atomic and lock audit). */
internal val CPLUSPLUS_LOCK_WORDS = CPLUSPLUS_ENV_WORDS + setOf(
    "atomic", "lock_guard", "shared_mutex", "unique_lock",
    "scoped_lock", "memory_order_seq_cst"
)

/** NSLock and dispatch_semaphore_create beside @synchronized. (v0.1.290 atomic and lock audit). */
internal val OBJECTIVE_C_LOCK_WORDS = OBJECTIVE_C_ENV_WORDS + setOf(
    "NSLock", "dispatch_semaphore_t", "dispatch_semaphore_create", "dispatch_semaphore_wait",
    "NSRecursiveLock"
)

/** LOCK and EXCLUSIVE beside FOR UPDATE. (v0.1.290 atomic and lock audit). */
internal val SQL_LOCK_FUNCTIONS = SQL_ENC_FUNCTIONS + setOf(
    "LOCK", "EXCLUSIVE", "MODE"
)

/** ZipInputStream and GZIPOutputStream, ZipEntry beside Mutex. (v0.1.291 compression and archive audit). */
internal val KOTLIN_ZIP_WORDS = KOTLIN_LOCK_WORDS + setOf(
    "ZipInputStream", "ZipOutputStream", "GZIPInputStream", "GZIPOutputStream",
    "Deflater", "Inflater", "ZipEntry", "JarFile",
    "JarInputStream", "JarOutputStream", "ZipFile", "CRC32",
    "Adler32", "DeflaterOutputStream", "InflaterInputStream"
)

/** ZipInputStream and Deflater, JarFile beside volatile. (v0.1.291 compression and archive audit). */
internal val JAVA_ZIP_WORDS = JAVA_LOCK_WORDS + setOf(
    "ZipInputStream", "ZipOutputStream", "GZIPInputStream", "GZIPOutputStream",
    "Deflater", "Inflater", "ZipEntry", "JarFile",
    "JarInputStream", "JarOutputStream", "ZipFile", "CRC32",
    "Adler32", "DeflaterOutputStream", "InflaterInputStream"
)

/** ZipFile and compress, make_archive beside open; zipfile module stays plain. (v0.1.291 compression and archive audit). */
internal val PYTHON_ZIP_WORDS = PYTHON_LOCK_WORDS + setOf(
    "ZipFile", "ZipInfo", "TarFile", "TarInfo",
    "GzipFile", "BZ2File", "LZMAFile", "compress",
    "decompress", "crc32", "adler32", "make_archive",
    "unpack_archive", "get_archive_formats"
)

/** CompressionStream and DecompressionStream beside Atomics; TypeScript inherits. (v0.1.291 compression and archive audit). */
internal val JAVASCRIPT_ZIP_WORDS = JAVASCRIPT_LOCK_WORDS + setOf(
    "CompressionStream", "DecompressionStream"
)

/** GzEncoder and ZipArchive beside Mutex; flate2 and tar crates stay plain. (v0.1.291 compression and archive audit). */
internal val RUST_ZIP_WORDS = RUST_LOCK_WORDS + setOf(
    "GzEncoder", "GzDecoder", "ZlibEncoder", "ZlibDecoder",
    "DeflateEncoder", "DeflateDecoder", "ZipArchive", "ZipWriter",
    "Compression"
)

/** BestCompression and FileHeader beside NewReader; gzip and zip packages stay plain. (v0.1.291 compression and archive audit). */
internal val GO_ZIP_WORDS = GO_LOCK_WORDS + setOf(
    "BestCompression", "BestSpeed", "DefaultCompression", "HuffmanOnly",
    "NoCompression", "FileHeader"
)

/** compression_encode_buffer and COMPRESSION_ZLIB beside NSLock; Compression module stays plain. (v0.1.291 compression and archive audit). */
internal val SWIFT_ZIP_WORDS = SWIFT_LOCK_WORDS + setOf(
    "compression_encode_buffer", "compression_decode_buffer", "COMPRESSION_ZLIB", "COMPRESSION_LZMA"
)

/** GZipCodec and ZLibCodec, gzip and zlib beside Isolate. (v0.1.291 compression and archive audit). */
internal val DART_ZIP_WORDS = DART_LOCK_WORDS + setOf(
    "GZipCodec", "ZLibCodec", "ZLibEncoder", "ZLibDecoder",
    "GZipEncoder", "GZipDecoder", "gzip", "zlib"
)

/** ZipInputStream and GZIPOutputStream beside AtomicReference. (v0.1.291 compression and archive audit). */
internal val SCALA_ZIP_WORDS = SCALA_LOCK_WORDS + setOf(
    "ZipInputStream", "ZipOutputStream", "GZIPInputStream", "GZIPOutputStream",
    "Deflater", "Inflater", "ZipEntry", "JarFile",
    "JarInputStream", "JarOutputStream", "ZipFile", "CRC32",
    "Adler32", "DeflaterOutputStream", "InflaterInputStream"
)

/** compress and decompress, GZip beside newMVar; Codec module stays plain. (v0.1.291 compression and archive audit). */
internal val HASKELL_ZIP_WORDS = HASKELL_LOCK_WORDS + setOf(
    "compress", "decompress", "GZip", "Zlib"
)

/** Zlib and GzipWriter, Zip beside Mutex and Queue. (v0.1.291 compression and archive audit). */
internal val RUBY_ZIP_WORDS = RUBY_LOCK_WORDS + setOf(
    "Zlib", "GzipWriter", "GzipReader", "Deflate",
    "Inflate", "crc32", "Zip"
)

/** ZipArchive and GZipStream, BrotliStream beside Interlocked. (v0.1.291 compression and archive audit). */
internal val CSHARP_ZIP_WORDS = CSHARP_LOCK_WORDS + setOf(
    "ZipArchive", "ZipArchiveEntry", "GZipStream", "DeflateStream",
    "BrotliStream", "ZipFile", "CompressionLevel"
)

/** ZipArchive and gzcompress beside flock; stored lowercase. (v0.1.291 compression and archive audit). */
internal val PHP_ZIP_WORDS = PHP_LOCK_WORDS + setOf(
    "ziparchive", "gzcompress", "gzuncompress", "gzencode",
    "gzdecode", "gzdeflate", "gzinflate", "gzfile",
    "gzopen", "gzread", "gzwrite", "gzclose"
)

/** compress and gzip beside Agent; zip and zlib atoms already dye. (v0.1.291 compression and archive audit). */
internal val ELIXIR_ZIP_WORDS = ELIXIR_LOCK_WORDS + setOf(
    "compress", "uncompress", "gzip", "gunzip"
)

/** ZipOutputStream and Inflater beside AtomicInteger. (v0.1.291 compression and archive audit). */
internal val GROOVY_ZIP_WORDS = GROOVY_LOCK_WORDS + setOf(
    "ZipInputStream", "ZipOutputStream", "GZIPInputStream", "GZIPOutputStream",
    "Deflater", "Inflater", "ZipEntry", "JarFile",
    "JarInputStream", "JarOutputStream", "ZipFile", "CRC32",
    "Adler32", "DeflaterOutputStream", "InflaterInputStream"
)

/** compress and crc32, gzopen beside atomic_fetch_add. (v0.1.291 compression and archive audit). */
internal val C_ZIP_WORDS = C_LOCK_WORDS + setOf(
    "compress", "uncompress", "crc32", "adler32",
    "deflate", "inflate", "deflateInit", "inflateInit",
    "compressBound", "gzFile", "gzopen", "gzread",
    "gzwrite", "gzclose"
)

/** compressedDataUsingAlgorithm beside NSLock and NSData. (v0.1.291 compression and archive audit). */
internal val OBJECTIVE_C_ZIP_WORDS = OBJECTIVE_C_LOCK_WORDS + setOf(
    "compressedDataUsingAlgorithm", "decompressedDataUsingAlgorithm", "NSDataCompressionAlgorithmZlib", "NSDataCompressionAlgorithmLzma",
    "NSDataCompressionAlgorithmLzfse", "NSDataCompressionAlgorithmLz4"
)

/** COMPRESS and UNCOMPRESS beside LOCK. (v0.1.291 compression and archive audit). */
internal val SQL_ZIP_FUNCTIONS = SQL_LOCK_FUNCTIONS + setOf(
    "COMPRESS", "UNCOMPRESS"
)

/** ByteArrayInputStream and StringReader, DataInputStream beside InputStream. (v0.1.292 stream and buffer audit). */
internal val KOTLIN_STRM_WORDS = KOTLIN_ZIP_WORDS + setOf(
    "ByteArrayInputStream", "ByteArrayOutputStream", "StringReader", "StringWriter",
    "DataInputStream", "DataOutputStream", "ObjectInputStream", "ObjectOutputStream",
    "PipedInputStream", "PipedOutputStream", "FilterInputStream", "FilterOutputStream",
    "PushbackInputStream", "PushbackReader", "SequenceInputStream", "CharArrayReader",
    "CharArrayWriter", "LineNumberReader", "BufferedInputStream", "BufferedOutputStream",
    "FileReader", "FileWriter"
)

/** StringReader and DataInputStream, Closeable beside BufferedReader. (v0.1.292 stream and buffer audit). */
internal val JAVA_STRM_WORDS = JAVA_ZIP_WORDS + setOf(
    "StringReader", "StringWriter", "DataInputStream", "DataOutputStream",
    "ObjectInputStream", "ObjectOutputStream", "PipedInputStream", "PipedOutputStream",
    "FilterInputStream", "FilterOutputStream", "PushbackInputStream", "PushbackReader",
    "SequenceInputStream", "CharArrayReader", "CharArrayWriter", "LineNumberReader",
    "BufferedInputStream", "BufferedOutputStream", "Closeable", "Flushable"
)

/** BytesIO and StringIO, BufferedReader beside open; io module stays plain. (v0.1.292 stream and buffer audit). */
internal val PYTHON_STRM_WORDS = PYTHON_ZIP_WORDS + setOf(
    "BytesIO", "StringIO", "BufferedReader", "BufferedWriter",
    "TextIOWrapper", "BufferedRWPair", "RawIOBase", "IOBase",
    "TextIOBase", "BufferedIOBase"
)

/** ReadableStream and TransformStream, TextDecoderStream beside CompressionStream; TypeScript inherits. (v0.1.292 stream and buffer audit). */
internal val JAVASCRIPT_STRM_WORDS = JAVASCRIPT_ZIP_WORDS + setOf(
    "ReadableStream", "WritableStream", "TransformStream", "TextDecoderStream",
    "TextEncoderStream", "ReadableStreamDefaultReader", "WritableStreamDefaultWriter", "ByteLengthQueuingStrategy",
    "CountQueuingStrategy", "getReader", "pipeThrough", "pipeTo"
)

/** Cursor and Seek, BufRead beside Read and BufReader; std and io stay plain. (v0.1.292 stream and buffer audit). */
internal val RUST_STRM_WORDS = RUST_ZIP_WORDS + setOf(
    "Cursor", "Seek", "SeekFrom", "BufRead"
)

/** Buffer and Builder, ReadCloser beside Reader; io and bytes packages stay plain. (v0.1.292 stream and buffer audit). */
internal val GO_STRM_WORDS = GO_ZIP_WORDS + setOf(
    "Buffer", "Builder", "ReadCloser", "WriteCloser",
    "ReadWriteCloser", "MultiReader", "MultiWriter", "TeeReader",
    "LimitReader", "NewBuffer"
)

/** InputStream and OutputStream, Stream beside Data and FileHandle. (v0.1.292 stream and buffer audit). */
internal val SWIFT_STRM_WORDS = SWIFT_ZIP_WORDS + setOf(
    "InputStream", "OutputStream", "Stream"
)

/** StreamSubscription and StreamTransformer beside Stream and StreamController. (v0.1.292 stream and buffer audit). */
internal val DART_STRM_WORDS = DART_ZIP_WORDS + setOf(
    "StreamSubscription", "StreamTransformer", "StreamIterator", "StreamView",
    "StreamSink"
)

/** BufferedReader and StringWriter, fromString beside Source and BufferedSource. (v0.1.292 stream and buffer audit). */
internal val SCALA_STRM_WORDS = SCALA_ZIP_WORDS + setOf(
    "BufferedReader", "BufferedWriter", "StringReader", "StringWriter",
    "FileReader", "FileWriter", "ByteArrayInputStream", "ByteArrayOutputStream",
    "InputStream", "OutputStream", "fromString"
)

/** hGetLine beside hGetContents and Handle. (v0.1.292 stream and buffer audit). */
internal val HASKELL_STRM_WORDS = HASKELL_ZIP_WORDS + setOf(
    "hGetLine"
)

/** StringIO beside IO and Mutex. (v0.1.292 stream and buffer audit). */
internal val RUBY_STRM_WORDS = RUBY_ZIP_WORDS + setOf(
    "StringIO"
)

/** Stream and BufferedStream, TextReader beside MemoryStream and StreamReader. (v0.1.292 stream and buffer audit). */
internal val CSHARP_STRM_WORDS = CSHARP_ZIP_WORDS + setOf(
    "Stream", "BufferedStream", "TextReader", "TextWriter",
    "StringReader", "StringWriter", "SeekOrigin", "FileMode",
    "FileAccess"
)

/** stream_context_create and fgets beside fopen; stored lowercase. (v0.1.292 stream and buffer audit). */
internal val PHP_STRM_WORDS = PHP_ZIP_WORDS + setOf(
    "stream_context_create", "stream_copy_to_stream", "stream_get_contents", "fgets",
    "feof"
)

/** stream beside Stream and File; read and write stay plain. (v0.1.292 stream and buffer audit). */
internal val ELIXIR_STRM_WORDS = ELIXIR_ZIP_WORDS + setOf(
    "stream!", "stream"
)

/** BufferedReader and FileReader, StringWriter beside ZipOutputStream. (v0.1.292 stream and buffer audit). */
internal val GROOVY_STRM_WORDS = GROOVY_ZIP_WORDS + setOf(
    "BufferedReader", "BufferedWriter", "FileReader", "FileWriter",
    "ByteArrayInputStream", "ByteArrayOutputStream", "StringReader", "StringWriter",
    "PrintWriter", "InputStreamReader", "OutputStreamWriter", "FileInputStream",
    "FileOutputStream", "InputStream", "OutputStream", "PrintStream",
    "Reader", "Writer"
)

/** fseek and ftell, EOF beside FILE and fopen. (v0.1.292 stream and buffer audit). */
internal val C_STRM_WORDS = C_ZIP_WORDS + setOf(
    "fseek", "ftell", "EOF"
)

/** filebuf and stringbuf beside ifstream and streambuf; std stays plain. (v0.1.292 stream and buffer audit). */
internal val CPLUSPLUS_STRM_WORDS = CPLUSPLUS_LOCK_WORDS + setOf(
    "filebuf", "stringbuf"
)

/** NSStream and inputStreamWithFileAtPath beside NSInputStream. (v0.1.292 stream and buffer audit). */
internal val OBJECTIVE_C_STRM_WORDS = OBJECTIVE_C_ZIP_WORDS + setOf(
    "NSStream", "inputStreamWithFileAtPath", "outputStreamToFileAtPath"
)

/** ArrayDeque and Queue, PriorityQueue beside ByteArrayInputStream. (v0.1.293 queue and stack audit). */
internal val KOTLIN_QUE_WORDS = KOTLIN_STRM_WORDS + setOf(
    "ArrayDeque", "Queue", "Deque", "PriorityQueue",
    "LinkedList", "addFirst", "addLast", "removeFirst",
    "removeLast", "removeFirstOrNull", "removeLastOrNull"
)

/** ArrayDeque and BlockingQueue, Stack beside StringReader. (v0.1.293 queue and stack audit). */
internal val JAVA_QUE_WORDS = JAVA_STRM_WORDS + setOf(
    "Queue", "Deque", "ArrayDeque", "PriorityQueue",
    "Stack", "BlockingQueue", "BlockingDeque", "LinkedBlockingQueue",
    "ArrayBlockingQueue", "ConcurrentLinkedQueue", "DelayQueue", "LinkedTransferQueue",
    "PriorityBlockingQueue", "SynchronousQueue", "ConcurrentLinkedDeque", "LinkedBlockingDeque",
    "TransferQueue"
)

/** deque and PriorityQueue, heappush beside BytesIO; queue and heapq modules stay plain. (v0.1.293 queue and stack audit). */
internal val PYTHON_QUE_WORDS = PYTHON_STRM_WORDS + setOf(
    "deque", "PriorityQueue", "LifoQueue", "SimpleQueue",
    "heappush", "heappop", "heapify", "heappushpop",
    "heapreplace", "nlargest", "nsmallest", "appendleft",
    "popleft", "extendleft"
)

/** queueMicrotask beside ReadableStream; TypeScript inherits. (v0.1.293 queue and stack audit). */
internal val JAVASCRIPT_QUE_WORDS = JAVASCRIPT_STRM_WORDS + setOf(
    "queueMicrotask"
)

/** BinaryHeap and push_back beside VecDeque and Cursor. (v0.1.293 queue and stack audit). */
internal val RUST_QUE_WORDS = RUST_STRM_WORDS + setOf(
    "BinaryHeap", "push_back", "push_front", "pop_back",
    "pop_front"
)

/** PushBack and PushFront beside Buffer; list and heap packages stay plain. (v0.1.293 queue and stack audit). */
internal val GO_QUE_WORDS = GO_STRM_WORDS + setOf(
    "PushBack", "PushFront", "MoveToFront", "MoveToBack",
    "InsertBefore", "InsertAfter"
)

/** OperationQueue and removeFirst beside DispatchQueue and InputStream. (v0.1.293 queue and stack audit). */
internal val SWIFT_QUE_WORDS = SWIFT_STRM_WORDS + setOf(
    "OperationQueue", "removeFirst", "removeLast", "popLast"
)

/** Queue and ListQueue, DoubleLinkedQueue beside StreamSubscription. (v0.1.293 queue and stack audit). */
internal val DART_QUE_WORDS = DART_STRM_WORDS + setOf(
    "Queue", "ListQueue", "DoubleLinkedQueue", "addFirst",
    "addLast", "removeFirst", "removeLast"
)

/** Queue and Stack, PriorityQueue beside BufferedReader; mutable stays plain. (v0.1.293 queue and stack audit). */
internal val SCALA_QUE_WORDS = SCALA_STRM_WORDS + setOf(
    "Queue", "Stack", "PriorityQueue", "ArrayDeque"
)

/** Seq and fromList, singleton beside hGetLine. (v0.1.293 queue and stack audit). */
internal val HASKELL_QUE_WORDS = HASKELL_STRM_WORDS + setOf(
    "Seq", "fromList", "singleton"
)

/** enq and deq beside Queue and SizedQueue. (v0.1.293 queue and stack audit). */
internal val RUBY_QUE_WORDS = RUBY_STRM_WORDS + setOf(
    "enq", "deq"
)

/** PriorityQueue and ConcurrentQueue, Enqueue beside Queue and Stream. (v0.1.293 queue and stack audit). */
internal val CSHARP_QUE_WORDS = CSHARP_STRM_WORDS + setOf(
    "PriorityQueue", "ConcurrentQueue", "BlockingCollection", "ConcurrentStack",
    "ConcurrentBag", "Enqueue", "Dequeue", "TryDequeue",
    "TryPop"
)

/** splqueue and splstack, enqueue beside stream_context_create; stored lowercase. (v0.1.293 queue and stack audit). */
internal val PHP_QUE_WORDS = PHP_STRM_WORDS + setOf(
    "splqueue", "splstack", "splpriorityqueue", "splheap",
    "splmaxheap", "splminheap", "spldoublylinkedlist", "enqueue",
    "dequeue"
)

/** in_r and out_r beside the queue atom and Stream. (v0.1.293 queue and stack audit). */
internal val ELIXIR_QUE_WORDS = ELIXIR_STRM_WORDS + setOf(
    "in_r", "out_r"
)

/** ArrayDeque and PriorityQueue, BlockingQueue beside BufferedReader. (v0.1.293 queue and stack audit). */
internal val GROOVY_QUE_WORDS = GROOVY_STRM_WORDS + setOf(
    "ArrayDeque", "PriorityQueue", "Stack", "Queue",
    "Deque", "LinkedBlockingQueue", "ConcurrentLinkedQueue", "BlockingQueue"
)

/** NSOperationQueue and mainQueue beside NSMutableArray and NSStream. (v0.1.293 queue and stack audit). */
internal val OBJECTIVE_C_QUE_WORDS = OBJECTIVE_C_STRM_WORDS + setOf(
    "NSOperationQueue", "mainQueue"
)

/** HashMap and LinkedHashMap, TreeSet beside ArrayDeque and Map. (v0.1.294 map and set type audit). */
internal val KOTLIN_MAP_WORDS = KOTLIN_QUE_WORDS + setOf(
    "HashMap", "LinkedHashMap", "TreeMap", "HashSet",
    "LinkedHashSet", "TreeSet", "ArrayList"
)

/** LinkedHashMap and ConcurrentHashMap, EnumMap beside HashMap and Map. (v0.1.294 map and set type audit). */
internal val JAVA_MAP_WORDS = JAVA_QUE_WORDS + setOf(
    "LinkedHashMap", "ConcurrentHashMap", "SortedMap", "NavigableMap",
    "SortedSet", "NavigableSet", "LinkedHashSet", "IdentityHashMap",
    "WeakHashMap", "EnumMap", "EnumSet", "ConcurrentSkipListMap",
    "ConcurrentSkipListSet"
)

/** defaultdict and Counter, OrderedDict beside dict and set; collections module stays plain. (v0.1.294 map and set type audit). */
internal val PYTHON_MAP_WORDS = PYTHON_QUE_WORDS + setOf(
    "defaultdict", "Counter", "OrderedDict", "ChainMap"
)

/** HashMap and LinkedHashMap, LinkedHashSet beside Map and Set. (v0.1.294 map and set type audit). */
internal val DART_MAP_WORDS = DART_QUE_WORDS + setOf(
    "HashMap", "LinkedHashMap", "LinkedHashSet", "SplayTreeMap",
    "SplayTreeSet"
)

/** HashMap and TreeMap, HashSet beside Map and Set; mutable stays plain. (v0.1.294 map and set type audit). */
internal val SCALA_MAP_WORDS = SCALA_QUE_WORDS + setOf(
    "HashMap", "TreeMap", "HashSet", "TreeSet"
)

/** Map and Set qualifiers beside Seq and fromList; Data segment stays plain. (v0.1.294 map and set type audit). */
internal val HASKELL_MAP_WORDS = HASKELL_QUE_WORDS + setOf(
    "Map", "Set"
)

/** Set beside Hash and Queue. (v0.1.294 map and set type audit). */
internal val RUBY_MAP_WORDS = RUBY_QUE_WORDS + setOf(
    "Set"
)

/** ConcurrentDictionary and SortedList beside Dictionary and HashSet. (v0.1.294 map and set type audit). */
internal val CSHARP_MAP_WORDS = CSHARP_QUE_WORDS + setOf(
    "ConcurrentDictionary", "SortedList"
)

/** HashMap and LinkedHashMap, ArrayList beside Map and List. (v0.1.294 map and set type audit). */
internal val GROOVY_MAP_WORDS = GROOVY_QUE_WORDS + setOf(
    "HashMap", "LinkedHashMap", "TreeMap", "HashSet",
    "LinkedHashSet", "TreeSet", "ArrayList"
)

/** NSMutableSet and NSOrderedSet beside NSSet and NSArray. (v0.1.294 map and set type audit). */
internal val OBJECTIVE_C_MAP_WORDS = OBJECTIVE_C_QUE_WORDS + setOf(
    "NSMutableSet", "NSOrderedSet", "NSMutableOrderedSet"
)

/** unordered_multimap and unordered_multiset beside unordered_map and multimap; std stays plain. (v0.1.294 map and set type audit). */
internal val CPLUSPLUS_MAP_WORDS = CPLUSPLUS_STRM_WORDS + setOf(
    "unordered_multimap", "unordered_multiset"
)

/** DurationUnit beside Duration and seconds. (v0.1.295 duration and unit audit). */
internal val KOTLIN_DUR_WORDS = KOTLIN_MAP_WORDS + setOf(
    "DurationUnit"
)

/** TimeUnit beside Duration, Period and ChronoUnit. (v0.1.295 duration and unit audit). */
internal val JAVA_DUR_WORDS = JAVA_MAP_WORDS + setOf(
    "TimeUnit"
)

/** Temporal Duration and Instant beside Temporal and Date. (v0.1.295 duration and unit audit). */
internal val JAVASCRIPT_DUR_WORDS = JAVASCRIPT_QUE_WORDS + setOf(
    "Duration", "Instant"
)

/** Duration, ContinuousClock and SuspendingClock beside TimeInterval. (v0.1.295 duration and unit audit). */
internal val SWIFT_DUR_WORDS = SWIFT_QUE_WORDS + setOf(
    "Duration", "ContinuousClock", "SuspendingClock"
)

/** Singular duration units and TimeUnit beside Duration and FiniteDuration. (v0.1.295 duration and unit audit). */
internal val SCALA_DUR_WORDS = SCALA_MAP_WORDS + setOf(
    "hour", "minute", "second", "day",
    "millisecond", "microsecond", "nanosecond", "TimeUnit"
)

/** DiffTime conversion functions beside NominalDiffTime and DiffTime. (v0.1.295 duration and unit audit). */
internal val HASKELL_DUR_WORDS = HASKELL_MAP_WORDS + setOf(
    "secondsToDiffTime", "picosecondsToDiffTime", "secondsToNominalDiffTime", "nominalDiffTimeToSeconds"
)

/** TimeDuration beside TimeCategory and seconds. (v0.1.295 duration and unit audit). */
internal val GROOVY_DUR_WORDS = GROOVY_MAP_WORDS + setOf(
    "TimeDuration"
)

/** append, appendLine and CharSequence beside StringBuilder and buildString. (v0.1.296 string builder audit). */
internal val KOTLIN_SB_WORDS = KOTLIN_DUR_WORDS + setOf(
    "append", "appendLine", "CharSequence", "Appendable",
    "joinTo"
)

/** StringJoiner and CharSequence, Appendable beside StringBuilder. (v0.1.296 string builder audit). */
internal val JAVA_SB_WORDS = JAVA_DUR_WORDS + setOf(
    "StringJoiner", "CharSequence", "Appendable", "append"
)

/** joined and StringProtocol beside String and append. (v0.1.296 string builder audit). */
internal val SWIFT_SB_WORDS = SWIFT_DUR_WORDS + setOf(
    "joined", "StringProtocol"
)

/** writeAll, writeln and join beside StringBuffer; write stays plain. (v0.1.296 string builder audit). */
internal val DART_SB_WORDS = DART_MAP_WORDS + setOf(
    "writeAll", "writeln", "writeCharCode", "join"
)

/** StringBuilder, mkString and StringContext beside List. (v0.1.296 string builder audit). */
internal val SCALA_SB_WORDS = SCALA_DUR_WORDS + setOf(
    "StringBuilder", "append", "mkString", "StringContext",
    "addString"
)

/** Builder and toLazyText, ShowS beside singleton; Data segment stays plain. (v0.1.296 string builder audit). */
internal val HASKELL_SB_WORDS = HASKELL_DUR_WORDS + setOf(
    "Builder", "toLazyText", "fromText", "fromString",
    "fromLazyText", "ShowS", "showString", "byteString"
)

/** join and concat beside String and StringIO. (v0.1.296 string builder audit). */
internal val RUBY_SB_WORDS = RUBY_MAP_WORDS + setOf(
    "join", "concat"
)

/** Append, AppendLine and AppendJoin beside StringBuilder. (v0.1.296 string builder audit). */
internal val CSHARP_SB_WORDS = CSHARP_MAP_WORDS + setOf(
    "Append", "AppendLine", "AppendJoin"
)

/** join and str_repeat beside implode and sprintf; stored lowercase. (v0.1.296 string builder audit). */
internal val PHP_SB_WORDS = PHP_QUE_WORDS + setOf(
    "join", "str_repeat"
)

/** iodata_to_binary and join beside IO and Enum; iodata stays plain. (v0.1.296 string builder audit). */
internal val ELIXIR_SB_WORDS = ELIXIR_QUE_WORDS + setOf(
    "iodata_to_binary", "iodata_length", "join"
)

/** StringBuilder, StringBuffer and GString beside TimeDuration. (v0.1.296 string builder audit). */
internal val GROOVY_SB_WORDS = GROOVY_DUR_WORDS + setOf(
    "StringBuilder", "StringBuffer", "append", "join",
    "GString"
)

/** appendString and appendFormat beside NSMutableString. (v0.1.296 string builder audit). */
internal val OBJECTIVE_C_SB_WORDS = OBJECTIVE_C_MAP_WORDS + setOf(
    "appendString", "appendFormat"
)

/** LISTAGG and CONCAT_WS beside CONCAT and GROUP_CONCAT. (v0.1.296 string builder audit). */
internal val SQL_SB_FUNCTIONS = SQL_ZIP_FUNCTIONS + setOf(
    "LISTAGG", "CONCAT_WS"
)

/** WriteString and NewBufferString beside Builder and Buffer; package names stay plain. (v0.1.296 string builder audit). */
internal val GO_SB_WORDS = GO_QUE_WORDS + setOf(
    "WriteString", "WriteByte", "WriteRune", "NewBufferString"
)

/** vasprintf beside asprintf and snprintf. (v0.1.296 string builder audit). */
internal val C_SB_WORDS = C_STRM_WORDS + setOf(
    "vasprintf"
)

/** MathContext and RoundingMode, toBigInteger beside BigInteger and BigDecimal; HALF_UP stays plain. (v0.1.297 big number audit). */
internal val KOTLIN_BIG_WORDS = KOTLIN_SB_WORDS + setOf(
    "MathContext", "RoundingMode", "toBigInteger", "toBigDecimal"
)

/** MathContext and RoundingMode beside BigInteger and BigDecimal; HALF_UP stays plain. (v0.1.297 big number audit). */
internal val JAVA_BIG_WORDS = JAVA_SB_WORDS + setOf(
    "MathContext", "RoundingMode"
)

/** getcontext and localcontext, Context and ROUND_HALF_UP beside Decimal and Fraction. (v0.1.297 big number audit). */
internal val PYTHON_BIG_WORDS = PYTHON_MAP_WORDS + setOf(
    "getcontext", "localcontext", "Context", "DefaultContext",
    "limit_denominator", "ROUND_HALF_UP", "ROUND_DOWN", "ROUND_UP",
    "ROUND_CEILING", "ROUND_FLOOR", "ROUND_HALF_EVEN", "ROUND_HALF_DOWN",
    "ROUND_05UP"
)

/** BigInt64Array and BigUint64Array, asIntN beside BigInt; TypeScript inherits. (v0.1.297 big number audit). */
internal val JAVASCRIPT_BIG_WORDS = JAVASCRIPT_DUR_WORDS + setOf(
    "BigInt64Array", "BigUint64Array", "asIntN", "asUintN"
)

/** Float, Rat and Word beside Int and NewInt; big package name stays plain. (v0.1.297 big number audit). */
internal val GO_BIG_WORDS = GO_SB_WORDS + setOf(
    "Float", "Rat", "Word"
)

/** Decimal and NSDecimalNumberHandler beside NSDecimalNumber. (v0.1.297 big number audit). */
internal val SWIFT_BIG_WORDS = SWIFT_SB_WORDS + setOf(
    "Decimal", "NSDecimalNumberHandler"
)

/** RoundingMode beside BigInt and BigDecimal; HALF_UP stays plain. (v0.1.297 big number audit). */
internal val SCALA_BIG_WORDS = SCALA_SB_WORDS + setOf(
    "RoundingMode"
)

/** numerator and denominator beside Integer and Rational. (v0.1.297 big number audit). */
internal val HASKELL_BIG_WORDS = HASKELL_SB_WORDS + setOf(
    "numerator", "denominator"
)

/** bcadd and bcmul, gmp_add and gmp_init; stored lowercase. (v0.1.297 big number audit). */
internal val PHP_BIG_WORDS = PHP_SB_WORDS + setOf(
    "bcadd", "bcsub", "bcmul", "bcdiv",
    "bcmod", "bccomp", "bcpow", "bcpowmod",
    "bcsqrt", "bcscale", "gmp_add", "gmp_sub",
    "gmp_mul", "gmp_init", "gmp_strval"
)

/** Decimal beside Integer; new and add stay plain. (v0.1.297 big number audit). */
internal val ELIXIR_BIG_WORDS = ELIXIR_SB_WORDS + setOf(
    "Decimal"
)

/** intmax_t and uintmax_t, int_least64_t beside int64_t and uint64_t. (v0.1.297 big number audit). */
internal val C_BIG_WORDS = C_SB_WORDS + setOf(
    "intmax_t", "uintmax_t", "int_least64_t", "uint_least64_t",
    "int_fast64_t", "uint_fast64_t"
)

/** __int128 and cpp_int, cpp_dec_float_50 beside int64_t; boost segment stays plain. (v0.1.297 big number audit). */
internal val CPLUSPLUS_BIG_WORDS = CPLUSPLUS_MAP_WORDS + setOf(
    "__int128", "cpp_int", "cpp_dec_float_50"
)

/** NSDecimal and decimalNumberWithString, NSDecimalNumberHandler beside NSDecimalNumber. (v0.1.297 big number audit). */
internal val OBJECTIVE_C_BIG_WORDS = OBJECTIVE_C_SB_WORDS + setOf(
    "NSDecimal", "decimalNumberWithString", "decimalValue", "NSDecimalNumberHandler",
    "defaultDecimalNumberHandler", "NSDecimalNumberBehaviors"
)

/** DEC and MONEY beside DECIMAL and NUMERIC. (v0.1.297 big number audit). */
internal val SQL_BIG_FUNCTIONS = SQL_SB_FUNCTIONS + setOf(
    "DEC", "MONEY"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val KOTLIN_CHR_WORDS = KOTLIN_BIG_WORDS + setOf(
    "isLetter", "isDigit", "isWhitespace", "isUpperCase",
    "isLowerCase", "uppercaseChar", "lowercaseChar", "titlecaseChar",
    "digitToInt", "isLetterOrDigit", "CharCategory", "Character",
    "codePointAt"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val JAVA_CHR_WORDS = JAVA_BIG_WORDS + setOf(
    "codePointAt", "codePointBefore", "isLetter", "isDigit",
    "isWhitespace", "isUpperCase", "isLowerCase", "toChars",
    "isAlphabetic", "isLetterOrDigit", "charCount"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val PYTHON_CHR_WORDS = PYTHON_BIG_WORDS + setOf(
    "isalpha", "isdigit", "isspace", "isupper",
    "islower", "normalize"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val JAVASCRIPT_CHR_WORDS = JAVASCRIPT_BIG_WORDS + setOf(
    "codePointAt"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val RUST_CHR_WORDS = RUST_QUE_WORDS + setOf(
    "is_alphabetic", "is_numeric", "is_whitespace", "is_alphanumeric",
    "is_uppercase", "is_lowercase", "to_digit", "len_utf8",
    "from_u32"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val GO_CHR_WORDS = GO_BIG_WORDS + setOf(
    "IsLetter", "IsDigit", "IsSpace", "IsGraphic",
    "IsPrint", "IsUpper", "IsLower", "IsControl",
    "IsPunct", "ToTitle", "SimpleFold", "DecodeRune",
    "DecodeRuneInString", "EncodeRune", "RuneCount", "RuneCountInString",
    "ValidRune"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val SWIFT_CHR_WORDS = SWIFT_BIG_WORDS + setOf(
    "isLetter", "isNumber", "isWhitespace", "UnicodeScalar",
    "unicodeScalars", "asciiValue", "isUppercase", "isLowercase",
    "isASCII"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val DART_CHR_WORDS = DART_SB_WORDS + setOf(
    "runes", "Runes", "codeUnitAt", "codeUnits",
    "fromCharCode", "fromCharCodes"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val SCALA_CHR_WORDS = SCALA_BIG_WORDS + setOf(
    "isLetter", "isDigit", "isWhitespace", "toUpper",
    "toLower", "isUpper", "isLower", "Character"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val HASKELL_CHR_WORDS = HASKELL_BIG_WORDS + setOf(
    "isAlpha", "isDigit", "isSpace", "ord",
    "chr", "isAlphaNum", "isUpper", "isLower",
    "digitToInt", "intToDigit", "isAscii", "isPrint"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val RUBY_CHR_WORDS = RUBY_SB_WORDS + setOf(
    "ord", "chr", "codepoints", "each_codepoint",
    "each_char"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val CSHARP_CHR_WORDS = CSHARP_SB_WORDS + setOf(
    "IsLetter", "IsDigit", "IsWhiteSpace", "IsUpper",
    "IsLower", "IsLetterOrDigit", "GetUnicodeCategory"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val PHP_CHR_WORDS = PHP_BIG_WORDS + setOf(
    "ord", "chr", "mb_ord", "mb_chr",
    "ctype_alpha", "ctype_digit", "ctype_space", "ctype_upper",
    "ctype_lower", "ctype_alnum", "ctype_cntrl", "ctype_graph",
    "ctype_print", "ctype_punct", "ctype_xdigit"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val LUA_CHR_WORDS = LUA_RND_WORDS + setOf(
    "char"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val ELIXIR_CHR_WORDS = ELIXIR_BIG_WORDS + setOf(
    "codepoints", "graphemes", "next_codepoint", "next_grapheme"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val GROOVY_CHR_WORDS = GROOVY_SB_WORDS + setOf(
    "isLetter", "isDigit", "isWhitespace", "isUpperCase",
    "isLowerCase"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val C_CHR_WORDS = C_BIG_WORDS + setOf(
    "isalpha", "isdigit", "isspace", "toupper",
    "tolower", "wchar_t", "wint_t", "towupper",
    "towlower", "iswalpha", "iswdigit", "isupper",
    "islower", "isalnum", "iscntrl", "isgraph",
    "isprint", "ispunct", "isxdigit", "iswspace",
    "iswupper", "iswlower", "iswalnum"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val CPLUSPLUS_CHR_WORDS = CPLUSPLUS_BIG_WORDS + setOf(
    "isalpha", "isdigit", "isspace", "isupper",
    "islower", "isalnum", "toupper", "tolower",
    "towupper", "towlower", "iswalpha", "iswdigit",
    "iswspace"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val OBJECTIVE_C_CHR_WORDS = OBJECTIVE_C_BIG_WORDS + setOf(
    "NSCharacterSet", "NSMutableCharacterSet", "letterCharacterSet", "decimalDigitCharacterSet",
    "whitespaceCharacterSet", "whitespaceAndNewlineCharacterSet", "uppercaseLetterCharacterSet", "lowercaseLetterCharacterSet",
    "alphanumericCharacterSet", "unichar", "characterAtIndex", "characterIsMember"
)

/** Character and Unicode words beside the previous audit set. (v0.1.298 character audit). */
internal val SQL_CHR_FUNCTIONS = SQL_BIG_FUNCTIONS + setOf(
    "ASCII", "NCHAR", "CHR"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val KOTLIN_COL_WORDS = KOTLIN_CHR_WORDS + setOf(
    "ColorSpace", "ColorSpaces", "ColorModel", "toArgb",
    "luminance", "argb", "hsvToColor", "colorToHSV",
    "compositeOver", "ColorStateList", "ColorFilter", "ColorMatrix",
    "ColorUtils", "calculateLuminance", "blendARGB", "HSLToColor",
    "colorToHSL"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val JAVA_COL_WORDS = JAVA_CHR_WORDS + setOf(
    "ColorSpace", "ColorModel", "getColorModel", "getColorSpace",
    "getRGB", "HSBtoRGB", "RGBtoHSB", "ICC_Profile",
    "ICC_ColorSpace", "ColorConvertOp", "SystemColor"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val GO_COL_WORDS = GO_CHR_WORDS + setOf(
    "CMYK", "Alpha", "Palette", "NRGBA64",
    "Gray16", "Alpha16", "YCbCr", "NYCbCrA",
    "NRGBAModel", "RGBA64Model", "NRGBA64Model", "AlphaModel",
    "Alpha16Model", "Gray16Model", "CMYKModel", "YCbCrModel"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val SWIFT_COL_WORDS = SWIFT_CHR_WORDS + setOf(
    "UIColor", "NSColor", "Color", "CGColor",
    "CGColorSpace", "CGColorSpaceCreateDeviceRGB", "systemRed", "systemBlue",
    "systemGreen", "labelColor", "cgColor"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val DART_COL_WORDS = DART_CHR_WORDS + setOf(
    "HSLColor", "HSVColor", "fromColor", "withOpacity",
    "withAlpha", "withValues", "computeLuminance", "MaterialColor",
    "MaterialAccentColor", "ColorSwatch", "alphaBlend", "fromARGB",
    "fromRGBO", "estimateBrightnessForColor"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val SCALA_COL_WORDS = SCALA_CHR_WORDS + setOf(
    "Color", "ColorSpace", "ColorModel", "ICC_Profile"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val CSHARP_COL_WORDS = CSHARP_CHR_WORDS + setOf(
    "Color", "ColorTranslator", "KnownColor", "FromArgb",
    "FromName", "FromKnownColor", "ToHtml", "FromHtml",
    "ToArgb", "SystemColors", "ColorConverter", "ColorBlend",
    "ColorMatrix"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val GROOVY_COL_WORDS = GROOVY_CHR_WORDS + setOf(
    "Color", "ColorSpace", "ColorModel"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val OBJECTIVE_C_COL_WORDS = OBJECTIVE_C_CHR_WORDS + setOf(
    "UIColor", "NSColor", "CGColor", "CGColorRef",
    "CGColorSpace", "CGColorSpaceRef", "CGColorCreate", "CGColorSpaceCreateDeviceRGB",
    "redColor", "blueColor", "systemRedColor", "colorWithRed",
    "colorWithWhite", "colorWithHue", "labelColor"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val PHP_COL_WORDS = PHP_CHR_WORDS + setOf(
    "imagecolorsforindex", "imagecolorallocatealpha", "imagecolorat", "imagecolorclosest",
    "imagecolorexact", "imagecolorresolve", "imagecolorset", "imagecolorstotal",
    "imagecolortransparent"
)

/** Colour value words beside the previous audit set. (v0.1.299 colour audit). */
internal val CSS_COL_WORDS = CSS_OPT_WORDS + setOf(
    "rgb", "rgba", "hsl", "hsla",
    "hwb", "lab", "lch", "oklab",
    "oklch", "color-mix", "light-dark"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val KOTLIN_GEO_WORDS = KOTLIN_COL_WORDS + setOf(
    "Point", "PointF", "Size", "SizeF",
    "IntOffset", "Offset", "IntSize", "IntRect",
    "DpSize", "DpOffset"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val JAVA_GEO_WORDS = JAVA_COL_WORDS + setOf(
    "Point", "PointF", "Dimension", "Rectangle",
    "Point2D", "Rectangle2D", "Dimension2D", "Insets",
    "Polygon", "Size", "SizeF"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val JAVASCRIPT_GEO_WORDS = JAVASCRIPT_CHR_WORDS + setOf(
    "DOMRect", "DOMPoint", "DOMRectReadOnly", "DOMPointReadOnly",
    "DOMQuad", "DOMMatrix", "DOMMatrixReadOnly", "getBoundingClientRect",
    "getClientRects"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val GO_GEO_WORDS = GO_COL_WORDS + setOf(
    "Dx", "Dy", "Empty", "Pt",
    "Rect", "Canon", "Union", "Intersect",
    "Overlaps", "Size"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val SWIFT_GEO_WORDS = SWIFT_COL_WORDS + setOf(
    "CGPoint", "CGSize", "CGRect", "CGVector",
    "NSPoint", "NSSize", "NSRect"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val DART_GEO_WORDS = DART_COL_WORDS + setOf(
    "Offset", "Size", "Radius", "fromCircle",
    "fromCenter", "fromLTRB", "fromPoints", "fromRectAndRadius"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val CSHARP_GEO_WORDS = CSHARP_COL_WORDS + setOf(
    "Point", "Size", "Rectangle", "PointF",
    "SizeF", "RectangleF"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val GROOVY_GEO_WORDS = GROOVY_COL_WORDS + setOf(
    "Point", "Rectangle", "Dimension", "Point2D",
    "Rectangle2D", "Dimension2D", "Insets", "Polygon"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val OBJECTIVE_C_GEO_WORDS = OBJECTIVE_C_COL_WORDS + setOf(
    "CGPoint", "CGSize", "CGRect", "NSPoint",
    "NSSize", "NSRect", "CGPointMake", "CGSizeMake",
    "CGRectMake", "NSMakePoint", "NSMakeSize", "NSMakeRect",
    "CGPointZero", "CGSizeZero", "CGRectZero", "NSZeroPoint",
    "NSZeroSize", "NSZeroRect", "CGVector", "CGVectorMake"
)

/** Geometry and size words beside the previous audit set. (v0.1.300 geometry audit). */
internal val SQL_GEO_FUNCTIONS = SQL_CHR_FUNCTIONS + setOf(
    "POINT", "GEOMETRY", "LINESTRING", "POLYGON"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val KOTLIN_FONT_WORDS = KOTLIN_GEO_WORDS + setOf(
    "Font", "FontFamily", "FontWeight", "FontStyle",
    "TextStyle", "Typeface", "SpanStyle", "ParagraphStyle",
    "TextDecoration", "TextAlign", "TextOverflow", "FontVariation",
    "AnnotatedString", "FontSynthesis", "FontListFontFamily", "TextPaint",
    "FontFamilyResolver", "FontLoadingStrategy", "BaselineShift", "TextGeometricTransform",
    "LineHeightStyle", "TextIndent", "Hyphens", "LineBreak"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val JAVA_FONT_WORDS = JAVA_GEO_WORDS + setOf(
    "Font", "FontMetrics", "Typeface", "TextPaint",
    "TextLayout", "FontRenderContext", "GlyphVector", "AttributedString",
    "TextAttribute", "GraphicsEnvironment", "FontFormatException", "LineMetrics",
    "TextHitInfo"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val JAVASCRIPT_FONT_WORDS = JAVASCRIPT_GEO_WORDS + setOf(
    "FontFace", "FontFaceSet"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val GO_FONT_WORDS = GO_GEO_WORDS + setOf(
    "Face", "Drawer", "MeasureString", "BoundString",
    "MeasureBytes", "BoundBytes"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val SWIFT_FONT_WORDS = SWIFT_GEO_WORDS + setOf(
    "UIFont", "NSFont", "Font", "UIFontDescriptor",
    "NSFontDescriptor", "UIFontMetrics", "CTFontCreateWithName", "CTFont",
    "UIFontTextStyle", "NSFontManager", "CTFontDescriptorCreateWithNameAndSize"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val DART_FONT_WORDS = DART_GEO_WORDS + setOf(
    "TextStyle", "FontWeight", "FontStyle", "FontVariation",
    "FontFeature", "TextDecoration", "TextAlign", "TextOverflow",
    "StrutStyle", "TextScaler", "TextSpan", "InlineSpan",
    "TextHeightBehavior", "WidgetSpan"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val SCALA_FONT_WORDS = SCALA_COL_WORDS + setOf(
    "Font", "FontMetrics"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val CSHARP_FONT_WORDS = CSHARP_GEO_WORDS + setOf(
    "Font", "FontFamily", "FontStyle", "FontConverter",
    "InstalledFontCollection", "PrivateFontCollection", "GenericFontFamilies", "FontUnit",
    "SystemFonts"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val PHP_FONT_WORDS = PHP_COL_WORDS + setOf(
    "imagettftext", "imagettfbbox", "imagefttext", "imageftbbox",
    "imagefontwidth", "imagefontheight", "imageloadfont"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val GROOVY_FONT_WORDS = GROOVY_GEO_WORDS + setOf(
    "Font", "FontMetrics"
)

/** Font and text style words beside the previous audit set. (v0.1.301 font audit). */
internal val OBJECTIVE_C_FONT_WORDS = OBJECTIVE_C_GEO_WORDS + setOf(
    "UIFont", "NSFont", "UIFontDescriptor", "NSFontDescriptor",
    "UIFontMetrics", "CTFontRef", "CTFontCreateWithName", "CTFontDescriptorRef",
    "CTFontDescriptorCreateWithNameAndSize", "NSFontManager", "systemFontOfSize", "boldSystemFontOfSize",
    "italicSystemFontOfSize"
)

/** Animation and transition words beside the previous audit set. (v0.1.302 animation audit). */
internal val KOTLIN_ANIM_WORDS = KOTLIN_FONT_WORDS + setOf(
    "AnimationSpec", "TweenSpec", "SpringSpec", "KeyframesSpec",
    "SnapSpec", "RepeatableSpec", "InfiniteRepeatableSpec", "AnimationState",
    "Animatable", "animateFloatAsState", "animateColorAsState", "animateDpAsState",
    "animateIntAsState", "animateValueAsState", "updateTransition", "rememberInfiniteTransition",
    "AnimatedVisibility", "AnimatedContent", "Crossfade", "tween",
    "keyframes", "repeatable", "infiniteRepeatable"
)

/** Animation and transition words beside the previous audit set. (v0.1.302 animation audit). */
internal val JAVA_ANIM_WORDS = JAVA_FONT_WORDS + setOf(
    "Animator", "ObjectAnimator", "ValueAnimator", "AnimatorSet",
    "TimeInterpolator", "LinearInterpolator", "AccelerateDecelerateInterpolator", "AnimationUtils",
    "LayoutTransition", "TransitionManager", "Scene", "ChangeBounds",
    "Fade", "Slide", "Explode", "AutoTransition"
)

/** Animation and transition words beside the previous audit set. (v0.1.302 animation audit). */
internal val JAVASCRIPT_ANIM_WORDS = JAVASCRIPT_FONT_WORDS + setOf(
    "Animation", "KeyframeEffect", "AnimationEffect", "AnimationTimeline",
    "DocumentTimeline", "cancelAnimationFrame", "getAnimations"
)

/** Animation and transition words beside the previous audit set. (v0.1.302 animation audit). */
internal val SWIFT_ANIM_WORDS = SWIFT_FONT_WORDS + setOf(
    "withAnimation", "Animation", "Animatable", "matchedGeometryEffect"
)

/** Animation and transition words beside the previous audit set. (v0.1.302 animation audit). */
internal val DART_ANIM_WORDS = DART_FONT_WORDS + setOf(
    "AnimationController", "Animation", "Tween", "ColorTween",
    "CurvedAnimation", "AnimatedBuilder", "AnimatedContainer", "AnimatedOpacity",
    "Hero", "Curves", "AnimationStatus", "TickerProvider"
)

/** Animation and transition words beside the previous audit set. (v0.1.302 animation audit). */
internal val SCALA_ANIM_WORDS = SCALA_FONT_WORDS + setOf(
    "AnimationTimer", "Animator", "ObjectAnimator", "ValueAnimator",
    "AnimatorSet", "TimeInterpolator", "LinearInterpolator", "AccelerateDecelerateInterpolator",
    "AnimationUtils", "LayoutTransition", "TransitionManager", "Scene",
    "ChangeBounds", "Fade", "Slide", "Explode",
    "AutoTransition"
)

/** Animation and transition words beside the previous audit set. (v0.1.302 animation audit). */
internal val CSHARP_ANIM_WORDS = CSHARP_FONT_WORDS + setOf(
    "Storyboard", "DoubleAnimation", "ColorAnimation", "ThicknessAnimation",
    "BeginStoryboard", "EasingFunction", "QuadraticEase", "CubicEase",
    "SineEase", "BackEase", "BounceEase", "ElasticEase"
)

/** Animation and transition words beside the previous audit set. (v0.1.302 animation audit). */
internal val GROOVY_ANIM_WORDS = GROOVY_FONT_WORDS + setOf(
    "Animator", "ObjectAnimator", "ValueAnimator", "AnimatorSet",
    "TimeInterpolator", "LinearInterpolator", "AccelerateDecelerateInterpolator", "AnimationUtils",
    "LayoutTransition", "TransitionManager", "Scene", "ChangeBounds",
    "Fade", "Slide", "Explode", "AutoTransition"
)

/** Animation and transition words beside the previous audit set. (v0.1.302 animation audit). */
internal val OBJECTIVE_C_ANIM_WORDS = OBJECTIVE_C_FONT_WORDS + setOf(
    "UIViewPropertyAnimator", "CABasicAnimation", "CAKeyframeAnimation", "CASpringAnimation",
    "CATransition", "CAAnimationGroup", "CAMediaTimingFunction"
)

/** Accessibility words beside the previous audit set. (v0.1.303 accessibility audit). */
internal val KOTLIN_A11Y_WORDS = KOTLIN_ANIM_WORDS + setOf(
    "SemanticsPropertyReceiver", "SemanticsPropertyKey", "SemanticsConfiguration", "Role",
    "LiveRegionMode", "CustomAccessibilityAction", "semantics", "clearAndSetSemantics",
    "contentDescription", "stateDescription", "onClickLabel", "invisibleToUser",
    "traversalIndex", "isTraversalGroup"
)

/** Accessibility words beside the previous audit set. (v0.1.303 accessibility audit). */
internal val JAVA_A11Y_WORDS = JAVA_ANIM_WORDS + setOf(
    "AccessibilityManager", "AccessibilityNodeInfo", "AccessibilityEvent", "AccessibilityRecord",
    "AccessibilityService", "AccessibilityServiceInfo", "AccessibilityWindowInfo", "AccessibilityNodeProvider",
    "AccessibilityInteractionClient", "AccessibilityDelegate"
)

/** Accessibility words beside the previous audit set. (v0.1.303 accessibility audit). */
internal val JAVASCRIPT_A11Y_WORDS = JAVASCRIPT_ANIM_WORDS + setOf(
    "AccessibleNode", "ariaLabel", "ariaHidden", "ariaExpanded"
)

/** Accessibility words beside the previous audit set. (v0.1.303 accessibility audit). */
internal val SWIFT_A11Y_WORDS = SWIFT_ANIM_WORDS + setOf(
    "accessibilityLabel", "accessibilityValue", "accessibilityHint", "accessibilityElement",
    "accessibilityAddTraits", "accessibilityRemoveTraits", "accessibilityIdentifier", "accessibilityTraits",
    "UIAccessibility", "UIAccessibilityTraits", "AXCustomContent", "AccessibilityTraits"
)

/** Accessibility words beside the previous audit set. (v0.1.303 accessibility audit). */
internal val DART_A11Y_WORDS = DART_ANIM_WORDS + setOf(
    "Semantics", "SemanticsProperties", "SemanticsNode", "SemanticsOwner",
    "SemanticsConfiguration", "SemanticsAction", "SemanticsFlag", "ExcludeSemantics",
    "MergeSemantics", "BlockSemantics", "IndexedSemantics", "SemanticsDebugger"
)

/** Accessibility words beside the previous audit set. (v0.1.303 accessibility audit). */
internal val SCALA_A11Y_WORDS = SCALA_ANIM_WORDS + setOf(
    "AccessibilityManager", "AccessibilityNodeInfo", "AccessibilityEvent", "AccessibilityRecord",
    "AccessibilityService", "AccessibilityServiceInfo", "AccessibilityWindowInfo", "AccessibilityNodeProvider",
    "AccessibilityInteractionClient", "AccessibilityDelegate"
)

/** Accessibility words beside the previous audit set. (v0.1.303 accessibility audit). */
internal val CSHARP_A11Y_WORDS = CSHARP_ANIM_WORDS + setOf(
    "AutomationPeer", "AutomationProperties", "AutomationElement", "AutomationControlType",
    "AutomationLiveSetting", "InvokePattern", "ValuePattern", "SelectionPattern",
    "TogglePattern", "ExpandCollapsePattern", "RangeValuePattern", "ScrollPattern",
    "TextPattern"
)

/** Accessibility words beside the previous audit set. (v0.1.303 accessibility audit). */
internal val GROOVY_A11Y_WORDS = GROOVY_ANIM_WORDS + setOf(
    "AccessibilityManager", "AccessibilityNodeInfo", "AccessibilityEvent", "AccessibilityRecord",
    "AccessibilityService", "AccessibilityServiceInfo", "AccessibilityWindowInfo", "AccessibilityNodeProvider",
    "AccessibilityInteractionClient", "AccessibilityDelegate"
)

/** Accessibility words beside the previous audit set. (v0.1.303 accessibility audit). */
internal val OBJECTIVE_C_A11Y_WORDS = OBJECTIVE_C_ANIM_WORDS + setOf(
    "UIAccessibility", "UIAccessibilityElement", "UIAccessibilityCustomAction", "UIAccessibilityCustomRotor",
    "NSAccessibility", "NSAccessibilityElement", "accessibilityLabel"
)

/** Clipboard and drag-and-drop words beside the previous audit set. (v0.1.304 clipboard and drag-and-drop audit). */
internal val KOTLIN_CLIP_WORDS = KOTLIN_A11Y_WORDS + setOf(
    "ClipboardManager", "Clipboard", "ClipData", "ClipEntry",
    "ClipDescription", "DragAndDropTarget", "DragAndDropEvent", "DragAndDropTransferData",
    "dragAndDropSource", "dragAndDropTarget", "LocalClipboardManager", "LocalClipboard"
)

/** Clipboard and drag-and-drop words beside the previous audit set. (v0.1.304 clipboard and drag-and-drop audit). */
internal val JAVA_CLIP_WORDS = JAVA_A11Y_WORDS + setOf(
    "ClipboardManager", "ClipData", "ClipDescription", "DragEvent",
    "DragShadowBuilder", "OnDragListener", "OnClipboardChangedListener", "Transferable",
    "DataFlavor", "StringSelection", "ClipboardOwner", "DropTarget",
    "DragSource", "DropTargetAdapter"
)

/** Clipboard and drag-and-drop words beside the previous audit set. (v0.1.304 clipboard and drag-and-drop audit). */
internal val JAVASCRIPT_CLIP_WORDS = JAVASCRIPT_A11Y_WORDS + setOf(
    "Clipboard", "ClipboardItem", "ClipboardEvent", "DataTransfer",
    "DataTransferItem", "DataTransferItemList", "DragEvent"
)

/** Clipboard and drag-and-drop words beside the previous audit set. (v0.1.304 clipboard and drag-and-drop audit). */
internal val SWIFT_CLIP_WORDS = SWIFT_A11Y_WORDS + setOf(
    "UIPasteboard", "NSPasteboard", "NSPasteboardItem", "NSDraggingSession",
    "NSDraggingItem", "NSDraggingInfo", "UIDragItem", "UIDragSession",
    "UIDropSession", "UIDropProposal", "UIDragPreview", "NSItemProvider"
)

/** Clipboard and drag-and-drop words beside the previous audit set. (v0.1.304 clipboard and drag-and-drop audit). */
internal val DART_CLIP_WORDS = DART_A11Y_WORDS + setOf(
    "Clipboard", "ClipboardData", "Draggable", "DragTarget",
    "LongPressDraggable", "Feedback", "DraggableDetails", "DragTargetDetails",
    "DragUpdateDetails", "DragEndDetails"
)

/** Clipboard and drag-and-drop words beside the previous audit set. (v0.1.304 clipboard and drag-and-drop audit). */
internal val SCALA_CLIP_WORDS = SCALA_A11Y_WORDS + setOf(
    "ClipboardManager", "ClipData", "ClipDescription", "DragEvent",
    "DragShadowBuilder", "OnDragListener", "OnClipboardChangedListener", "Transferable",
    "DataFlavor", "StringSelection", "ClipboardOwner", "DropTarget",
    "DragSource", "DropTargetAdapter"
)

/** Clipboard and drag-and-drop words beside the previous audit set. (v0.1.304 clipboard and drag-and-drop audit). */
internal val CSHARP_CLIP_WORDS = CSHARP_A11Y_WORDS + setOf(
    "Clipboard", "DataObject", "DragEventArgs", "GiveFeedbackEventArgs",
    "QueryContinueDragEventArgs", "DragDropEffects", "DragDropKeyStates", "IDataObject",
    "ClipboardDataFormat"
)

/** Clipboard and drag-and-drop words beside the previous audit set. (v0.1.304 clipboard and drag-and-drop audit). */
internal val GROOVY_CLIP_WORDS = GROOVY_A11Y_WORDS + setOf(
    "ClipboardManager", "ClipData", "ClipDescription", "DragEvent",
    "DragShadowBuilder", "OnDragListener", "OnClipboardChangedListener", "Transferable",
    "DataFlavor", "StringSelection", "ClipboardOwner", "DropTarget",
    "DragSource", "DropTargetAdapter"
)

/** Clipboard and drag-and-drop words beside the previous audit set. (v0.1.304 clipboard and drag-and-drop audit). */
internal val OBJECTIVE_C_CLIP_WORDS = OBJECTIVE_C_A11Y_WORDS + setOf(
    "UIPasteboard", "NSPasteboard", "NSPasteboardItem", "UIDragItem",
    "UIDragSession", "UIDropSession", "NSDraggingSession", "NSItemProvider"
)

/** Sensor and location words beside the previous audit set. (v0.1.305 sensor and location audit). */
internal val KOTLIN_LOC_WORDS = KOTLIN_CLIP_WORDS + setOf(
    "SensorManager", "Sensor", "SensorEvent", "SensorEventListener",
    "SensorListener", "LocationManager", "Location", "LocationListener",
    "LocationRequest", "LocationCallback", "LocationResult", "Geocoder",
    "Address", "Criteria", "GnssStatus", "GnssMeasurementsEvent",
    "FusedLocationProviderClient", "Geofence", "GeofencingClient", "GeofencingRequest",
    "ActivityRecognitionClient", "StepDetector"
)

/** Sensor and location words beside the previous audit set. (v0.1.305 sensor and location audit). */
internal val JAVA_LOC_WORDS = JAVA_CLIP_WORDS + setOf(
    "SensorManager", "Sensor", "SensorEvent", "SensorEventListener",
    "SensorListener", "LocationManager", "Location", "LocationListener",
    "LocationRequest", "LocationCallback", "LocationResult", "Geocoder",
    "Address", "Criteria", "GnssStatus", "GnssMeasurementsEvent",
    "FusedLocationProviderClient", "Geofence", "GeofencingClient", "GeofencingRequest",
    "ActivityRecognitionClient", "StepDetector"
)

/** Sensor and location words beside the previous audit set. (v0.1.305 sensor and location audit). */
internal val JAVASCRIPT_LOC_WORDS = JAVASCRIPT_CLIP_WORDS + setOf(
    "Geolocation", "GeolocationPosition", "GeolocationCoordinates", "GeolocationPositionError",
    "Accelerometer", "Gyroscope", "Magnetometer", "AbsoluteOrientationSensor",
    "RelativeOrientationSensor", "LinearAccelerationSensor", "GravitySensor", "AmbientLightSensor",
    "ProximitySensor"
)

/** Sensor and location words beside the previous audit set. (v0.1.305 sensor and location audit). */
internal val SWIFT_LOC_WORDS = SWIFT_CLIP_WORDS + setOf(
    "CLLocationManager", "CLLocation", "CLLocationCoordinate2D", "CLHeading",
    "CLRegion", "CLCircularRegion", "CLBeaconRegion", "CMMotionManager",
    "CMDeviceMotion", "CMAccelerometerData", "CMGyroData", "CMMagnetometerData",
    "CMAltimeter", "CMPedometer", "CLGeocoder", "CLPlacemark"
)

/** Sensor and location words beside the previous audit set. (v0.1.305 sensor and location audit). */
internal val DART_LOC_WORDS = DART_CLIP_WORDS + setOf(
    "Geolocator", "Position", "LocationSettings", "LocationAccuracy",
    "Placemark", "AccelerometerEvent", "GyroscopeEvent", "MagnetometerEvent",
    "UserAccelerometerEvent", "BarometerEvent", "CompassEvent"
)

/** Sensor and location words beside the previous audit set. (v0.1.305 sensor and location audit). */
internal val SCALA_LOC_WORDS = SCALA_CLIP_WORDS + setOf(
    "SensorManager", "Sensor", "SensorEvent", "SensorEventListener",
    "SensorListener", "LocationManager", "Location", "LocationListener",
    "LocationRequest", "LocationCallback", "LocationResult", "Geocoder",
    "Address", "Criteria", "GnssStatus", "GnssMeasurementsEvent",
    "FusedLocationProviderClient", "Geofence", "GeofencingClient", "GeofencingRequest",
    "ActivityRecognitionClient", "StepDetector"
)

/** Sensor and location words beside the previous audit set. (v0.1.305 sensor and location audit). */
internal val CSHARP_LOC_WORDS = CSHARP_CLIP_WORDS + setOf(
    "GeoCoordinateWatcher", "GeoCoordinate", "GeoPosition", "Geolocator",
    "Geoposition", "Geocoordinate", "Accelerometer", "Gyroscope",
    "Magnetometer", "Compass", "Inclinometer", "LightSensor",
    "ProximitySensor", "Barometer", "Altimeter"
)

/** Sensor and location words beside the previous audit set. (v0.1.305 sensor and location audit). */
internal val GROOVY_LOC_WORDS = GROOVY_CLIP_WORDS + setOf(
    "SensorManager", "Sensor", "SensorEvent", "SensorEventListener",
    "SensorListener", "LocationManager", "Location", "LocationListener",
    "LocationRequest", "LocationCallback", "LocationResult", "Geocoder",
    "Address", "Criteria", "GnssStatus", "GnssMeasurementsEvent",
    "FusedLocationProviderClient", "Geofence", "GeofencingClient", "GeofencingRequest",
    "ActivityRecognitionClient", "StepDetector"
)

/** Sensor and location words beside the previous audit set. (v0.1.305 sensor and location audit). */
internal val OBJECTIVE_C_LOC_WORDS = OBJECTIVE_C_CLIP_WORDS + setOf(
    "CLLocationManager", "CLLocation", "CLHeading", "CLRegion",
    "CLCircularRegion", "CMMotionManager", "CMDeviceMotion", "CMAltimeter",
    "CMPedometer", "CLGeocoder", "CLPlacemark"
)

/** Notification and push words beside the previous audit set. (v0.1.306 notification and push audit). */
internal val KOTLIN_NOTIF_WORDS = KOTLIN_LOC_WORDS + setOf(
    "NotificationManager", "Notification", "NotificationChannel", "NotificationChannelGroup",
    "NotificationCompat", "NotificationManagerCompat", "RemoteViews", "PendingIntent",
    "AlarmManager", "BroadcastReceiver", "StatusBarNotification", "NotificationListenerService",
    "FirebaseMessaging", "FirebaseMessagingService", "RemoteMessage", "Builder"
)

/** Notification and push words beside the previous audit set. (v0.1.306 notification and push audit). */
internal val JAVA_NOTIF_WORDS = JAVA_LOC_WORDS + setOf(
    "NotificationManager", "Notification", "NotificationChannel", "NotificationChannelGroup",
    "NotificationCompat", "NotificationManagerCompat", "RemoteViews", "PendingIntent",
    "AlarmManager", "BroadcastReceiver", "StatusBarNotification", "NotificationListenerService",
    "FirebaseMessaging", "FirebaseMessagingService", "RemoteMessage", "Builder"
)

/** Notification and push words beside the previous audit set. (v0.1.306 notification and push audit). */
internal val JAVASCRIPT_NOTIF_WORDS = JAVASCRIPT_LOC_WORDS + setOf(
    "Notification", "NotificationEvent", "NotificationOptions", "PushManager",
    "PushSubscription", "PushSubscriptionOptions", "PushEvent", "PushMessageData",
    "ServiceWorkerRegistration", "ServiceWorker", "ServiceWorkerContainer", "ExtendableEvent",
    "FetchEvent", "SyncEvent", "PeriodicSyncEvent", "BackgroundFetchEvent",
    "NotificationPermission"
)

/** Notification and push words beside the previous audit set. (v0.1.306 notification and push audit). */
internal val SWIFT_NOTIF_WORDS = SWIFT_LOC_WORDS + setOf(
    "UNUserNotificationCenter", "UNNotificationRequest", "UNNotificationContent", "UNMutableNotificationContent",
    "UNNotificationTrigger", "UNTimeIntervalNotificationTrigger", "UNCalendarNotificationTrigger", "UNLocationNotificationTrigger",
    "UNNotificationAction", "UNNotificationCategory", "UNNotificationResponse", "UNNotification",
    "UNNotificationSettings", "UNAuthorizationOptions", "UNNotificationAttachment", "UNNotificationSound"
)

/** Notification and push words beside the previous audit set. (v0.1.306 notification and push audit). */
internal val DART_NOTIF_WORDS = DART_LOC_WORDS + setOf(
    "FlutterLocalNotificationsPlugin", "NotificationDetails", "AndroidNotificationDetails", "IOSNotificationDetails",
    "DarwinNotificationDetails", "InitializationSettings", "AndroidInitializationSettings", "IOSInitializationSettings",
    "DarwinInitializationSettings", "NotificationResponse", "PendingNotificationRequest", "ActiveNotification",
    "FirebaseMessaging", "RemoteMessage", "RemoteNotification", "NotificationSettings"
)

/** Notification and push words beside the previous audit set. (v0.1.306 notification and push audit). */
internal val SCALA_NOTIF_WORDS = SCALA_LOC_WORDS + setOf(
    "NotificationManager", "Notification", "NotificationChannel", "NotificationChannelGroup",
    "NotificationCompat", "NotificationManagerCompat", "RemoteViews", "PendingIntent",
    "AlarmManager", "BroadcastReceiver", "StatusBarNotification", "NotificationListenerService",
    "FirebaseMessaging", "FirebaseMessagingService", "RemoteMessage", "Builder"
)

/** Notification and push words beside the previous audit set. (v0.1.306 notification and push audit). */
internal val CSHARP_NOTIF_WORDS = CSHARP_LOC_WORDS + setOf(
    "ToastNotification", "ToastNotificationManager", "ToastContentBuilder", "ScheduledToastNotification",
    "PushNotificationChannel", "PushNotificationChannelManager", "WnsPushNotificationChannel", "BadgeNotification",
    "TileNotification", "TileUpdater", "BadgeUpdater", "NotificationData",
    "NotificationReceivedEventArgs"
)

/** Notification and push words beside the previous audit set. (v0.1.306 notification and push audit). */
internal val GROOVY_NOTIF_WORDS = GROOVY_LOC_WORDS + setOf(
    "NotificationManager", "Notification", "NotificationChannel", "NotificationChannelGroup",
    "NotificationCompat", "NotificationManagerCompat", "RemoteViews", "PendingIntent",
    "AlarmManager", "BroadcastReceiver", "StatusBarNotification", "NotificationListenerService",
    "FirebaseMessaging", "FirebaseMessagingService", "RemoteMessage", "Builder"
)

/** Notification and push words beside the previous audit set. (v0.1.306 notification and push audit). */
internal val OBJECTIVE_C_NOTIF_WORDS = OBJECTIVE_C_LOC_WORDS + setOf(
    "UNUserNotificationCenter", "UNNotificationRequest", "UNMutableNotificationContent", "UNNotificationTrigger",
    "UNTimeIntervalNotificationTrigger", "UNCalendarNotificationTrigger", "UNNotificationAction", "UNNotificationCategory",
    "UNNotificationResponse", "UNNotificationSettings", "UILocalNotification", "UIUserNotificationSettings"
)

/** Printing words beside the previous audit set. (v0.1.307 printing audit). */
internal val KOTLIN_PRINT_WORDS = KOTLIN_NOTIF_WORDS + setOf(
    "PrintManager", "PrintDocumentAdapter", "PrintAttributes", "PrintJob",
    "PrinterId", "PrinterInfo", "PrinterCapabilitiesInfo", "PrintService",
    "PrintJobInfo", "PrintDocumentInfo", "PrintedPdfDocument", "PdfDocument",
    "PdfRenderer", "PrinterDiscoverySession", "MediaSize"
)

/** Printing words beside the previous audit set. (v0.1.307 printing audit). */
internal val JAVA_PRINT_WORDS = JAVA_NOTIF_WORDS + setOf(
    "PrintManager", "PrintDocumentAdapter", "PrintAttributes", "PrintJob",
    "PrinterId", "PrinterInfo", "PrinterCapabilitiesInfo", "PrintService",
    "PrintJobInfo", "PrintDocumentInfo", "PrintedPdfDocument", "PdfDocument",
    "PdfRenderer", "PrinterDiscoverySession", "MediaSize", "PrinterJob",
    "Printable", "Pageable", "PageFormat", "Paper",
    "PrintServiceLookup", "DocPrintJob", "Doc", "DocFlavor",
    "SimpleDoc", "PrintRequestAttributeSet", "HashPrintRequestAttributeSet", "PrintServiceAttributeSet",
    "StreamPrintService", "StreamPrintServiceFactory"
)

/** Printing words beside the previous audit set. (v0.1.307 printing audit). */
internal val SWIFT_PRINT_WORDS = SWIFT_NOTIF_WORDS + setOf(
    "UIPrintInteractionController", "UIPrintInfo", "UIPrintFormatter", "UIPrintPageRenderer",
    "UIPrinter", "NSPrintOperation", "NSPrintInfo", "NSPrintPanel",
    "NSPageLayout", "NSPrintPreviewController"
)

/** Printing words beside the previous audit set. (v0.1.307 printing audit). */
internal val DART_PRINT_WORDS = DART_NOTIF_WORDS + setOf(
    "Printing", "PdfPreview", "PdfPageFormat", "LayoutCallback",
    "PrintingInfo", "Printer", "PdfDocument"
)

/** Printing words beside the previous audit set. (v0.1.307 printing audit). */
internal val SCALA_PRINT_WORDS = SCALA_NOTIF_WORDS + setOf(
    "PrintManager", "PrintDocumentAdapter", "PrintAttributes", "PrintJob",
    "PrinterId", "PrinterInfo", "PrinterCapabilitiesInfo", "PrintService",
    "PrintJobInfo", "PrintDocumentInfo", "PrintedPdfDocument", "PdfDocument",
    "PdfRenderer", "PrinterDiscoverySession", "MediaSize", "PrinterJob",
    "Printable", "Pageable", "PageFormat", "Paper",
    "PrintServiceLookup", "DocPrintJob", "Doc", "DocFlavor",
    "SimpleDoc", "PrintRequestAttributeSet", "HashPrintRequestAttributeSet", "PrintServiceAttributeSet",
    "StreamPrintService", "StreamPrintServiceFactory"
)

/** Printing words beside the previous audit set. (v0.1.307 printing audit). */
internal val CSHARP_PRINT_WORDS = CSHARP_NOTIF_WORDS + setOf(
    "PrintDocument", "PrintDialog", "PrintPreviewDialog", "PrintPreviewControl",
    "PageSetupDialog", "PrinterSettings", "PageSettings", "PaperSize",
    "PaperSource", "PrintController", "StandardPrintController", "PreviewPrintController",
    "PrintPageEventArgs", "QueryPageSettingsEventArgs", "PrintEventArgs"
)

/** Printing words beside the previous audit set. (v0.1.307 printing audit). */
internal val GROOVY_PRINT_WORDS = GROOVY_NOTIF_WORDS + setOf(
    "PrintManager", "PrintDocumentAdapter", "PrintAttributes", "PrintJob",
    "PrinterId", "PrinterInfo", "PrinterCapabilitiesInfo", "PrintService",
    "PrintJobInfo", "PrintDocumentInfo", "PrintedPdfDocument", "PdfDocument",
    "PdfRenderer", "PrinterDiscoverySession", "MediaSize", "PrinterJob",
    "Printable", "Pageable", "PageFormat", "Paper",
    "PrintServiceLookup", "DocPrintJob", "Doc", "DocFlavor",
    "SimpleDoc", "PrintRequestAttributeSet", "HashPrintRequestAttributeSet", "PrintServiceAttributeSet",
    "StreamPrintService", "StreamPrintServiceFactory"
)

/** Printing words beside the previous audit set. (v0.1.307 printing audit). */
internal val OBJECTIVE_C_PRINT_WORDS = OBJECTIVE_C_NOTIF_WORDS + setOf(
    "UIPrintInteractionController", "UIPrintInfo", "UIPrintFormatter", "UIPrintPageRenderer",
    "UIPrinter", "NSPrintOperation", "NSPrintInfo", "NSPrintPanel",
    "NSPageLayout"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val KOTLIN_VALID_WORDS = KOTLIN_PRINT_WORDS + setOf(
    "Validator", "ValidationResult", "ConstraintValidator", "ConstraintViolation",
    "ConstraintViolationException", "ValidatorFactory", "Validation", "ValidationException",
    "NotNull", "NotBlank", "NotEmpty", "Size",
    "Pattern", "Email", "Min", "Max",
    "Positive", "Negative", "Past", "Future",
    "Digits", "DecimalMin", "DecimalMax", "AssertTrue",
    "AssertFalse", "Valid", "Validated"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val JAVA_VALID_WORDS = JAVA_PRINT_WORDS + setOf(
    "Validator", "ValidationResult", "ConstraintValidator", "ConstraintViolation",
    "ConstraintViolationException", "ValidatorFactory", "Validation", "ValidationException",
    "NotNull", "NotBlank", "NotEmpty", "Size",
    "Pattern", "Email", "Min", "Max",
    "Positive", "Negative", "Past", "Future",
    "Digits", "DecimalMin", "DecimalMax", "AssertTrue",
    "AssertFalse", "Valid", "Validated"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val JAVASCRIPT_VALID_WORDS = JAVASCRIPT_NOTIF_WORDS + setOf(
    "ValidityState", "FormData", "FormDataEvent", "SubmitEvent",
    "HTMLFormElement", "HTMLInputElement", "HTMLSelectElement", "HTMLTextAreaElement",
    "HTMLButtonElement", "HTMLFieldSetElement", "HTMLOutputElement", "RadioNodeList"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val SWIFT_VALID_WORDS = SWIFT_PRINT_WORDS + setOf(
    "Form", "SecureField", "DatePicker", "Slider",
    "Stepper", "FormStyle", "GroupedFormStyle", "ColumnsFormStyle",
    "TextFieldStyle", "RoundedBorderTextFieldStyle", "PlainTextFieldStyle"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val DART_VALID_WORDS = DART_PRINT_WORDS + setOf(
    "Form", "FormState", "FormField", "FormFieldState",
    "TextFormField", "DropdownButtonFormField", "InputDecoration", "TextInputFormatter",
    "FilteringTextInputFormatter", "LengthLimitingTextInputFormatter"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val SCALA_VALID_WORDS = SCALA_PRINT_WORDS + setOf(
    "Validator", "ValidationResult", "ConstraintValidator", "ConstraintViolation",
    "ConstraintViolationException", "ValidatorFactory", "Validation", "ValidationException",
    "NotNull", "NotBlank", "NotEmpty", "Size",
    "Pattern", "Email", "Min", "Max",
    "Positive", "Negative", "Past", "Future",
    "Digits", "DecimalMin", "DecimalMax", "AssertTrue",
    "AssertFalse", "Valid", "Validated"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val CSHARP_VALID_WORDS = CSHARP_PRINT_WORDS + setOf(
    "ValidationResult", "ValidationContext", "Validator", "RequiredAttribute",
    "StringLengthAttribute", "RangeAttribute", "RegularExpressionAttribute", "EmailAddressAttribute",
    "PhoneAttribute", "UrlAttribute", "CompareAttribute", "DataTypeAttribute",
    "DisplayAttribute", "ValidationAttribute", "IValidatableObject", "ValidationException",
    "CustomValidationAttribute", "CreditCardAttribute", "FileExtensionsAttribute", "MaxLengthAttribute",
    "MinLengthAttribute"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val GROOVY_VALID_WORDS = GROOVY_PRINT_WORDS + setOf(
    "Validator", "ValidationResult", "ConstraintValidator", "ConstraintViolation",
    "ConstraintViolationException", "ValidatorFactory", "Validation", "ValidationException",
    "NotNull", "NotBlank", "NotEmpty", "Size",
    "Pattern", "Email", "Min", "Max",
    "Positive", "Negative", "Past", "Future",
    "Digits", "DecimalMin", "DecimalMax", "AssertTrue",
    "AssertFalse", "Valid", "Validated"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val OBJECTIVE_C_VALID_WORDS = OBJECTIVE_C_PRINT_WORDS + setOf(
    "NSPredicate"
)

/** Validation and form words beside the previous audit set. (v0.1.308 validation and form audit). */
internal val PYTHON_VALID_WORDS = PYTHON_CHR_WORDS + setOf(
    "ValidationError"
)

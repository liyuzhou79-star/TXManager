package com.tuxunmanager.android

/**
 * v0.1.259 collection audit word additions, kept in their own
 * file: SyntaxHighlight.kt has grown so many keyword tables
 * that its class initializer hit the JVM method size limit,
 * so new word groups land here and the tables in
 * SyntaxHighlight.kt union them in. Same colors, same
 * lookup — only the storage moved.
 */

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
internal val KOTLIN_CAST_WORDS = setOf(
    "toByte", "toShort", "toInt", "toLong", "toFloat", "toDouble",
    "toChar", "toBoolean", "toString", "toUByte", "toUShort", "toUInt",
    "toULong", "toByteOrNull", "toShortOrNull", "toIntOrNull",
    "toLongOrNull", "toFloatOrNull", "toDoubleOrNull",
    "toBooleanStrict", "toBooleanStrictOrNull", "unsafeCast",
    "checkNotNull", "requireNotNull"
)

/** Java valueOf and parse family, the Number value family and Class.cast, the same class as List and Pattern. (v0.1.261 cast audit). */
internal val JAVA_CAST_WORDS = setOf(
    "valueOf", "parseInt", "parseLong", "parseDouble", "parseFloat",
    "parseBoolean", "parseByte", "parseShort", "toString", "intValue",
    "longValue", "doubleValue", "floatValue", "byteValue",
    "shortValue", "booleanValue", "charValue", "cast"
)

/** C string-to-number family beside atoi and atof. (v0.1.261 cast audit). */
internal val C_CAST_WORDS = setOf(
    "atol", "atoll", "strtol", "strtoll", "strtoul", "strtoull",
    "strtod", "strtof", "strtold"
)

/** C++ string conversion family; std itself stays plain. (v0.1.261 cast audit). */
internal val CPLUSPLUS_CAST_WORDS = setOf(
    "stoi", "stol", "stoll", "stoul", "stoull", "stof", "stod",
    "stold", "to_string", "to_wstring"
)

/** Objective-C bridge casts, the NSNumber value family and the class checks, the same Foundation class as NSString. (v0.1.261 cast audit). */
internal val OBJECTIVE_C_CAST_WORDS = setOf(
    "__bridge", "__bridge_retained", "__bridge_transfer", "intValue",
    "longValue", "doubleValue", "floatValue", "boolValue",
    "stringValue", "integerValue", "unsignedIntValue",
    "unsignedLongValue", "isKindOfClass", "isMemberOfClass"
)

/** JavaScript conversion methods beside Number and parseInt. (v0.1.261 cast audit). */
internal val JAVASCRIPT_CAST_WORDS = setOf(
    "toString", "valueOf"
)

/** Python typing.cast beside int and isinstance. (v0.1.261 cast audit). */
internal val PYTHON_CAST_WORDS = setOf(
    "cast"
)

/** Rust From and Into method names, parse, to_string and transmute; the trait names stay plain. (v0.1.261 cast audit). */
internal val RUST_CAST_WORDS = setOf(
    "from", "into", "try_from", "try_into", "parse", "to_string",
    "transmute", "from_str", "as_ref", "as_str"
)

/** Go strconv package head and its conversion functions; other package names stay plain. (v0.1.261 cast audit). */
internal val GO_CAST_WORDS = setOf(
    "strconv", "Atoi", "Itoa", "ParseInt", "ParseUint", "ParseFloat",
    "ParseBool", "FormatInt", "FormatUint", "FormatFloat",
    "FormatBool", "Quote", "Unquote"
)

/** Swift Foundation bridge types, the same class as NSString in the Objective-C table, and the NSNumber value family. (v0.1.261 cast audit). */
internal val SWIFT_CAST_WORDS = setOf(
    "NSString", "NSNumber", "NSArray", "NSDictionary", "NSData",
    "NSDate", "NSURL", "NSError", "NSObject", "NSSet", "intValue",
    "doubleValue", "floatValue", "boolValue", "stringValue"
)

/** C# Convert class, its To family, and Parse and TryParse, the same class as List and Regex. (v0.1.261 cast audit). */
internal val CSHARP_CAST_WORDS = setOf(
    "Convert", "ToString", "ToInt32", "ToInt64", "ToInt16", "ToDouble",
    "ToSingle", "ToDecimal", "ToBoolean", "ToByte", "ToChar",
    "ToDateTime", "Parse", "TryParse"
)

/** PHP settype and the val family beside intval and strval. (v0.1.261 cast audit). */
internal val PHP_CAST_WORDS = setOf(
    "settype", "gettype", "boolval", "doubleval"
)

/** Ruby to conversion methods and class checks; the question mark stays plain, like block_given. Rational joins Integer and Float. (v0.1.261 cast audit). */
internal val RUBY_CAST_WORDS = setOf(
    "to_i", "to_s", "to_f", "to_a", "to_h", "to_sym", "to_r", "to_c",
    "to_int", "to_str", "to_ary", "to_hash", "is_a", "kind_of",
    "instance_of", "Rational"
)

/** Lua math.tointeger beside tonumber and tostring. (v0.1.261 cast audit). */
internal val LUA_CAST_WORDS = setOf(
    "tointeger"
)

/** Dart parse and conversion methods beside RegExp. (v0.1.261 cast audit). */
internal val DART_CAST_WORDS = setOf(
    "parse", "tryParse", "toString", "toInt", "toDouble"
)

/** Scala cast methods and the to conversion family beside List and Regex. (v0.1.261 cast audit). */
internal val SCALA_CAST_WORDS = setOf(
    "asInstanceOf", "isInstanceOf", "toInt", "toLong", "toDouble",
    "toFloat", "toChar", "toByte", "toShort", "toBoolean", "toString"
)

/** Groovy to conversion family and coerce beside Pattern. (v0.1.261 cast audit). */
internal val GROOVY_CAST_WORDS = setOf(
    "toInteger", "toLong", "toDouble", "toFloat", "toBoolean",
    "toBigDecimal", "toBigInteger", "toShort", "toByte", "toCharacter",
    "coerce", "toString"
)

/** Haskell numeric conversion functions beside read and show. (v0.1.261 cast audit). */
internal val HASKELL_CAST_WORDS = setOf(
    "fromIntegral", "coerce", "unsafeCoerce", "realToFrac",
    "toRational", "fromRational", "floor", "ceiling", "round",
    "truncate", "properFraction"
)

/** Elixir conversion functions and module heads; their other function names stay plain, like Map and Enum. (v0.1.261 cast audit). */
internal val ELIXIR_CAST_WORDS = setOf(
    "String", "Integer", "Float", "Atom", "List", "inspect",
    "to_string", "to_charlist", "to_integer", "to_float", "to_atom"
)

/** SQL convert family beside CAST in the keyword table. (v0.1.261 cast audit). */
internal val SQL_CAST_FUNCTIONS = setOf(
    "CONVERT", "TRY_CAST", "TRY_CONVERT"
)

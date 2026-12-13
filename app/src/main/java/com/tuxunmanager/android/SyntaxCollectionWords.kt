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

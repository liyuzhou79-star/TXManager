package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageRoomDeepTest: roomdeep audit tests
 * in v0.1.437 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageRoomDeepTest {

    @Test
    fun roomdeep437KotlinJavaScala() {
        // v0.1.437 roomdeep audit: Kotlin databaseBuilder and fallbackToDestructiveMigration, Java databaseBuilder, Scala databaseBuilder, RoomDatabase dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "RoomDatabase", "val", "SQLiteDatabase", "val", "Cursor", "val", "ContentValues", "val", "Database", "val", "Query", "val", "Transaction", "val", "AutoMigrationSpec", "val", "MigrationContainer", "val", "DatabaseConfiguration", "val", "AutoMigration", "val", "addObserver", "val", "removeObserver", "val", "ValidationResult", "val", "Room", "val", "Migration", "val", "Entity", "val", "Dao", "val", "Insert", "val", "Update", "val", "Delete", "val", "Index", "val", "PrimaryKey", "val", "ForeignKey", "val", "ColumnInfo", "val", "Embedded", "val", "Relation", "val", "Junction", "val", "Fts4", "val", "Fts3", "val", "DatabaseView", "val", "RawQuery", "val", "Upsert", "val", "MapInfo", "val", "ProvidedTypeConverter", "val", "RewriteQueriesToDropUnusedColumns", "val", "SkipQueryVerification", "val", "databaseBuilder", "val", "inMemoryDatabaseBuilder", "val", "addMigrations", "val", "addAutoMigrations", "val", "fallbackToDestructiveMigration", "val", "fallbackToDestructiveMigrationOnDowngrade", "val", "fallbackToDestructiveMigrationFrom", "val", "allowMainThreadQueries", "val", "setJournalMode", "val", "setQueryExecutor", "val", "setTransactionExecutor", "val", "enableMultiInstanceInvalidation", "val", "createFromAsset", "val", "createFromFile", "val", "createFromInputStream", "val", "addCallback", "val", "setDriver", "val", "setQueryCoroutineContext", "val", "getOpenHelper", "val", "getInvalidationTracker", "val", "runInTransaction", "val", "compileStatement", "val", "beginTransaction", "val", "endTransaction", "val", "setTransactionSuccessful", "val", "inTransaction", "val", "execSQL", "val", "onDestructiveMigration", "val", "onPostMigrate", "val", "refreshVersionsAsync", "val", "SupportSQLiteDatabase", "val", "SupportSQLiteOpenHelper", "val", "SupportSQLiteQuery", "val", "SupportSQLiteStatement", "val", "SupportSQLiteQueryBuilder", "val", "FrameworkSQLiteOpenHelperFactory", "val", "SimpleSQLiteQuery", "val", "SupportSQLiteOpenHelperFactory", "val", "RoomOpenHelper", "val", "RoomSQLiteQuery", "val", "InvalidationTracker", "val", "FtsOptions", "val", "DeleteColumn", "val", "DeleteTable", "val", "RenameColumn", "val", "RenameTable", "val", "OnConflictStrategy", "val", "JournalMode", "val", "WRITE_AHEAD_LOGGING", "val", "RoomTrackingLiveData", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: RoomDatabase = x; val a1: SQLiteDatabase = x; val a2: Cursor = x; val a3: ContentValues = x; val a4: Database = x; val a5: Query = x; val a6: Transaction = x; val a7: AutoMigrationSpec = x; val a8: MigrationContainer = x; val a9: DatabaseConfiguration = x; val a10: AutoMigration = x; val a11: addObserver = x; val a12: removeObserver = x; val a13: ValidationResult = x; val a14: Room = x; val a15: Migration = x; val a16: Entity = x; val a17: Dao = x; val a18: Insert = x; val a19: Update = x; val a20: Delete = x; val a21: Index = x; val a22: PrimaryKey = x; val a23: ForeignKey = x; val a24: ColumnInfo = x; val a25: Embedded = x; val a26: Relation = x; val a27: Junction = x; val a28: Fts4 = x; val a29: Fts3 = x; val a30: DatabaseView = x; val a31: RawQuery = x; val a32: Upsert = x; val a33: MapInfo = x; val a34: ProvidedTypeConverter = x; val a35: RewriteQueriesToDropUnusedColumns = x; val a36: SkipQueryVerification = x; val a37: databaseBuilder = x; val a38: inMemoryDatabaseBuilder = x; val a39: addMigrations = x; val a40: addAutoMigrations = x; val a41: fallbackToDestructiveMigration = x; val a42: fallbackToDestructiveMigrationOnDowngrade = x; val a43: fallbackToDestructiveMigrationFrom = x; val a44: allowMainThreadQueries = x; val a45: setJournalMode = x; val a46: setQueryExecutor = x; val a47: setTransactionExecutor = x; val a48: enableMultiInstanceInvalidation = x; val a49: createFromAsset = x; val a50: createFromFile = x; val a51: createFromInputStream = x; val a52: addCallback = x; val a53: setDriver = x; val a54: setQueryCoroutineContext = x; val a55: getOpenHelper = x; val a56: getInvalidationTracker = x; val a57: runInTransaction = x; val a58: compileStatement = x; val a59: beginTransaction = x; val a60: endTransaction = x; val a61: setTransactionSuccessful = x; val a62: inTransaction = x; val a63: execSQL = x; val a64: onDestructiveMigration = x; val a65: onPostMigrate = x; val a66: refreshVersionsAsync = x; val a67: SupportSQLiteDatabase = x; val a68: SupportSQLiteOpenHelper = x; val a69: SupportSQLiteQuery = x; val a70: SupportSQLiteStatement = x; val a71: SupportSQLiteQueryBuilder = x; val a72: FrameworkSQLiteOpenHelperFactory = x; val a73: SimpleSQLiteQuery = x; val a74: SupportSQLiteOpenHelperFactory = x; val a75: RoomOpenHelper = x; val a76: RoomSQLiteQuery = x; val a77: InvalidationTracker = x; val a78: FtsOptions = x; val a79: DeleteColumn = x; val a80: DeleteTable = x; val a81: RenameColumn = x; val a82: RenameTable = x; val a83: OnConflictStrategy = x; val a84: JournalMode = x; val a85: WRITE_AHEAD_LOGGING = x; val a86: RoomTrackingLiveData = x; val a87: room = x; val a88: database = x; val a89: dao = x; val a90: entity = x; val a91: android = x; val a92: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RoomDatabase = x; val a1: SQLiteDatabase = x; val a2: Cursor = x; val a3: ContentValues = x; val a4: Database = x; val a5: Query = x; val a6: Transaction = x; val a7: AutoMigrationSpec = x; val a8: MigrationContainer = x; val a9: DatabaseConfiguration = x; val a10: AutoMigration = x; val a11: addObserver = x; val a12: removeObserver = x; val a13: ValidationResult = x; val a14: Room = x; val a15: Migration = x; val a16: Entity = x; val a17: Dao = x; val a18: Insert = x; val a19: Update = x; val a20: Delete = x; val a21: Index = x; val a22: PrimaryKey = x; val a23: ForeignKey = x; val a24: ColumnInfo = x; val a25: Embedded = x; val a26: Relation = x; val a27: Junction = x; val a28: Fts4 = x; val a29: Fts3 = x; val a30: DatabaseView = x; val a31: RawQuery = x; val a32: Upsert = x; val a33: MapInfo = x; val a34: ProvidedTypeConverter = x; val a35: RewriteQueriesToDropUnusedColumns = x; val a36: SkipQueryVerification = x; val a37: databaseBuilder = x; val a38: inMemoryDatabaseBuilder = x; val a39: addMigrations = x; val a40: addAutoMigrations = x; val a41: fallbackToDestructiveMigration = x; val a42: fallbackToDestructiveMigrationOnDowngrade = x; val a43: fallbackToDestructiveMigrationFrom = x; val a44: allowMainThreadQueries = x; val a45: setJournalMode = x; val a46: setQueryExecutor = x; val a47: setTransactionExecutor = x; val a48: enableMultiInstanceInvalidation = x; val a49: createFromAsset = x; val a50: createFromFile = x; val a51: createFromInputStream = x; val a52: addCallback = x; val a53: setDriver = x; val a54: setQueryCoroutineContext = x; val a55: getOpenHelper = x; val a56: getInvalidationTracker = x; val a57: runInTransaction = x; val a58: compileStatement = x; val a59: beginTransaction = x; val a60: endTransaction = x; val a61: setTransactionSuccessful = x; val a62: inTransaction = x; val a63: execSQL = x; val a64: onDestructiveMigration = x; val a65: onPostMigrate = x; val a66: refreshVersionsAsync = x; val a67: SupportSQLiteDatabase = x; val a68: SupportSQLiteOpenHelper = x; val a69: SupportSQLiteQuery = x; val a70: SupportSQLiteStatement = x; val a71: SupportSQLiteQueryBuilder = x; val a72: FrameworkSQLiteOpenHelperFactory = x; val a73: SimpleSQLiteQuery = x; val a74: SupportSQLiteOpenHelperFactory = x; val a75: RoomOpenHelper = x; val a76: RoomSQLiteQuery = x; val a77: InvalidationTracker = x; val a78: FtsOptions = x; val a79: DeleteColumn = x; val a80: DeleteTable = x; val a81: RenameColumn = x; val a82: RenameTable = x; val a83: OnConflictStrategy = x; val a84: JournalMode = x; val a85: WRITE_AHEAD_LOGGING = x; val a86: RoomTrackingLiveData = x; val a87: room = x; val a88: database = x; val a89: dao = x; val a90: entity = x; val a91: android = x; val a92: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: room = x; val a1: database = x; val a2: dao = x; val a3: entity = x; val a4: table = x; val a5: column = x; val a6: schema = x; val a7: migration = x; val a8: query = x; val a9: cursor = x; val a10: sqlite = x; val a11: android = x; val a12: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: room = x; val a1: database = x; val a2: dao = x; val a3: entity = x; val a4: table = x; val a5: column = x; val a6: schema = x; val a7: migration = x; val a8: query = x; val a9: cursor = x; val a10: sqlite = x; val a11: android = x; val a12: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("RoomDatabase", "null", "SQLiteDatabase", "null", "Cursor", "null", "ContentValues", "null", "Database", "null", "Query", "null", "Transaction", "null", "AutoMigrationSpec", "null", "MigrationContainer", "null", "DatabaseConfiguration", "null", "AutoMigration", "null", "addObserver", "null", "removeObserver", "null", "ValidationResult", "null", "Room", "null", "Migration", "null", "Entity", "null", "Dao", "null", "Insert", "null", "Update", "null", "Delete", "null", "Index", "null", "PrimaryKey", "null", "ForeignKey", "null", "ColumnInfo", "null", "Embedded", "null", "Relation", "null", "Junction", "null", "Fts4", "null", "Fts3", "null", "DatabaseView", "null", "RawQuery", "null", "Upsert", "null", "MapInfo", "null", "ProvidedTypeConverter", "null", "RewriteQueriesToDropUnusedColumns", "null", "SkipQueryVerification", "null", "databaseBuilder", "null", "inMemoryDatabaseBuilder", "null", "addMigrations", "null", "addAutoMigrations", "null", "fallbackToDestructiveMigration", "null", "fallbackToDestructiveMigrationOnDowngrade", "null", "fallbackToDestructiveMigrationFrom", "null", "allowMainThreadQueries", "null", "setJournalMode", "null", "setQueryExecutor", "null", "setTransactionExecutor", "null", "enableMultiInstanceInvalidation", "null", "createFromAsset", "null", "createFromFile", "null", "createFromInputStream", "null", "addCallback", "null", "setDriver", "null", "setQueryCoroutineContext", "null", "getOpenHelper", "null", "getInvalidationTracker", "null", "runInTransaction", "null", "compileStatement", "null", "beginTransaction", "null", "endTransaction", "null", "setTransactionSuccessful", "null", "inTransaction", "null", "execSQL", "null", "onDestructiveMigration", "null", "onPostMigrate", "null", "refreshVersionsAsync", "null", "SupportSQLiteDatabase", "null", "SupportSQLiteOpenHelper", "null", "SupportSQLiteQuery", "null", "SupportSQLiteStatement", "null", "SupportSQLiteQueryBuilder", "null", "FrameworkSQLiteOpenHelperFactory", "null", "SimpleSQLiteQuery", "null", "SupportSQLiteOpenHelperFactory", "null", "RoomOpenHelper", "null", "RoomSQLiteQuery", "null", "InvalidationTracker", "null", "FtsOptions", "null", "DeleteColumn", "null", "DeleteTable", "null", "RenameColumn", "null", "RenameTable", "null", "OnConflictStrategy", "null", "JournalMode", "null", "WRITE_AHEAD_LOGGING", "null", "RoomTrackingLiveData", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("RoomDatabase a0 = null; SQLiteDatabase a1 = null; Cursor a2 = null; ContentValues a3 = null; Database a4 = null; Query a5 = null; Transaction a6 = null; AutoMigrationSpec a7 = null; MigrationContainer a8 = null; DatabaseConfiguration a9 = null; AutoMigration a10 = null; addObserver a11 = null; removeObserver a12 = null; ValidationResult a13 = null; Room a14 = null; Migration a15 = null; Entity a16 = null; Dao a17 = null; Insert a18 = null; Update a19 = null; Delete a20 = null; Index a21 = null; PrimaryKey a22 = null; ForeignKey a23 = null; ColumnInfo a24 = null; Embedded a25 = null; Relation a26 = null; Junction a27 = null; Fts4 a28 = null; Fts3 a29 = null; DatabaseView a30 = null; RawQuery a31 = null; Upsert a32 = null; MapInfo a33 = null; ProvidedTypeConverter a34 = null; RewriteQueriesToDropUnusedColumns a35 = null; SkipQueryVerification a36 = null; databaseBuilder a37 = null; inMemoryDatabaseBuilder a38 = null; addMigrations a39 = null; addAutoMigrations a40 = null; fallbackToDestructiveMigration a41 = null; fallbackToDestructiveMigrationOnDowngrade a42 = null; fallbackToDestructiveMigrationFrom a43 = null; allowMainThreadQueries a44 = null; setJournalMode a45 = null; setQueryExecutor a46 = null; setTransactionExecutor a47 = null; enableMultiInstanceInvalidation a48 = null; createFromAsset a49 = null; createFromFile a50 = null; createFromInputStream a51 = null; addCallback a52 = null; setDriver a53 = null; setQueryCoroutineContext a54 = null; getOpenHelper a55 = null; getInvalidationTracker a56 = null; runInTransaction a57 = null; compileStatement a58 = null; beginTransaction a59 = null; endTransaction a60 = null; setTransactionSuccessful a61 = null; inTransaction a62 = null; execSQL a63 = null; onDestructiveMigration a64 = null; onPostMigrate a65 = null; refreshVersionsAsync a66 = null; SupportSQLiteDatabase a67 = null; SupportSQLiteOpenHelper a68 = null; SupportSQLiteQuery a69 = null; SupportSQLiteStatement a70 = null; SupportSQLiteQueryBuilder a71 = null; FrameworkSQLiteOpenHelperFactory a72 = null; SimpleSQLiteQuery a73 = null; SupportSQLiteOpenHelperFactory a74 = null; RoomOpenHelper a75 = null; RoomSQLiteQuery a76 = null; InvalidationTracker a77 = null; FtsOptions a78 = null; DeleteColumn a79 = null; DeleteTable a80 = null; RenameColumn a81 = null; RenameTable a82 = null; OnConflictStrategy a83 = null; JournalMode a84 = null; WRITE_AHEAD_LOGGING a85 = null; RoomTrackingLiveData a86 = null; room a87 = null; database a88 = null; dao a89 = null; entity a90 = null; android a91 = null; androidx a92 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("RoomDatabase a0 = null; SQLiteDatabase a1 = null; Cursor a2 = null; ContentValues a3 = null; Database a4 = null; Query a5 = null; Transaction a6 = null; AutoMigrationSpec a7 = null; MigrationContainer a8 = null; DatabaseConfiguration a9 = null; AutoMigration a10 = null; addObserver a11 = null; removeObserver a12 = null; ValidationResult a13 = null; Room a14 = null; Migration a15 = null; Entity a16 = null; Dao a17 = null; Insert a18 = null; Update a19 = null; Delete a20 = null; Index a21 = null; PrimaryKey a22 = null; ForeignKey a23 = null; ColumnInfo a24 = null; Embedded a25 = null; Relation a26 = null; Junction a27 = null; Fts4 a28 = null; Fts3 a29 = null; DatabaseView a30 = null; RawQuery a31 = null; Upsert a32 = null; MapInfo a33 = null; ProvidedTypeConverter a34 = null; RewriteQueriesToDropUnusedColumns a35 = null; SkipQueryVerification a36 = null; databaseBuilder a37 = null; inMemoryDatabaseBuilder a38 = null; addMigrations a39 = null; addAutoMigrations a40 = null; fallbackToDestructiveMigration a41 = null; fallbackToDestructiveMigrationOnDowngrade a42 = null; fallbackToDestructiveMigrationFrom a43 = null; allowMainThreadQueries a44 = null; setJournalMode a45 = null; setQueryExecutor a46 = null; setTransactionExecutor a47 = null; enableMultiInstanceInvalidation a48 = null; createFromAsset a49 = null; createFromFile a50 = null; createFromInputStream a51 = null; addCallback a52 = null; setDriver a53 = null; setQueryCoroutineContext a54 = null; getOpenHelper a55 = null; getInvalidationTracker a56 = null; runInTransaction a57 = null; compileStatement a58 = null; beginTransaction a59 = null; endTransaction a60 = null; setTransactionSuccessful a61 = null; inTransaction a62 = null; execSQL a63 = null; onDestructiveMigration a64 = null; onPostMigrate a65 = null; refreshVersionsAsync a66 = null; SupportSQLiteDatabase a67 = null; SupportSQLiteOpenHelper a68 = null; SupportSQLiteQuery a69 = null; SupportSQLiteStatement a70 = null; SupportSQLiteQueryBuilder a71 = null; FrameworkSQLiteOpenHelperFactory a72 = null; SimpleSQLiteQuery a73 = null; SupportSQLiteOpenHelperFactory a74 = null; RoomOpenHelper a75 = null; RoomSQLiteQuery a76 = null; InvalidationTracker a77 = null; FtsOptions a78 = null; DeleteColumn a79 = null; DeleteTable a80 = null; RenameColumn a81 = null; RenameTable a82 = null; OnConflictStrategy a83 = null; JournalMode a84 = null; WRITE_AHEAD_LOGGING a85 = null; RoomTrackingLiveData a86 = null; room a87 = null; database a88 = null; dao a89 = null; entity a90 = null; android a91 = null; androidx a92 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("room a0 = null; database a1 = null; dao a2 = null; entity a3 = null; table a4 = null; column a5 = null; schema a6 = null; migration a7 = null; query a8 = null; cursor a9 = null; sqlite a10 = null; android a11 = null; androidx a12 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("room a0 = null; database a1 = null; dao a2 = null; entity a3 = null; table a4 = null; column a5 = null; schema a6 = null; migration a7 = null; query a8 = null; cursor a9 = null; sqlite a10 = null; android a11 = null; androidx a12 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "Cursor", "null", "val", "null", "val", "Database", "null", "val", "Query", "null", "val", "Transaction", "null", "val", "AutoMigrationSpec", "null", "val", "MigrationContainer", "null", "val", "DatabaseConfiguration", "null", "val", "AutoMigration", "null", "val", "addObserver", "null", "val", "removeObserver", "null", "val", "ValidationResult", "null", "val", "Room", "null", "val", "Migration", "null", "val", "Entity", "null", "val", "Dao", "null", "val", "Insert", "null", "val", "Update", "null", "val", "Delete", "null", "val", "Index", "null", "val", "PrimaryKey", "null", "val", "ForeignKey", "null", "val", "ColumnInfo", "null", "val", "Embedded", "null", "val", "Relation", "null", "val", "Junction", "null", "val", "Fts4", "null", "val", "Fts3", "null", "val", "DatabaseView", "null", "val", "RawQuery", "null", "val", "Upsert", "null", "val", "MapInfo", "null", "val", "ProvidedTypeConverter", "null", "val", "RewriteQueriesToDropUnusedColumns", "null", "val", "SkipQueryVerification", "null", "val", "databaseBuilder", "null", "val", "inMemoryDatabaseBuilder", "null", "val", "addMigrations", "null", "val", "addAutoMigrations", "null", "val", "fallbackToDestructiveMigration", "null", "val", "fallbackToDestructiveMigrationOnDowngrade", "null", "val", "fallbackToDestructiveMigrationFrom", "null", "val", "allowMainThreadQueries", "null", "val", "setJournalMode", "null", "val", "setQueryExecutor", "null", "val", "setTransactionExecutor", "null", "val", "enableMultiInstanceInvalidation", "null", "val", "createFromAsset", "null", "val", "createFromFile", "null", "val", "createFromInputStream", "null", "val", "addCallback", "null", "val", "setDriver", "null", "val", "setQueryCoroutineContext", "null", "val", "getOpenHelper", "null", "val", "getInvalidationTracker", "null", "val", "runInTransaction", "null", "val", "compileStatement", "null", "val", "beginTransaction", "null", "val", "endTransaction", "null", "val", "setTransactionSuccessful", "null", "val", "inTransaction", "null", "val", "execSQL", "null", "val", "onDestructiveMigration", "null", "val", "onPostMigrate", "null", "val", "refreshVersionsAsync", "null", "val", "SupportSQLiteDatabase", "null", "val", "SupportSQLiteOpenHelper", "null", "val", "SupportSQLiteQuery", "null", "val", "SupportSQLiteStatement", "null", "val", "SupportSQLiteQueryBuilder", "null", "val", "FrameworkSQLiteOpenHelperFactory", "null", "val", "SimpleSQLiteQuery", "null", "val", "SupportSQLiteOpenHelperFactory", "null", "val", "RoomOpenHelper", "null", "val", "RoomSQLiteQuery", "null", "val", "InvalidationTracker", "null", "val", "FtsOptions", "null", "val", "DeleteColumn", "null", "val", "DeleteTable", "null", "val", "RenameColumn", "null", "val", "RenameTable", "null", "val", "OnConflictStrategy", "null", "val", "JournalMode", "null", "val", "WRITE_AHEAD_LOGGING", "null", "val", "RoomTrackingLiveData", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: RoomDatabase = null; val a1: SQLiteDatabase = null; val a2: Cursor = null; val a3: ContentValues = null; val a4: Database = null; val a5: Query = null; val a6: Transaction = null; val a7: AutoMigrationSpec = null; val a8: MigrationContainer = null; val a9: DatabaseConfiguration = null; val a10: AutoMigration = null; val a11: addObserver = null; val a12: removeObserver = null; val a13: ValidationResult = null; val a14: Room = null; val a15: Migration = null; val a16: Entity = null; val a17: Dao = null; val a18: Insert = null; val a19: Update = null; val a20: Delete = null; val a21: Index = null; val a22: PrimaryKey = null; val a23: ForeignKey = null; val a24: ColumnInfo = null; val a25: Embedded = null; val a26: Relation = null; val a27: Junction = null; val a28: Fts4 = null; val a29: Fts3 = null; val a30: DatabaseView = null; val a31: RawQuery = null; val a32: Upsert = null; val a33: MapInfo = null; val a34: ProvidedTypeConverter = null; val a35: RewriteQueriesToDropUnusedColumns = null; val a36: SkipQueryVerification = null; val a37: databaseBuilder = null; val a38: inMemoryDatabaseBuilder = null; val a39: addMigrations = null; val a40: addAutoMigrations = null; val a41: fallbackToDestructiveMigration = null; val a42: fallbackToDestructiveMigrationOnDowngrade = null; val a43: fallbackToDestructiveMigrationFrom = null; val a44: allowMainThreadQueries = null; val a45: setJournalMode = null; val a46: setQueryExecutor = null; val a47: setTransactionExecutor = null; val a48: enableMultiInstanceInvalidation = null; val a49: createFromAsset = null; val a50: createFromFile = null; val a51: createFromInputStream = null; val a52: addCallback = null; val a53: setDriver = null; val a54: setQueryCoroutineContext = null; val a55: getOpenHelper = null; val a56: getInvalidationTracker = null; val a57: runInTransaction = null; val a58: compileStatement = null; val a59: beginTransaction = null; val a60: endTransaction = null; val a61: setTransactionSuccessful = null; val a62: inTransaction = null; val a63: execSQL = null; val a64: onDestructiveMigration = null; val a65: onPostMigrate = null; val a66: refreshVersionsAsync = null; val a67: SupportSQLiteDatabase = null; val a68: SupportSQLiteOpenHelper = null; val a69: SupportSQLiteQuery = null; val a70: SupportSQLiteStatement = null; val a71: SupportSQLiteQueryBuilder = null; val a72: FrameworkSQLiteOpenHelperFactory = null; val a73: SimpleSQLiteQuery = null; val a74: SupportSQLiteOpenHelperFactory = null; val a75: RoomOpenHelper = null; val a76: RoomSQLiteQuery = null; val a77: InvalidationTracker = null; val a78: FtsOptions = null; val a79: DeleteColumn = null; val a80: DeleteTable = null; val a81: RenameColumn = null; val a82: RenameTable = null; val a83: OnConflictStrategy = null; val a84: JournalMode = null; val a85: WRITE_AHEAD_LOGGING = null; val a86: RoomTrackingLiveData = null; val a87: room = null; val a88: database = null; val a89: dao = null; val a90: entity = null; val a91: android = null; val a92: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RoomDatabase = null; val a1: SQLiteDatabase = null; val a2: Cursor = null; val a3: ContentValues = null; val a4: Database = null; val a5: Query = null; val a6: Transaction = null; val a7: AutoMigrationSpec = null; val a8: MigrationContainer = null; val a9: DatabaseConfiguration = null; val a10: AutoMigration = null; val a11: addObserver = null; val a12: removeObserver = null; val a13: ValidationResult = null; val a14: Room = null; val a15: Migration = null; val a16: Entity = null; val a17: Dao = null; val a18: Insert = null; val a19: Update = null; val a20: Delete = null; val a21: Index = null; val a22: PrimaryKey = null; val a23: ForeignKey = null; val a24: ColumnInfo = null; val a25: Embedded = null; val a26: Relation = null; val a27: Junction = null; val a28: Fts4 = null; val a29: Fts3 = null; val a30: DatabaseView = null; val a31: RawQuery = null; val a32: Upsert = null; val a33: MapInfo = null; val a34: ProvidedTypeConverter = null; val a35: RewriteQueriesToDropUnusedColumns = null; val a36: SkipQueryVerification = null; val a37: databaseBuilder = null; val a38: inMemoryDatabaseBuilder = null; val a39: addMigrations = null; val a40: addAutoMigrations = null; val a41: fallbackToDestructiveMigration = null; val a42: fallbackToDestructiveMigrationOnDowngrade = null; val a43: fallbackToDestructiveMigrationFrom = null; val a44: allowMainThreadQueries = null; val a45: setJournalMode = null; val a46: setQueryExecutor = null; val a47: setTransactionExecutor = null; val a48: enableMultiInstanceInvalidation = null; val a49: createFromAsset = null; val a50: createFromFile = null; val a51: createFromInputStream = null; val a52: addCallback = null; val a53: setDriver = null; val a54: setQueryCoroutineContext = null; val a55: getOpenHelper = null; val a56: getInvalidationTracker = null; val a57: runInTransaction = null; val a58: compileStatement = null; val a59: beginTransaction = null; val a60: endTransaction = null; val a61: setTransactionSuccessful = null; val a62: inTransaction = null; val a63: execSQL = null; val a64: onDestructiveMigration = null; val a65: onPostMigrate = null; val a66: refreshVersionsAsync = null; val a67: SupportSQLiteDatabase = null; val a68: SupportSQLiteOpenHelper = null; val a69: SupportSQLiteQuery = null; val a70: SupportSQLiteStatement = null; val a71: SupportSQLiteQueryBuilder = null; val a72: FrameworkSQLiteOpenHelperFactory = null; val a73: SimpleSQLiteQuery = null; val a74: SupportSQLiteOpenHelperFactory = null; val a75: RoomOpenHelper = null; val a76: RoomSQLiteQuery = null; val a77: InvalidationTracker = null; val a78: FtsOptions = null; val a79: DeleteColumn = null; val a80: DeleteTable = null; val a81: RenameColumn = null; val a82: RenameTable = null; val a83: OnConflictStrategy = null; val a84: JournalMode = null; val a85: WRITE_AHEAD_LOGGING = null; val a86: RoomTrackingLiveData = null; val a87: room = null; val a88: database = null; val a89: dao = null; val a90: entity = null; val a91: android = null; val a92: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: room = null; val a1: database = null; val a2: dao = null; val a3: entity = null; val a4: table = null; val a5: column = null; val a6: schema = null; val a7: migration = null; val a8: query = null; val a9: cursor = null; val a10: sqlite = null; val a11: android = null; val a12: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: room = null; val a1: database = null; val a2: dao = null; val a3: entity = null; val a4: table = null; val a5: column = null; val a6: schema = null; val a7: migration = null; val a8: query = null; val a9: cursor = null; val a10: sqlite = null; val a11: android = null; val a12: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun roomdeep437JsSwiftGroovyObjc() {
        // v0.1.437 roomdeep audit: JS databaseBuilder stays plain and indexedDB and window dye as before, Swift NSManagedObjectContext dyes as before, Groovy databaseBuilder dyes, ObjC NSManagedObjectContext dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "indexedDB", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = databaseBuilder; const a1 = indexedDB; const a2 = window; const a3 = navigator; const a4 = room; const a5 = database; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = databaseBuilder; const a1 = indexedDB; const a2 = window; const a3 = navigator; const a4 = room; const a5 = database; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "indexedDB", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = databaseBuilder; const a1 = indexedDB; const a2 = window; const a3 = navigator; const a4 = room; const a5 = database; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = databaseBuilder; const a1 = indexedDB; const a2 = window; const a3 = navigator; const a4 = room; const a5 = database; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "indexedDB", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: databaseBuilder = x; let a1: indexedDB = x; let a2: window = x; let a3: navigator = x; let a4: room = x; let a5: database = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: databaseBuilder = x; let a1: indexedDB = x; let a2: window = x; let a3: navigator = x; let a4: room = x; let a5: database = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "indexedDB", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: databaseBuilder = x; let a1: indexedDB = x; let a2: window = x; let a3: navigator = x; let a4: room = x; let a5: database = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: databaseBuilder = x; let a1: indexedDB = x; let a2: window = x; let a3: navigator = x; let a4: room = x; let a5: database = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "NSManagedObjectContext", "var", "NSPersistentContainer", "var", "var", "var", "let", "true"),
            keywords("var a0: NSManagedObjectContext = x; var a1: NSPersistentContainer = x; var a2: databaseBuilder = x; var a3: foundation = x; var a4: room = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NSManagedObjectContext = x; var a1: NSPersistentContainer = x; var a2: databaseBuilder = x; var a3: foundation = x; var a4: room = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "NSManagedObjectContext", "var", "NSPersistentContainer", "var", "var", "var", "let", "true"),
            keywords("var a0: NSManagedObjectContext = x; var a1: NSPersistentContainer = x; var a2: databaseBuilder = x; var a3: foundation = x; var a4: room = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NSManagedObjectContext = x; var a1: NSPersistentContainer = x; var a2: databaseBuilder = x; var a3: foundation = x; var a4: room = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("null", "null", "Cursor", "null", "null", "Database", "null", "Query", "null", "Transaction", "null", "AutoMigrationSpec", "null", "MigrationContainer", "null", "DatabaseConfiguration", "null", "AutoMigration", "null", "addObserver", "null", "removeObserver", "null", "ValidationResult", "null", "Room", "null", "Migration", "null", "Entity", "null", "Dao", "null", "Insert", "null", "Update", "null", "Delete", "null", "Index", "null", "PrimaryKey", "null", "ForeignKey", "null", "ColumnInfo", "null", "Embedded", "null", "Relation", "null", "Junction", "null", "Fts4", "null", "Fts3", "null", "DatabaseView", "null", "RawQuery", "null", "Upsert", "null", "MapInfo", "null", "ProvidedTypeConverter", "null", "RewriteQueriesToDropUnusedColumns", "null", "SkipQueryVerification", "null", "databaseBuilder", "null", "inMemoryDatabaseBuilder", "null", "addMigrations", "null", "addAutoMigrations", "null", "fallbackToDestructiveMigration", "null", "fallbackToDestructiveMigrationOnDowngrade", "null", "fallbackToDestructiveMigrationFrom", "null", "allowMainThreadQueries", "null", "setJournalMode", "null", "setQueryExecutor", "null", "setTransactionExecutor", "null", "enableMultiInstanceInvalidation", "null", "createFromAsset", "null", "createFromFile", "null", "createFromInputStream", "null", "addCallback", "null", "setDriver", "null", "setQueryCoroutineContext", "null", "getOpenHelper", "null", "getInvalidationTracker", "null", "runInTransaction", "null", "compileStatement", "null", "beginTransaction", "null", "endTransaction", "null", "setTransactionSuccessful", "null", "inTransaction", "null", "execSQL", "null", "onDestructiveMigration", "null", "onPostMigrate", "null", "refreshVersionsAsync", "null", "SupportSQLiteDatabase", "null", "SupportSQLiteOpenHelper", "null", "SupportSQLiteQuery", "null", "SupportSQLiteStatement", "null", "SupportSQLiteQueryBuilder", "null", "FrameworkSQLiteOpenHelperFactory", "null", "SimpleSQLiteQuery", "null", "SupportSQLiteOpenHelperFactory", "null", "RoomOpenHelper", "null", "RoomSQLiteQuery", "null", "InvalidationTracker", "null", "FtsOptions", "null", "DeleteColumn", "null", "DeleteTable", "null", "RenameColumn", "null", "RenameTable", "null", "OnConflictStrategy", "null", "JournalMode", "null", "WRITE_AHEAD_LOGGING", "null", "RoomTrackingLiveData", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("RoomDatabase a0 = null; SQLiteDatabase a1 = null; Cursor a2 = null; ContentValues a3 = null; Database a4 = null; Query a5 = null; Transaction a6 = null; AutoMigrationSpec a7 = null; MigrationContainer a8 = null; DatabaseConfiguration a9 = null; AutoMigration a10 = null; addObserver a11 = null; removeObserver a12 = null; ValidationResult a13 = null; Room a14 = null; Migration a15 = null; Entity a16 = null; Dao a17 = null; Insert a18 = null; Update a19 = null; Delete a20 = null; Index a21 = null; PrimaryKey a22 = null; ForeignKey a23 = null; ColumnInfo a24 = null; Embedded a25 = null; Relation a26 = null; Junction a27 = null; Fts4 a28 = null; Fts3 a29 = null; DatabaseView a30 = null; RawQuery a31 = null; Upsert a32 = null; MapInfo a33 = null; ProvidedTypeConverter a34 = null; RewriteQueriesToDropUnusedColumns a35 = null; SkipQueryVerification a36 = null; databaseBuilder a37 = null; inMemoryDatabaseBuilder a38 = null; addMigrations a39 = null; addAutoMigrations a40 = null; fallbackToDestructiveMigration a41 = null; fallbackToDestructiveMigrationOnDowngrade a42 = null; fallbackToDestructiveMigrationFrom a43 = null; allowMainThreadQueries a44 = null; setJournalMode a45 = null; setQueryExecutor a46 = null; setTransactionExecutor a47 = null; enableMultiInstanceInvalidation a48 = null; createFromAsset a49 = null; createFromFile a50 = null; createFromInputStream a51 = null; addCallback a52 = null; setDriver a53 = null; setQueryCoroutineContext a54 = null; getOpenHelper a55 = null; getInvalidationTracker a56 = null; runInTransaction a57 = null; compileStatement a58 = null; beginTransaction a59 = null; endTransaction a60 = null; setTransactionSuccessful a61 = null; inTransaction a62 = null; execSQL a63 = null; onDestructiveMigration a64 = null; onPostMigrate a65 = null; refreshVersionsAsync a66 = null; SupportSQLiteDatabase a67 = null; SupportSQLiteOpenHelper a68 = null; SupportSQLiteQuery a69 = null; SupportSQLiteStatement a70 = null; SupportSQLiteQueryBuilder a71 = null; FrameworkSQLiteOpenHelperFactory a72 = null; SimpleSQLiteQuery a73 = null; SupportSQLiteOpenHelperFactory a74 = null; RoomOpenHelper a75 = null; RoomSQLiteQuery a76 = null; InvalidationTracker a77 = null; FtsOptions a78 = null; DeleteColumn a79 = null; DeleteTable a80 = null; RenameColumn a81 = null; RenameTable a82 = null; OnConflictStrategy a83 = null; JournalMode a84 = null; WRITE_AHEAD_LOGGING a85 = null; RoomTrackingLiveData a86 = null; room a87 = null; database a88 = null; dao a89 = null; entity a90 = null; android a91 = null; androidx a92 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("RoomDatabase a0 = null; SQLiteDatabase a1 = null; Cursor a2 = null; ContentValues a3 = null; Database a4 = null; Query a5 = null; Transaction a6 = null; AutoMigrationSpec a7 = null; MigrationContainer a8 = null; DatabaseConfiguration a9 = null; AutoMigration a10 = null; addObserver a11 = null; removeObserver a12 = null; ValidationResult a13 = null; Room a14 = null; Migration a15 = null; Entity a16 = null; Dao a17 = null; Insert a18 = null; Update a19 = null; Delete a20 = null; Index a21 = null; PrimaryKey a22 = null; ForeignKey a23 = null; ColumnInfo a24 = null; Embedded a25 = null; Relation a26 = null; Junction a27 = null; Fts4 a28 = null; Fts3 a29 = null; DatabaseView a30 = null; RawQuery a31 = null; Upsert a32 = null; MapInfo a33 = null; ProvidedTypeConverter a34 = null; RewriteQueriesToDropUnusedColumns a35 = null; SkipQueryVerification a36 = null; databaseBuilder a37 = null; inMemoryDatabaseBuilder a38 = null; addMigrations a39 = null; addAutoMigrations a40 = null; fallbackToDestructiveMigration a41 = null; fallbackToDestructiveMigrationOnDowngrade a42 = null; fallbackToDestructiveMigrationFrom a43 = null; allowMainThreadQueries a44 = null; setJournalMode a45 = null; setQueryExecutor a46 = null; setTransactionExecutor a47 = null; enableMultiInstanceInvalidation a48 = null; createFromAsset a49 = null; createFromFile a50 = null; createFromInputStream a51 = null; addCallback a52 = null; setDriver a53 = null; setQueryCoroutineContext a54 = null; getOpenHelper a55 = null; getInvalidationTracker a56 = null; runInTransaction a57 = null; compileStatement a58 = null; beginTransaction a59 = null; endTransaction a60 = null; setTransactionSuccessful a61 = null; inTransaction a62 = null; execSQL a63 = null; onDestructiveMigration a64 = null; onPostMigrate a65 = null; refreshVersionsAsync a66 = null; SupportSQLiteDatabase a67 = null; SupportSQLiteOpenHelper a68 = null; SupportSQLiteQuery a69 = null; SupportSQLiteStatement a70 = null; SupportSQLiteQueryBuilder a71 = null; FrameworkSQLiteOpenHelperFactory a72 = null; SimpleSQLiteQuery a73 = null; SupportSQLiteOpenHelperFactory a74 = null; RoomOpenHelper a75 = null; RoomSQLiteQuery a76 = null; InvalidationTracker a77 = null; FtsOptions a78 = null; DeleteColumn a79 = null; DeleteTable a80 = null; RenameColumn a81 = null; RenameTable a82 = null; OnConflictStrategy a83 = null; JournalMode a84 = null; WRITE_AHEAD_LOGGING a85 = null; RoomTrackingLiveData a86 = null; room a87 = null; database a88 = null; dao a89 = null; entity a90 = null; android a91 = null; androidx a92 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("room a0 = null; database a1 = null; dao a2 = null; entity a3 = null; table a4 = null; column a5 = null; schema a6 = null; migration a7 = null; query a8 = null; cursor a9 = null; sqlite a10 = null; android a11 = null; androidx a12 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("room a0 = null; database a1 = null; dao a2 = null; entity a3 = null; table a4 = null; column a5 = null; schema a6 = null; migration a7 = null; query a8 = null; cursor a9 = null; sqlite a10 = null; android a11 = null; androidx a12 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NSManagedObjectContext", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSManagedObjectContext *a0 = nil; databaseBuilder *a1 = nil; foundation *a2 = nil; room *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSManagedObjectContext *a0 = nil; databaseBuilder *a1 = nil; foundation *a2 = nil; room *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("NSManagedObjectContext", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSManagedObjectContext *a0 = nil; databaseBuilder *a1 = nil; foundation *a2 = nil; room *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSManagedObjectContext *a0 = nil; databaseBuilder *a1 = nil; foundation *a2 = nil; room *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun roomdeep437DartCsHtmlPythonConfirm() {
        // v0.1.437 roomdeep audit: Dart DriftDatabase dyes as before and databaseBuilder stays plain, C# DbContext dyes as before; HTML data-room dyes as before, Python databaseBuilder stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "DriftDatabase", "var", "Timer", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: DriftDatabase = x; var a1: Timer = x; var a2: databaseBuilder = x; var a3: flutter = x; var a4: dart = x; var a5: room = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: DriftDatabase = x; var a1: Timer = x; var a2: databaseBuilder = x; var a3: flutter = x; var a4: dart = x; var a5: room = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "DriftDatabase", "var", "Timer", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: DriftDatabase = x; var a1: Timer = x; var a2: databaseBuilder = x; var a3: flutter = x; var a4: dart = x; var a5: room = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: DriftDatabase = x; var a1: Timer = x; var a2: databaseBuilder = x; var a3: flutter = x; var a4: dart = x; var a5: room = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("DbContext", "null", "DbSet", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("DbContext a0 = null; DbSet a1 = null; databaseBuilder a2 = null; windows a3 = null; system a4 = null; room a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("DbContext a0 = null; DbSet a1 = null; databaseBuilder a2 = null; windows a3 = null; system a4 = null; room a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("DbContext", "null", "DbSet", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("DbContext a0 = null; DbSet a1 = null; databaseBuilder a2 = null; windows a3 = null; system a4 = null; room a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("DbContext a0 = null; DbSet a1 = null; databaseBuilder a2 = null; windows a3 = null; system a4 = null; room a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-room", "room", "</div", "<script", "</script"),
            keywords("<div data-room=\"secret\" room=\"x\"></div><script>const a = room;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-room=\"secret\" room=\"x\"></div><script>const a = room;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-room", "room", "</div", "<script", "</script"),
            keywords("<div data-room=\"secret\" room=\"x\"></div><script>const a = room;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-room=\"secret\" room=\"x\"></div><script>const a = room;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = databaseBuilder\nb = room\nc = database\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = databaseBuilder\nb = room\nc = database\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = databaseBuilder\nb = room\nc = database\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = databaseBuilder\nb = room\nc = database\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: RoomDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: RoomDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 437\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 437\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 437\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 437\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = RoomDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RoomDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 437; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 437; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 437\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 437\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 437\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 437\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 437; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 437; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 437; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 437; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("a", "color", "@media", "a", "color"),
            keywords("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: RoomDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: RoomDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 437\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 437\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 437\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 437\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = RoomDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RoomDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 437; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 437; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 437\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 437\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 437\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 437\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 437; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 437; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 437; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 437; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("a", "color", "@media", "a", "color"),
            keywords("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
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
            listOf<String>(),
            keywords("RoomDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("RoomDeepScreen true", SyntaxLanguage.PLAIN)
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
            listOf<String>(),
            keywords("RoomDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("RoomDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}

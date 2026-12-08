package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipFile

class DexParserTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun writeDex(bytes: ByteArray): File {
        val file = File(temp.root, "test.dex")
        file.writeBytes(bytes)
        return file
    }

    private fun sampleDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "Lcom/example/Foo;",
                listOf(
                    TestMethod("onCreate", "V", listOf("Landroid/os/Bundle;")),
                    TestMethod("getName", "Ljava/lang/String;")
                )
            ),
            TestClass("Lcom/example/Bar;"),
            TestClass(
                "LOther;",
                listOf(
                    TestMethod("run", "V", listOf("I", "[Ljava/lang/String;"))
                )
            )
        )
    )

    @Test
    fun `parses classes grouped by package`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertEquals(3, dex.classCount)
            assertEquals(3, dex.methodCount)
            val packages = dex.packages()
            assertEquals(listOf("", "com.example"), packages.map { it.name })
            assertEquals(listOf("LOther;"), packages[0].classes)
            assertEquals(
                listOf("Lcom/example/Bar;", "Lcom/example/Foo;"),
                packages[1].classes
            )
        }
    }

    @Test
    fun `method signatures render in Java style`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            val methods = dex.methodsOfClass("Lcom/example/Foo;")
            assertEquals(
                listOf(
                    "void onCreate(android.os.Bundle)",
                    "java.lang.String getName()"
                ),
                methods.map { it.render() }
            )
            val other = dex.methodsOfClass("LOther;")
            assertEquals(
                listOf("void run(int, java.lang.String[])"),
                other.map { it.render() }
            )
        }
    }

    @Test
    fun `class without methods returns an empty list`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertTrue(dex.methodsOfClass("Lcom/example/Bar;").isEmpty())
            assertTrue(dex.methodsOfClass("Lcom/example/Nope;").isEmpty())
        }
    }

    @Test
    fun `search finds classes by substring case-insensitively`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            // Search returns classes in class-def order, not sorted.
            assertEquals(
                listOf("Lcom/example/Foo;", "Lcom/example/Bar;"),
                dex.searchClasses("example", 10)
            )
            assertEquals(
                listOf("Lcom/example/Foo;"),
                dex.searchClasses("FOO", 10)
            )
            assertTrue(dex.searchClasses("zzz", 10).isEmpty())
        }
    }

    @Test
    fun `searchMethods finds methods by name substring case-insensitively`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            // The bare name is matched, and so is the rendered
            // signature (v0.1.56): "onCreate" matches by name,
            // "Bundle" matches by its parameter type.
            val found = dex.searchMethods("oncreate", 10)
            assertEquals(1, found.size)
            assertEquals("Lcom/example/Foo;", found[0].classDescriptor)
            assertEquals("onCreate", dex.methodName(found[0].methodIndex))
            assertEquals(1, dex.searchMethods("ONCREATE", 10).size)
            // "e" is in onCreate and getName, but not in run.
            val eNames = dex.searchMethods("e", 10)
                .map { dex.methodName(it.methodIndex) }
            assertEquals(listOf("onCreate", "getName"), eNames)
            assertTrue(dex.searchMethods("zzz", 10).isEmpty())
        }
    }

    @Test
    fun `searchMethods matches the rendered signature text`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            // "Bundle" is only a parameter type here — no method
            // is named Bundle — yet onCreate is found through
            // its rendered signature "void onCreate(android.os.Bundle)".
            val bundle = dex.searchMethods("Bundle", 10)
            assertEquals(1, bundle.size)
            assertEquals("onCreate", dex.methodName(bundle[0].methodIndex))
            assertEquals("Lcom/example/Foo;", bundle[0].classDescriptor)
            assertEquals(1, dex.searchMethods("BUNDLE", 10).size)
            // "String" is only a return type here: getName
            // returns java.lang.String and takes no parameters.
            val stringRet = dex.searchMethods("String", 10)
            assertEquals(
                listOf("getName", "run"),
                stringRet.map { dex.methodName(it.methodIndex) }
            )
            // "int" is a parameter type of run only.
            val intParam = dex.searchMethods("int", 10)
            assertEquals(1, intParam.size)
            assertEquals("run", dex.methodName(intParam[0].methodIndex))
            // "void" is the return type of onCreate and run.
            val voidRet = dex.searchMethods("void", 10)
                .map { dex.methodName(it.methodIndex) }
            assertEquals(listOf("onCreate", "run"), voidRet)
        }
    }

    @Test
    fun `searchMethods counts a name and signature double hit once`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            // onCreate matches "onCreate" by name and its render
            // "void onCreate(android.os.Bundle)" contains the
            // same word — it must appear exactly once.
            val found = dex.searchMethods("onCreate", 10)
            assertEquals(1, found.size)
            // Same for "run": the name matches, and the render
            // "void run(int, java.lang.String[])" contains it.
            assertEquals(1, dex.searchMethods("run", 10).size)
        }
    }

    @Test
    fun `searchMethods signature hits respect the limit`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            // "void" hits onCreate and run, in method_ids order.
            val hits = dex.searchMethods("void", 1)
            assertEquals(1, hits.size)
            assertEquals("onCreate", dex.methodName(hits[0].methodIndex))
            assertEquals(2, dex.searchMethods("void", 10).size)
        }
    }

    @Test
    fun `searchMethods respects the limit`() {
        val dexBytes = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Many;",
                    listOf(
                        TestMethod("alpha", "V"),
                        TestMethod("alpine", "V"),
                        TestMethod("alphabet", "V"),
                        TestMethod("beta", "V")
                    )
                )
            )
        )
        DexFile.open(writeDex(dexBytes)).use { dex ->
            assertEquals(2, dex.searchMethods("alp", 2).size)
            assertEquals(3, dex.searchMethods("alp", 10).size)
            assertEquals(
                listOf("alpha", "alpine", "alphabet"),
                dex.searchMethods("alp", 10)
                    .map { dex.methodName(it.methodIndex) }
            )
        }
    }

    @Test
    fun `searchMethods only returns methods of defined classes`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            val defined = dex.classDescriptors().toSet()
            val found = dex.searchMethods("e", 10)
            assertTrue(found.isNotEmpty())
            assertTrue(found.all { it.classDescriptor in defined })
            // Every hit is a real method of that class, so a
            // search jump has a row to highlight.
            for (hit in found) {
                val methods = dex.methodsWithCode(hit.classDescriptor)
                assertTrue(
                    methods.any { it.methodIndex == hit.methodIndex }
                )
            }
        }
    }

    @Test
    fun `methodSigAt renders the same signature as methodsOfClass`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            val onCreate = dex.searchMethods("onCreate", 10).single()
            assertEquals(
                "void onCreate(android.os.Bundle)",
                dex.methodSigAt(onCreate.methodIndex).render()
            )
            val run = dex.searchMethods("run", 10).single()
            assertEquals(
                "void run(int, java.lang.String[])",
                dex.methodSigAt(run.methodIndex).render()
            )
            assertThrows(DexParseException::class.java) {
                dex.methodSigAt(dex.methodCount)
            }
        }
    }

    private fun fieldDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "Lcom/example/Foo;",
                fields = listOf(
                    TestField("MAX", "I", 0x19, true),
                    TestField("name", "Ljava/lang/String;", 0x02),
                    TestField("count", "J", 0x04)
                )
            ),
            TestClass(
                "LOther;",
                fields = listOf(
                    TestField("counter", "I", 0x02)
                )
            )
        )
    )

    @Test
    fun `searchFields finds fields by name substring case-insensitively`() {
        DexFile.open(writeDex(fieldDex())).use { dex ->
            // The name is matched, and since v0.1.57 the type
            // is too: "String" (the type of the name field)
            // finds it now.
            val found = dex.searchFields("max", 10)
            assertEquals(1, found.size)
            assertEquals("Lcom/example/Foo;", found[0].classDescriptor)
            assertEquals("MAX", dex.fieldNameAt(found[0].fieldIndex))
            assertEquals(1, dex.searchFields("MAX", 10).size)
            // "count" is in count and counter.
            val counts = dex.searchFields("count", 10)
                .map { dex.fieldNameAt(it.fieldIndex) }
            assertEquals(listOf("count", "counter"), counts)
            assertEquals(1, dex.searchFields("String", 10).size)
            assertEquals(
                "name",
                dex.fieldNameAt(dex.searchFields("String", 10)[0].fieldIndex)
            )
            assertTrue(dex.searchFields("zzz", 10).isEmpty())
        }
    }

    @Test
    fun `searchFields respects the limit`() {
        DexFile.open(writeDex(fieldDex())).use { dex ->
            assertEquals(1, dex.searchFields("count", 1).size)
            assertEquals(2, dex.searchFields("count", 10).size)
            assertEquals(
                listOf("count", "counter"),
                dex.searchFields("count", 10)
                    .map { dex.fieldNameAt(it.fieldIndex) }
            )
        }
    }

    @Test
    fun `searchFields only returns fields of defined classes`() {
        DexFile.open(writeDex(fieldDex())).use { dex ->
            val defined = dex.classDescriptors().toSet()
            val found = dex.searchFields("a", 10)
            assertTrue(found.isNotEmpty())
            assertTrue(found.all { it.classDescriptor in defined })
            // Every hit is a real field of that class, so a
            // search jump has a row to highlight.
            for (hit in found) {
                val fields = dex.fieldsOfClass(hit.classDescriptor)
                assertTrue(
                    fields.any { it.fieldIndex == hit.fieldIndex }
                )
            }
        }
    }

    @Test
    fun `searchFields matches the field type`() {
        DexFile.open(writeDex(fieldDex())).use { dex ->
            // "long" is count's Java type, "String" is name's
            // type, "int" is the type of MAX and counter.
            assertEquals(
                listOf("count"),
                dex.searchFields("long", 10)
                    .map { dex.fieldNameAt(it.fieldIndex) }
            )
            assertEquals(
                listOf("name"),
                dex.searchFields("String", 10)
                    .map { dex.fieldNameAt(it.fieldIndex) }
            )
            assertEquals(
                listOf("MAX", "counter"),
                dex.searchFields("int", 10)
                    .map { dex.fieldNameAt(it.fieldIndex) }
            )
            assertEquals(1, dex.searchFields("STRING", 10).size)
            assertEquals(
                listOf("name"),
                dex.searchFields("STRING", 10)
                    .map { dex.fieldNameAt(it.fieldIndex) }
            )
        }
    }

    @Test
    fun `searchFields counts a name and type double hit once`() {
        DexFile.open(writeDex(fieldDex())).use { dex ->
            // "a" is in the name field's name AND in its type
            // ("java.lang.String" contains an 'a'), but the
            // field still shows up once.
            val hits = dex.searchFields("a", 10)
                .map { dex.fieldNameAt(it.fieldIndex) }
            assertEquals(listOf("MAX", "name"), hits)
            assertEquals(2, dex.searchFields("a", 10).size)
        }
    }

    @Test
    fun `searchFields type hits respect the limit`() {
        DexFile.open(writeDex(fieldDex())).use { dex ->
            assertEquals(1, dex.searchFields("int", 1).size)
            assertEquals(2, dex.searchFields("int", 10).size)
        }
    }

    @Test
    fun `searchFields returns nothing for an unknown name`() {
        DexFile.open(writeDex(fieldDex())).use { dex ->
            assertTrue(dex.searchFields("zzz-no-such-field", 10).isEmpty())
            assertTrue(dex.searchFields("Companion", 10).isEmpty())
        }
    }

    @Test
    fun `searchFields returns hits in field_ids order`() {
        DexFile.open(writeDex(fieldDex())).use { dex ->
            // "a" is in MAX and name, both of Foo, in the order
            // the builder added them.
            assertEquals(
                listOf("MAX", "name"),
                dex.searchFields("a", 10)
                    .map { dex.fieldNameAt(it.fieldIndex) }
            )
        }
    }

    // ---- annotation search (v0.1.58) ----

    private fun annotationDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "Lcom/example/Foo;",
                methods = listOf(
                    TestMethod(
                        "run", "V",
                        annotations = listOf(
                            TestAnnotation("Ljava/lang/Deprecated;", 0)
                        )
                    ),
                    TestMethod(
                        "greet", "V",
                        params = listOf(
                            "Ljava/lang/String;", "I", "Z"
                        ),
                        paramAnnotations = listOf(
                            listOf(TestAnnotation("Lcom/example/Tag;", 1)),
                            emptyList(),
                            listOf(
                                TestAnnotation("Lcom/example/Tag;", 1),
                                TestAnnotation("Ljava/lang/Deprecated;", 0)
                            )
                        )
                    )
                ),
                fields = listOf(
                    TestField(
                        "MAX", "I", 0x19, true,
                        annotations = listOf(
                            TestAnnotation("Lcom/example/Tag;", 1),
                            TestAnnotation("Lcom/example/Tag;", 1)
                        )
                    ),
                    TestField("plain", "I", 0x02)
                ),
                classAnnotations = listOf(
                    TestAnnotation("Landroid/annotation/Keep;", 1)
                )
            ),
            TestClass(
                "Lcom/example/Bar;",
                methods = listOf(TestMethod("plain", "V")),
                classAnnotations = listOf(
                    TestAnnotation("Lcom/example/Tag;", 1)
                )
            )
        )
    )

    @Test
    fun `searchAnnotations finds annotations in all four places`() {
        DexFile.open(writeDex(annotationDex())).use { dex ->
            // "Tag" sits on Foo's field MAX, on greet's
            // parameters 0 and 2, and on Bar itself.
            val tags = dex.searchAnnotations("Tag", 10)
            assertEquals(4, tags.size)
            assertEquals(
                listOf(
                    DexAnnotationOwnerKind.FIELD,
                    DexAnnotationOwnerKind.PARAM,
                    DexAnnotationOwnerKind.PARAM,
                    DexAnnotationOwnerKind.CLASS
                ),
                tags.map { it.ownerKind }
            )
            assertEquals(
                listOf(
                    "Lcom/example/Foo;", "Lcom/example/Foo;",
                    "Lcom/example/Foo;", "Lcom/example/Bar;"
                ),
                tags.map { it.classDescriptor }
            )
            // "Deprecated" sits on run and on greet's
            // parameter 2.
            val deps = dex.searchAnnotations("Deprecated", 10)
            assertEquals(2, deps.size)
            assertEquals(
                listOf(
                    DexAnnotationOwnerKind.METHOD,
                    DexAnnotationOwnerKind.PARAM
                ),
                deps.map { it.ownerKind }
            )
            assertTrue(deps.all { it.classDescriptor == "Lcom/example/Foo;" })
            // "Keep" sits on Foo itself.
            val keeps = dex.searchAnnotations("Keep", 10)
            assertEquals(1, keeps.size)
            assertEquals(DexAnnotationOwnerKind.CLASS, keeps[0].ownerKind)
            assertEquals("Lcom/example/Foo;", keeps[0].classDescriptor)
        }
    }

    @Test
    fun `searchAnnotations matches the Java type name case-insensitively`() {
        DexFile.open(writeDex(annotationDex())).use { dex ->
            assertEquals(4, dex.searchAnnotations("tag", 10).size)
            assertEquals(4, dex.searchAnnotations("TAG", 10).size)
            assertEquals(2, dex.searchAnnotations("DEPRECATED", 10).size)
            // The match is on the Java name ("com.example.Tag"),
            // not the raw descriptor ("Lcom/example/Tag;"):
            // "com.example" hits, "Ljava" does not.
            assertEquals(4, dex.searchAnnotations("com.example", 10).size)
            assertTrue(dex.searchAnnotations("Ljava", 10).isEmpty())
            // A member name does not count: "plain" is a field
            // and a method name here, not an annotation member
            // value (v0.1.76: values DO count — see the
            // annotationValueDex tests below).
            assertTrue(dex.searchAnnotations("plain", 10).isEmpty())
        }
    }

    @Test
    fun `searchAnnotations respects the limit`() {
        DexFile.open(writeDex(annotationDex())).use { dex ->
            assertEquals(2, dex.searchAnnotations("Tag", 2).size)
            assertEquals(4, dex.searchAnnotations("Tag", 10).size)
        }
    }

    @Test
    fun `searchAnnotations counts the same type twice on one member once`() {
        DexFile.open(writeDex(annotationDex())).use { dex ->
            // MAX carries @Tag twice in its set, but shows up
            // once.
            val fieldHits = dex.searchAnnotations("Tag", 10)
                .filter { it.ownerKind == DexAnnotationOwnerKind.FIELD }
            assertEquals(1, fieldHits.size)
            assertEquals(
                "MAX",
                dex.fieldNameAt(fieldHits[0].fieldIndex)
            )
        }
    }

    @Test
    fun `searchAnnotations returns nothing for an unknown type`() {
        DexFile.open(writeDex(annotationDex())).use { dex ->
            assertTrue(
                dex.searchAnnotations("zzz-no-such-annotation", 10).isEmpty()
            )
            assertTrue(dex.searchAnnotations("Nullable", 10).isEmpty())
        }
    }

    // ---- annotation member-value search (v0.1.76) ----

    private fun annotationValueDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "Lcom/example/Foo;",
                methods = listOf(
                    TestMethod(
                        "run", "V",
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/example/Note;", 1,
                                members = listOf(
                                    "text" to TestStr("find-me-please")
                                )
                            )
                        )
                    ),
                    TestMethod(
                        "greet", "V",
                        params = listOf("Ljava/lang/String;"),
                        paramAnnotations = listOf(
                            listOf(
                                TestAnnotation(
                                    "Lcom/example/Tag;", 1,
                                    members = listOf(
                                        "hint" to TestStr("p7")
                                    )
                                )
                            )
                        )
                    )
                ),
                fields = listOf(
                    TestField(
                        "MAX", "I", 0x19, true,
                        annotations = listOf(
                            TestAnnotation(
                                "Lcom/example/Tag;", 1,
                                members = listOf(
                                    "code" to TestStr("f9")
                                )
                            ),
                            TestAnnotation(
                                "Lcom/example/Tag;", 1,
                                members = listOf(
                                    "code" to TestStr("g7")
                                )
                            )
                        )
                    )
                ),
                classAnnotations = listOf(
                    TestAnnotation(
                        "Lcom/example/Tag;", 1,
                        members = listOf(
                            "label" to TestStr("hello-world"),
                            "count" to TestInt(42),
                            "flag" to TestBool(true),
                            "kind" to TestType("Ljava/lang/String;"),
                            "items" to TestArray(
                                (1..9).map { TestStr("a$it") } +
                                    listOf(TestStr("ninth-secret"))
                            ),
                            "inner" to TestNested(
                                TestAnnotation(
                                    "Lcom/example/Inner;", 1,
                                    members = listOf(
                                        "mark" to TestStr("deep-value")
                                    )
                                )
                            )
                        )
                    )
                )
            ),
            TestClass(
                "Lcom/example/Bar;",
                classAnnotations = listOf(
                    TestAnnotation(
                        "Lcom/example/Tag;", 1,
                        members = listOf(
                            "label" to TestStr("hello-world")
                        )
                    )
                )
            )
        )
    )

    @Test
    fun `searchAnnotations matches string number boolean and type values`() {
        DexFile.open(writeDex(annotationValueDex())).use { dex ->
            // String value, case-insensitive.
            val hello = dex.searchAnnotations("hello-world", 10)
            assertEquals(2, hello.size)
            assertEquals(
                listOf("Lcom/example/Foo;", "Lcom/example/Bar;"),
                hello.map { it.classDescriptor }
            )
            assertTrue(hello.all { it.ownerKind == DexAnnotationOwnerKind.CLASS })
            assertEquals(2, dex.searchAnnotations("HELLO-WORLD", 10).size)
            // Int values render in hex (0x2a), not decimal:
            // "42" does not match, "0x2a" does.
            assertTrue(dex.searchAnnotations("42", 10).isEmpty())
            val hex = dex.searchAnnotations("0x2a", 10)
            assertEquals(1, hex.size)
            assertEquals("Lcom/example/Foo;", hex[0].classDescriptor)
            // Boolean value.
            val flag = dex.searchAnnotations("true", 10)
            assertEquals(1, flag.size)
            assertEquals(DexAnnotationOwnerKind.CLASS, flag[0].ownerKind)
            // Type value: the descriptor, not the Java name.
            val type = dex.searchAnnotations("java/lang/String", 10)
            assertEquals(1, type.size)
            assertEquals("Lcom/example/Foo;", type[0].classDescriptor)
            // Method and field values land on their owners.
            val note = dex.searchAnnotations("find-me-please", 10)
            assertEquals(1, note.size)
            assertEquals(DexAnnotationOwnerKind.METHOD, note[0].ownerKind)
            val field = dex.searchAnnotations("f9", 10)
            assertEquals(1, field.size)
            assertEquals(DexAnnotationOwnerKind.FIELD, field[0].ownerKind)
            assertEquals("MAX", dex.fieldNameAt(field[0].fieldIndex))
            val param = dex.searchAnnotations("p7", 10)
            assertEquals(1, param.size)
            assertEquals(DexAnnotationOwnerKind.PARAM, param[0].ownerKind)
            assertEquals(0, param[0].paramIndex)
        }
    }

    @Test
    fun `searchAnnotations matches array values only up to the eighth`() {
        DexFile.open(writeDex(annotationValueDex())).use { dex ->
            // The first eight elements are shown and searchable.
            assertEquals(1, dex.searchAnnotations("a1", 10).size)
            assertEquals(1, dex.searchAnnotations("a8", 10).size)
            // The ninth element is past the display truncation,
            // so it is not searchable either — the same rule the
            // page shows.
            assertTrue(dex.searchAnnotations("a9", 10).isEmpty())
            assertTrue(dex.searchAnnotations("ninth-secret", 10).isEmpty())
        }
    }

    @Test
    fun `searchAnnotations matches nested annotation values not their names`() {
        DexFile.open(writeDex(annotationValueDex())).use { dex ->
            // The nested annotation's own value is searchable.
            val deep = dex.searchAnnotations("deep-value", 10)
            assertEquals(1, deep.size)
            assertEquals("Lcom/example/Foo;", deep[0].classDescriptor)
            assertEquals(DexAnnotationOwnerKind.CLASS, deep[0].ownerKind)
            // The nested annotation's TYPE is part of its value,
            // so it matches too.
            assertEquals(1, dex.searchAnnotations("Inner", 10).size)
            // But the nested annotation's MEMBER NAME is not a
            // value and never matches.
            assertTrue(dex.searchAnnotations("mark", 10).isEmpty())
        }
    }

    @Test
    fun `searchAnnotations never matches a member name`() {
        DexFile.open(writeDex(annotationValueDex())).use { dex ->
            // Every member name in the fixture, none of which
            // appears in any member value: "inner" is the one
            // exception — it matches through the nested
            // annotation's type, which IS part of the value.
            for (name in listOf(
                "label", "count", "flag", "kind", "items",
                "text", "code", "hint"
            )) {
                assertTrue(
                    "member name $name must not match",
                    dex.searchAnnotations(name, 10).isEmpty()
                )
            }
            assertEquals(1, dex.searchAnnotations("inner", 10).size)
        }
    }

    @Test
    fun `annotationsOfClass records member values rendered for search`() {
        DexFile.open(writeDex(annotationValueDex())).use { dex ->
            val annotations =
                dex.annotationsOfClass("Lcom/example/Foo;").classAnnotations
            assertEquals(1, annotations.size)
            assertEquals(
                listOf(
                    "\"hello-world\"",
                    "0x2a",
                    "true",
                    "Ljava/lang/String;",
                    "{\"a1\", \"a2\", \"a3\", \"a4\", \"a5\", \"a6\", " +
                        "\"a7\", \"a8\", …（共 10 个）}",
                    "@Lcom/example/Inner;{\"deep-value\"}"
                ),
                annotations[0].values
            )
            // The display text still shows the names.
            assertTrue(annotations[0].text.contains("label=\"hello-world\""))
            assertTrue(annotations[0].text.contains("count=0x2a"))
        }
    }

    @Test
    fun `searchAnnotations counts the same type twice on one member once even by value`() {
        DexFile.open(writeDex(annotationValueDex())).use { dex ->
            // MAX carries @Tag twice with different values.
            // Each value still finds the member, but only once.
            assertEquals(1, dex.searchAnnotations("f9", 10).size)
            assertEquals(1, dex.searchAnnotations("g7", 10).size)
            assertEquals(1, dex.searchAnnotations("Tag", 10)
                .count { it.ownerKind == DexAnnotationOwnerKind.FIELD })
        }
    }

    @Test
    fun `searchAnnotations still matches the type name on the value fixture`() {
        DexFile.open(writeDex(annotationValueDex())).use { dex ->
            // "Tag" sits on Foo itself, on MAX, on greet's
            // parameter 0, and on Bar itself.
            val tags = dex.searchAnnotations("Tag", 10)
            assertEquals(4, tags.size)
            assertEquals(
                listOf(
                    DexAnnotationOwnerKind.CLASS,
                    DexAnnotationOwnerKind.FIELD,
                    DexAnnotationOwnerKind.PARAM,
                    DexAnnotationOwnerKind.CLASS
                ),
                tags.map { it.ownerKind }
            )
            assertEquals(1, dex.searchAnnotations("Note", 10).size)
            assertEquals(0, dex.searchAnnotations("Inner", 10)
                .count { it.annotationType == "Lcom/example/Inner;" })
        }
    }

    @Test
    fun `searchAnnotationsQualified matches member values in the named class`() {
        DexFile.open(writeDex(annotationValueDex())).use { dex ->
            val fooHello = dex.searchAnnotationsQualified(
                "Foo", "hello-world", 10
            )
            assertEquals(1, fooHello.size)
            assertEquals("Lcom/example/Foo;", fooHello[0].classDescriptor)
            val barHello = dex.searchAnnotationsQualified(
                "Bar", "hello-world", 10
            )
            assertEquals(1, barHello.size)
            assertEquals("Lcom/example/Bar;", barHello[0].classDescriptor)
            val fooNote = dex.searchAnnotationsQualified(
                "Foo", "find-me-please", 10
            )
            assertEquals(1, fooNote.size)
            assertEquals(DexAnnotationOwnerKind.METHOD, fooNote[0].ownerKind)
            val fooParam = dex.searchAnnotationsQualified("Foo", "p7", 10)
            assertEquals(1, fooParam.size)
            assertEquals(DexAnnotationOwnerKind.PARAM, fooParam[0].ownerKind)
            val fooDeep = dex.searchAnnotationsQualified(
                "Foo", "deep-value", 10
            )
            assertEquals(1, fooDeep.size)
            assertEquals(DexAnnotationOwnerKind.CLASS, fooDeep[0].ownerKind)
            // A value in another class does not leak in, and a
            // member name does not match even qualified.
            assertTrue(
                dex.searchAnnotationsQualified("Foo", "zzz", 10).isEmpty()
            )
            assertTrue(
                dex.searchAnnotationsQualified("zzz", "hello-world", 10)
                    .isEmpty()
            )
            assertTrue(
                dex.searchAnnotationsQualified("Foo", "label", 10).isEmpty()
            )
        }
    }

    private fun qualifiedDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "Lcom/example/Foo;",
                methods = listOf(
                    TestMethod("onCreate", "V", listOf("Landroid/os/Bundle;")),
                    TestMethod("getName", "Ljava/lang/String;")
                ),
                fields = listOf(
                    TestField("MAX", "I", 0x19, true),
                    TestField("name", "Ljava/lang/String;", 0x02)
                )
            ),
            TestClass(
                "Lcom/other/Foo;",
                methods = listOf(
                    TestMethod("onCreate", "V"),
                    TestMethod("run", "V")
                )
            ),
            TestClass(
                "Lcom/example/Bar;",
                methods = listOf(TestMethod("run", "V"))
            ),
            TestClass(
                "Lcom/example/Outer\$Inner;",
                methods = listOf(TestMethod("go", "V"))
            )
        )
    )

    @Test
    fun `parseQualifiedQuery splits on the last dot`() {
        DexFile.open(writeDex(qualifiedDex())).use { dex ->
            assertEquals(
                "Foo" to "onCreate",
                dex.parseQualifiedQuery("Foo.onCreate")
            )
            assertEquals(
                "com.example.Foo" to "onCreate",
                dex.parseQualifiedQuery("com.example.Foo.onCreate")
            )
            assertEquals(
                "Foo" to "bar",
                dex.parseQualifiedQuery("  Foo.bar  ")
            )
            assertEquals(
                "Foo" to "<init>",
                dex.parseQualifiedQuery("Foo.<init>")
            )
            assertNull(dex.parseQualifiedQuery("onCreate"))
            assertNull(dex.parseQualifiedQuery(".onCreate"))
            assertNull(dex.parseQualifiedQuery("Foo."))
            assertNull(dex.parseQualifiedQuery("."))
            assertNull(dex.parseQualifiedQuery(""))
            assertNull(dex.parseQualifiedQuery("Foo. "))
        }
    }

    @Test
    fun `qualified method search only looks in the named class`() {
        DexFile.open(writeDex(qualifiedDex())).use { dex ->
            // Both Foos have onCreate — an ambiguous short
            // name returns both, in class-definition order.
            val both = dex.searchMethodsQualified("Foo", "onCreate", 10)
            assertEquals(2, both.size)
            assertEquals(
                listOf("Lcom/example/Foo;", "Lcom/other/Foo;"),
                both.map { it.classDescriptor }
            )
            assertTrue(both.all { dex.methodName(it.methodIndex) == "onCreate" })
            // A full name or a dotted suffix picks one class.
            val full = dex.searchMethodsQualified(
                "com.example.Foo", "onCreate", 10
            )
            assertEquals(1, full.size)
            assertEquals("Lcom/example/Foo;", full[0].classDescriptor)
            val suffix = dex.searchMethodsQualified(
                "other.Foo", "onCreate", 10
            )
            assertEquals(1, suffix.size)
            assertEquals("Lcom/other/Foo;", suffix[0].classDescriptor)
            assertEquals(
                1,
                dex.searchMethodsQualified(
                    "example.Foo", "onCreate", 10
                ).size
            )
            // The member must be in that class: Bar has no
            // onCreate, and no class here is named after a
            // substring of Foo.
            assertTrue(
                dex.searchMethodsQualified("Bar", "onCreate", 10).isEmpty()
            )
            assertTrue(
                dex.searchMethodsQualified("oo", "onCreate", 10).isEmpty()
            )
            assertTrue(
                dex.searchMethodsQualified("Fo", "onCreate", 10).isEmpty()
            )
            // A class that does not exist matches nothing.
            assertTrue(
                dex.searchMethodsQualified("Nope", "onCreate", 10).isEmpty()
            )
        }
    }

    @Test
    fun `qualified method search matches the rendered signature`() {
        DexFile.open(writeDex(qualifiedDex())).use { dex ->
            // "Bundle" is only a parameter type of Foo's
            // onCreate; "String" is only getName's return type.
            val bundle = dex.searchMethodsQualified("Foo", "Bundle", 10)
            assertEquals(1, bundle.size)
            assertEquals("onCreate", dex.methodName(bundle[0].methodIndex))
            val stringRet = dex.searchMethodsQualified("Foo", "String", 10)
            assertEquals(1, stringRet.size)
            assertEquals("getName", dex.methodName(stringRet[0].methodIndex))
            // Case-insensitive, both Foos.
            assertEquals(
                2,
                dex.searchMethodsQualified("FOO", "ONCREATE", 10).size
            )
            // A member word that matches nothing in the class.
            assertTrue(
                dex.searchMethodsQualified("Foo", "zzz", 10).isEmpty()
            )
        }
    }

    @Test
    fun `qualified method search respects the limit`() {
        DexFile.open(writeDex(qualifiedDex())).use { dex ->
            // "e" hits onCreate and getName of the example Foo
            // plus onCreate of the other Foo.
            assertEquals(3, dex.searchMethodsQualified("Foo", "e", 10).size)
            val capped = dex.searchMethodsQualified("Foo", "e", 2)
            assertEquals(2, capped.size)
            assertEquals(
                listOf("onCreate", "getName"),
                capped.map { dex.methodName(it.methodIndex) }
            )
        }
    }

    @Test
    fun `qualified method search matches an inner class by dollar or inner name`() {
        DexFile.open(writeDex(qualifiedDex())).use { dex ->
            val dollar = dex.searchMethodsQualified("Outer\$Inner", "go", 10)
            assertEquals(1, dollar.size)
            assertEquals(
                "Lcom/example/Outer\$Inner;",
                dollar[0].classDescriptor
            )
            val inner = dex.searchMethodsQualified("Inner", "go", 10)
            assertEquals(1, inner.size)
            assertEquals(
                "Lcom/example/Outer\$Inner;",
                inner[0].classDescriptor
            )
            // The dotted form is not a class name: the real
            // name uses "$", not ".".
            assertTrue(
                dex.searchMethodsQualified("Outer.Inner", "go", 10).isEmpty()
            )
        }
    }

    @Test
    fun `qualified field search matches by name and type`() {
        DexFile.open(writeDex(qualifiedDex())).use { dex ->
            val byName = dex.searchFieldsQualified("Foo", "name", 10)
            assertEquals(1, byName.size)
            assertEquals("Lcom/example/Foo;", byName[0].classDescriptor)
            assertEquals("name", dex.fieldNameAt(byName[0].fieldIndex))
            // "String" is only the field's type here.
            val byType = dex.searchFieldsQualified("Foo", "String", 10)
            assertEquals(1, byType.size)
            assertEquals("name", dex.fieldNameAt(byType[0].fieldIndex))
            val max = dex.searchFieldsQualified("Foo", "MAX", 10)
            assertEquals(1, max.size)
            assertEquals("MAX", dex.fieldNameAt(max[0].fieldIndex))
            // Bar has no fields, and the class must exist.
            assertTrue(
                dex.searchFieldsQualified("Bar", "name", 10).isEmpty()
            )
            assertTrue(
                dex.searchFieldsQualified("Foo", "zzz", 10).isEmpty()
            )
            assertTrue(
                dex.searchFieldsQualified("Nope", "name", 10).isEmpty()
            )
        }
    }

    @Test
    fun `qualified search jumps land on real rows`() {
        DexFile.open(writeDex(qualifiedDex())).use { dex ->
            val methods = dex.searchMethodsQualified("Foo", "e", 10)
            assertEquals(3, methods.size)
            for (hit in methods) {
                val entries = dex.methodsWithCode(hit.classDescriptor)
                assertTrue(
                    entries.any { it.methodIndex == hit.methodIndex }
                )
            }
            val fields = dex.searchFieldsQualified("Foo", "a", 10)
            assertTrue(fields.isNotEmpty())
            for (hit in fields) {
                val entries = dex.fieldsOfClass(hit.classDescriptor)
                assertTrue(
                    entries.any { it.fieldIndex == hit.fieldIndex }
                )
            }
        }
    }

    // ---- qualified annotation search (v0.1.60) ----

    private fun qualifiedAnnotationDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "Lcom/example/Foo;",
                methods = listOf(
                    TestMethod(
                        "run", "V",
                        annotations = listOf(
                            TestAnnotation("Ljava/lang/Deprecated;", 0)
                        )
                    )
                ),
                fields = listOf(
                    TestField(
                        "MAX", "I", 0x19, true,
                        annotations = listOf(
                            TestAnnotation("Lcom/example/Tag;", 1),
                            TestAnnotation("Lcom/example/Tag;", 1)
                        )
                    )
                ),
                classAnnotations = listOf(
                    TestAnnotation("Lcom/example/Tag;", 1)
                )
            ),
            TestClass(
                "Lcom/other/Foo;",
                classAnnotations = listOf(
                    TestAnnotation("Lcom/example/Tag;", 1)
                )
            ),
            TestClass(
                "Lcom/example/Outer\$Inner;",
                methods = listOf(
                    TestMethod(
                        "go", "V",
                        annotations = listOf(
                            TestAnnotation("Ljava/lang/Deprecated;", 0)
                        )
                    )
                )
            )
        )
    )

    @Test
    fun `qualified annotation search only looks in the named class`() {
        DexFile.open(writeDex(qualifiedAnnotationDex())).use { dex ->
            // Both Foos carry @Tag — an ambiguous short name
            // returns both, in class-definition order, class
            // annotations before field annotations in a class.
            val both = dex.searchAnnotationsQualified("Foo", "Tag", 10)
            assertEquals(3, both.size)
            assertEquals(
                listOf(
                    "Lcom/example/Foo;", "Lcom/example/Foo;",
                    "Lcom/other/Foo;"
                ),
                both.map { it.classDescriptor }
            )
            assertEquals(
                listOf(
                    DexAnnotationOwnerKind.CLASS,
                    DexAnnotationOwnerKind.FIELD,
                    DexAnnotationOwnerKind.CLASS
                ),
                both.map { it.ownerKind }
            )
            // A full name or a dotted suffix picks one class.
            assertEquals(
                2,
                dex.searchAnnotationsQualified(
                    "com.example.Foo", "Tag", 10
                ).size
            )
            val suffix = dex.searchAnnotationsQualified(
                "other.Foo", "Tag", 10
            )
            assertEquals(1, suffix.size)
            assertEquals("Lcom/other/Foo;", suffix[0].classDescriptor)
            // The annotation must be on that class: only the
            // example Foo has a Deprecated method, and no class
            // here carries Keep.
            val deps = dex.searchAnnotationsQualified(
                "Foo", "Deprecated", 10
            )
            assertEquals(1, deps.size)
            assertEquals(DexAnnotationOwnerKind.METHOD, deps[0].ownerKind)
            assertEquals("Lcom/example/Foo;", deps[0].classDescriptor)
            assertTrue(
                dex.searchAnnotationsQualified("Foo", "Keep", 10).isEmpty()
            )
        }
    }

    @Test
    fun `qualified annotation search matches an inner class by dollar or inner name`() {
        DexFile.open(writeDex(qualifiedAnnotationDex())).use { dex ->
            val dollar = dex.searchAnnotationsQualified(
                "Outer\$Inner", "Deprecated", 10
            )
            assertEquals(1, dollar.size)
            assertEquals(
                "Lcom/example/Outer\$Inner;",
                dollar[0].classDescriptor
            )
            val inner = dex.searchAnnotationsQualified(
                "Inner", "Deprecated", 10
            )
            assertEquals(1, inner.size)
            assertEquals(
                "Lcom/example/Outer\$Inner;",
                inner[0].classDescriptor
            )
            // The dotted form is not a class name: the real
            // name uses "$", not ".".
            assertTrue(
                dex.searchAnnotationsQualified(
                    "Outer.Inner", "Deprecated", 10
                ).isEmpty()
            )
        }
    }

    @Test
    fun `qualified annotation search is case-insensitive and respects the limit`() {
        DexFile.open(writeDex(qualifiedAnnotationDex())).use { dex ->
            assertEquals(
                3,
                dex.searchAnnotationsQualified("FOO", "TAG", 10).size
            )
            assertEquals(
                3,
                dex.searchAnnotationsQualified("foo", "tag", 10).size
            )
            assertEquals(
                2,
                dex.searchAnnotationsQualified("Foo", "Tag", 2).size
            )
        }
    }

    @Test
    fun `qualified annotation search returns nothing for an unknown class or type`() {
        DexFile.open(writeDex(qualifiedAnnotationDex())).use { dex ->
            // No class here is named Nope.
            assertTrue(
                dex.searchAnnotationsQualified("Nope", "Tag", 10).isEmpty()
            )
            // No annotation of this type on Foo.
            assertTrue(
                dex.searchAnnotationsQualified("Foo", "zzz", 10).isEmpty()
            )
            // "run" is a method name, not an annotation type.
            assertTrue(
                dex.searchAnnotationsQualified("Foo", "run", 10).isEmpty()
            )
        }
    }

    @Test
    fun `qualified annotation search finds parameter annotations`() {
        DexFile.open(writeDex(annotationDex())).use { dex ->
            // "Tag" sits on Foo's field MAX and on greet's
            // parameters 0 and 2 — but not on Bar.
            val tags = dex.searchAnnotationsQualified("Foo", "Tag", 10)
            assertEquals(3, tags.size)
            assertEquals(
                listOf(
                    DexAnnotationOwnerKind.FIELD,
                    DexAnnotationOwnerKind.PARAM,
                    DexAnnotationOwnerKind.PARAM
                ),
                tags.map { it.ownerKind }
            )
            assertTrue(tags.all { it.classDescriptor == "Lcom/example/Foo;" })
            // "Deprecated" sits on run and on greet's
            // parameter 2.
            val deps = dex.searchAnnotationsQualified(
                "Foo", "Deprecated", 10
            )
            assertEquals(2, deps.size)
            assertEquals(
                listOf(
                    DexAnnotationOwnerKind.METHOD,
                    DexAnnotationOwnerKind.PARAM
                ),
                deps.map { it.ownerKind }
            )
        }
    }

    @Test
    fun `qualified annotation search jumps land on real rows`() {
        DexFile.open(writeDex(qualifiedAnnotationDex())).use { dex ->
            val defined = dex.classDescriptors().toSet()
            val hits = dex.searchAnnotationsQualified("Foo", "Tag", 10) +
                dex.searchAnnotationsQualified("Foo", "Deprecated", 10)
            assertEquals(4, hits.size)
            for (hit in hits) {
                assertTrue(hit.classDescriptor in defined)
                val annotations = dex.annotationsOfClass(hit.classDescriptor)
                val jump = when (hit.ownerKind) {
                    DexAnnotationOwnerKind.CLASS -> {
                        assertTrue(
                            annotations.classAnnotations.any {
                                dexAnnotationTypeOf(it.text) == hit.annotationType
                            }
                        )
                        DexJumpTarget(
                            hit.classDescriptor,
                            DexJumpKind.CLASS_ANNOTATION,
                            annotationType = hit.annotationType
                        )
                    }
                    DexAnnotationOwnerKind.FIELD -> {
                        assertTrue(
                            dex.fieldsOfClass(hit.classDescriptor)
                                .any { it.fieldIndex == hit.fieldIndex }
                        )
                        assertTrue(
                            annotations.fieldAnnotations[hit.fieldIndex]
                                ?.any {
                                    dexAnnotationTypeOf(it.text) ==
                                        hit.annotationType
                                } == true
                        )
                        DexJumpTarget(
                            hit.classDescriptor,
                            DexJumpKind.FIELD_ANNOTATION,
                            annotationType = hit.annotationType,
                            fieldIndex = hit.fieldIndex
                        )
                    }
                    DexAnnotationOwnerKind.METHOD,
                    DexAnnotationOwnerKind.PARAM -> {
                        assertTrue(
                            dex.methodsWithCode(hit.classDescriptor)
                                .any { it.methodIndex == hit.methodIndex }
                        )
                        val onMethod = annotations.methodAnnotations[hit.methodIndex]
                            ?.any {
                                dexAnnotationTypeOf(it.text) == hit.annotationType
                            } == true
                        val onParam = annotations.paramAnnotations[hit.methodIndex]
                            ?.values?.flatten()?.any {
                                dexAnnotationTypeOf(it.text) == hit.annotationType
                            } == true
                        assertTrue(onMethod || onParam)
                        DexJumpTarget(
                            hit.classDescriptor,
                            DexJumpKind.METHOD,
                            methodIndex = hit.methodIndex
                        )
                    }
                }
                assertEquals(hit.classDescriptor, jump.classDescriptor)
            }
        }
    }

    @Test
    fun `searchAnnotations jumps land on real rows`() {
        DexFile.open(writeDex(annotationDex())).use { dex ->
            val defined = dex.classDescriptors().toSet()
            val hits = dex.searchAnnotations("Tag", 10) +
                dex.searchAnnotations("Deprecated", 10) +
                dex.searchAnnotations("Keep", 10)
            assertEquals(7, hits.size)
            for (hit in hits) {
                assertTrue(hit.classDescriptor in defined)
                val annotations = dex.annotationsOfClass(hit.classDescriptor)
                val jump = when (hit.ownerKind) {
                    DexAnnotationOwnerKind.CLASS -> {
                        assertTrue(
                            annotations.classAnnotations.any {
                                dexAnnotationTypeOf(it.text) == hit.annotationType
                            }
                        )
                        DexJumpTarget(
                            hit.classDescriptor,
                            DexJumpKind.CLASS_ANNOTATION,
                            annotationType = hit.annotationType
                        )
                    }
                    DexAnnotationOwnerKind.FIELD -> {
                        assertTrue(
                            dex.fieldsOfClass(hit.classDescriptor)
                                .any { it.fieldIndex == hit.fieldIndex }
                        )
                        assertTrue(
                            annotations.fieldAnnotations[hit.fieldIndex]
                                ?.any {
                                    dexAnnotationTypeOf(it.text) ==
                                        hit.annotationType
                                } == true
                        )
                        DexJumpTarget(
                            hit.classDescriptor,
                            DexJumpKind.FIELD_ANNOTATION,
                            annotationType = hit.annotationType,
                            fieldIndex = hit.fieldIndex
                        )
                    }
                    DexAnnotationOwnerKind.METHOD,
                    DexAnnotationOwnerKind.PARAM -> {
                        // methodsWithCode lists every method the
                        // class declares, code or not — the name
                        // is misleading, the list is complete.
                        assertTrue(
                            dex.methodsWithCode(hit.classDescriptor)
                                .any { it.methodIndex == hit.methodIndex }
                        )
                        val onMethod = annotations.methodAnnotations[hit.methodIndex]
                            ?.any {
                                dexAnnotationTypeOf(it.text) == hit.annotationType
                            } == true
                        val onParam = annotations.paramAnnotations[hit.methodIndex]
                            ?.values?.flatten()?.any {
                                dexAnnotationTypeOf(it.text) == hit.annotationType
                            } == true
                        assertTrue(onMethod || onParam)
                        DexJumpTarget(
                            hit.classDescriptor,
                            DexJumpKind.METHOD,
                            methodIndex = hit.methodIndex
                        )
                    }
                }
                assertEquals(hit.classDescriptor, jump.classDescriptor)
            }
        }
    }

    @Test
    fun `fieldNameAt and fieldTypeAt match fieldsOfClass`() {
        DexFile.open(writeDex(fieldDex())).use { dex ->
            val max = dex.searchFields("MAX", 10).single()
            assertEquals("MAX", dex.fieldNameAt(max.fieldIndex))
            assertEquals("int", dex.fieldTypeAt(max.fieldIndex))
            val name = dex.searchFields("name", 10).single()
            assertEquals("name", dex.fieldNameAt(name.fieldIndex))
            assertEquals(
                "java.lang.String",
                dex.fieldTypeAt(name.fieldIndex)
            )
            val count = dex.searchFields("count", 10).first()
            assertEquals("long", dex.fieldTypeAt(count.fieldIndex))
            assertThrows(DexParseException::class.java) {
                dex.fieldNameAt(dex.fieldCount)
            }
            assertThrows(DexParseException::class.java) {
                dex.fieldTypeAt(dex.fieldCount)
            }
        }
    }

    @Test
    fun `paging returns slices of a big package`() {
        val many = (0 until 250).map { TestClass("Lcom/many/C$it;") }
        DexFile.open(writeDex(buildDex(many))).use { dex ->
            assertEquals(250, dex.classCount)
            val pkg = dex.packages().single()
            assertEquals("com.many", pkg.name)
            assertEquals(100, dex.classesInPackage(pkg, 0, 100).size)
            assertEquals(100, dex.classesInPackage(pkg, 100, 100).size)
            assertEquals(50, dex.classesInPackage(pkg, 200, 100).size)
            assertTrue(dex.classesInPackage(pkg, 250, 100).isEmpty())
            assertEquals("Lcom/many/C0;", dex.classesInPackage(pkg, 0, 1).single())
        }
    }

    @Test
    fun `bad magic throws DexParseException`() {
        val file = File(temp.root, "bad.dex")
        file.writeBytes("NOPE-NOPE-NOPE".toByteArray(Charsets.US_ASCII))
        assertThrows(DexParseException::class.java) { DexFile.open(file) }
    }

    @Test
    fun `empty dex opens with zero classes`() {
        DexFile.open(writeDex(buildDex(emptyList()))).use { dex ->
            assertEquals(0, dex.classCount)
            assertEquals(0, dex.methodCount)
            assertTrue(dex.packages().isEmpty())
        }
    }

    @Test
    fun `descriptorToJava renders primitives and arrays`() {
        assertEquals("int[]", descriptorToJava("[I"))
        assertEquals("java.lang.String[]", descriptorToJava("[Ljava/lang/String;"))
        assertEquals("void", descriptorToJava("V"))
        assertEquals("boolean", descriptorToJava("Z"))
        assertEquals("java.lang.String", descriptorToJava("Ljava/lang/String;"))
    }

    @Test
    fun `fields list static and instance fields with modifiers`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    fields = listOf(
                        TestField("MAX", "I", 0x19, true), // public static final
                        TestField("name", "Ljava/lang/String;", 0x02),
                        TestField("count", "J", 0x04)
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val fields = file.fieldsOfClass("Lcom/example/Foo;")
            assertEquals(3, fields.size)
            assertEquals("public static final int MAX", fields[0].render())
            assertEquals("I", fields[0].descriptor)
            assertTrue(fields[0].isStatic)
            assertEquals("private java.lang.String name", fields[1].render())
            assertEquals("Ljava/lang/String;", fields[1].descriptor)
            assertTrue(!fields[1].isStatic)
            assertEquals("protected long count", fields[2].render())
        }
    }

    @Test
    fun `class without fields returns an empty list`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertTrue(dex.fieldsOfClass("Lcom/example/Bar;").isEmpty())
            assertTrue(dex.fieldsOfClass("Lcom/example/Nope;").isEmpty())
        }
    }

    @Test
    fun `accessFlagsText renders flag words in order`() {
        assertEquals("public static final", accessFlagsText(0x19))
        assertEquals("private volatile", accessFlagsText(0x42))
        assertEquals("public synthetic", accessFlagsText(0x1001))
        assertEquals("", accessFlagsText(0))
    }

    /** debug_info: line_start 10, no params, then two special opcodes. */
    private fun debugBytes(vararg ops: Int): ByteArray {
        val out = ByteArrayOutputStream()
        out.write(10) // line_start
        out.write(0) // parameters_size
        for (op in ops) out.write(op)
        out.write(0) // DBG_END_SEQUENCE
        return out.toByteArray()
    }

    @Test
    fun `debug info maps instructions to source lines`() {
        // 0x0C: addr +0, line +2 -> (0, 12); 0x1C: addr +1, line +3 -> (1, 15).
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    listOf(
                        TestMethod(
                            "run", "V",
                            codeInsns = intArrayOf(0x000e, 0x000e, 0x000e),
                            debugInfo = debugBytes(0x0C, 0x1C)
                        )
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val entry = file.methodsWithCode("Lcom/example/Foo;").single()
            assertTrue(entry.codeOff != 0L)
            val code = file.readCode(entry.codeOff)
            assertEquals(mapOf(0 to 12, 1 to 15, 2 to 15), code.lineByPc)
        }
    }

    @Test
    fun `debug info advance opcodes move address and line`() {
        // 0x01 0x02: advance pc +2; 0x02 0x03: advance line +3;
        // 0x0A: special +0/+0 -> (2, 13).
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    listOf(
                        TestMethod(
                            "run", "V",
                            codeInsns = intArrayOf(0x000e, 0x000e, 0x000e, 0x000e),
                            debugInfo = debugBytes(0x01, 0x02, 0x02, 0x03, 0x0A)
                        )
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val entry = file.methodsWithCode("Lcom/example/Foo;").single()
            val code = file.readCode(entry.codeOff)
            assertEquals(mapOf(2 to 13, 3 to 13), code.lineByPc)
        }
    }

    @Test
    fun `method without debug info has an empty line map`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    listOf(
                        TestMethod("run", "V", codeInsns = intArrayOf(0x000e))
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val entry = file.methodsWithCode("Lcom/example/Foo;").single()
            val code = file.readCode(entry.codeOff)
            assertTrue(code.lineByPc.isEmpty())
        }
    }

    /** One class with a method and a field, plus a handle and a call site for them. */
    private fun callSiteDex(): ByteArray {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "Lcom/example/Foo;",
                methods = listOf(TestMethod("foo", "V")),
                fields = listOf(TestField("MAX", "I", 0x19, true))
            )
        )
        // Handle 0: invoke-static -> method 0 (foo). Handle 1: static-get -> field 0 (MAX).
        builder.addMethodHandle(0x04, 0)
        builder.addMethodHandle(0x01, 0)
        builder.addCallSite(
            listOf(
                CallSiteHandle(0),
                CallSiteString("accept"),
                CallSiteProto("V", listOf("I"))
            )
        )
        return builder.build()
    }

    @Test
    fun `method handle renders kind and reference`() {
        DexFile.open(writeDex(callSiteDex())).use { dex ->
            assertEquals(
                "invoke-static Lcom/example/Foo;->foo()V",
                dex.methodHandleAt(0)
            )
            assertEquals(
                "static-get Lcom/example/Foo;->MAX:I",
                dex.methodHandleAt(1)
            )
        }
    }

    @Test
    fun `call site decodes bootstrap handle name and proto`() {
        DexFile.open(writeDex(callSiteDex())).use { dex ->
            assertEquals(
                "{invoke-static Lcom/example/Foo;->foo()V, \"accept\", (I)V}",
                dex.callSiteAt(0)
            )
        }
    }

    @Test
    fun `call site and method handle indices out of range throw`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertThrows(DexParseException::class.java) { dex.callSiteAt(0) }
            assertThrows(DexParseException::class.java) { dex.methodHandleAt(0) }
        }
    }

    // ---- annotations ----

    @Test
    fun `class field and method annotations render with visibility and values`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    methods = listOf(
                        TestMethod(
                            "run", "V",
                            annotations = listOf(
                                TestAnnotation(
                                    "Ljava/lang/Deprecated;", 0,
                                    listOf(
                                        "since" to TestStr("1.0"),
                                        "forRemoval" to TestBool(true)
                                    )
                                )
                            )
                        )
                    ),
                    fields = listOf(
                        TestField(
                            "MAX", "I", 0x19, true,
                            annotations = listOf(
                                TestAnnotation(
                                    "Lcom/example/Tag;", 1,
                                    listOf(
                                        "label" to TestStr("fast"),
                                        "count" to TestInt(3),
                                        "kind" to TestType("Ljava/lang/String;"),
                                        "tags" to TestArray(
                                            listOf(TestInt(1), TestInt(2))
                                        ),
                                        "nested" to TestNested(
                                            TestAnnotation(
                                                "Lcom/example/Inner;", 1,
                                                listOf("x" to TestStr("y"))
                                            )
                                        )
                                    )
                                )
                            )
                        ),
                        TestField("plain", "I", 0x02)
                    ),
                    classAnnotations = listOf(
                        TestAnnotation("Landroid/annotation/Keep;", 1)
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val annotations = file.annotationsOfClass("Lcom/example/Foo;")
            assertEquals(
                listOf("[运行时] @Landroid/annotation/Keep;{}"),
                annotations.classAnnotations.map { it.render() }
            )
            val fields = file.fieldsOfClass("Lcom/example/Foo;")
            assertEquals(
                listOf(
                    "[运行时] @Lcom/example/Tag;{label=\"fast\", count=0x3, " +
                        "kind=Ljava/lang/String;, tags={0x1, 0x2}, " +
                        "nested=@Lcom/example/Inner;{x=\"y\"}}"
                ),
                annotations.fieldAnnotations[fields[0].fieldIndex]
                    ?.map { it.render() }
            )
            assertTrue(
                annotations.fieldAnnotations[fields[1].fieldIndex].isNullOrEmpty()
            )
            val methods = file.methodsWithCode("Lcom/example/Foo;")
            assertEquals(
                listOf(
                    "[构建时] @Ljava/lang/Deprecated;{since=\"1.0\", forRemoval=true}"
                ),
                annotations.methodAnnotations[methods[0].methodIndex]
                    ?.map { it.render() }
            )
        }
    }

    @Test
    fun `parameter annotations group by parameter number`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    methods = listOf(
                        TestMethod(
                            "run", "V",
                            params = listOf("Ljava/lang/String;", "I", "Z"),
                            paramAnnotations = listOf(
                                listOf(
                                    TestAnnotation(
                                        "Lcom/example/Tag;", 1,
                                        listOf("value" to TestStr("first"))
                                    )
                                ),
                                emptyList(),
                                listOf(
                                    TestAnnotation(
                                        "Lcom/example/Tag;", 1,
                                        listOf("value" to TestStr("third"))
                                    ),
                                    TestAnnotation("Ljava/lang/Deprecated;", 0)
                                )
                            )
                        ),
                        TestMethod("plain", "V", params = listOf("I"))
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val methods = file.methodsWithCode("Lcom/example/Foo;")
            val annotations = file.annotationsOfClass("Lcom/example/Foo;")
            val run = methods.first { it.sig.name == "run" }
            val runParams = annotations.paramAnnotations[run.methodIndex]
            assertEquals(
                listOf("[运行时] @Lcom/example/Tag;{value=\"first\"}"),
                runParams?.get(0)?.map { it.render() }
            )
            // The middle parameter has no annotations: no entry for it.
            assertTrue(runParams?.get(1).isNullOrEmpty())
            assertEquals(
                listOf(
                    "[运行时] @Lcom/example/Tag;{value=\"third\"}",
                    "[构建时] @Ljava/lang/Deprecated;{}"
                ),
                runParams?.get(2)?.map { it.render() }
            )
            val plain = methods.first { it.sig.name == "plain" }
            assertTrue(
                annotations.paramAnnotations[plain.methodIndex].isNullOrEmpty()
            )
        }
    }

    /** The d8 fixture (param-demo.dex, built from real javac output):
     *  greet(@Tag("hello") String, @Tag(value="n", level=2) int, String)
     *  and add(int, @Tag("y") int) — 3 parameter annotations in all.
     *  The CLASS-retention @ClassTag on add's first parameter is
     *  dropped by d8, so it is not here. */
    @Test
    fun `parameter annotations read from a real d8 dex`() {
        val bytes = javaClass.classLoader
            ?.getResourceAsStream("param-demo.dex")?.readBytes()
        assumeTrue("param-demo.dex fixture not present", bytes != null)
        DexFile.open(writeDex(bytes!!)).use { dex ->
            val annotations = dex.annotationsOfClass("Lcom/example/ParamDemo;")
            var total = 0
            for ((_, byParam) in annotations.paramAnnotations) {
                for ((_, anns) in byParam) total += anns.size
            }
            assertEquals(3, total)
            val methods = dex.methodsWithCode("Lcom/example/ParamDemo;")
            val greet = methods.first { it.sig.name == "greet" }
            val greetParams = annotations.paramAnnotations[greet.methodIndex]
            assertEquals(
                listOf("[运行时] @Lcom/example/Tag;{value=\"hello\"}"),
                greetParams?.get(0)?.map { it.render() }
            )
            assertEquals(
                listOf("[运行时] @Lcom/example/Tag;{level=0x2, value=\"n\"}"),
                greetParams?.get(1)?.map { it.render() }
            )
            assertTrue(greetParams?.get(2).isNullOrEmpty())
            val add = methods.first { it.sig.name == "add" }
            val addParams = annotations.paramAnnotations[add.methodIndex]
            assertTrue(addParams?.get(0).isNullOrEmpty())
            assertEquals(
                listOf("[运行时] @Lcom/example/Tag;{value=\"y\"}"),
                addParams?.get(1)?.map { it.render() }
            )
        }
    }

    @Test
    fun `class without annotations returns empty lists`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            val annotations = dex.annotationsOfClass("Lcom/example/Foo;")
            assertTrue(annotations.classAnnotations.isEmpty())
            assertTrue(annotations.fieldAnnotations.isEmpty())
            assertTrue(annotations.methodAnnotations.isEmpty())
            assertTrue(annotations.paramAnnotations.isEmpty())
            assertTrue(
                dex.annotationsOfClass("Lcom/example/Nope;").classAnnotations.isEmpty()
            )
        }
    }

    @Test
    fun `broken annotations directory returns empty instead of throwing`() {
        val builder = DexBuilder()
        builder.corruptFirstAnnotationsOff = true
        builder.addClass(
            TestClass(
                "Lcom/example/Foo;",
                classAnnotations = listOf(
                    TestAnnotation("Landroid/annotation/Keep;", 1)
                )
            )
        )
        DexFile.open(writeDex(builder.build())).use { dex ->
            val annotations = dex.annotationsOfClass("Lcom/example/Foo;")
            assertTrue(annotations.classAnnotations.isEmpty())
            assertTrue(annotations.fieldAnnotations.isEmpty())
            assertTrue(annotations.methodAnnotations.isEmpty())
            assertTrue(annotations.paramAnnotations.isEmpty())
        }
    }

    @Test
    fun `long annotation array shows first values and total count`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    fields = listOf(
                        TestField(
                            "data", "[I", 0x02,
                            annotations = listOf(
                                TestAnnotation(
                                    "Lcom/example/Big;", 1,
                                    listOf(
                                        "values" to TestArray(
                                            (1..10).map { TestInt(it) }
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val fields = file.fieldsOfClass("Lcom/example/Foo;")
            val rendered = file.annotationsOfClass("Lcom/example/Foo;")
                .fieldAnnotations[fields[0].fieldIndex]!!.single().render()
            assertEquals(
                "[运行时] @Lcom/example/Big;{values={0x1, 0x2, 0x3, 0x4, " +
                    "0x5, 0x6, 0x7, 0x8, …（共 10 个）}}",
                rendered
            )
        }
    }

    @Test
    fun `system visibility and enum member render`() {
        val dex = buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Foo;",
                    methods = listOf(
                        TestMethod(
                            "run", "V",
                            annotations = listOf(
                                TestAnnotation(
                                    "Ldalvik/annotation/TestTarget;", 2,
                                    listOf("value" to TestEnumField(0))
                                )
                            )
                        )
                    ),
                    fields = listOf(TestField("MAX", "I", 0x19, true))
                )
            )
        )
        DexFile.open(writeDex(dex)).use { file ->
            val methods = file.methodsWithCode("Lcom/example/Foo;")
            assertEquals(
                listOf(
                    "[系统] @Ldalvik/annotation/TestTarget;" +
                        "{value=Lcom/example/Foo;->MAX:I}"
                ),
                file.annotationsOfClass("Lcom/example/Foo;")
                    .methodAnnotations[methods[0].methodIndex]?.map { it.render() }
            )
        }
    }

    // ---- real dex regression (local only, skipped in CI) ----

    /** Same self-APK lookup as the other real-table regression tests. */
    private fun findSelfApk(): File? {
        val prop = System.getProperty("txmanager.selfApk", "")
        if (prop.isNotEmpty()) {
            val f = File(prop)
            if (f.isFile) return f
        }
        val dirs = listOf(
            File("../../release-staging"),
            File("../../../release-staging"),
            File(
                (System.getenv("HOME") ?: System.getProperty("user.home")) +
                    "/workspace/manager-project/release-staging"
            )
        )
        val apks = dirs.filter { it.isDirectory }
            .flatMap { dir -> dir.listFiles()?.toList().orEmpty() }
            .filter { it.isFile && it.name.startsWith("TXManager-v") && it.name.endsWith(".apk") }
        if (apks.isEmpty()) return null
        fun versionKey(name: String): String {
            val v = name.removePrefix("TXManager-v").removeSuffix(".apk")
            return v.split(".", "-")
                .joinToString(".") { (it.toIntOrNull() ?: 0).toString().padStart(6, '0') }
        }
        return apks.maxByOrNull { versionKey(it.name) }
    }

    @Test
    fun `whole self dex annotations read without errors`() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val dexFile = temp.newFile("classes.dex")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("classes.dex")
            assertTrue("APK has no classes.dex", entry != null)
            zip.getInputStream(entry).use { input ->
                dexFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        DexFile.open(dexFile).use { dex ->
            var classesWithAnnotations = 0
            var fieldAnnotations = 0
            var methodAnnotations = 0
            var paramAnnotations = 0
            for (descriptor in dex.classDescriptors()) {
                val annotations = dex.annotationsOfClass(descriptor)
                if (annotations.classAnnotations.isNotEmpty() ||
                    annotations.fieldAnnotations.isNotEmpty() ||
                    annotations.methodAnnotations.isNotEmpty() ||
                    annotations.paramAnnotations.isNotEmpty()
                ) classesWithAnnotations++
                fieldAnnotations += annotations.fieldAnnotations.values.sumOf { it.size }
                methodAnnotations += annotations.methodAnnotations.values.sumOf { it.size }
                paramAnnotations += annotations.paramAnnotations.values
                    .sumOf { byParam -> byParam.values.sumOf { it.size } }
                // Attribution: every annotation key must belong to
                // this class's own fields/methods. This is the check
                // that catches reading the directory index as a
                // cumulative delta: the counts above still match
                // when misread, but the keys land on other classes'
                // members (or out of range entirely).
                val ownFields = dex.fieldsOfClass(descriptor)
                    .map { it.fieldIndex }.toSet()
                for (key in annotations.fieldAnnotations.keys) {
                    assertTrue(
                        "field annotation key $key not in $descriptor",
                        key in ownFields
                    )
                }
                val ownMethods = dex.methodsWithCode(descriptor)
                    .map { it.methodIndex }.toSet()
                for (key in annotations.methodAnnotations.keys) {
                    assertTrue(
                        "method annotation key $key not in $descriptor",
                        key in ownMethods
                    )
                }
                for (key in annotations.paramAnnotations.keys) {
                    assertTrue(
                        "param annotation key $key not in $descriptor",
                        key in ownMethods
                    )
                }
            }
            // Every Kotlin class carries a @Metadata class annotation,
            // so a real app dex is never annotation-free.
            assertTrue(classesWithAnnotations > 0)
            assertTrue(fieldAnnotations > 0)
            assertTrue(methodAnnotations > 0)
            // Release builds have their parameter annotations stripped
            // by R8, so the self dex has none — the Python ground
            // truth (hidden/param-annotations-truth.py) says 0 too.
            // The positive control is the d8 fixture test above.
            assertEquals(0, paramAnnotations)
        }
    }

    @Test
    fun `static values pair with static field names in order`() {
        // v0.1.52: one value per static field, rendered the same
        // way annotation values are (numbers hex, strings quoted,
        // booleans as-is); the instance field gets no value.
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        fields = listOf(
                            TestField("a", "I", isStatic = true),
                            TestField("s", "Ljava/lang/String;", isStatic = true),
                            TestField("b", "Z", isStatic = true),
                            TestField("x", "I")
                        ),
                        staticValues = listOf(
                            TestInt(7), TestStr("hi"), TestBool(true)
                        )
                    )
                )
            )
        )
        DexFile.open(file).use { dex ->
            assertEquals(
                listOf(
                    DexStaticValue("a", "0x7"),
                    DexStaticValue("s", "\"hi\""),
                    DexStaticValue("b", "true")
                ),
                dex.staticValuesOfClass("LA;")
            )
            assertTrue(dex.staticValuesOfClass("LB;").isEmpty())
        }
    }

    @Test
    fun `bad static values offset reads as empty, not a crash`() {
        // Corrupt the class's static_values_off to 0xFFFFFFFF:
        // the reader must fail soft (empty list), like a broken
        // annotations directory, and never take the class view down.
        val bytes = buildDex(
            listOf(
                TestClass(
                    "LA;",
                    fields = listOf(TestField("a", "I", isStatic = true)),
                    staticValues = listOf(TestInt(7))
                )
            )
        )
        val classDefsOff = readU32LE(bytes, 100)
        for (i in 0 until 4) bytes[classDefsOff + 28 + i] = 0xFF.toByte()
        val file = writeDex(bytes)
        DexFile.open(file).use { dex ->
            assertTrue(dex.staticValuesOfClass("LA;").isEmpty())
        }
    }

    private fun readU32LE(bytes: ByteArray, off: Int): Int =
        (bytes[off].toInt() and 0xFF) or
            ((bytes[off + 1].toInt() and 0xFF) shl 8) or
            ((bytes[off + 2].toInt() and 0xFF) shl 16) or
            ((bytes[off + 3].toInt() and 0xFF) shl 24)

    @Test
    fun `self dex static values decode to the census values`() {
        // v0.1.52: the Python ground truth (census52.py) says the
        // whole self dex has exactly three classes with static
        // values, and all their payloads are numbers / null / bool.
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val dexFile = temp.newFile("classes.dex")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("classes.dex")
            assertTrue("APK has no classes.dex", entry != null)
            zip.getInputStream(entry).use { input ->
                dexFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        DexFile.open(dexFile).use { dex ->
            val offset = dex.staticValuesOfClass(
                "Landroidx/compose/foundation/layout/OffsetKt;"
            )
            assertEquals(
                listOf("0x6", "0xa", "null", "0x5", "null", "0x9", "0x30"),
                offset.map { it.value }
            )
            assertTrue(offset.all { it.fieldName.isNotEmpty() })
            assertEquals(
                listOf("0x10301"),
                dex.staticValuesOfClass(
                    "Landroidx/compose/ui/text/style/LineBreak;"
                ).map { it.value }
            )
            assertEquals(
                listOf("null", "null", "null", "null", "false"),
                dex.staticValuesOfClass(
                    "Landroidx/core/view/WindowInsetsCompat\$Impl20;"
                ).map { it.value }
            )
            var withStatic = 0
            for (descriptor in dex.classDescriptors()) {
                if (dex.staticValuesOfClass(descriptor).isNotEmpty()) withStatic++
            }
            assertEquals(3, withStatic)
            assertTrue(
                dex.staticValuesOfClass(
                    "Lcom/tuxunmanager/android/MainActivity;"
                ).isEmpty()
            )
        }
    }

    @Test
    fun `searchStrings returns pool indices in pool order`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            // "onCreate" is a method name; "example" is in the class
            // descriptors (which are pool strings too).
            val byName = dex.searchStrings("oncreate", 10)
            assertEquals(1, byName.size)
            assertEquals("onCreate", dex.stringAt(byName.single()))
            val byPackage = dex.searchStrings("example", 10)
            assertEquals(2, byPackage.size)
            for (index in byPackage) {
                assertTrue(dex.stringAt(index).contains("example"))
            }
            assertEquals(byPackage, byPackage.sorted())
            assertTrue(dex.searchStrings("zzz", 10).isEmpty())
        }
    }

    @Test
    fun `searchStrings respects the limit`() {
        val many = (0 until 250).map { TestClass("Lcom/many/C$it;") }
        DexFile.open(writeDex(buildDex(many))).use { dex ->
            val found = dex.searchStrings("com/many", 10)
            assertEquals(10, found.size)
            assertEquals("Lcom/many/C0;", dex.stringAt(found.first()))
        }
    }

    // v0.1.97 sweep: corrupt-file holes the parser used to let
    // through as a raw ArrayIndexOutOfBoundsException (or, for
    // the class-data counts, as a silent wander into garbage).

    private fun u32(bytes: ByteArray, off: Int): Int =
        (bytes[off].toInt() and 0xFF) or ((bytes[off + 1].toInt() and 0xFF) shl 8) or
            ((bytes[off + 2].toInt() and 0xFF) shl 16) or
            ((bytes[off + 3].toInt() and 0xFF) shl 24)

    private fun putU16(bytes: ByteArray, off: Int, v: Int) {
        bytes[off] = (v and 0xFF).toByte()
        bytes[off + 1] = ((v ushr 8) and 0xFF).toByte()
    }

    private fun oneMethodDex(): ByteArray {
        val b = DexBuilder()
        b.addClass(
            TestClass(
                "LA;",
                methods = listOf(TestMethod("m", "V", codeInsns = intArrayOf(0x000e)))
            )
        )
        b.addCallSite(listOf(CallSiteString("dummy")))
        return b.build()
    }

    @Test
    fun `method signature with a proto index past the table throws`() {
        val bytes = oneMethodDex()
        val patched = bytes.copyOf()
        val protoCount = u32(patched, 72)
        putU16(patched, u32(patched, 92) + 2, protoCount)
        assertThrows(DexParseException::class.java) {
            DexFile.open(writeDex(patched)).use { it.methodSigAt(0) }
        }
    }

    @Test
    fun `class data with a huge field count throws`() {
        val bytes = oneMethodDex()
        val patched = bytes.copyOf()
        val dataOff = u32(patched, u32(patched, 100) + 24)
        // static_fields = 0xFFFFFFFF as a 5-byte uleb; the parser
        // reads the counts first, so the first count alone decides.
        byteArrayOf(0xFF.toByte(), 0xFF.toByte(), 0xFF.toByte(), 0xFF.toByte(), 0x0F)
            .copyInto(patched, dataOff)
        val ex = assertThrows(DexParseException::class.java) {
            DexFile.open(writeDex(patched)).use { it.fieldsOfClass("LA;") }
        }
        assertTrue((ex.message ?: "").contains("count out of range"))
    }

    @Test
    fun `Long MIN_VALUE annotation value renders`() {
        val b = DexBuilder()
        b.addClass(
            TestClass(
                "LA;",
                classAnnotations = listOf(
                    TestAnnotation(
                        "Lann;",
                        members = listOf("v" to TestLong(Long.MIN_VALUE))
                    )
                )
            )
        )
        DexFile.open(writeDex(b.build())).use { dex ->
            val text = dex.annotationsOfClass("LA;").classAnnotations
                .joinToString("\n") { it.render() }
            assertTrue(text.contains("-0x8000000000000000"))
            assertTrue(!text.contains("-0x-8000000000000000"))
        }
    }
}

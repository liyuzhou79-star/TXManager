package com.tuxunmanager.android

/** Where a reference row jumps to in the dex viewer (v0.1.52):
 *  back to the owning class, with one annotation (or the static
 *  values block) highlighted. Method annotations do not land here:
 *  a method with code jumps to its smali instead, and a method
 *  without code has nowhere to land in the dex viewer at all.
 *  v0.1.54 adds the method-search landing: a search hit jumps to
 *  its class with that method's row highlighted. */
enum class DexJumpKind {
    /** An annotation on the class itself. */
    CLASS_ANNOTATION,
    /** An annotation on one of the class's fields. */
    FIELD_ANNOTATION,
    /** The class's static_values array. */
    STATIC_VALUES,
    /** One method, jumped to from a method-name search hit
     *  (v0.1.54): the class opens and that method's row is
     *  highlighted. */
    METHOD,
    /** One field, jumped to from a field-name search hit
     *  (v0.1.55): the class opens and that field's row is
     *  highlighted. */
    FIELD,
    /** One call_site entry (v0.1.53): no owning class, the
     *  landing is the call_site group in the dex viewer. */
    CALL_SITE
}

/** One dex-viewer landing spot: the class to expand, what to
 *  highlight in it, and — for a field annotation — which field
 *  (its field_ids index) holds the annotation. [annotationType]
 *  is the DexRef detail (the outermost annotation's type
 *  descriptor); [fieldIndex] is -1 unless the kind is
 *  FIELD_ANNOTATION or FIELD. For a call site [classDescriptor] is empty
 *  (a call site has no owning class) and [callSiteIndex] is the
 *  entry's index in the call_site_ids table. For a method search
 *  hit (v0.1.54) [methodIndex] is the method's index in the
 *  method_ids table, and is -1 for every other kind. For a field
 *  search hit (v0.1.55) [fieldIndex] is the field's index in the
 *  field_ids table. */
data class DexJumpTarget(
    val classDescriptor: String,
    val kind: DexJumpKind,
    val annotationType: String = "",
    val fieldIndex: Int = -1,
    val callSiteIndex: Int = -1,
    val methodIndex: Int = -1
)

/** The dex-viewer jump for [ref], or null when the row has no dex
 *  page to land on. A row jumps to the dex viewer when its
 *  annotation sits on a class, on a field, or in the class's
 *  static values — or when it is a call-site row, which lands on
 *  the call_site group (v0.1.53). Method and parameter
 *  annotations belong to the smali jump (or to nothing when the
 *  method has no code). */
fun dexJumpTargetForRef(ref: DexRef): DexJumpTarget? {
    if (ref.kind != DexRefKind.ANNOTATION) return null
    if (ref.detail == "static-values" && ref.ownerClass.isNotEmpty()) {
        return DexJumpTarget(ref.ownerClass, DexJumpKind.STATIC_VALUES)
    }
    // v0.1.53: a call-site row lands on the call_site group; the
    // detail carries the entry index ("call-site #i"). No owning
    // class, so the descriptor stays empty. A detail without a
    // readable index has nowhere to land.
    if (ref.detail.startsWith("call-site")) {
        val index = ref.detail.removePrefix("call-site #").toIntOrNull()
            ?: return null
        // v0.1.97: a negative index has no page to land on (the
        // viewer would index call_site_ids at -1).
        if (index < 0) return null
        return DexJumpTarget("", DexJumpKind.CALL_SITE, callSiteIndex = index)
    }
    if (ref.ownerMethod >= 0) return null
    if (ref.ownerClass.isEmpty()) return null
    return if (ref.ownerField >= 0) {
        DexJumpTarget(
            ref.ownerClass, DexJumpKind.FIELD_ANNOTATION,
            annotationType = ref.detail, fieldIndex = ref.ownerField
        )
    } else {
        DexJumpTarget(
            ref.ownerClass, DexJumpKind.CLASS_ANNOTATION,
            annotationType = ref.detail
        )
    }
}

/** The annotation type out of one rendered annotation line
 *  ("@Ltype;{name=value, ...}"): the text between '@' and the
 *  first ';', with the ';' put back. "" when the line does not
 *  start with an annotation type. */
fun dexAnnotationTypeOf(text: String): String {
    if (!text.startsWith("@")) return ""
    val type = text.substring(1).substringBefore(';')
    if (type.isEmpty() || type.contains('{') || type.contains(' ')) return ""
    return "$type;"
}

/** The package name of a class descriptor ("androidx.compose.ui"
 *  for "Landroidx/compose/ui/View;", "" for a default-package
 *  class), the same rule DexFile.packages() uses. */
fun dexPackageOf(descriptor: String): String {
    val body = descriptor.removePrefix("L").removeSuffix(";")
    val slash = body.lastIndexOf('/')
    if (slash < 0) return ""
    return body.substring(0, slash).replace('/', '.')
}

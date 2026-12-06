package com.tuxunmanager.android

/** Where a reference row jumps to in the dex viewer (v0.1.52):
 *  back to the owning class, with one annotation (or the static
 *  values block) highlighted. Method annotations do not land here:
 *  a method with code jumps to its smali instead, and a method
 *  without code has nowhere to land in the dex viewer at all. */
enum class DexJumpKind {
    /** An annotation on the class itself. */
    CLASS_ANNOTATION,
    /** An annotation on one of the class's fields. */
    FIELD_ANNOTATION,
    /** The class's static_values array. */
    STATIC_VALUES
}

/** One dex-viewer landing spot: the class to expand, what to
 *  highlight in it, and — for a field annotation — which field
 *  (its field_ids index) holds the annotation. [annotationType]
 *  is the DexRef detail (the outermost annotation's type
 *  descriptor); [fieldIndex] is -1 unless the kind is
 *  FIELD_ANNOTATION. */
data class DexJumpTarget(
    val classDescriptor: String,
    val kind: DexJumpKind,
    val annotationType: String = "",
    val fieldIndex: Int = -1
)

/** The dex-viewer jump for [ref], or null when the row has no dex
 *  page to land on. A row jumps to the dex viewer only when its
 *  annotation sits on a class, on a field, or in the class's
 *  static values: method and parameter annotations belong to the
 *  smali jump (or to nothing when the method has no code), and
 *  call-site rows have no owning class at all. */
fun dexJumpTargetForRef(ref: DexRef): DexJumpTarget? {
    if (ref.kind != DexRefKind.ANNOTATION) return null
    if (ref.detail == "static-values" && ref.ownerClass.isNotEmpty()) {
        return DexJumpTarget(ref.ownerClass, DexJumpKind.STATIC_VALUES)
    }
    if (ref.detail.startsWith("call-site")) return null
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

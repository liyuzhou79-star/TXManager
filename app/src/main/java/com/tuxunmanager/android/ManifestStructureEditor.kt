package com.tuxunmanager.android

import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Structural edits to intent-filters (v0.1.24): add / delete /
 * rename action / category / data child elements inside a
 * component's intent-filter.
 *
 * Unlike the value editors (v0.1.7–v0.1.10, v0.1.23), these change
 * the file's chunk layout — new chunks are spliced in, old chunks
 * are cut out — so the work is done on byte arrays in memory
 * first: [applyManifestFilterEdit] returns new bytes, and the
 * file is only written after the new bytes parse back and verify.
 * A failure leaves the file untouched.
 *
 * Why a splice is enough (verified against real packages): the
 * file holds no absolute chunk offsets anywhere — only the file
 * header's total size (offset 4) and the pool's internal offsets
 * — so inserting or deleting element chunks only needs the
 * file-size field fixed. The string pool grows only by appending
 * (see [appendPoolStrings]), so existing pool indexes and the
 * resource map chunk keep their meaning.
 */
open class ManifestStructureException(message: String) : ManifestEditException(message)

/** Which filter: the component's group label ("Activity", ...),
 *  the component name, and the filter's index within that
 *  component, in manifest order. */
data class ManifestFilterTarget(
    val groupType: String,
    val componentName: String,
    val filterIndex: Int
)

/** One attribute of a rewritten data element: the attribute name,
 *  the new display value, and the typed-value data type and raw
 *  data it was read with. String attributes (the usual case —
 *  aapt2 writes all seven data attributes as strings, port
 *  included) are written back from [value]; INT_DEC / INT_BOOLEAN
 *  are written back from [value] parsed as an integer; anything
 *  else is copied verbatim ([data] kept, [value] ignored) so the
 *  editor never corrupts a value type it does not understand. */
data class ManifestDataEdit(
    val name: String,
    val value: String,
    val dataType: Int,
    val data: Int
)

/** One structural operation on a filter. */
sealed interface ManifestFilterOp {
    data class AddAction(val name: String) : ManifestFilterOp
    data class AddCategory(val name: String) : ManifestFilterOp
    data class AddData(val attrs: List<Pair<String, String>>) : ManifestFilterOp
    data class Rename(val kind: String, val ordinal: Int, val newName: String) : ManifestFilterOp
    data class RewriteData(val ordinal: Int, val attrs: List<ManifestDataEdit>) : ManifestFilterOp
    data class Delete(val kind: String, val ordinal: Int) : ManifestFilterOp
}

private const val ST_CHUNK_STRING_POOL = 0x0001
private const val ST_CHUNK_START_ELEMENT = 0x0102
private const val ST_CHUNK_END_ELEMENT = 0x0103
private const val ST_TYPE_STRING = 0x03
private const val ST_TYPE_INT_DEC = 0x10
private const val ST_TYPE_INT_BOOLEAN = 0x12
private const val ST_NS_ANDROID = "http://schemas.android.com/apk/res/android"

/** Data-element attributes, in the order they are written and
 *  displayed (same order as the parser's MAN_DATA_ATTRS). Shared
 *  with the data edit screen. */
val manifestFilterDataAttrNames = listOf(
    "scheme", "host", "port", "path", "pathPrefix", "pathPattern", "mimeType"
)

private fun stU16(bytes: ByteArray, pos: Int): Int {
    if (pos < 0 || pos + 2 > bytes.size) {
        throw ManifestStructureException("read past end of file at $pos")
    }
    return (bytes[pos].toInt() and 0xFF) or
        ((bytes[pos + 1].toInt() and 0xFF) shl 8)
}

private fun stU32(bytes: ByteArray, pos: Int): Int {
    if (pos < 0 || pos + 4 > bytes.size) {
        throw ManifestStructureException("read past end of file at $pos")
    }
    return (bytes[pos].toInt() and 0xFF) or
        ((bytes[pos + 1].toInt() and 0xFF) shl 8) or
        ((bytes[pos + 2].toInt() and 0xFF) shl 16) or
        ((bytes[pos + 3].toInt() and 0xFF) shl 24)
}

private fun stSetU16(bytes: ByteArray, pos: Int, v: Int) {
    bytes[pos] = (v and 0xFF).toByte()
    bytes[pos + 1] = ((v shr 8) and 0xFF).toByte()
}

private fun stSetU32(bytes: ByteArray, pos: Int, v: Int) {
    bytes[pos] = (v and 0xFF).toByte()
    bytes[pos + 1] = ((v shr 8) and 0xFF).toByte()
    bytes[pos + 2] = ((v shr 16) and 0xFF).toByte()
    bytes[pos + 3] = ((v shr 24) and 0xFF).toByte()
}

private fun stPutU16(out: ByteArrayOutputStream, v: Int) {
    out.write(v and 0xFF)
    out.write((v shr 8) and 0xFF)
}

private fun stPutU32(out: ByteArrayOutputStream, v: Int) {
    out.write(v and 0xFF)
    out.write((v shr 8) and 0xFF)
    out.write((v shr 16) and 0xFF)
    out.write((v shr 24) and 0xFF)
}

/** One 20-byte attribute entry inside a start-element chunk. */
private data class StAttr(
    val ns: Int,
    val name: Int,
    val rawValue: Int,
    val dataType: Int,
    val data: Int
)

private fun stSplice(
    bytes: ByteArray,
    start: Int,
    endExclusive: Int,
    replacement: ByteArray
): ByteArray {
    if (start < 0 || endExclusive < start || endExclusive > bytes.size) {
        throw ManifestStructureException("splice out of bounds: $start..$endExclusive")
    }
    val out = ByteArrayOutputStream(
        bytes.size - (endExclusive - start) + replacement.size
    )
    out.write(bytes, 0, start)
    out.write(replacement)
    out.write(bytes, endExclusive, bytes.size - endExclusive)
    return out.toByteArray()
}

private fun stPatchFileSize(bytes: ByteArray): ByteArray {
    stSetU32(bytes, 4, bytes.size)
    return bytes
}

private fun stBuildStartElementChunk(
    namePoolIndex: Int,
    lineNumber: Int,
    idIndex: Int,
    classIndex: Int,
    styleIndex: Int,
    attrs: List<StAttr>
): ByteArray {
    val out = ByteArrayOutputStream()
    stPutU16(out, ST_CHUNK_START_ELEMENT)
    stPutU16(out, 16)
    stPutU32(out, 36 + attrs.size * 20)
    stPutU32(out, lineNumber)
    stPutU32(out, -1) // comment: none
    stPutU32(out, -1) // ns: none
    stPutU32(out, namePoolIndex)
    stPutU16(out, 20) // attributeStart
    stPutU16(out, 20) // attributeSize
    stPutU16(out, attrs.size)
    stPutU16(out, idIndex)
    stPutU16(out, classIndex)
    stPutU16(out, styleIndex)
    for (a in attrs) {
        stPutU32(out, a.ns)
        stPutU32(out, a.name)
        stPutU32(out, a.rawValue)
        stPutU16(out, 8) // value size
        out.write(0) // res0
        out.write(a.dataType)
        stPutU32(out, a.data)
    }
    return out.toByteArray()
}

private fun stBuildEndElementChunk(namePoolIndex: Int, lineNumber: Int): ByteArray {
    val out = ByteArrayOutputStream()
    stPutU16(out, ST_CHUNK_END_ELEMENT)
    stPutU16(out, 16)
    stPutU32(out, 24)
    stPutU32(out, lineNumber)
    stPutU32(out, -1) // comment: none
    stPutU32(out, -1) // ns: none
    stPutU32(out, namePoolIndex)
    return out.toByteArray()
}

/**
 * Walk a manifest's chunks and check the structure holds: the
 * header's total size equals the file length, the first chunk is
 * the string pool, and every chunk's size stays in bounds with
 * the walk ending exactly at the end of the file. Used after
 * every structural edit and by the tests.
 */
fun verifyManifestStructure(bytes: ByteArray) {
    if (bytes.size < 8) {
        throw ManifestStructureException("file too small to be a manifest")
    }
    if (stU16(bytes, 0) != 0x0003) {
        throw ManifestStructureException("not a binary AndroidManifest.xml")
    }
    if (stU32(bytes, 4) != bytes.size) {
        throw ManifestStructureException("header size does not match file size")
    }
    if (stU16(bytes, 8) != ST_CHUNK_STRING_POOL) {
        throw ManifestStructureException("expected string pool chunk")
    }
    var pos = 8
    while (pos + 8 <= bytes.size) {
        val size = stU32(bytes, pos + 4)
        if (size < 8 || pos + size > bytes.size) {
            throw ManifestStructureException("chunk out of bounds at $pos")
        }
        pos += size
    }
    if (pos != bytes.size) {
        throw ManifestStructureException("trailing bytes after last chunk")
    }
}

private fun stFindFilter(
    parsed: ManifestFile,
    target: ManifestFilterTarget
): ManifestIntentFilter {
    val component = parsed.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException(
            "component not found: ${target.componentName}"
        )
    if (target.filterIndex < 0 || target.filterIndex >= component.intentFilters.size) {
        throw ManifestStructureException("filter not found")
    }
    val filter = component.intentFilters[target.filterIndex]
    if (!filter.isEditable) {
        throw ManifestStructureException("filter has no recorded positions")
    }
    return filter
}

private fun stChildrenOfKind(
    filter: ManifestIntentFilter,
    kind: String
): List<ManifestFilterChild> = filter.children.filter { it.kind == kind }

private fun stChildAt(
    filter: ManifestIntentFilter,
    kind: String,
    ordinal: Int
): ManifestFilterChild {
    val list = stChildrenOfKind(filter, kind)
    if (ordinal < 0 || ordinal >= list.size) {
        throw ManifestStructureException("child not found: $kind #$ordinal")
    }
    return list[ordinal]
}

private fun stDataDisplayLine(attrs: List<Pair<String, String>>): String {
    return manifestFilterDataAttrNames.mapNotNull { key ->
        attrs.find { it.first == key }
    }.joinToString(", ") { "${it.first}=${it.second}" }
}

/**
 * Apply one structural operation to a manifest's bytes and return
 * the new bytes. The input bytes are never modified. Steps: parse
 * and locate the filter, validate the operation, append any pool
 * strings the operation needs, re-parse (the pool may have moved
 * every chunk after it), splice, verify the structure, re-parse
 * and check the expected outcome. Throws
 * [ManifestStructureException] (or [ManifestParseException] for a
 * file that is not a manifest at all) and returns nothing usable
 * on failure — the caller's file is untouched.
 */
fun applyManifestFilterEdit(
    bytes: ByteArray,
    target: ManifestFilterTarget,
    op: ManifestFilterOp
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    val filter = stFindFilter(parsed, target)

    // ---- validate the operation against the current filter ----
    val neededStrings = ArrayList<String>()
    when (op) {
        is ManifestFilterOp.AddAction -> {
            if (op.name.isBlank()) {
                throw ManifestStructureException("action name must not be empty")
            }
            if (stChildrenOfKind(filter, "action").any { it.value == op.name }) {
                throw ManifestStructureException("action already exists: ${op.name}")
            }
            neededStrings.addAll(listOf("action", ST_NS_ANDROID, "name", op.name))
        }
        is ManifestFilterOp.AddCategory -> {
            if (op.name.isBlank()) {
                throw ManifestStructureException("category name must not be empty")
            }
            if (stChildrenOfKind(filter, "category").any { it.value == op.name }) {
                throw ManifestStructureException("category already exists: ${op.name}")
            }
            neededStrings.addAll(listOf("category", ST_NS_ANDROID, "name", op.name))
        }
        is ManifestFilterOp.AddData -> {
            if (op.attrs.isEmpty()) {
                throw ManifestStructureException("data needs at least one attribute")
            }
            val names = op.attrs.map { it.first }
            if (names.any { it !in manifestFilterDataAttrNames }) {
                throw ManifestStructureException("unknown data attribute")
            }
            if (names.size != names.toSet().size) {
                throw ManifestStructureException("duplicate data attribute")
            }
            if (op.attrs.any { it.second.isEmpty() }) {
                throw ManifestStructureException("data attribute value must not be empty")
            }
            val line = stDataDisplayLine(op.attrs)
            if (stChildrenOfKind(filter, "data").any { it.value == line }) {
                throw ManifestStructureException("data already exists: $line")
            }
            neededStrings.add("data")
            neededStrings.add(ST_NS_ANDROID)
            for ((attrName, attrValue) in op.attrs) {
                neededStrings.add(attrName)
                neededStrings.add(attrValue)
            }
        }
        is ManifestFilterOp.Rename -> {
            if (op.kind != "action" && op.kind != "category") {
                throw ManifestStructureException("only action and category can be renamed")
            }
            if (op.newName.isBlank()) {
                throw ManifestStructureException("name must not be empty")
            }
            val child = stChildAt(filter, op.kind, op.ordinal)
            if (child.namePoolIndex == null || child.nameDataPos == null) {
                throw ManifestStructureException("this entry has no editable name")
            }
            val siblings = stChildrenOfKind(filter, op.kind)
                .filterIndexed { index, _ -> index != op.ordinal }
            if (siblings.any { it.value == op.newName }) {
                throw ManifestStructureException("name already exists: ${op.newName}")
            }
            neededStrings.add(op.newName)
        }
        is ManifestFilterOp.RewriteData -> {
            stChildAt(filter, "data", op.ordinal)
            if (op.attrs.isEmpty()) {
                throw ManifestStructureException("data needs at least one attribute")
            }
            // Rewriting builds a new start chunk, so the android
            // namespace string must be resolvable below.
            neededStrings.add(ST_NS_ANDROID)
            val names = op.attrs.map { it.name }
            if (names.any { it !in manifestFilterDataAttrNames }) {
                throw ManifestStructureException("unknown data attribute")
            }
            if (names.size != names.toSet().size) {
                throw ManifestStructureException("duplicate data attribute")
            }
            for (attr in op.attrs) {
                when (attr.dataType) {
                    ST_TYPE_STRING -> {
                        if (attr.value.isEmpty()) {
                            throw ManifestStructureException(
                                "data attribute value must not be empty"
                            )
                        }
                        neededStrings.add(attr.name)
                        neededStrings.add(attr.value)
                    }
                    ST_TYPE_INT_DEC -> {
                        if (attr.value.toIntOrNull() == null) {
                            throw ManifestStructureException(
                                "not a number: ${attr.value}"
                            )
                        }
                        neededStrings.add(attr.name)
                    }
                    ST_TYPE_INT_BOOLEAN -> {
                        if (attr.value != "true" && attr.value != "false") {
                            throw ManifestStructureException(
                                "not true or false: ${attr.value}"
                            )
                        }
                        neededStrings.add(attr.name)
                    }
                    else -> neededStrings.add(attr.name)
                }
            }
        }
        is ManifestFilterOp.Delete -> {
            if (op.kind != "action" && op.kind != "category" && op.kind != "data") {
                throw ManifestStructureException("unknown child kind: ${op.kind}")
            }
            stChildAt(filter, op.kind, op.ordinal)
        }
    }

    // ---- append any pool strings the operation needs, then
    // re-parse: the pool may have moved every chunk after it, so
    // the positions recorded before the append are stale. ----
    val poolStart = parsed.poolChunkStart
    val (withPool, poolIndices) = try {
        appendPoolStrings(bytes, poolStart, neededStrings)
    } catch (e: PoolRebuildException) {
        throw ManifestStructureException(e.message ?: "pool rebuild failed")
    }
    val poolIndexOf = neededStrings.zip(poolIndices).toMap()
    val reparsed = ManifestFile.parse(withPool)
    val freshFilter = stFindFilter(reparsed, target)

    // The new element copies the filter's own line number and
    // id/class/style fields (aapt2 writes 0 for those three).
    val filterStart = freshFilter.startPos
    if (stU16(withPool, filterStart) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("filter start chunk is not a start element")
    }
    val lineNumber = stU32(withPool, filterStart + 8)
    val idIndex = stU16(withPool, filterStart + 30)
    val classIndex = stU16(withPool, filterStart + 32)
    val styleIndex = stU16(withPool, filterStart + 34)
    // The android namespace index is only needed by operations
    // that build a new start-element chunk (add / rewrite data):
    // a rename or a delete never touches it, so it is resolved
    // lazily instead of failing those operations up front.
    val nsIndex: Int by lazy {
        poolIndexOf[ST_NS_ANDROID]
            ?: throw ManifestStructureException("android namespace missing from pool")
    }

    val result: ByteArray
    val expectedCheck: (ManifestIntentFilter) -> Boolean
    when (op) {
        is ManifestFilterOp.AddAction, is ManifestFilterOp.AddCategory -> {
            val (kind, name) = if (op is ManifestFilterOp.AddAction) {
                "action" to op.name
            } else {
                "category" to (op as ManifestFilterOp.AddCategory).name
            }
            val elementNameIndex = poolIndexOf[kind]
                ?: throw ManifestStructureException("element name missing from pool")
            val attrNameIndex = poolIndexOf["name"]
                ?: throw ManifestStructureException("attribute name missing from pool")
            val valueIndex = poolIndexOf[name]
                ?: throw ManifestStructureException("value missing from pool")
            val startChunk = stBuildStartElementChunk(
                elementNameIndex, lineNumber, idIndex, classIndex, styleIndex,
                listOf(
                    StAttr(nsIndex, attrNameIndex, valueIndex, ST_TYPE_STRING, valueIndex)
                )
            )
            val endChunk = stBuildEndElementChunk(elementNameIndex, lineNumber)
            val newChunks = startChunk + endChunk
            // A new child goes last inside the filter, right before
            // its end-element chunk. The order of children inside a
            // filter means nothing to Android.
            result = stPatchFileSize(
                stSplice(withPool, freshFilter.endPos, freshFilter.endPos, newChunks)
            )
            expectedCheck = { f ->
                stChildrenOfKind(f, kind).any { it.value == name }
            }
        }
        is ManifestFilterOp.AddData -> {
            val elementNameIndex = poolIndexOf["data"]
                ?: throw ManifestStructureException("element name missing from pool")
            val ordered = manifestFilterDataAttrNames.mapNotNull { key ->
                op.attrs.find { it.first == key }
            }
            val attrs = ordered.map { (attrName, attrValue) ->
                val nameIndex = poolIndexOf[attrName]
                    ?: throw ManifestStructureException("attribute name missing from pool")
                val valueIndex = poolIndexOf[attrValue]
                    ?: throw ManifestStructureException("value missing from pool")
                StAttr(nsIndex, nameIndex, valueIndex, ST_TYPE_STRING, valueIndex)
            }
            val startChunk = stBuildStartElementChunk(
                elementNameIndex, lineNumber, idIndex, classIndex, styleIndex, attrs
            )
            val endChunk = stBuildEndElementChunk(elementNameIndex, lineNumber)
            result = stPatchFileSize(
                stSplice(
                    withPool, freshFilter.endPos, freshFilter.endPos,
                    startChunk + endChunk
                )
            )
            val line = stDataDisplayLine(op.attrs)
            expectedCheck = { f ->
                stChildrenOfKind(f, "data").any { it.value == line }
            }
        }
        is ManifestFilterOp.Rename -> {
            val child = stChildAt(freshFilter, op.kind, op.ordinal)
            val newIndex = poolIndexOf[op.newName]
                ?: throw ManifestStructureException("value missing from pool")
            val dataPos = child.nameDataPos
                ?: throw ManifestStructureException("this entry has no editable name")
            // Only the attribute's pool index changes (4 bytes);
            // the pool string itself is shared and stays untouched.
            val out = withPool.copyOf()
            stSetU32(out, dataPos.toInt(), newIndex)
            result = out
            expectedCheck = { f ->
                stChildrenOfKind(f, op.kind).getOrNull(op.ordinal)?.value == op.newName
            }
        }
        is ManifestFilterOp.RewriteData -> {
            val child = stChildAt(freshFilter, "data", op.ordinal)
            val oldStart = child.startPos
            val oldChunkSize = stU32(withPool, oldStart + 4)
            if (oldChunkSize < 36 || oldStart + oldChunkSize > withPool.size) {
                throw ManifestStructureException("data start chunk out of bounds")
            }
            if (stU16(withPool, oldStart) != ST_CHUNK_START_ELEMENT) {
                throw ManifestStructureException("data start chunk is not a start element")
            }
            val ordered = manifestFilterDataAttrNames.mapNotNull { key ->
                op.attrs.find { it.name == key }
            }
            val attrs = ordered.map { attr ->
                val nameIndex = poolIndexOf[attr.name]
                    ?: throw ManifestStructureException("attribute name missing from pool")
                when (attr.dataType) {
                    ST_TYPE_STRING -> {
                        val valueIndex = poolIndexOf[attr.value]
                            ?: throw ManifestStructureException("value missing from pool")
                        StAttr(nsIndex, nameIndex, valueIndex, ST_TYPE_STRING, valueIndex)
                    }
                    ST_TYPE_INT_DEC -> {
                        val number = attr.value.toIntOrNull()
                            ?: throw ManifestStructureException("not a number: ${attr.value}")
                        StAttr(nsIndex, nameIndex, -1, ST_TYPE_INT_DEC, number)
                    }
                    ST_TYPE_INT_BOOLEAN -> {
                        val bool = if (attr.value == "true") 1 else 0
                        StAttr(nsIndex, nameIndex, -1, ST_TYPE_INT_BOOLEAN, bool)
                    }
                    else -> StAttr(nsIndex, nameIndex, -1, attr.dataType, attr.data)
                }
            }
            // The new start chunk keeps the old header (line number,
            // comment, ns, name, id/class/style) and only the size,
            // the attribute count and the attributes change.
            val header = withPool.copyOfRange(oldStart, oldStart + 36)
            stSetU32(header, 4, 36 + attrs.size * 20)
            stSetU16(header, 28, attrs.size)
            val chunkOut = ByteArrayOutputStream()
            chunkOut.write(header)
            for (a in attrs) {
                stPutU32(chunkOut, a.ns)
                stPutU32(chunkOut, a.name)
                stPutU32(chunkOut, a.rawValue)
                stPutU16(chunkOut, 8)
                chunkOut.write(0)
                chunkOut.write(a.dataType)
                stPutU32(chunkOut, a.data)
            }
            result = stPatchFileSize(
                stSplice(withPool, oldStart, oldStart + oldChunkSize, chunkOut.toByteArray())
            )
            val line = manifestFilterDataAttrNames.mapNotNull { key ->
                op.attrs.find { it.name == key }
            }.joinToString(", ") { "${it.name}=${it.value}" }
            expectedCheck = { f ->
                stChildrenOfKind(f, "data").getOrNull(op.ordinal)?.value == line
            }
        }
        is ManifestFilterOp.Delete -> {
            val child = stChildAt(freshFilter, op.kind, op.ordinal)
            if (stU16(withPool, child.endPos) != ST_CHUNK_END_ELEMENT) {
                throw ManifestStructureException("child end chunk is not an end element")
            }
            val endChunkSize = stU32(withPool, child.endPos + 4)
            if (endChunkSize < 24) {
                throw ManifestStructureException("child end chunk too small")
            }
            val before = stChildrenOfKind(freshFilter, op.kind).size
            result = stPatchFileSize(
                stSplice(withPool, child.startPos, child.endPos + endChunkSize, byteArrayOf())
            )
            expectedCheck = { f ->
                stChildrenOfKind(f, op.kind).size == before - 1
            }
        }
    }

    // ---- verify the structure, then verify the content. ----
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val checkedFilter = stFindFilter(checked, target)
    if (!expectedCheck(checkedFilter)) {
        throw ManifestStructureException("verify failed after write")
    }
    return result
}

/**
 * Apply one structural operation to the manifest working copy
 * [file] and write it back. The file is only written after
 * [applyManifestFilterEdit] succeeds; a failure leaves it
 * untouched. The written file is re-opened to confirm it parses.
 */
fun editManifestFilter(file: File, target: ManifestFilterTarget, op: ManifestFilterOp) {
    val edited = applyManifestFilterEdit(file.readBytes(), target, op)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/** The end of one filter child's byte range: its end-element
 *  chunk must really be an end-element chunk of at least 24
 *  bytes, otherwise the recorded positions do not match the
 *  file and the move is refused. */
private fun stChildEndExclusive(bytes: ByteArray, child: ManifestFilterChild): Int {
    if (stU16(bytes, child.endPos) != ST_CHUNK_END_ELEMENT) {
        throw ManifestStructureException("child end chunk is not an end element")
    }
    val endChunkSize = stU32(bytes, child.endPos + 4)
    if (endChunkSize < 24) {
        throw ManifestStructureException("child end chunk too small")
    }
    return child.endPos + endChunkSize
}

/**
 * Move one child of an intent-filter one slot up or down
 * (v0.1.66) and return the new bytes. The input bytes are never
 * modified. The order is the filter's whole children list in
 * file order, kinds mixed — not grouped by kind: a filter with
 * one action and one category can still swap them. The move
 * swaps the two neighbouring children's byte ranges wholesale
 * (start chunk plus end chunk each), so the file size does not
 * change and the string pool is untouched — no pool strings are
 * appended, nothing is re-parsed for moved positions. Steps:
 * parse and locate the filter, check the index and the
 * direction (the top child cannot move up, the bottom child
 * cannot move down), verify both end chunks and that the two
 * ranges sit directly next to each other, swap the ranges,
 * verify the structure, re-parse and check the two positions
 * traded places and nothing else moved. Throws
 * [ManifestStructureException] (or [ManifestParseException] for
 * a file that is not a manifest at all) and returns nothing
 * usable on failure — the caller's file is untouched.
 */
fun moveManifestFilterChild(
    bytes: ByteArray,
    target: ManifestFilterTarget,
    childIndex: Int,
    moveUp: Boolean
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    val filter = stFindFilter(parsed, target)
    val children = filter.children
    if (childIndex < 0 || childIndex >= children.size) {
        throw ManifestStructureException("child not found: #$childIndex")
    }
    val otherIndex = if (moveUp) childIndex - 1 else childIndex + 1
    if (otherIndex < 0 || otherIndex >= children.size) {
        throw ManifestStructureException("child is already at the end")
    }
    val first = children[minOf(childIndex, otherIndex)]
    val second = children[maxOf(childIndex, otherIndex)]
    val firstEnd = stChildEndExclusive(bytes, first)
    val secondEnd = stChildEndExclusive(bytes, second)
    if (firstEnd != second.startPos) {
        throw ManifestStructureException("children are not adjacent")
    }
    // The two ranges trade places; everything before the first
    // and after the second stays exactly where it was.
    val out = ByteArrayOutputStream(bytes.size)
    out.write(bytes, 0, first.startPos)
    out.write(bytes, second.startPos, secondEnd - second.startPos)
    out.write(bytes, first.startPos, firstEnd - first.startPos)
    out.write(bytes, secondEnd, bytes.size - secondEnd)
    val result = stPatchFileSize(out.toByteArray())
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val checkedFilter = stFindFilter(checked, target)
    val before = children.map { it.kind to it.value }
    val expected = before.toMutableList()
    val moved = expected.removeAt(childIndex)
    expected.add(otherIndex, moved)
    val after = checkedFilter.children.map { it.kind to it.value }
    if (after != expected) {
        throw ManifestStructureException("verify failed after move")
    }
    return result
}

/**
 * Move one child of an intent-filter in the manifest working
 * copy [file] and write it back. The file is only written after
 * [moveManifestFilterChild] succeeds; a failure leaves it
 * untouched. The written file is re-opened to confirm it parses.
 */
fun editManifestMoveFilterChild(
    file: File,
    target: ManifestFilterTarget,
    childIndex: Int,
    moveUp: Boolean
) {
    val edited = moveManifestFilterChild(file.readBytes(), target, childIndex, moveUp)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/** The end of one intent-filter's byte range: its end-element
 *  chunk must really be an end-element chunk of at least 24
 *  bytes, otherwise the recorded positions do not match the
 *  file and the move is refused. */
private fun stFilterEndExclusive(bytes: ByteArray, filter: ManifestIntentFilter): Int {
    if (stU16(bytes, filter.endPos) != ST_CHUNK_END_ELEMENT) {
        throw ManifestStructureException("filter end chunk is not an end element")
    }
    val endChunkSize = stU32(bytes, filter.endPos + 4)
    if (endChunkSize < 24) {
        throw ManifestStructureException("filter end chunk too small")
    }
    return filter.endPos + endChunkSize
}

/**
 * Move one intent-filter of a component one slot up or down
 * (v0.1.68) and return the new bytes. The input bytes are never
 * modified. The order is the component's intentFilters list in
 * file order — the order the detail block shows. The move swaps
 * the two neighbouring filters' byte ranges wholesale (start
 * chunk, children and end chunk each), so the file size does
 * not change and the string pool is untouched — no pool strings
 * are appended, nothing is re-parsed for moved positions.
 * Unlike a filter's children, two filters need not sit directly
 * next to each other: another element (a meta-data entry, say)
 * may sit between them, so the bytes between the two ranges are
 * kept exactly where they are and only the two filters trade
 * places. Steps: parse and locate the filter, check the index
 * and the direction (the top filter cannot move up, the bottom
 * filter cannot move down), verify both end chunks, swap the
 * ranges around the middle, verify the structure, re-parse and
 * check the two positions traded places and nothing else moved.
 * Throws [ManifestStructureException] (or [ManifestParseException]
 * for a file that is not a manifest at all) and returns nothing
 * usable on failure — the caller's file is untouched.
 */
fun moveManifestFilter(
    bytes: ByteArray,
    target: ManifestFilterTarget,
    filterIndex: Int,
    moveUp: Boolean
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    // Rejects a bad index and a filter without recorded
    // positions; the caller builds the target with
    // filterIndex == target.filterIndex.
    stFindFilter(parsed, target)
    if (filterIndex != target.filterIndex) {
        throw ManifestStructureException("filter index does not match target")
    }
    val component = parsed.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException(
            "component not found: ${target.componentName}"
        )
    val list = component.intentFilters
    if (filterIndex < 0 || filterIndex >= list.size) {
        throw ManifestStructureException("filter not found: #$filterIndex")
    }
    val otherIndex = if (moveUp) filterIndex - 1 else filterIndex + 1
    if (otherIndex < 0 || otherIndex >= list.size) {
        throw ManifestStructureException("filter is already at the end")
    }
    val other = list[otherIndex]
    if (!other.isEditable) {
        throw ManifestStructureException("filter has no recorded positions")
    }
    val first = list[minOf(filterIndex, otherIndex)]
    val second = list[maxOf(filterIndex, otherIndex)]
    val firstEnd = stFilterEndExclusive(bytes, first)
    val secondEnd = stFilterEndExclusive(bytes, second)
    if (stU16(bytes, first.startPos) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("filter start chunk is not a start element")
    }
    if (stU16(bytes, second.startPos) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("filter start chunk is not a start element")
    }
    // The two ranges trade places; the middle (anything between
    // them, a meta-data entry or nothing at all) stays exactly
    // where it was, and so does everything outside the two.
    val out = ByteArrayOutputStream(bytes.size)
    out.write(bytes, 0, first.startPos)
    out.write(bytes, second.startPos, secondEnd - second.startPos)
    out.write(bytes, firstEnd, second.startPos - firstEnd)
    out.write(bytes, first.startPos, firstEnd - first.startPos)
    out.write(bytes, secondEnd, bytes.size - secondEnd)
    val result = stPatchFileSize(out.toByteArray())
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val checkedComponent = checked.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException(
            "component not found: ${target.componentName}"
        )
    val before = list.map { it.children.map { child -> child.kind to child.value } }
    val expected = before.toMutableList()
    val moved = expected.removeAt(filterIndex)
    expected.add(otherIndex, moved)
    val after = checkedComponent.intentFilters.map {
        it.children.map { child -> child.kind to child.value }
    }
    if (after != expected) {
        throw ManifestStructureException("verify failed after move")
    }
    val countsBefore = stComponentCounts(parsed)
    val countsAfter = stComponentCounts(checked)
    if (countsBefore != countsAfter) {
        throw ManifestStructureException("verify failed after move")
    }
    return result
}

/**
 * Move one intent-filter of a component in the manifest working
 * copy [file] and write it back. The file is only written after
 * [moveManifestFilter] succeeds; a failure leaves it untouched.
 * The written file is re-opened to confirm it parses.
 */
fun editManifestMoveFilter(
    file: File,
    target: ManifestFilterTarget,
    filterIndex: Int,
    moveUp: Boolean
) {
    val edited = moveManifestFilter(file.readBytes(), target, filterIndex, moveUp)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/** The end of one meta-data entry's byte range: its end-element
 *  chunk must really be an end-element chunk of at least 24
 *  bytes, otherwise the recorded positions do not match the
 *  file and the move is refused. */
private fun stMetaEndExclusive(bytes: ByteArray, entry: ManifestMetaData): Int {
    if (stU16(bytes, entry.endPos) != ST_CHUNK_END_ELEMENT) {
        throw ManifestStructureException("meta-data end chunk is not an end element")
    }
    val endChunkSize = stU32(bytes, entry.endPos + 4)
    if (endChunkSize < 24) {
        throw ManifestStructureException("meta-data end chunk too small")
    }
    return entry.endPos + endChunkSize
}

/**
 * Move one meta-data entry one slot up or down (v0.1.67 for the
 * component layer, v0.1.69 for the application and manifest
 * layers) and return the new bytes. The input bytes are never
 * modified. The order is the entry's layer list in file
 * order — the order the detail block (component) or the
 * top-level group (application / manifest) shows. The move swaps the
 * two neighbouring entries' byte ranges wholesale (start chunk
 * plus end chunk each), so the file size does not change and the
 * string pool is untouched — no pool strings are appended,
 * nothing is re-parsed for moved positions. Unlike a filter's
 * children, two meta-data entries need not sit directly next to
 * each other: another element (an intent-filter, a component, a
 * uses-sdk element, say) may sit between them, so the bytes between
 * the two ranges are kept exactly where they are and only the two
 * entries trade places.
 * Steps: parse and locate the entry, check the index and the
 * direction (the top entry cannot move up, the bottom entry
 * cannot move down), verify both end chunks, swap the ranges
 * around the middle, verify the structure, re-parse and check
 * the two positions traded places and nothing else moved.
 * Throws [ManifestStructureException] (or [ManifestParseException]
 * for a file that is not a manifest at all) and returns nothing
 * usable on failure — the caller's file is untouched.
 */
fun moveManifestMetaData(
    bytes: ByteArray,
    target: ManifestMetaDataTarget,
    metaIndex: Int,
    moveUp: Boolean
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    // Rejects a missing entry and one without recorded positions;
    // the caller builds the target with index == metaIndex.
    stFindMetaData(parsed, target)
    val list: List<ManifestMetaData> = when (target.layer) {
        "application" -> parsed.data.applicationMetaData
        "manifest" -> parsed.data.manifestMetaData
        "component" -> parsed.data.groups
            .find { it.type == target.groupType }
            ?.components?.find { it.name == target.componentName }
            ?.metaData
            ?: throw ManifestStructureException(
                "component not found: ${target.componentName}"
            )
        else -> throw ManifestStructureException(
            "unknown meta-data layer: ${target.layer}"
        )
    }
    if (metaIndex < 0 || metaIndex >= list.size) {
        throw ManifestStructureException("meta-data not found: #$metaIndex")
    }
    val otherIndex = if (moveUp) metaIndex - 1 else metaIndex + 1
    if (otherIndex < 0 || otherIndex >= list.size) {
        throw ManifestStructureException("meta-data is already at the end")
    }
    val other = list[otherIndex]
    if (!other.isEditable) {
        throw ManifestStructureException("meta-data has no recorded positions")
    }
    val first = list[minOf(metaIndex, otherIndex)]
    val second = list[maxOf(metaIndex, otherIndex)]
    val firstEnd = stMetaEndExclusive(bytes, first)
    val secondEnd = stMetaEndExclusive(bytes, second)
    if (stU16(bytes, first.startPos) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("meta-data start chunk is not a start element")
    }
    if (stU16(bytes, second.startPos) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("meta-data start chunk is not a start element")
    }
    // The two ranges trade places; the middle (anything between
    // them, an intent-filter or nothing at all) stays exactly
    // where it was, and so does everything outside the two.
    val out = ByteArrayOutputStream(bytes.size)
    out.write(bytes, 0, first.startPos)
    out.write(bytes, second.startPos, secondEnd - second.startPos)
    out.write(bytes, firstEnd, second.startPos - firstEnd)
    out.write(bytes, first.startPos, firstEnd - first.startPos)
    out.write(bytes, secondEnd, bytes.size - secondEnd)
    val result = stPatchFileSize(out.toByteArray())
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val checkedList: List<ManifestMetaData> = when (target.layer) {
        "application" -> checked.data.applicationMetaData
        "manifest" -> checked.data.manifestMetaData
        "component" -> checked.data.groups
            .find { it.type == target.groupType }
            ?.components?.find { it.name == target.componentName }
            ?.metaData
            ?: throw ManifestStructureException(
                "component not found: ${target.componentName}"
            )
        else -> throw ManifestStructureException(
            "unknown meta-data layer: ${target.layer}"
        )
    }
    val before = list.map { it.name to it.value }
    val expected = before.toMutableList()
    val moved = expected.removeAt(metaIndex)
    expected.add(otherIndex, moved)
    val after = checkedList.map { it.name to it.value }
    if (after != expected) {
        throw ManifestStructureException("verify failed after move")
    }
    val countsBefore = stMetaDataCounts(parsed)
    val countsAfter = stMetaDataCounts(checked)
    if (countsBefore != countsAfter) {
        throw ManifestStructureException("verify failed after move")
    }
    return result
}

/**
 * Move one meta-data entry of a component in the manifest working
 * copy [file] and write it back. The file is only written after
 * [moveManifestMetaData] succeeds; a failure leaves it
 * untouched. The written file is re-opened to confirm it parses.
 */
fun editManifestMoveMetaData(
    file: File,
    target: ManifestMetaDataTarget,
    metaIndex: Int,
    moveUp: Boolean
) {
    val edited = moveManifestMetaData(file.readBytes(), target, metaIndex, moveUp)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/** Which component: its group label ("Activity", ...) and name.
 *  Used for adding a whole new intent-filter (v0.1.25) — the
 *  filter has no index yet, so [ManifestFilterTarget] does not
 *  fit. */
data class ManifestComponentTarget(
    val groupType: String,
    val componentName: String
)

/**
 * Add one empty intent-filter to a component and return the new
 * bytes. The input bytes are never modified. Steps: parse and
 * locate the component, append the "intent-filter" element name
 * to the string pool when it is not there yet, re-parse (the pool
 * may have moved every chunk after it), splice a start-element
 * chunk (36 bytes, no attributes) plus an end-element chunk (24
 * bytes) right before the component's own end-element chunk, fix
 * the file-size field, verify the structure, re-parse and check
 * the component gained exactly one filter and that it is empty.
 * The new filter copies the component's own line number and
 * id/class/style fields (aapt2 writes 0 for those three). Throws
 * [ManifestStructureException] (or [ManifestParseException] for a
 * file that is not a manifest at all) and returns nothing usable
 * on failure — the caller's file is untouched.
 */
fun addManifestIntentFilter(
    bytes: ByteArray,
    target: ManifestComponentTarget
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    val component = parsed.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException(
            "component not found: ${target.componentName}"
        )
    if (!component.isEditable) {
        throw ManifestStructureException("component has no recorded positions")
    }
    val beforeCount = component.intentFilters.size

    // The element name may already be in the pool (any other
    // filter in the file put it there); appending reuses it.
    val (withPool, poolIndices) = try {
        appendPoolStrings(bytes, parsed.poolChunkStart, listOf("intent-filter"))
    } catch (e: PoolRebuildException) {
        throw ManifestStructureException(e.message ?: "pool rebuild failed")
    }
    val nameIndex = poolIndices.single()
    val reparsed = ManifestFile.parse(withPool)
    val fresh = reparsed.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException(
            "component not found: ${target.componentName}"
        )
    val compStart = fresh.startPos
    if (stU16(withPool, compStart) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("component start chunk is not a start element")
    }
    val lineNumber = stU32(withPool, compStart + 8)
    val idIndex = stU16(withPool, compStart + 30)
    val classIndex = stU16(withPool, compStart + 32)
    val styleIndex = stU16(withPool, compStart + 34)
    val startChunk = stBuildStartElementChunk(
        nameIndex, lineNumber, idIndex, classIndex, styleIndex, emptyList()
    )
    val endChunk = stBuildEndElementChunk(nameIndex, lineNumber)
    // A new filter goes last inside the component, right before
    // its end-element chunk. The order of children inside a
    // component means nothing to Android.
    val result = stPatchFileSize(
        stSplice(withPool, fresh.endPos, fresh.endPos, startChunk + endChunk)
    )

    // ---- verify the structure, then verify the content. ----
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val checkedComponent = checked.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException("component not found after write")
    if (checkedComponent.intentFilters.size != beforeCount + 1) {
        throw ManifestStructureException("verify failed after write")
    }
    val newFilter = checkedComponent.intentFilters.last()
    if (newFilter.children.isNotEmpty() || !newFilter.isEditable) {
        throw ManifestStructureException("new filter is not empty and editable")
    }
    return result
}

/**
 * Add one empty intent-filter to the manifest working copy [file]
 * and write it back. The file is only written after
 * [addManifestIntentFilter] succeeds; a failure leaves it
 * untouched. The written file is re-opened to confirm it parses.
 */
fun editManifestAddFilter(file: File, target: ManifestComponentTarget) {
    val edited = addManifestIntentFilter(file.readBytes(), target)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/**
 * Delete one whole intent-filter from a component and return the
 * new bytes (v0.1.26). The input bytes are never modified. Steps:
 * parse and locate the filter — [stFindFilter] rejects a missing
 * filter and one without recorded positions — then cut
 * [filter.startPos, filter.endPos + end chunk size]: the end
 * chunk is checked to be an end-element chunk of at least 24
 * bytes, the same check the child delete uses. Pool strings are
 * left alone (unused strings are harmless, aapt2 still reads the
 * file); no pool append happens, so the recorded positions are
 * valid as parsed and no re-parse dance is needed. Fix the
 * file-size field, verify the structure, re-parse and check the
 * component lost exactly one filter and every other component
 * kept its filter count. Throws [ManifestStructureException] (or
 * [ManifestParseException] for a file that is not a manifest at
 * all) and returns nothing usable on failure — the caller's file
 * is untouched.
 */
fun deleteManifestIntentFilter(
    bytes: ByteArray,
    target: ManifestFilterTarget
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    val filter = stFindFilter(parsed, target)
    val component = parsed.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException(
            "component not found: ${target.componentName}"
        )
    val beforeCount = component.intentFilters.size
    // Filter counts of every other component, so the verify step
    // below can prove the cut did not touch them.
    val otherCountsBefore = parsed.data.groups.flatMap { group ->
        group.components
            .filter { it.name != target.componentName }
            .map { "${group.type}:${it.name}" to it.intentFilters.size }
    }.toMap()
    if (stU16(bytes, filter.endPos) != ST_CHUNK_END_ELEMENT) {
        throw ManifestStructureException("filter end chunk is not an end element")
    }
    val endChunkSize = stU32(bytes, filter.endPos + 4)
    if (endChunkSize < 24) {
        throw ManifestStructureException("filter end chunk too small")
    }
    val result = stPatchFileSize(
        stSplice(bytes, filter.startPos, filter.endPos + endChunkSize, byteArrayOf())
    )

    // ---- verify the structure, then verify the content. ----
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val checkedComponent = checked.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException("component not found after write")
    if (checkedComponent.intentFilters.size != beforeCount - 1) {
        throw ManifestStructureException("verify failed after write")
    }
    val otherCountsAfter = checked.data.groups.flatMap { group ->
        group.components
            .filter { it.name != target.componentName }
            .map { "${group.type}:${it.name}" to it.intentFilters.size }
    }.toMap()
    if (otherCountsAfter != otherCountsBefore) {
        throw ManifestStructureException("another component changed after write")
    }
    return result
}

/**
 * Delete one whole intent-filter from the manifest working copy
 * [file] and write it back. The file is only written after
 * [deleteManifestIntentFilter] succeeds; a failure leaves it
 * untouched. The written file is re-opened to confirm it parses.
 */
fun editManifestDeleteFilter(file: File, target: ManifestFilterTarget) {
    val edited = deleteManifestIntentFilter(file.readBytes(), target)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/** How many intent-filters and meta-data entries every component
 *  holds, so the verify step can prove a cut touched only its own
 *  target. */
private fun stComponentCounts(parsed: ManifestFile): Map<String, Pair<Int, Int>> {
    val counts = LinkedHashMap<String, Pair<Int, Int>>()
    for (group in parsed.data.groups) {
        for (component in group.components) {
            counts["component:${group.type}:${component.name}"] =
                component.intentFilters.size to component.metaData.size
        }
    }
    return counts
}

/**
 * Delete one whole component from a manifest and return the new
 * bytes (v0.1.31). The input bytes are never modified. Steps:
 * parse and locate the component — a missing component and one
 * without recorded positions are rejected — then cut
 * [component.startPos, component.endPos + end chunk size]: both
 * chunks are checked (start element 0x0102, end element 0x0103 of
 * at least 24 bytes), the same check the filter delete uses. Every
 * intent-filter and meta-data entry under the component sits
 * inside that span, so they go with it; nothing is deleted one by
 * one. Pool strings are left alone (unused strings are harmless,
 * aapt2 still reads the file); no pool append happens, so the
 * recorded positions are valid as parsed and no re-parse dance is
 * needed. The application element itself is never touched — only
 * the component under it. Fix the file-size field, verify the
 * structure, re-parse and check the component is gone, every
 * other component kept its filter and meta-data counts, and the
 * top-level meta-data counts are unchanged. Throws
 * [ManifestStructureException] (or [ManifestParseException] for a
 * file that is not a manifest at all) and returns nothing usable
 * on failure — the caller's file is untouched.
 */
fun deleteManifestComponent(
    bytes: ByteArray,
    target: ManifestComponentTarget
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    val component = parsed.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException(
            "component not found: ${target.componentName}"
        )
    if (!component.isEditable) {
        throw ManifestStructureException("component has no recorded positions")
    }
    // Counts of everything else, so the verify step below can prove
    // the cut did not touch them.
    val countsBefore = stComponentCounts(parsed)
    val topMetaBefore =
        parsed.data.applicationMetaData.size to parsed.data.manifestMetaData.size
    if (stU16(bytes, component.startPos) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("component start chunk is not a start element")
    }
    if (stU16(bytes, component.endPos) != ST_CHUNK_END_ELEMENT) {
        throw ManifestStructureException("component end chunk is not an end element")
    }
    val endChunkSize = stU32(bytes, component.endPos + 4)
    if (endChunkSize < 24) {
        throw ManifestStructureException("component end chunk too small")
    }
    val result = stPatchFileSize(
        stSplice(bytes, component.startPos, component.endPos + endChunkSize, byteArrayOf())
    )

    // ---- verify the structure, then verify the content. ----
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val targetKey = "component:${target.groupType}:${target.componentName}"
    val countsAfter = stComponentCounts(checked)
    if (countsAfter.containsKey(targetKey)) {
        throw ManifestStructureException("component still present after write")
    }
    for ((key, before) in countsBefore) {
        if (key == targetKey) continue
        val after = countsAfter[key]
            ?: throw ManifestStructureException(
                "component missing after write: $key"
            )
        if (after != before) {
            throw ManifestStructureException("another component changed after write")
        }
    }
    val topMetaAfter =
        checked.data.applicationMetaData.size to checked.data.manifestMetaData.size
    if (topMetaAfter != topMetaBefore) {
        throw ManifestStructureException("top-level meta-data changed after write")
    }
    return result
}

/**
 * Delete one whole component from the manifest working copy [file]
 * and write it back. The file is only written after
 * [deleteManifestComponent] succeeds; a failure leaves it
 * untouched. The written file is re-opened to confirm it parses.
 */
fun editManifestDeleteComponent(file: File, target: ManifestComponentTarget) {
    val edited = deleteManifestComponent(file.readBytes(), target)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/** Which meta-data entry (v0.1.29): the layer it lives on
 *  ("application", "manifest" or "component") and its index
 *  within that layer's list, in manifest order. A component entry
 *  also needs its group label and component name. The index — not
 *  the name — identifies the entry: one layer may hold several
 *  entries with the same name (the self APK has three
 *  "androidx.startup" values), and deleting by name could cut the
 *  wrong one. */
data class ManifestMetaDataTarget(
    val layer: String,
    val groupType: String? = null,
    val componentName: String? = null,
    val index: Int
)

/** The meta-data list a target points into, by (layer,
 *  component, index) — the same lookup [stFindMetaData] uses,
 *  split out so the rename can also check the entry's siblings. */
private fun stMetaDataList(
    parsed: ManifestFile,
    target: ManifestMetaDataTarget
): List<ManifestMetaData> {
    return when (target.layer) {
        "application" -> parsed.data.applicationMetaData
        "manifest" -> parsed.data.manifestMetaData
        "component" -> {
            val groupType = target.groupType
                ?: throw ManifestStructureException(
                    "component layer needs a group type"
                )
            val componentName = target.componentName
                ?: throw ManifestStructureException(
                    "component layer needs a component name"
                )
            parsed.data.groups
                .find { it.type == groupType }
                ?.components?.find { it.name == componentName }
                ?.metaData
                ?: throw ManifestStructureException(
                    "component not found: $componentName"
                )
        }
        else -> throw ManifestStructureException(
            "unknown meta-data layer: ${target.layer}"
        )
    }
}

private fun stFindMetaData(
    parsed: ManifestFile,
    target: ManifestMetaDataTarget
): ManifestMetaData {
    val list: List<ManifestMetaData> = stMetaDataList(parsed, target)
    if (target.index < 0 || target.index >= list.size) {
        throw ManifestStructureException("meta-data not found")
    }
    val entry = list[target.index]
    if (!entry.isEditable) {
        throw ManifestStructureException("meta-data has no recorded positions")
    }
    return entry
}

/** How many meta-data entries every layer and every component
 *  holds, so the verify step can prove a cut touched only its own
 *  target. */
private fun stMetaDataCounts(parsed: ManifestFile): Map<String, Int> {
    val counts = LinkedHashMap<String, Int>()
    counts["application"] = parsed.data.applicationMetaData.size
    counts["manifest"] = parsed.data.manifestMetaData.size
    for (group in parsed.data.groups) {
        for (component in group.components) {
            counts["component:${group.type}:${component.name}"] =
                component.metaData.size
        }
    }
    return counts
}

/**
 * Delete one meta-data entry from a manifest and return the new
 * bytes (v0.1.29). The input bytes are never modified. Steps:
 * parse and locate the entry — [stFindMetaData] rejects a missing
 * entry and one without recorded positions — then cut
 * [entry.startPos, entry.endPos + end chunk size]: both chunks
 * are checked (start element 0x0102, end element 0x0103 of at
 * least 24 bytes), the same check the filter delete uses. Pool
 * strings are left alone (unused strings are harmless, aapt2
 * still reads the file); no pool append happens, so the recorded
 * positions are valid as parsed and no re-parse dance is needed.
 * The value's type does not matter — a resource reference
 * (@0x...) deletes just like a string, because the whole element
 * is cut, not the value rewritten. Fix the file-size field,
 * verify the structure, re-parse and check only the target layer
 * lost one entry and every other layer and component kept its
 * count. Throws [ManifestStructureException] (or
 * [ManifestParseException] for a file that is not a manifest at
 * all) and returns nothing usable on failure — the caller's file
 * is untouched.
 */
fun deleteManifestMetaData(
    bytes: ByteArray,
    target: ManifestMetaDataTarget
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    val entry = stFindMetaData(parsed, target)
    val countsBefore = stMetaDataCounts(parsed)
    if (stU16(bytes, entry.startPos) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("meta-data start chunk is not a start element")
    }
    if (stU16(bytes, entry.endPos) != ST_CHUNK_END_ELEMENT) {
        throw ManifestStructureException("meta-data end chunk is not an end element")
    }
    val endChunkSize = stU32(bytes, entry.endPos + 4)
    if (endChunkSize < 24) {
        throw ManifestStructureException("meta-data end chunk too small")
    }
    val result = stPatchFileSize(
        stSplice(bytes, entry.startPos, entry.endPos + endChunkSize, byteArrayOf())
    )

    // ---- verify the structure, then verify the content. ----
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val countsAfter = stMetaDataCounts(checked)
    val targetKey = when (target.layer) {
        "application", "manifest" -> target.layer
        else -> "component:${target.groupType}:${target.componentName}"
    }
    for ((key, before) in countsBefore) {
        val after = countsAfter[key]
            ?: throw ManifestStructureException(
                "meta-data list missing after write: $key"
            )
        val expected = if (key == targetKey) before - 1 else before
        if (after != expected) {
            throw ManifestStructureException("verify failed after write")
        }
    }
    return result
}

/**
 * Delete one meta-data entry from the manifest working copy [file]
 * and write it back. The file is only written after
 * [deleteManifestMetaData] succeeds; a failure leaves it
 * untouched. The written file is re-opened to confirm it parses.
 */
fun editManifestDeleteMetaData(file: File, target: ManifestMetaDataTarget) {
    val edited = deleteManifestMetaData(file.readBytes(), target)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/**
 * Rename one meta-data entry — change its android:name, not its
 * value — and return the new bytes (v0.1.77). The input bytes are
 * never modified. This is the write path the batch name edit is
 * built on (the single-edit UI for a meta-data name does not
 * exist yet; the batch page is the entry point). Same write as
 * the filter-child rename in v0.1.24: only the name attribute's
 * data field changes (4 bytes, a new pool index); the pool
 * string itself is shared and stays untouched, so other entries
 * pointing at the old name keep it. Steps: parse and locate the
 * entry — [stFindMetaData] rejects a missing entry and one
 * without recorded positions — then check the name is a pool
 * string with a recorded data field, check no sibling in the
 * same parent list already has the new name (the same rule the
 * single filter rename enforces; [allowExistingName] skips that
 * check — the batch caller passes true only when its own
 * validation already approved the new name for a same-slot pair,
 * two entries that share one name slot and take the same new
 * name together, so the first write would otherwise trip the
 * second one's check), append the new name to the
 * pool when it is not there yet, re-parse (the pool may have
 * moved every chunk after it, so the positions recorded before
 * the append are stale), write the new pool index at the fresh
 * data field, verify the structure, re-parse and check the
 * entry's name is the new one and nothing else in its list
 * changed. Throws [ManifestStructureException] (or
 * [ManifestParseException] for a file that is not a manifest at
 * all) and returns nothing usable on failure — the caller's file
 * is untouched.
 */
fun renameManifestMetaDataName(
    bytes: ByteArray,
    target: ManifestMetaDataTarget,
    newName: String,
    allowExistingName: Boolean = false
): ByteArray {
    if (newName.isBlank()) {
        throw ManifestStructureException("name must not be empty")
    }
    val parsed = ManifestFile.parse(bytes)
    val entry = stFindMetaData(parsed, target)
    if (entry.namePoolIndex == null || entry.nameDataPos == null) {
        throw ManifestStructureException("this entry has no editable name")
    }
    val siblings = stMetaDataList(parsed, target)
    if (!allowExistingName && siblings.filterIndexed { index, _ -> index != target.index }
            .any { it.name == newName }
    ) {
        throw ManifestStructureException("name already exists: $newName")
    }
    val (withPool, poolIndices) = try {
        appendPoolStrings(bytes, parsed.poolChunkStart, listOf(newName))
    } catch (e: PoolRebuildException) {
        throw ManifestStructureException(e.message ?: "pool rebuild failed")
    }
    val newIndex = poolIndices.first()
    val reparsed = ManifestFile.parse(withPool)
    val fresh = stFindMetaData(reparsed, target)
    val dataPos = fresh.nameDataPos
        ?: throw ManifestStructureException("this entry has no editable name")
    val namesBefore = stMetaDataList(reparsed, target).map { it.name }
    val out = withPool.copyOf()
    stSetU32(out, dataPos.toInt(), newIndex)
    val result = stPatchFileSize(out)
    // ---- verify the structure, then verify the content. ----
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val checkedList = stMetaDataList(checked, target)
    val checkedEntry = stFindMetaData(checked, target)
    if (checkedEntry.name != newName) {
        throw ManifestStructureException("verify failed after write")
    }
    for ((index, before) in namesBefore.withIndex()) {
        val expected = if (index == target.index) newName else before
        if (checkedList.getOrNull(index)?.name != expected) {
            throw ManifestStructureException("verify failed after write")
        }
    }
    return result
}

/**
 * Rename one meta-data entry in the manifest working copy [file]
 * and write it back. The file is only written after
 * [renameManifestMetaDataName] succeeds; a failure leaves it
 * untouched. The written file is re-opened to confirm it parses.
 */
fun editManifestMetaDataName(
    file: File, target: ManifestMetaDataTarget, newName: String,
    allowExistingName: Boolean = false
) {
    val edited = renameManifestMetaDataName(
        file.readBytes(), target, newName, allowExistingName
    )
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/** Which parent a new meta-data entry goes into (v0.1.30): the
 *  layer it lives on ("application", "manifest" or "component").
 *  A component entry also needs its group label and component
 *  name. The new entry has no index yet, so [ManifestMetaDataTarget]
 *  does not fit. */
data class ManifestMetaDataParentTarget(
    val layer: String,
    val groupType: String? = null,
    val componentName: String? = null
)

/** The parent element's start-element and end-element chunk
 *  offsets: the new entry is spliced in right before the end
 *  chunk, and the start chunk lends its line number and
 *  id/class/style fields. */
private fun stFindMetaDataParent(
    parsed: ManifestFile,
    parent: ManifestMetaDataParentTarget
): Pair<Int, Int> {
    val positions: Pair<Int, Int> = when (parent.layer) {
        "application" -> parsed.data.applicationStartPos to parsed.data.applicationEndPos
        "manifest" -> parsed.data.manifestStartPos to parsed.data.manifestEndPos
        "component" -> {
            val groupType = parent.groupType
                ?: throw ManifestStructureException(
                    "component layer needs a group type"
                )
            val componentName = parent.componentName
                ?: throw ManifestStructureException(
                    "component layer needs a component name"
                )
            val component = parsed.data.groups
                .find { it.type == groupType }
                ?.components?.find { it.name == componentName }
                ?: throw ManifestStructureException(
                    "component not found: $componentName"
                )
            component.startPos to component.endPos
        }
        else -> throw ManifestStructureException(
            "unknown meta-data layer: ${parent.layer}"
        )
    }
    if (positions.first < 0 || positions.second < 0) {
        throw ManifestStructureException("parent has no recorded positions")
    }
    return positions
}

/**
 * Add one meta-data entry to a manifest and return the new bytes
 * (v0.1.30). The input bytes are never modified. Steps: parse and
 * locate the parent element, validate the name and the value,
 * append the pool strings the new element needs ("meta-data", the
 * android namespace, the attribute names "name" and "value", the
 * entry name, and the value itself when it is a string), re-parse
 * (the pool may have moved every chunk after it), splice a
 * start-element chunk (76 bytes, two attributes) plus an
 * end-element chunk (24 bytes) right before the parent's own
 * end-element chunk, fix the file-size field, verify the
 * structure, re-parse and check only the target layer gained one
 * entry and that the new last entry has the new name and value.
 * The value is written the way aapt2 writes it (checked byte by
 * byte against topmeta.apk): a string value's rawValue is its
 * pool index (type 0x03, data the pool index); an integer's
 * rawValue is -1 (type 0x10, data the number); a boolean's
 * rawValue is -1 (type 0x12, data 1 or 0 — the parser reads any
 * non-zero value as "true", the same as the debuggable switch in
 * v0.1.9). A duplicate name is allowed: Android reads the first
 * entry with a name, and deletes are located by index, so the
 * verify step checks the new last entry, never a lookup by name.
 * Throws [ManifestStructureException] (or [ManifestParseException]
 * for a file that is not a manifest at all) and returns nothing
 * usable on failure — the caller's file is untouched.
 */
fun addManifestMetaData(
    bytes: ByteArray,
    parent: ManifestMetaDataParentTarget,
    name: String,
    kind: String,
    value: String
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    // Rejects an unknown parent and one without recorded
    // positions before anything is appended to the pool.
    stFindMetaDataParent(parsed, parent)
    val countsBefore = stMetaDataCounts(parsed)

    // ---- validate the name and the value ----
    if (name.isBlank()) {
        throw ManifestStructureException("meta-data name must not be empty")
    }
    val intValue: Int? = when (kind) {
        "string" -> {
            if (value.isEmpty()) {
                throw ManifestStructureException("meta-data value must not be empty")
            }
            null
        }
        "int" -> value.toIntOrNull()
            ?: throw ManifestStructureException("not a number: $value")
        "bool" -> {
            if (value != "true" && value != "false") {
                throw ManifestStructureException("not true or false: $value")
            }
            null
        }
        else -> throw ManifestStructureException("unknown meta-data kind: $kind")
    }
    // The value as the parser will read it back: an integer typed
    // as "042" comes back "42", so the verify step compares the
    // canonical form, not the typed text.
    val expectedValue = when (kind) {
        "int" -> intValue.toString()
        else -> value
    }

    // ---- append any pool strings the new element needs, then
    // re-parse: the pool may have moved every chunk after it, so
    // the positions recorded before the append are stale. ----
    val neededStrings = ArrayList<String>()
    neededStrings.addAll(listOf("meta-data", ST_NS_ANDROID, "name", "value", name))
    if (kind == "string") neededStrings.add(value)
    val poolStart = parsed.poolChunkStart
    val (withPool, poolIndices) = try {
        appendPoolStrings(bytes, poolStart, neededStrings)
    } catch (e: PoolRebuildException) {
        throw ManifestStructureException(e.message ?: "pool rebuild failed")
    }
    val poolIndexOf = neededStrings.zip(poolIndices).toMap()
    val reparsed = ManifestFile.parse(withPool)
    val freshPositions = stFindMetaDataParent(reparsed, parent)
    val parentStart = freshPositions.first
    if (stU16(withPool, parentStart) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("parent start chunk is not a start element")
    }
    val lineNumber = stU32(withPool, parentStart + 8)
    val idIndex = stU16(withPool, parentStart + 30)
    val classIndex = stU16(withPool, parentStart + 32)
    val styleIndex = stU16(withPool, parentStart + 34)
    val nsIndex = poolIndexOf[ST_NS_ANDROID]
        ?: throw ManifestStructureException("android namespace missing from pool")
    val elementNameIndex = poolIndexOf["meta-data"]
        ?: throw ManifestStructureException("element name missing from pool")
    val nameAttrIndex = poolIndexOf["name"]
        ?: throw ManifestStructureException("attribute name missing from pool")
    val valueAttrIndex = poolIndexOf["value"]
        ?: throw ManifestStructureException("attribute value missing from pool")
    val entryNameIndex = poolIndexOf[name]
        ?: throw ManifestStructureException("entry name missing from pool")
    val valueAttr = when (kind) {
        "string" -> {
            val valueIndex = poolIndexOf[value]
                ?: throw ManifestStructureException("value missing from pool")
            StAttr(nsIndex, valueAttrIndex, valueIndex, ST_TYPE_STRING, valueIndex)
        }
        "int" -> StAttr(nsIndex, valueAttrIndex, -1, ST_TYPE_INT_DEC, intValue!!)
        else -> StAttr(
            nsIndex, valueAttrIndex, -1, ST_TYPE_INT_BOOLEAN,
            if (value == "true") 1 else 0
        )
    }
    val startChunk = stBuildStartElementChunk(
        elementNameIndex, lineNumber, idIndex, classIndex, styleIndex,
        listOf(
            StAttr(nsIndex, nameAttrIndex, entryNameIndex, ST_TYPE_STRING, entryNameIndex),
            valueAttr
        )
    )
    val endChunk = stBuildEndElementChunk(elementNameIndex, lineNumber)
    // A new entry goes last inside the parent, right before its
    // end-element chunk. The order of children inside a parent
    // means nothing to Android.
    val result = stPatchFileSize(
        stSplice(withPool, freshPositions.second, freshPositions.second, startChunk + endChunk)
    )

    // ---- verify the structure, then verify the content. ----
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val countsAfter = stMetaDataCounts(checked)
    val targetKey = when (parent.layer) {
        "application", "manifest" -> parent.layer
        else -> "component:${parent.groupType}:${parent.componentName}"
    }
    for ((key, before) in countsBefore) {
        val after = countsAfter[key]
            ?: throw ManifestStructureException(
                "meta-data list missing after write: $key"
            )
        val expected = if (key == targetKey) before + 1 else before
        if (after != expected) {
            throw ManifestStructureException("verify failed after write")
        }
    }
    val targetList: List<ManifestMetaData> = when (parent.layer) {
        "application" -> checked.data.applicationMetaData
        "manifest" -> checked.data.manifestMetaData
        else -> checked.data.groups
            .find { it.type == parent.groupType }
            ?.components?.find { it.name == parent.componentName }
            ?.metaData
            ?: throw ManifestStructureException("component not found after write")
    }
    val newEntry = targetList.lastOrNull()
        ?: throw ManifestStructureException("verify failed after write")
    if (newEntry.name != name || newEntry.value != expectedValue) {
        throw ManifestStructureException("verify failed after write")
    }
    return result
}

/**
 * Add one meta-data entry to the manifest working copy [file] and
 * write it back. The file is only written after
 * [addManifestMetaData] succeeds; a failure leaves it untouched.
 * The written file is re-opened to confirm it parses.
 */
fun editManifestAddMetaData(
    file: File,
    parent: ManifestMetaDataParentTarget,
    name: String,
    kind: String,
    value: String
) {
    val edited = addManifestMetaData(file.readBytes(), parent, name, kind, value)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/** The four component kinds a new component can be (v0.1.32):
 *  element names as they appear in the binary manifest, in the
 *  parser's fixed group order. activity-alias is not offered:
 *  it is a reference to another activity, not a component of its
 *  own. */
val manifestComponentElementNames = listOf(
    "activity", "service", "receiver", "provider"
)

/**
 * Add one whole component to the application element and return
 * the new bytes (v0.1.32). The input bytes are never modified.
 * Steps: parse and check the application element's end chunk was
 * seen, validate the kind and the name (a duplicate name is
 * rejected — deletes and edits locate a component by name, so a
 * second component with the same name would be edited or deleted
 * by mistake), append the pool strings the new element needs
 * (the element name, the android namespace, the attribute names
 * "name" and "exported", the component name), re-parse (the pool
 * may have moved every chunk after it), splice a start-element
 * chunk (76 bytes, two attributes) plus an end-element chunk (24
 * bytes) right before the application element's own end-element
 * chunk, fix the file-size field, verify the structure, re-parse
 * and check only the new kind's group gained one component and
 * that the new last component has the new name, no intent-filter,
 * no meta-data, and recorded positions. The attributes are
 * written the way aapt2 writes them (checked byte by byte
 * against the self APK): the name attribute's rawValue is the
 * component name's pool index (type 0x03, data the pool index);
 * the exported attribute's rawValue is -1 (type 0x12, data
 * 0xFFFFFFFF for true, 0 for false). The new component is the
 * application's last child; a kind with no group yet grows a new
 * group in the parser's fixed order. Throws
 * [ManifestStructureException] (or [ManifestParseException] for a
 * file that is not a manifest at all) and returns nothing usable
 * on failure — the caller's file is untouched.
 */
fun addManifestComponent(
    bytes: ByteArray,
    elementName: String,
    name: String,
    exported: Boolean
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    if (elementName !in manifestComponentElementNames) {
        throw ManifestStructureException("unknown component kind: $elementName")
    }
    if (name.isBlank()) {
        throw ManifestStructureException("component name must not be empty")
    }
    if (parsed.data.applicationEndPos < 0) {
        throw ManifestStructureException("application element has no recorded positions")
    }
    if (parsed.data.groups.flatMap { it.components }.any { it.name == name }) {
        throw ManifestStructureException("component already exists: $name")
    }
    val groupLabel = when (elementName) {
        "activity" -> "Activity"
        "service" -> "Service"
        "receiver" -> "Receiver"
        else -> "Provider"
    }
    val countsBefore = parsed.data.groups.associate { it.type to it.components.size }

    // ---- append any pool strings the new element needs, then
    // re-parse: the pool may have moved every chunk after it, so
    // the positions recorded before the append are stale. ----
    val neededStrings = listOf(
        elementName, ST_NS_ANDROID, "name", "exported", name
    )
    val poolStart = parsed.poolChunkStart
    val (withPool, poolIndices) = try {
        appendPoolStrings(bytes, poolStart, neededStrings)
    } catch (e: PoolRebuildException) {
        throw ManifestStructureException(e.message ?: "pool rebuild failed")
    }
    val poolIndexOf = neededStrings.zip(poolIndices).toMap()
    val reparsed = ManifestFile.parse(withPool)
    val appStart = reparsed.data.applicationStartPos
    val appEnd = reparsed.data.applicationEndPos
    if (appStart < 0 || appEnd < 0) {
        throw ManifestStructureException("application element has no recorded positions")
    }
    if (stU16(withPool, appStart) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("application start chunk is not a start element")
    }
    val lineNumber = stU32(withPool, appStart + 8)
    val idIndex = stU16(withPool, appStart + 30)
    val classIndex = stU16(withPool, appStart + 32)
    val styleIndex = stU16(withPool, appStart + 34)
    val nsIndex = poolIndexOf[ST_NS_ANDROID]
        ?: throw ManifestStructureException("android namespace missing from pool")
    val elementNameIndex = poolIndexOf[elementName]
        ?: throw ManifestStructureException("element name missing from pool")
    val nameAttrIndex = poolIndexOf["name"]
        ?: throw ManifestStructureException("attribute name missing from pool")
    val exportedAttrIndex = poolIndexOf["exported"]
        ?: throw ManifestStructureException("attribute exported missing from pool")
    val componentNameIndex = poolIndexOf[name]
        ?: throw ManifestStructureException("component name missing from pool")
    val startChunk = stBuildStartElementChunk(
        elementNameIndex, lineNumber, idIndex, classIndex, styleIndex,
        listOf(
            StAttr(nsIndex, nameAttrIndex, componentNameIndex, ST_TYPE_STRING, componentNameIndex),
            StAttr(
                nsIndex, exportedAttrIndex, -1, ST_TYPE_INT_BOOLEAN,
                if (exported) 0xFFFFFFFF.toInt() else 0
            )
        )
    )
    val endChunk = stBuildEndElementChunk(elementNameIndex, lineNumber)
    // A new component goes last inside the application element,
    // right before its end-element chunk. The order of children
    // inside a parent means nothing to Android.
    val result = stPatchFileSize(
        stSplice(withPool, appEnd, appEnd, startChunk + endChunk)
    )

    // ---- verify the structure, then verify the content. ----
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val countsAfter = checked.data.groups.associate { it.type to it.components.size }
    for ((label, before) in countsBefore) {
        val after = countsAfter[label]
            ?: throw ManifestStructureException(
                "component group missing after write: $label"
            )
        val expected = if (label == groupLabel) before + 1 else before
        if (after != expected) {
            throw ManifestStructureException("verify failed after write")
        }
    }
    val newGroup = checked.data.groups.find { it.type == groupLabel }
        ?: throw ManifestStructureException("component group missing after write")
    if (newGroup.components.size != (countsBefore[groupLabel] ?: 0) + 1) {
        throw ManifestStructureException("verify failed after write")
    }
    val newComponent = newGroup.components.last()
    if (newComponent.name != name || !newComponent.isEditable ||
        newComponent.intentFilters.isNotEmpty() || newComponent.metaData.isNotEmpty()
    ) {
        throw ManifestStructureException("verify failed after write")
    }
    val topMetaAfter =
        checked.data.applicationMetaData.size to checked.data.manifestMetaData.size
    val topMetaBefore =
        parsed.data.applicationMetaData.size to parsed.data.manifestMetaData.size
    if (topMetaAfter != topMetaBefore) {
        throw ManifestStructureException("top-level meta-data changed after write")
    }
    return result
}

/**
 * Add one whole component to the manifest working copy [file]
 * and write it back. The file is only written after
 * [addManifestComponent] succeeds; a failure leaves it
 * untouched. The written file is re-opened to confirm it parses.
 */
fun editManifestAddComponent(
    file: File,
    elementName: String,
    name: String,
    exported: Boolean
) {
    val edited = addManifestComponent(file.readBytes(), elementName, name, exported)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

/**
 * Add an android:exported attribute to a component that does not
 * declare one, and return the new bytes (v0.1.34). The input
 * bytes are never modified. Steps: parse and locate the
 * component, append the "exported" attribute name (and the
 * android namespace URI when it is not in the pool yet),
 * re-parse (the pool may have moved every chunk after it),
 * rebuild the component's own start-element chunk from its
 * recorded attributes plus the new exported attribute, splice
 * the new chunk in place of the old one, fix the file-size
 * field, verify the structure, re-parse and check the component
 * now carries the new value while every other component,
 * filter and meta-data entry is untouched.
 *
 * The old attributes are copied verbatim (namespace, name,
 * raw value, type, data) — the name attribute's raw value is
 * the component name's pool index, and rewriting it would
 * corrupt the entry, so the old chunk is read, not rebuilt
 * from the parsed values. A component that already declares
 * exported in any type is rejected: flipping an existing value
 * is the exported switch's job (v0.1.33), not this one, and a
 * second exported attribute would leave two of them. Throws
 * [ManifestStructureException] (or [ManifestParseException] for
 * a file that is not a manifest at all) and returns nothing
 * usable on failure — the caller's file is untouched.
 */
fun addManifestComponentExported(
    bytes: ByteArray,
    target: ManifestComponentTarget,
    exported: Boolean
): ByteArray {
    val parsed = ManifestFile.parse(bytes)
    val component = parsed.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException(
            "component not found: ${target.componentName}"
        )
    if (component.exported != null) {
        throw ManifestStructureException(
            "component already has exported: ${target.componentName}"
        )
    }
    if (!component.isEditable) {
        throw ManifestStructureException("component has no recorded positions")
    }
    val groupSizesBefore = parsed.data.groups.associate { it.type to it.components.size }
    val exportedBefore = parsed.data.groups
        .flatMap { it.components }
        .associate { it.name to it.exported }
    val childrenBefore = parsed.data.groups
        .flatMap { it.components }
        .associate { it.name to (it.intentFilters.size to it.metaData.size) }
    val topMetaBefore =
        parsed.data.applicationMetaData.size to parsed.data.manifestMetaData.size

    // ---- append any pool strings the new attribute needs, then
    // re-parse: the pool may have moved every chunk after it, so
    // the positions recorded before the append are stale. ----
    val neededStrings = listOf("exported", ST_NS_ANDROID)
    val poolStart = parsed.poolChunkStart
    val (withPool, poolIndices) = try {
        appendPoolStrings(bytes, poolStart, neededStrings)
    } catch (e: PoolRebuildException) {
        throw ManifestStructureException(e.message ?: "pool rebuild failed")
    }
    val exportedAttrIndex = poolIndices[0]
    val nsIndex = poolIndices[1]
    val reparsed = ManifestFile.parse(withPool)
    val fresh = reparsed.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException(
            "component not found: ${target.componentName}"
        )
    if (fresh.exported != null) {
        throw ManifestStructureException(
            "component already has exported: ${target.componentName}"
        )
    }
    val compStart = fresh.startPos
    if (compStart < 0 || stU16(withPool, compStart) != ST_CHUNK_START_ELEMENT) {
        throw ManifestStructureException("component start chunk is not a start element")
    }
    val oldChunkSize = stU32(withPool, compStart + 4)
    if (oldChunkSize < 36 || compStart + oldChunkSize > withPool.size) {
        throw ManifestStructureException("component start chunk out of bounds")
    }
    val lineNumber = stU32(withPool, compStart + 8)
    val elementNameIndex = stU32(withPool, compStart + 20)
    val attrStart = stU16(withPool, compStart + 24)
    val attrSize = stU16(withPool, compStart + 26)
    val attrCount = stU16(withPool, compStart + 28)
    if (attrSize != 20 || attrCount < 0 || attrCount > 10_000) {
        throw ManifestStructureException("bad attribute table in component start chunk")
    }
    if (oldChunkSize != 36 + attrCount * 20) {
        throw ManifestStructureException("component start chunk has unexpected size")
    }
    val idIndex = stU16(withPool, compStart + 30)
    val classIndex = stU16(withPool, compStart + 32)
    val styleIndex = stU16(withPool, compStart + 34)
    val attrsPos = compStart + 16 + attrStart
    val oldAttrs = ArrayList<StAttr>(attrCount)
    for (i in 0 until attrCount) {
        val ap = attrsPos + i * attrSize
        val attrNs = stU32(withPool, ap)
        val attrName = stU32(withPool, ap + 4)
        // A non-boolean exported (a resource reference, say)
        // leaves the parser's exported null, but the attribute
        // is still there — adding a second one would leave two.
        if (attrName == exportedAttrIndex && attrNs == nsIndex) {
            throw ManifestStructureException(
                "component already has exported: ${target.componentName}"
            )
        }
        oldAttrs.add(
            StAttr(
                attrNs, attrName, stU32(withPool, ap + 8),
                withPool[ap + 15].toInt() and 0xFF, stU32(withPool, ap + 16)
            )
        )
    }
    val newAttrs = oldAttrs + StAttr(
        nsIndex, exportedAttrIndex, -1, ST_TYPE_INT_BOOLEAN,
        if (exported) 0xFFFFFFFF.toInt() else 0
    )
    val newChunk = stBuildStartElementChunk(
        elementNameIndex, lineNumber, idIndex, classIndex, styleIndex, newAttrs
    )
    // Swap the component's start chunk for the rebuilt one; the
    // chunk grows by one attribute (20 bytes) and everything
    // after it shifts by that much.
    val result = stPatchFileSize(
        stSplice(withPool, compStart, compStart + oldChunkSize, newChunk)
    )

    // ---- verify the structure, then verify the content. ----
    verifyManifestStructure(result)
    val checked = ManifestFile.parse(result)
    val checkedComponent = checked.data.groups
        .find { it.type == target.groupType }
        ?.components?.find { it.name == target.componentName }
        ?: throw ManifestStructureException("component not found after write")
    if (checkedComponent.exported != exported ||
        checkedComponent.exportedDataPos == null ||
        !checkedComponent.isExportedEditable
    ) {
        throw ManifestStructureException("verify failed after write")
    }
    val groupSizesAfter = checked.data.groups.associate { it.type to it.components.size }
    if (groupSizesAfter != groupSizesBefore) {
        throw ManifestStructureException("component groups changed after write")
    }
    for (other in checked.data.groups.flatMap { it.components }) {
        val before = exportedBefore[other.name]
        if (other.name != target.componentName && other.exported != before) {
            throw ManifestStructureException("another component changed after write")
        }
        val children = childrenBefore[other.name]
        if (children != null &&
            (other.intentFilters.size to other.metaData.size) != children
        ) {
            throw ManifestStructureException("component children changed after write")
        }
    }
    val topMetaAfter =
        checked.data.applicationMetaData.size to checked.data.manifestMetaData.size
    if (topMetaAfter != topMetaBefore) {
        throw ManifestStructureException("top-level meta-data changed after write")
    }
    return result
}

/**
 * Add an android:exported attribute to a component in the
 * manifest working copy [file] and write it back. The file is
 * only written after [addManifestComponentExported] succeeds; a
 * failure leaves it untouched. The written file is re-opened to
 * confirm it parses.
 */
fun editManifestAddComponentExported(
    file: File,
    target: ManifestComponentTarget,
    exported: Boolean
) {
    val edited = addManifestComponentExported(file.readBytes(), target, exported)
    file.writeBytes(edited)
    ManifestFile.open(file)
}

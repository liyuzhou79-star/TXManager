package com.tuxunmanager.android

import java.io.File

class ManifestParseException(message: String) : Exception(message)

data class ManifestComponent(
    val name: String,
    val isLauncher: Boolean,
    /** Pool index of the android:name string attribute, or null
     *  when the name is not a pool string (e.g. a resource
     *  reference). Only rows with a pool index can be edited in
     *  place (v0.1.10). */
    val poolIndex: Int? = null,
    /** The component's intent-filters, in manifest order (v0.1.22).
     *  Empty when the component has none. */
    val intentFilters: List<ManifestIntentFilter> = emptyList(),
    /** The component's meta-data entries, in manifest order
     *  (v0.1.22). Empty when the component has none. */
    val metaData: List<ManifestMetaData> = emptyList(),
    /** File offsets of the component's own start-element and
     *  end-element chunks (v0.1.25): a new intent-filter is spliced
     *  in right before [endPos]. -1 when the chunk was not seen
     *  (truncated file). */
    val startPos: Int = -1,
    val endPos: Int = -1,
    /** The android:exported attribute when it is present as a
     *  boolean (0x12): aapt2 writes true as 0xFFFFFFFF and false
     *  as 0, and any non-zero counts as true. Null when the
     *  component does not declare exported, or declares it in
     *  another type (v0.1.33). */
    val exported: Boolean? = null,
    /** Absolute file offset of the exported attribute's 4-byte
     *  data field, only when [exported] is not null. The switch
     *  in the detail block writes here in place (v0.1.9's
     *  editManifestTypedInt). */
    val exportedDataPos: Long? = null
) {
    /** True when both chunks were seen, so the structure editor
     *  can add a filter inside this component. */
    val isEditable: Boolean get() = startPos >= 0 && endPos >= 0
    /** True when the exported switch can be shown and flipped:
     *  the attribute exists as a boolean with a recorded file
     *  position (v0.1.33). */
    val isExportedEditable: Boolean get() = exported != null && exportedDataPos != null
}

/** One attribute of a data element (v0.1.24): its name, its
 *  display value, the typed-value data type and raw data (kept
 *  verbatim for types the editor cannot rewrite, e.g. a float),
 *  and the pool index of the attribute name string. aapt2 writes
 *  all seven data attributes as strings (0x03), port included, so
 *  in practice [dataType] is always 0x03 and [data] is the value's
 *  pool index. */
data class ManifestDataAttr(
    val name: String,
    val value: String,
    val dataType: Int,
    val data: Int,
    val namePoolIndex: Int
)

/** One child element of an intent-filter (v0.1.24): an action, a
 *  category or a data element. [startPos] / [endPos] are the file
 *  offsets of its start-element and end-element chunks — what the
 *  structure editor splices. Action/category children also carry
 *  the pool index and the file offset of the android:name value's
 *  data field, so renaming one is a 4-byte write of a new pool
 *  index (the pool string itself is shared and must not be
 *  rewritten in place). Data children carry their attributes. */
data class ManifestFilterChild(
    val kind: String,
    val value: String,
    val startPos: Int,
    val endPos: Int,
    val namePoolIndex: Int? = null,
    val nameDataPos: Long? = null,
    val dataAttrs: List<ManifestDataAttr> = emptyList()
)

/** One intent-filter of a component (v0.1.22): its children in
 *  manifest order. A data element is rendered as one line holding
 *  the attributes it actually has, e.g.
 *  "scheme=https, host=example.com, mimeType=text/plain";
 *  attributes the element does not have are not written.
 *  [startPos] / [endPos] are the file offsets of the filter's own
 *  start-element and end-element chunks: a new child is inserted
 *  right before [endPos]. [actions] / [categories] / [data] are
 *  the display lists, computed from [children] so existing call
 *  sites keep working. */
data class ManifestIntentFilter(
    val children: List<ManifestFilterChild>,
    val startPos: Int = -1,
    val endPos: Int = -1
) {
    val actions: List<String>
        get() = children.filter { it.kind == "action" }.map { it.value }.distinct()
    val categories: List<String>
        get() = children.filter { it.kind == "category" }.map { it.value }.distinct()
    val data: List<String>
        get() = children.filter { it.kind == "data" }.map { it.value }

    /** True when the filter's chunks were both seen, so the
     *  structure editor can work on it. A truncated file may leave
     *  a filter without an end chunk; that filter is display-only. */
    val isEditable: Boolean get() = startPos >= 0 && endPos >= 0
}

/** One meta-data entry of a component (v0.1.22): its android:name
 *  and its android:value — or its android:resource when there is
 *  no value, shown as @0x... (the arsc lookup is still a later
 *  version, same as v0.1.5).
 *
 *  Where the value lives, for in-place editing (v0.1.23):
 *  [valuePoolIndex] when the value is a pool string, [valueDataPos]
 *  + [valueDataType] when it is a fixed-size typed value. A
 *  resource reference has neither and cannot be edited.
 *
 *  Where the name lives, for renaming the entry itself (v0.1.77):
 *  [namePoolIndex] is the pool slot of the android:name string,
 *  [nameDataPos] the file offset of that attribute's data field —
 *  renaming writes a new pool index there (4 bytes, the pool
 *  string itself is shared and stays untouched, the same write
 *  the filter-child rename uses in v0.1.24). A name that is not
 *  a pool string leaves both null and cannot be renamed. */
data class ManifestMetaData(
    val name: String,
    val value: String,
    val valuePoolIndex: Int? = null,
    val valueDataPos: Long? = null,
    val valueDataType: Int? = null,
    val startPos: Int = -1,
    val endPos: Int = -1,
    val namePoolIndex: Int? = null,
    val nameDataPos: Long? = null
) {
    /** True when the value is a pool string (v0.1.8 path). */
    val isStringValue: Boolean get() = valuePoolIndex != null
    /** True when the value is a decimal integer (v0.1.9 path). */
    val isNumericValue: Boolean
        get() = valueDataPos != null && valueDataType == MAN_TYPE_INT_DEC
    /** True when the value is a boolean (v0.1.9 path, switch). */
    val isBooleanValue: Boolean
        get() = valueDataPos != null && valueDataType == MAN_TYPE_INT_BOOLEAN
    /** True when both chunks were seen, so the structure editor
     *  can cut this entry out. A truncated file may leave an entry
     *  without an end chunk; that entry is display-only. */
    val isEditable: Boolean get() = startPos >= 0 && endPos >= 0
}

/** One uses-permission entry: the permission name and the pool
 *  index of its android:name string attribute, or null when the
 *  name is not a pool string. Only rows with a pool index can be
 *  edited in place (v0.1.10). */
data class ManifestPermission(
    val name: String,
    val poolIndex: Int? = null
)

data class ManifestGroup(val type: String, val components: List<ManifestComponent>)

data class ManifestBasic(
    val packageName: String,
    val versionName: String,
    val versionCode: Int,
    val minSdkVersion: Int?,
    val targetSdkVersion: Int?,
    val compileSdkVersion: String?,
    val appLabel: String?,
    val debuggable: Boolean?,
    /** Pool index of the string-typed attribute value, or null when
     *  the value is not a pool string (e.g. a resource reference).
     *  Only rows with a pool index can be edited in place. */
    val packagePoolIndex: Int? = null,
    val versionNamePoolIndex: Int? = null,
    val appLabelPoolIndex: Int? = null,
    /** Absolute file offset of the 4-byte data field of a fixed-size
     *  typed attribute, or null when the attribute is missing or its
     *  value is not stored as that type. Only rows with a data
     *  position can be edited in place (v0.1.9): versionCode and the
     *  SDK values need INT_DEC (0x10), debuggable needs
     *  INT_BOOLEAN (0x12). */
    val versionCodeDataPos: Long? = null,
    val minSdkDataPos: Long? = null,
    val targetSdkDataPos: Long? = null,
    val compileSdkDataPos: Long? = null,
    val debuggableDataPos: Long? = null
)

data class ManifestData(
    val basic: ManifestBasic,
    val permissions: List<ManifestPermission>,
    val groups: List<ManifestGroup>,
    /** The application element's own meta-data entries, in
     *  manifest order (v0.1.27). Empty when the application has
     *  none. */
    val applicationMetaData: List<ManifestMetaData> = emptyList(),
    /** The manifest element's own meta-data entries, in manifest
     *  order (v0.1.27). Empty when the manifest has none. */
    val manifestMetaData: List<ManifestMetaData> = emptyList(),
    /** File offsets of the application and manifest elements'
     *  own start-element and end-element chunks (v0.1.30): a new
     *  meta-data entry is spliced in right before the parent's
     *  end-element chunk. -1 when the chunk was not seen
     *  (truncated file). */
    val applicationStartPos: Int = -1,
    val applicationEndPos: Int = -1,
    val manifestStartPos: Int = -1,
    val manifestEndPos: Int = -1
) {
    /** True when a new meta-data entry can be added to [layer]: the
     *  parent element's end chunk was seen. The component layer
     *  is judged by the component's own [ManifestComponent]
     *  .isEditable instead. */
    fun isMetaDataAddable(layer: String): Boolean = when (layer) {
        "application" -> applicationEndPos >= 0
        "manifest" -> manifestEndPos >= 0
        else -> false
    }

    /** True when a new component can be added under the
     *  application element (v0.1.32): its end chunk was seen, so
     *  the new component's chunks can be spliced in right before
     *  it. A truncated file leaves the "add component" row off. */
    fun isComponentAddable(): Boolean = applicationEndPos >= 0
}

/** One search hit. [kind] is "basic", "permission", "component",
 *  "appMetaData" (a meta-data entry of the application element) or
 *  "manifestMetaData" (a meta-data entry of the manifest element);
 *  [detail] is the field name for basic rows ("package", "version",
 *  "versionCode", "minSdk", "targetSdk", "compileSdk", "label",
 *  "debuggable"), the group type for component rows, or "" for
 *  permission and top-level meta-data rows. The viewer maps these
 *  to localized labels. */
data class ManifestSearchRow(
    val kind: String,
    val detail: String,
    val text: String,
    val isLauncher: Boolean = false,
    /** Pool index when this row is an editable string attribute. */
    val poolIndex: Int? = null,
    /** Absolute file offset of the 4-byte data field when this row
     *  is an editable fixed-size typed attribute (v0.1.9). */
    val dataPos: Long? = null,
    /** The meta-data entry behind a top-level meta-data row
     *  (v0.1.28), and which layer it lives on ("application" or
     *  "manifest"). The viewer uses these to open the same edit
     *  pages as the list rows; every other row leaves both null. */
    val metaEntry: ManifestMetaData? = null,
    val metaLayer: String? = null,
    /** The resolved display text (v0.1.35): when the row's value is
     *  a resource reference that resolves in resources.arsc, this
     *  is the display string with the real value in place of the
     *  "@0x..." (a basic row holds just the value, a meta-data row
     *  holds "name = value"); null when the row has no reference
     *  or the id has no string value. The raw "@0x..." stays in
     *  [text] either way. */
    val resolvedText: String? = null
)

/** Parse a displayed resource reference ("@0x7f09000c") into its
 *  resource id, or null when [text] is not exactly one reference:
 *  "@0x" followed by one to eight hex digits, either case. The
 *  display form the parser itself writes is always eight digits,
 *  but short ids are accepted too. */
fun parseResourceReference(text: String): Int? {
    if (!text.startsWith("@0x")) return null
    val hex = text.substring(3)
    if (hex.isEmpty() || hex.length > 8) return null
    if (hex.any { it !in '0'..'9' && it !in 'a'..'f' && it !in 'A'..'F' }) {
        return null
    }
    return hex.toUIntOrNull(16)?.toInt()
}

/** All resource ids the manifest page can show as a reference:
 *  the application label and every meta-data value (application,
 *  manifest and component layers). Component names, permission
 *  names and filter data values are pool strings, never
 *  references, so they are not collected. */
fun manifestReferenceIds(data: ManifestData): Set<Int> {
    val out = HashSet<Int>()
    fun add(raw: String?) {
        if (raw != null) parseResourceReference(raw)?.let { out.add(it) }
    }
    add(data.basic.appLabel)
    for (meta in data.applicationMetaData) add(meta.value)
    for (meta in data.manifestMetaData) add(meta.value)
    for (group in data.groups) {
        for (component in group.components) {
            for (meta in component.metaData) add(meta.value)
        }
    }
    return out
}

/** The arsc value behind a displayed reference, or null when
 *  [raw] is not a reference or the id has no string value
 *  ([resolve] is the ArscFile lookup, or a test stub). */
fun resolveReferenceText(raw: String, resolve: (Int) -> String?): String? {
    val id = parseResourceReference(raw) ?: return null
    return resolve(id)
}

/** Location of one fixed-size typed attribute value inside the
 *  manifest: [dataPos] is the absolute file offset of the 4-byte
 *  data field (attribute entry start + 16), [dataType] is the
 *  Res_value data type, [value] is the current integer value. */
data class ManifestTypedValueInfo(
    val dataPos: Long,
    val dataType: Int,
    val value: Int
)

/** Location of one string inside the manifest's string pool, for
 *  in-place editing: [dataPos] is the absolute file offset of the
 *  first length field. Same shape as ArscPoolStringInfo; the pool
 *  rules are identical (see ManifestEditor.kt). */
data class ManifestPoolStringInfo(
    val index: Int,
    val isUtf8: Boolean,
    val oldCharLength: Int,
    val oldByteLength: Int,
    val dataPos: Long,
    val firstLengthWidth: Int,
    val secondLengthWidth: Int,
    val value: String
)

/** A parsed binary AndroidManifest.xml. Open with [open] (reads the
 *  file, capped at 32 MB) or [parse] (from bytes, used by tests).
 *
 *  The whole manifest is small (tens of KB), so unlike the dex/arsc
 *  parsers this one keeps the parsed structure in memory: basic info,
 *  the permission list and the component groups. The file itself is
 *  never modified. */
class ManifestFile private constructor(
    val data: ManifestData,
    private val pool: ManStringPool,
    /** Absolute file offset of the string pool chunk, for pool
     *  rebuilds (v0.1.14): the pool follows the 8-byte file header. */
    val poolChunkStart: Int
) {

    /** Slot info for pool string [index], for in-place editing. */
    fun poolStringInfo(index: Int): ManifestPoolStringInfo = pool.infoAt(index)

    /** Component groups in fixed order, only non-empty ones. */
    fun groups(): List<ManifestGroup> = data.groups

    /** One page of components from a group. */
    fun componentsInGroup(
        group: ManifestGroup,
        offset: Int,
        limit: Int
    ): List<ManifestComponent> {
        if (offset < 0 || limit <= 0) return emptyList()
        if (offset >= group.components.size) return emptyList()
        val end = minOf(offset + limit, group.components.size)
        return group.components.subList(offset, end)
    }

    /** Rows whose text contains [query] (case-insensitive), at most
     *  [limit]. Basic info is matched on its values. [resolve]
     *  (v0.1.35) looks a resource id up in resources.arsc: when a
     *  row's value is a "@0x..." reference, its real value is
     *  matched too, and the row carries it as [ManifestSearchRow]
     *  .resolvedText. The default (no resolver) behaves exactly
     *  like before. */
    fun searchEntries(
        query: String,
        limit: Int,
        resolve: (Int) -> String? = { null }
    ): List<ManifestSearchRow> {
        val q = query.lowercase()
        val out = ArrayList<ManifestSearchRow>()
        val basic = data.basic
        val basicRows = listOf(
            Triple("package", basic.packageName, basic.packagePoolIndex),
            Triple("version", basic.versionName, basic.versionNamePoolIndex),
            Triple("versionCode", basic.versionCode.toString(), null),
            Triple("minSdk", (basic.minSdkVersion?.toString() ?: ""), null),
            Triple("targetSdk", (basic.targetSdkVersion?.toString() ?: ""), null),
            Triple("compileSdk", (basic.compileSdkVersion ?: ""), null),
            Triple("label", (basic.appLabel ?: ""), basic.appLabelPoolIndex),
            Triple("debuggable", (basic.debuggable?.toString() ?: ""), null)
        )
        val basicDataPos = mapOf(
            "versionCode" to basic.versionCodeDataPos,
            "minSdk" to basic.minSdkDataPos,
            "targetSdk" to basic.targetSdkDataPos,
            "compileSdk" to basic.compileSdkDataPos,
            "debuggable" to basic.debuggableDataPos
        )
        for ((field, value, poolIndex) in basicRows) {
            if (value.isNotEmpty()) {
                val resolved = resolveReferenceText(value, resolve)
                val resolvedHit = resolved != null &&
                    resolved.lowercase().contains(q)
                if (value.lowercase().contains(q) || resolvedHit) {
                    out.add(
                        ManifestSearchRow(
                            "basic", field, value,
                            poolIndex = poolIndex,
                            dataPos = basicDataPos[field],
                            resolvedText = resolved
                        )
                    )
                    if (out.size >= limit) return out
                }
            }
        }
        for (permission in data.permissions) {
            if (permission.name.lowercase().contains(q)) {
                out.add(
                    ManifestSearchRow(
                        "permission", "", permission.name,
                        poolIndex = permission.poolIndex
                    )
                )
                if (out.size >= limit) return out
            }
        }
        // Top-level meta-data (v0.1.27): the application and
        // manifest elements' own entries, matched on name or value.
        // The rows carry the entry, its layer and its edit
        // positions (v0.1.28), so the viewer can open the same
        // edit pages as the list rows.
        for (meta in data.applicationMetaData) {
            val resolved = resolveReferenceText(meta.value, resolve)
            val resolvedHit = resolved != null &&
                resolved.lowercase().contains(q)
            if (meta.name.lowercase().contains(q) ||
                meta.value.lowercase().contains(q) || resolvedHit
            ) {
                out.add(
                    ManifestSearchRow(
                        "appMetaData", "", meta.name + " = " + meta.value,
                        poolIndex = meta.valuePoolIndex,
                        dataPos = meta.valueDataPos,
                        metaEntry = meta,
                        metaLayer = "application",
                        resolvedText = resolved?.let {
                            meta.name + " = " + it
                        }
                    )
                )
                if (out.size >= limit) return out
            }
        }
        for (meta in data.manifestMetaData) {
            val resolved = resolveReferenceText(meta.value, resolve)
            val resolvedHit = resolved != null &&
                resolved.lowercase().contains(q)
            if (meta.name.lowercase().contains(q) ||
                meta.value.lowercase().contains(q) || resolvedHit
            ) {
                out.add(
                    ManifestSearchRow(
                        "manifestMetaData", "", meta.name + " = " + meta.value,
                        poolIndex = meta.valuePoolIndex,
                        dataPos = meta.valueDataPos,
                        metaEntry = meta,
                        metaLayer = "manifest",
                        resolvedText = resolved?.let {
                            meta.name + " = " + it
                        }
                    )
                )
                if (out.size >= limit) return out
            }
        }
        for (group in data.groups) {
            for (component in group.components) {
                if (manComponentMatches(component, q, resolve)) {
                    out.add(
                        ManifestSearchRow(
                            "component", group.type, component.name,
                            component.isLauncher,
                            poolIndex = component.poolIndex
                        )
                    )
                    if (out.size >= limit) return out
                }
            }
        }
        return out
    }

    companion object {
        private const val MAX_MANIFEST_BYTES = 32L * 1024 * 1024

        fun open(file: File): ManifestFile {
            if (!file.exists() || file.length() > MAX_MANIFEST_BYTES) {
                throw ManifestParseException("manifest too big or missing")
            }
            return try {
                parse(file.readBytes())
            } catch (e: ManifestParseException) {
                throw e
            } catch (e: Exception) {
                throw ManifestParseException(e.message ?: "cannot read manifest")
            }
        }

        fun parse(bytes: ByteArray): ManifestFile {
            val (data, pool, poolStart) = manParseManifest(bytes)
            return ManifestFile(data, pool, poolStart)
        }
    }
}

// ---- chunk types (ResChunk_header.type) ----

private const val MAN_CHUNK_XML = 0x0003
private const val MAN_CHUNK_STRING_POOL = 0x0001
private const val MAN_CHUNK_RESOURCE_MAP = 0x0180
private const val MAN_CHUNK_START_NAMESPACE = 0x0100
private const val MAN_CHUNK_END_NAMESPACE = 0x0101
private const val MAN_CHUNK_START_ELEMENT = 0x0102
private const val MAN_CHUNK_END_ELEMENT = 0x0103

// ---- typed value data types (Res_value.dataType) ----

private const val MAN_TYPE_NULL = 0x00
private const val MAN_TYPE_REFERENCE = 0x01
private const val MAN_TYPE_ATTRIBUTE = 0x02
private const val MAN_TYPE_STRING = 0x03
private const val MAN_TYPE_FLOAT = 0x04
private const val MAN_TYPE_DIMENSION = 0x05
private const val MAN_TYPE_FRACTION = 0x06
private const val MAN_TYPE_INT_DEC = 0x10
private const val MAN_TYPE_INT_HEX = 0x11
private const val MAN_TYPE_INT_BOOLEAN = 0x12
private const val MAN_TYPE_INT_COLOR_ARGB8 = 0x1C

private const val MAN_NS_ANDROID = "http://schemas.android.com/apk/res/android"
private const val MAN_ACTION_MAIN = "android.intent.action.MAIN"
private const val MAN_CATEGORY_LAUNCHER = "android.intent.category.LAUNCHER"

private val MAN_COMPONENT_TYPES = listOf(
    "activity", "activity-alias", "service", "receiver", "provider"
)
private val MAN_COMPONENT_LABELS = mapOf(
    "activity" to "Activity",
    "activity-alias" to "Activity-alias",
    "service" to "Service",
    "receiver" to "Receiver",
    "provider" to "Provider"
)

/** Data-element attributes, in the order they are rendered
 *  (v0.1.22). Only the attributes an element actually has are
 *  written into its display line. */
private val MAN_DATA_ATTRS = listOf(
    "scheme", "host", "port", "path", "pathPrefix", "pathPattern", "mimeType"
)

/** Little-endian readers over a byte array. Names are prefixed on
 *  purpose: ArscParser.kt / DexParser.kt define same-shaped private
 *  helpers, and a slip of the `private` keyword would collide across
 *  files in one package. */
private fun manU16(bytes: ByteArray, pos: Int): Int {
    if (pos < 0 || pos + 2 > bytes.size) {
        throw ManifestParseException("read past end of file at $pos")
    }
    return (bytes[pos].toInt() and 0xFF) or
        ((bytes[pos + 1].toInt() and 0xFF) shl 8)
}

private fun manU32(bytes: ByteArray, pos: Int): Long {
    if (pos < 0 || pos + 4 > bytes.size) {
        throw ManifestParseException("read past end of file at $pos")
    }
    return (bytes[pos].toLong() and 0xFF) or
        ((bytes[pos + 1].toLong() and 0xFF) shl 8) or
        ((bytes[pos + 2].toLong() and 0xFF) shl 16) or
        ((bytes[pos + 3].toLong() and 0xFF) shl 24)
}

/**
 * Decode MUTF-8 bytes (the string-pool encoding). It is UTF-8 except
 * that U+0000 is written as the two bytes 0xC0 0x80, which a plain
 * UTF-8 decoder would reject as overlong.
 */
private fun manDecodeMutf8(bytes: ByteArray, start: Int, length: Int): String {
    val sb = StringBuilder()
    var i = start
    val end = start + length
    while (i < end) {
        val b0 = bytes[i].toInt() and 0xFF
        when {
            b0 < 0x80 -> {
                sb.append(b0.toChar())
                i += 1
            }
            b0 and 0xE0 == 0xC0 -> {
                if (i + 1 >= end) throw ManifestParseException("truncated MUTF-8")
                val b1 = bytes[i + 1].toInt() and 0xFF
                sb.append(((b0 and 0x1F) shl 6 or (b1 and 0x3F)).toChar())
                i += 2
            }
            b0 and 0xF0 == 0xE0 -> {
                if (i + 2 >= end) throw ManifestParseException("truncated MUTF-8")
                val b1 = bytes[i + 1].toInt() and 0xFF
                val b2 = bytes[i + 2].toInt() and 0xFF
                sb.append(
                    ((b0 and 0x0F) shl 12 or ((b1 and 0x3F) shl 6) or (b2 and 0x3F)).toChar()
                )
                i += 3
            }
            else -> throw ManifestParseException("bad MUTF-8 byte")
        }
    }
    return sb.toString()
}

/**
 * One ResStringPool chunk. The offsets table holds offsets relative
 * to the string data area (stringsStart), not to the chunk start —
 * verified against a real APK: chunk-relative offsets decode garbage,
 * stringsStart-relative offsets decode real strings.
 */
private class ManStringPool(
    private val bytes: ByteArray,
    private val chunkStart: Int
) {
    val count: Int
    val isUtf8: Boolean

    private val offsets: IntArray
    private val stringsStart: Int
    private val chunkEnd: Int

    init {
        if (manU16(bytes, chunkStart) != MAN_CHUNK_STRING_POOL) {
            throw ManifestParseException("expected string pool chunk")
        }
        val size = manU32(bytes, chunkStart + 4).toInt()
        if (size < 28 || chunkStart + size > bytes.size) {
            throw ManifestParseException("string pool chunk out of bounds")
        }
        chunkEnd = chunkStart + size
        count = manU32(bytes, chunkStart + 8).toInt()
        // styleCount at +12, not needed.
        val flags = manU32(bytes, chunkStart + 16).toInt()
        isUtf8 = flags and 0x100 != 0
        stringsStart = manU32(bytes, chunkStart + 20).toInt()
        // stylesStart at +24, not needed.
        if (count < 0 || count > 1_000_000) {
            throw ManifestParseException("bad string pool count: $count")
        }
        if (stringsStart < 28 || stringsStart > size) {
            throw ManifestParseException("bad stringsStart in string pool")
        }
        val offsetsOff = chunkStart + 28
        if (offsetsOff + count.toLong() * 4 > bytes.size) {
            throw ManifestParseException("string pool offsets out of bounds")
        }
        offsets = IntArray(count) { i ->
            manU32(bytes, offsetsOff + i * 4).toInt()
        }
    }

    fun chunkSize(): Int = chunkEnd - chunkStart

    /** Decode one string from the pool. */
    fun stringAt(index: Int): String {
        if (index < 0 || index >= count) {
            throw ManifestParseException("string index out of range: $index")
        }
        val off = offsets[index]
        val pos = chunkStart + stringsStart + off
        if (pos < chunkStart || pos >= chunkEnd) {
            throw ManifestParseException("string offset out of bounds")
        }
        return if (isUtf8) {
            // Two lengths: utf16 length first, then utf8 byte length.
            // The utf16 length is only a hint; skip it and use the
            // byte length, which is authoritative.
            val byteLenPos = manUtf8LengthEnd(pos)
            val byteLen = manReadUtf8Length(byteLenPos)
            val dataStart = manUtf8LengthEnd(byteLenPos)
            if (byteLen < 0 || dataStart + byteLen > chunkEnd) {
                throw ManifestParseException("utf8 string length out of bounds")
            }
            manDecodeMutf8(bytes, dataStart, byteLen)
        } else {
            val len = manReadUtf16Length(pos)
            val dataStart = manUtf16LengthEnd(pos)
            if (len < 0 || dataStart + len * 2 > chunkEnd) {
                throw ManifestParseException("utf16 string length out of bounds")
            }
            String(bytes, dataStart, len * 2, Charsets.UTF_16LE)
        }
    }

    /** Slot info for pool string [index], for in-place editing.
     *  [ManifestPoolStringInfo.dataPos] is the absolute file offset
     *  of the first length field; the payload follows the length
     *  fields. Length widths are measured, never assumed. */
    fun infoAt(index: Int): ManifestPoolStringInfo {
        if (index < 0 || index >= count) {
            throw ManifestParseException("string index out of range: $index")
        }
        val off = offsets[index]
        val pos = chunkStart + stringsStart + off
        if (pos < chunkStart || pos >= chunkEnd) {
            throw ManifestParseException("string offset out of bounds")
        }
        return if (isUtf8) {
            val firstEnd = manUtf8LengthEnd(pos)
            val charLen = manReadUtf8Length(pos)
            val secondEnd = manUtf8LengthEnd(firstEnd)
            val byteLen = manReadUtf8Length(firstEnd)
            ManifestPoolStringInfo(
                index, true, charLen, byteLen, pos.toLong(),
                firstEnd - pos, secondEnd - firstEnd, stringAt(index)
            )
        } else {
            val len = manReadUtf16Length(pos)
            val end = manUtf16LengthEnd(pos)
            ManifestPoolStringInfo(
                index, false, len, len * 2, pos.toLong(),
                end - pos, 0, stringAt(index)
            )
        }
    }

    private fun manReadUtf8Length(pos: Int): Int {
        if (pos < 0 || pos >= bytes.size) {
            throw ManifestParseException("read past end of file at $pos")
        }
        val b0 = bytes[pos].toInt() and 0xFF
        return if (b0 and 0x80 != 0) {
            if (pos + 1 >= bytes.size) {
                throw ManifestParseException("read past end of file at ${pos + 1}")
            }
            val b1 = bytes[pos + 1].toInt() and 0xFF
            ((b0 and 0x7F) shl 8) or b1
        } else {
            b0
        }
    }

    private fun manUtf8LengthEnd(pos: Int): Int {
        if (pos < 0 || pos >= bytes.size) {
            throw ManifestParseException("read past end of file at $pos")
        }
        val b0 = bytes[pos].toInt() and 0xFF
        return if (b0 and 0x80 != 0) pos + 2 else pos + 1
    }

    private fun manReadUtf16Length(pos: Int): Int {
        val first = manU16(bytes, pos)
        return if (first and 0x8000 != 0) {
            val second = manU16(bytes, pos + 2)
            ((first and 0x7FFF) shl 16) or second
        } else {
            first
        }
    }

    private fun manUtf16LengthEnd(pos: Int): Int {
        val first = manU16(bytes, pos)
        return if (first and 0x8000 != 0) pos + 4 else pos + 2
    }
}

private val MAN_RADIX_MULTS = floatArrayOf(0.00390625f, 0.015625f, 0.0625f, 0.25f)
private val MAN_DIMENSION_UNITS = arrayOf("px", "dip", "sp", "pt", "in", "mm")

private fun manComplexToFloat(data: Int): Float {
    return (data and 0xFFFFFF00.toInt()) * MAN_RADIX_MULTS[(data shr 4) and 0x3]
}

/** Coerce a typed value to display text. String values (0x03) are
 *  resolved by the caller from the pool; everything else lands here. */
private fun manCoerceValue(dataType: Int, data: Int): String {
    return when (dataType) {
        MAN_TYPE_NULL -> ""
        MAN_TYPE_REFERENCE -> "@0x" + data.toUInt().toString(16).padStart(8, '0')
        MAN_TYPE_ATTRIBUTE -> "?0x" + data.toUInt().toString(16).padStart(8, '0')
        MAN_TYPE_FLOAT -> Float.fromBits(data).toString()
        MAN_TYPE_DIMENSION -> {
            val unitIndex = data and 0xF
            val unit = if (unitIndex in MAN_DIMENSION_UNITS.indices) {
                MAN_DIMENSION_UNITS[unitIndex]
            } else {
                ""
            }
            manComplexToFloat(data).toString() + unit
        }
        MAN_TYPE_FRACTION -> (manComplexToFloat(data) * 100).toString() + "%"
        MAN_TYPE_INT_DEC -> data.toString()
        MAN_TYPE_INT_HEX -> "0x" + data.toUInt().toString(16)
        MAN_TYPE_INT_BOOLEAN -> if (data != 0) "true" else "false"
        MAN_TYPE_INT_COLOR_ARGB8,
        MAN_TYPE_INT_COLOR_ARGB8 + 1,
        MAN_TYPE_INT_COLOR_ARGB8 + 2,
        MAN_TYPE_INT_COLOR_ARGB8 + 3 ->
            "#" + data.toUInt().toString(16).padStart(8, '0')
        else -> "0x" + data.toUInt().toString(16)
    }
}

/** Whether a component matches a search query (v0.1.22): its name,
 *  or any of its intent-filter actions/categories/data, or any of
 *  its meta-data names/values. One component matches at most once,
 *  so it appears at most once in the search results. */
private fun manComponentMatches(
    component: ManifestComponent,
    q: String,
    resolve: (Int) -> String? = { null }
): Boolean {
    if (component.name.lowercase().contains(q)) return true
    for (filter in component.intentFilters) {
        if (filter.actions.any { it.lowercase().contains(q) }) return true
        if (filter.categories.any { it.lowercase().contains(q) }) return true
        if (filter.data.any { it.lowercase().contains(q) }) return true
    }
    for (meta in component.metaData) {
        if (meta.name.lowercase().contains(q)) return true
        if (meta.value.lowercase().contains(q)) return true
        val resolved = resolveReferenceText(meta.value, resolve)
        if (resolved != null && resolved.lowercase().contains(q)) return true
    }
    return false
}

private class ManComponentBuilder(
    val startPos: Int,
    val type: String,
    val name: String,
    val namePoolIndex: Int? = null
) {
    var isLauncher = false
    /** The android:exported attribute when present as a boolean
     *  (v0.1.33), and the file offset of its 4-byte data field. */
    var exported: Boolean? = null
    var exportedDataPos: Long? = null
    /** The intent-filter currently being read, or null when the
     *  parser is not inside one. */
    var currentFilter: ManFilterBuilder? = null
    val intentFilters = ArrayList<ManifestIntentFilter>()
    val metaData = ArrayList<ManifestMetaData>()
}

/** One intent-filter being read: its start chunk offset and its
 *  children in manifest order. */
private class ManFilterBuilder(val startPos: Int) {
    val children = ArrayList<ManifestFilterChild>()
    /** The child element currently being read (its end chunk has
     *  not come yet), or null when the parser is between children. */
    var openChild: ManChildBuilder? = null

    fun build(endPos: Int): ManifestIntentFilter {
        // A child whose end tag never came still counts, with an
        // unknown end position — the editor leaves it alone.
        openChild?.let { children.add(it.build(-1)) }
        openChild = null
        // Repeated children (same kind, same value) display once,
        // keeping the first occurrence's positions.
        val seen = HashSet<Pair<String, String>>()
        val unique = children.filter { seen.add(it.kind to it.value) }
        return ManifestIntentFilter(unique, startPos, endPos)
    }
}

/** One child element being read: everything except the end chunk
 *  offset is known at its start chunk. */
private class ManChildBuilder(
    val kind: String,
    val value: String,
    val startPos: Int,
    val namePoolIndex: Int? = null,
    val nameDataPos: Long? = null,
    val dataAttrs: List<ManifestDataAttr> = emptyList()
) {
    fun build(endPos: Int): ManifestFilterChild =
        ManifestFilterChild(
            kind, value, startPos, endPos,
            namePoolIndex, nameDataPos, dataAttrs
        )
}

/** One meta-data element being read (v0.1.29): meta-data is a leaf
 *  element, so at most one is open at a time. [target] is the
 *  parent element ("application", "manifest", or a component
 *  type); [component] is the owning component builder for a
 *  component's own meta-data, null for the top levels. The entry
 *  is only filed once its end chunk arrives, so its end position
 *  is known — a truncated file flushes it with endPos -1. */
private class ManMetaBuilder(
    val target: String,
    val component: ManComponentBuilder?,
    val entry: ManifestMetaData
) {
    fun build(endPos: Int): ManifestMetaData = entry.copy(endPos = endPos)
}

/** Everything readAttributes records about one start element:
 *  attribute values by full name, pool indexes of string values,
 *  typed-value info of non-string values, pool indexes of
 *  attribute names, and the file offset of every attribute's
 *  4-byte data field. */
private data class ManAttrs(
    val values: Map<String, String>,
    val stringAttrs: Map<String, Int>,
    val typedAttrs: Map<String, ManifestTypedValueInfo>,
    val namePoolIndices: Map<String, Int>,
    val dataPositions: Map<String, Long>
)

/** Walk the binary XML and collect the structured result. Returns
 *  the data, the string pool, and the pool chunk's file offset. */
private fun manParseManifest(bytes: ByteArray): Triple<ManifestData, ManStringPool, Int> {
    if (bytes.size < 8) throw ManifestParseException("file too small to be a manifest")
    if (manU16(bytes, 0) != MAN_CHUNK_XML) {
        throw ManifestParseException("not a binary AndroidManifest.xml")
    }
    val fileSize = manU32(bytes, 4).toInt()
    if (fileSize < 8 || fileSize > bytes.size) {
        throw ManifestParseException("bad manifest header size")
    }
    val end = fileSize

    // The string pool follows the 8-byte file header.
    var pos = 8
    if (pos + 8 > end) throw ManifestParseException("manifest ends before string pool")
    val poolStart = pos
    val pool = ManStringPool(bytes, pos)
    pos += pool.chunkSize()

    val namespaces = HashMap<String, String>()
    val elements = ArrayDeque<String>()
    val componentStack = ArrayDeque<ManComponentBuilder>()
    val componentsByType = LinkedHashMap<String, ArrayList<ManifestComponent>>()
    // Permission name -> pool index of its android:name string
    // attribute (null when the name is not a pool string). A name
    // listed twice keeps the first pool index.
    val permissions = LinkedHashMap<String, Int?>()
    // The application and manifest elements' own meta-data entries,
    // in manifest order (v0.1.27). Component meta-data still lives
    // on the component builders below.
    val applicationMetaData = ArrayList<ManifestMetaData>()
    val manifestMetaData = ArrayList<ManifestMetaData>()
    // File offsets of the application and manifest elements'
    // start-element and end-element chunks (v0.1.30): a new
    // meta-data entry is spliced in right before the parent's
    // end chunk. -1 when the chunk was not seen (truncated file).
    var applicationStartPos = -1
    var applicationEndPos = -1
    var manifestStartPos = -1
    var manifestEndPos = -1
    // The meta-data element currently being read, if any (v0.1.29):
    // meta-data is a leaf, so at most one is open at a time.
    var openMeta: ManMetaBuilder? = null
    /** File a finished meta-data entry into its list. */
    fun fileMeta(builder: ManMetaBuilder, endPos: Int) {
        val entry = builder.build(endPos)
        when (builder.target) {
            "application" -> applicationMetaData.add(entry)
            "manifest" -> manifestMetaData.add(entry)
            else -> builder.component?.metaData?.add(entry)
        }
    }

    var packageName = ""
    var versionName = ""
    var versionCode = 0
    var packagePoolIndex: Int? = null
    var versionNamePoolIndex: Int? = null
    var appLabelPoolIndex: Int? = null
    var minSdkVersion: Int? = null
    var targetSdkVersion: Int? = null
    var compileSdkVersion: String? = null
    var appLabel: String? = null
    var debuggable: Boolean? = null
    var versionCodeDataPos: Long? = null
    var minSdkDataPos: Long? = null
    var targetSdkDataPos: Long? = null
    var compileSdkDataPos: Long? = null
    var debuggableDataPos: Long? = null

    fun poolString(index: Int): String? {
        return try {
            pool.stringAt(index)
        } catch (_: Exception) {
            null
        }
    }

    /** Read one start-element's attributes: values by full name,
     *  pool indexes of string values, typed-value info of
     *  non-string values, pool indexes of attribute names, and the
     *  file offset of every attribute's 4-byte data field (what
     *  the structure editor writes to). The pool index is what the
     *  string editor needs: only a string-typed attribute can be
     *  rewritten in place. */
    fun readAttributes(chunkStart: Int): ManAttrs {
        val attrStart = manU16(bytes, chunkStart + 24)
        val attrSize = manU16(bytes, chunkStart + 26)
        val attrCount = manU16(bytes, chunkStart + 28)
        if (attrSize < 20 || attrCount > 10_000) {
            throw ManifestParseException("bad attribute table")
        }
        // attributeStart counts from the end of the 16-byte node header.
        val attrsPos = chunkStart + 16 + attrStart
        val out = LinkedHashMap<String, String>()
        val stringAttrs = LinkedHashMap<String, Int>()
        val typedAttrs = LinkedHashMap<String, ManifestTypedValueInfo>()
        val namePoolIndices = LinkedHashMap<String, Int>()
        val dataPositions = LinkedHashMap<String, Long>()
        for (i in 0 until attrCount) {
            val ap = attrsPos + i * attrSize
            if (ap + 20 > chunkStart + manU32(bytes, chunkStart + 4).toInt()) {
                throw ManifestParseException("attribute out of bounds")
            }
            val nsIndex = manU32(bytes, ap).toInt()
            val nameIndex = manU32(bytes, ap + 4).toInt()
            val dataType = bytes[ap + 15].toInt() and 0xFF
            val data = manU32(bytes, ap + 16).toInt()
            val name = poolString(nameIndex) ?: continue
            val fullName = if (nsIndex != -1) {
                val uri = poolString(nsIndex)
                val prefix = if (uri != null) namespaces[uri] else null
                if (prefix != null && prefix.isNotEmpty()) "$prefix:$name" else name
            } else {
                name
            }
            namePoolIndices[fullName] = nameIndex
            dataPositions[fullName] = (ap + 16).toLong()
            val value = if (dataType == MAN_TYPE_STRING) {
                stringAttrs[fullName] = data
                poolString(data) ?: ""
            } else {
                typedAttrs[fullName] = ManifestTypedValueInfo(
                    (ap + 16).toLong(), dataType, data
                )
                manCoerceValue(dataType, data)
            }
            out[fullName] = value
        }
        return ManAttrs(out, stringAttrs, typedAttrs, namePoolIndices, dataPositions)
    }

    while (pos + 8 <= end) {
        val chunkType = manU16(bytes, pos)
        val chunkSize = manU32(bytes, pos + 4).toInt()
        if (chunkSize < 8 || pos + chunkSize > end) {
            throw ManifestParseException("chunk out of bounds at $pos")
        }
        when (chunkType) {
            MAN_CHUNK_START_NAMESPACE -> {
                if (chunkSize < 24) throw ManifestParseException("namespace chunk too small")
                val prefixIndex = manU32(bytes, pos + 16).toInt()
                val uriIndex = manU32(bytes, pos + 20).toInt()
                val prefix = poolString(prefixIndex)
                val uri = poolString(uriIndex)
                if (prefix != null && uri != null) namespaces[uri] = prefix
            }
            MAN_CHUNK_START_ELEMENT -> {
                if (chunkSize < 36) throw ManifestParseException("element chunk too small")
                val nameIndex = manU32(bytes, pos + 20).toInt()
                val name = poolString(nameIndex)
                    ?: throw ManifestParseException("element name out of range")
                val parent = elements.lastOrNull()
                val manAttrs = readAttributes(pos)
                elements.addLast(name)
                when (name) {
                    "manifest" -> {
                        manifestStartPos = pos
                        packageName = manAttrs.values["package"] ?: packageName
                        packagePoolIndex = manAttrs.stringAttrs["package"]
                        manAttrs.values["android:versionCode"]?.toIntOrNull()?.let { versionCode = it }
                        versionName = manAttrs.values["android:versionName"] ?: versionName
                        versionNamePoolIndex = manAttrs.stringAttrs["android:versionName"]
                        manAttrs.values["android:compileSdkVersion"]?.let { compileSdkVersion = it }
                        manAttrs.values["android:compileSdkVersionCodename"]?.let {
                            if (compileSdkVersion == null) compileSdkVersion = it
                        }
                        // Fixed-size typed values (v0.1.9): only an
                        // INT_DEC value has a writable 4-byte data
                        // field; a codename string or hex value does not.
                        manAttrs.typedAttrs["android:versionCode"]
                            ?.takeIf { it.dataType == MAN_TYPE_INT_DEC }
                            ?.let { versionCodeDataPos = it.dataPos }
                        manAttrs.typedAttrs["android:compileSdkVersion"]
                            ?.takeIf { it.dataType == MAN_TYPE_INT_DEC }
                            ?.let { compileSdkDataPos = it.dataPos }
                    }
                    "uses-sdk" -> {
                        manAttrs.values["android:minSdkVersion"]?.toIntOrNull()?.let { minSdkVersion = it }
                        manAttrs.values["android:targetSdkVersion"]?.toIntOrNull()?.let { targetSdkVersion = it }
                        manAttrs.typedAttrs["android:minSdkVersion"]
                            ?.takeIf { it.dataType == MAN_TYPE_INT_DEC }
                            ?.let { minSdkDataPos = it.dataPos }
                        manAttrs.typedAttrs["android:targetSdkVersion"]
                            ?.takeIf { it.dataType == MAN_TYPE_INT_DEC }
                            ?.let { targetSdkDataPos = it.dataPos }
                    }
                    "application" -> {
                        applicationStartPos = pos
                        manAttrs.values["android:label"]?.let { appLabel = it }
                        appLabelPoolIndex = manAttrs.stringAttrs["android:label"]
                        manAttrs.values["android:debuggable"]?.let {
                            debuggable = it == "true"
                        }
                        manAttrs.typedAttrs["android:debuggable"]
                            ?.takeIf { it.dataType == MAN_TYPE_INT_BOOLEAN }
                            ?.let { debuggableDataPos = it.dataPos }
                    }
                    "uses-permission", "uses-permission-sdk-23" -> {
                        manAttrs.values["android:name"]?.let { permissionName ->
                            permissions.putIfAbsent(
                                permissionName, manAttrs.stringAttrs["android:name"]
                            )
                        }
                    }
                    in MAN_COMPONENT_TYPES -> {
                        if (parent == "application") {
                            val componentName = manAttrs.values["android:name"] ?: ""
                            val builder = ManComponentBuilder(
                                pos, name, componentName,
                                manAttrs.stringAttrs["android:name"]
                            )
                            // exported (v0.1.33): only a boolean
                            // (0x12) attribute can be flipped in
                            // place; aapt2 writes true as
                            // 0xFFFFFFFF, false as 0, any non-zero
                            // counts as true. A missing attribute
                            // or another type leaves both null, and
                            // the detail block shows no switch.
                            manAttrs.typedAttrs["android:exported"]?.let { typed ->
                                if (typed.dataType == MAN_TYPE_INT_BOOLEAN) {
                                    builder.exported = typed.value != 0
                                    builder.exportedDataPos = typed.dataPos
                                }
                            }
                            componentStack.addLast(builder)
                        }
                    }
                    "intent-filter" -> {
                        componentStack.lastOrNull()?.let { builder ->
                            builder.currentFilter = ManFilterBuilder(pos)
                        }
                    }
                    "action" -> {
                        componentStack.lastOrNull()?.currentFilter?.let { filter ->
                            manAttrs.values["android:name"]?.let { actionName ->
                                filter.openChild = ManChildBuilder(
                                    "action", actionName, pos,
                                    namePoolIndex = manAttrs.stringAttrs["android:name"],
                                    nameDataPos = manAttrs.dataPositions["android:name"]
                                )
                            }
                        }
                    }
                    "category" -> {
                        componentStack.lastOrNull()?.currentFilter?.let { filter ->
                            manAttrs.values["android:name"]?.let { categoryName ->
                                filter.openChild = ManChildBuilder(
                                    "category", categoryName, pos,
                                    namePoolIndex = manAttrs.stringAttrs["android:name"],
                                    nameDataPos = manAttrs.dataPositions["android:name"]
                                )
                            }
                        }
                    }
                    "data" -> {
                        componentStack.lastOrNull()?.currentFilter?.let { filter ->
                            val parts = ArrayList<String>()
                            val dataAttrs = ArrayList<ManifestDataAttr>()
                            for (key in MAN_DATA_ATTRS) {
                                val fullName = "android:$key"
                                val value = manAttrs.values[fullName] ?: continue
                                parts.add("$key=$value")
                                val typed = manAttrs.typedAttrs[fullName]
                                dataAttrs.add(
                                    ManifestDataAttr(
                                        key, value,
                                        dataType = typed?.dataType ?: MAN_TYPE_STRING,
                                        data = typed?.value
                                            ?: manAttrs.stringAttrs[fullName] ?: -1,
                                        namePoolIndex = manAttrs.namePoolIndices[fullName] ?: -1
                                    )
                                )
                            }
                            if (parts.isNotEmpty()) {
                                filter.openChild = ManChildBuilder(
                                    "data", parts.joinToString(", "), pos,
                                    dataAttrs = dataAttrs
                                )
                            }
                        }
                    }
                    "meta-data" -> {
                        // Which element this meta-data belongs to is
                        // its parent element (v0.1.27): a component's
                        // own meta-data stays on the component
                        // (v0.1.22), the application element's goes
                        // to applicationMetaData, the manifest
                        // element's to manifestMetaData. Anything
                        // else is not kept.
                        val metaName = manAttrs.values["android:name"] ?: ""
                        val metaValue = manAttrs.values["android:value"]
                            ?: manAttrs.values["android:resource"] ?: ""
                        // Where the value lives, for in-place
                        // editing (v0.1.23): a pool string, or a
                        // fixed-size typed value with a file
                        // position. A resource reference has
                        // neither and cannot be edited. Recorded
                        // for the top levels too, so the next
                        // version can reuse it for editing.
                        val typedValue = manAttrs.typedAttrs["android:value"]
                        if (metaName.isNotEmpty() || metaValue.isNotEmpty()) {
                            // The entry is only filed once its end
                            // chunk arrives (v0.1.29), so the
                            // recorded end position is real. A
                            // previous element left open by a
                            // malformed file is flushed first with
                            // endPos -1, like an unclosed child.
                            openMeta?.let { fileMeta(it, -1) }
                            val target = when (parent) {
                                "application", "manifest" -> parent
                                in MAN_COMPONENT_TYPES -> parent
                                else -> null
                            }
                            if (target != null) {
                                val owner = if (target in MAN_COMPONENT_TYPES) {
                                    componentStack.lastOrNull()
                                } else {
                                    null
                                }
                                if (target !in MAN_COMPONENT_TYPES || owner != null) {
                                    openMeta = ManMetaBuilder(
                                        target, owner,
                                        ManifestMetaData(
                                            metaName, metaValue,
                                            valuePoolIndex = manAttrs.stringAttrs["android:value"],
                                            valueDataPos = typedValue?.dataPos,
                                            valueDataType = typedValue?.dataType,
                                            startPos = pos,
                                            // Where the name lives,
                                            // for renaming the entry
                                            // itself (v0.1.77): the
                                            // pool slot of the
                                            // android:name string
                                            // and its data field.
                                            // A name that is not a
                                            // pool string leaves
                                            // both null.
                                            namePoolIndex = manAttrs.stringAttrs["android:name"],
                                            nameDataPos = manAttrs.dataPositions["android:name"]
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
            MAN_CHUNK_END_ELEMENT -> {
                if (chunkSize < 24) throw ManifestParseException("end element chunk too small")
                val nameIndex = manU32(bytes, pos + 20).toInt()
                val name = poolString(nameIndex)
                if (elements.isNotEmpty()) elements.removeLast()
                if (name == "intent-filter") {
                    componentStack.lastOrNull()?.let { builder ->
                        val filter = builder.currentFilter
                        if (filter != null) {
                            val built = filter.build(pos)
                            builder.intentFilters.add(built)
                            if (built.actions.contains(MAN_ACTION_MAIN) &&
                                built.categories.contains(MAN_CATEGORY_LAUNCHER)
                            ) {
                                builder.isLauncher = true
                            }
                            builder.currentFilter = null
                        }
                    }
                } else if (name == "action" || name == "category" || name == "data") {
                    // Close the child element being read: its end
                    // chunk offset is what the editor splices to.
                    componentStack.lastOrNull()?.currentFilter?.let { filter ->
                        val open = filter.openChild
                        if (open != null && open.kind == name) {
                            filter.children.add(open.build(pos))
                            filter.openChild = null
                        }
                    }
                } else if (name == "meta-data") {
                    // Close the meta-data element being read: its
                    // end chunk offset is what the editor splices to.
                    openMeta?.let { fileMeta(it, pos) }
                    openMeta = null
                } else if (name == "application") {
                    // The application element's own end chunk
                    // (v0.1.30): a new meta-data entry is spliced
                    // in right before it.
                    applicationEndPos = pos
                } else if (name == "manifest") {
                    // The manifest element's own end chunk
                    // (v0.1.30): same, for its own meta-data.
                    manifestEndPos = pos
                } else if (name != null && name in MAN_COMPONENT_TYPES) {
                    val builder = componentStack.lastOrNull()
                    if (builder != null && builder.type == name) {
                        componentStack.removeLast()
                        componentsByType.getOrPut(name) { ArrayList() }
                            .add(
                                ManifestComponent(
                                    builder.name, builder.isLauncher,
                                    builder.namePoolIndex,
                                    builder.intentFilters,
                                    builder.metaData,
                                    builder.startPos,
                                    pos,
                                    exported = builder.exported,
                                    exportedDataPos = builder.exportedDataPos
                                )
                            )
                    }
                }
            }
            MAN_CHUNK_END_NAMESPACE, MAN_CHUNK_RESOURCE_MAP -> {
                // Nothing to record; skip by size.
            }
            else -> {
                // Text (0x0104), CDATA (0x0105) and anything else: skip.
            }
        }
        pos += chunkSize
    }

    // A meta-data element whose end tag never came (truncated
    // file) still counts, with endPos -1 — display-only.
    openMeta?.let { fileMeta(it, -1) }
    openMeta = null

    // A component whose end tag never came (truncated file) still counts.
    while (componentStack.isNotEmpty()) {
        val builder = componentStack.removeLast()
        builder.currentFilter?.let { filter ->
            builder.intentFilters.add(filter.build(-1))
            builder.currentFilter = null
        }
        componentsByType.getOrPut(builder.type) { ArrayList() }
            .add(
                ManifestComponent(
                    builder.name, builder.isLauncher,
                    builder.namePoolIndex,
                    builder.intentFilters,
                    builder.metaData,
                    builder.startPos,
                    exported = builder.exported,
                    exportedDataPos = builder.exportedDataPos
                )
            )
    }

    val groups = ArrayList<ManifestGroup>()
    for (type in MAN_COMPONENT_TYPES) {
        val list = componentsByType[type]
        if (!list.isNullOrEmpty()) {
            groups.add(ManifestGroup(MAN_COMPONENT_LABELS[type] ?: type, list))
        }
    }
    val basic = ManifestBasic(
        packageName = packageName,
        versionName = versionName,
        versionCode = versionCode,
        minSdkVersion = minSdkVersion,
        targetSdkVersion = targetSdkVersion,
        compileSdkVersion = compileSdkVersion,
        appLabel = appLabel,
        debuggable = debuggable,
        packagePoolIndex = packagePoolIndex,
        versionNamePoolIndex = versionNamePoolIndex,
        appLabelPoolIndex = appLabelPoolIndex,
        versionCodeDataPos = versionCodeDataPos,
        minSdkDataPos = minSdkDataPos,
        targetSdkDataPos = targetSdkDataPos,
        compileSdkDataPos = compileSdkDataPos,
        debuggableDataPos = debuggableDataPos
    )
    val permissionList = permissions.entries.sortedBy { it.key }
        .map { ManifestPermission(it.key, it.value) }
    return Triple(
        ManifestData(
            basic, permissionList, groups,
            applicationMetaData, manifestMetaData,
            applicationStartPos = applicationStartPos,
            applicationEndPos = applicationEndPos,
            manifestStartPos = manifestStartPos,
            manifestEndPos = manifestEndPos
        ),
        pool, poolStart
    )
}

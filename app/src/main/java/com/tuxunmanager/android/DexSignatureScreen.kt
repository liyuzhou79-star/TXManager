package com.tuxunmanager.android

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** One signature target: which method, its name and class, and
 *  its old return type and parameters as raw descriptors. The
 *  name never changes here — only the types. */
data class DexSignatureTarget(
    val methodIndex: Int,
    val methodName: String,
    val classDescriptor: String,
    val oldReturnType: String,
    val oldParamTypes: List<String>
)

/** What the signature page loads about its target: the proto
 *  table as (return descriptor, parameter descriptors) per proto
 *  (for the reuse check), the descriptor-to-type-index map, the
 *  pool value set (for the shorty check), the sibling signatures
 *  of the same class (for the collision check), and the flags the
 *  validator needs. */
private data class DexSignatureInfo(
    val protoKeys: List<Pair<String, List<String>>>,
    val typeIndices: Map<String, Int>,
    val poolValues: Set<String>,
    val siblingSignatures: List<Pair<String, String>>,
    val protoRefCount: Int,
    val hasDebugInfo: Boolean,
    val hasParamAnnotations: Boolean,
    val protoSorted: Boolean,
    // v0.1.44: whether the type table is sorted — a new type can
    // only be inserted into a sorted table.
    val typesSorted: Boolean,
    val poolSorted: Boolean,
    val hasMap: Boolean
)

/** Change one method's signature inside an extracted dex working
 *  copy (v0.1.43, new types v0.1.44): parameters and return type
 *  only, never the name. The save path is the
 *  editDexMethodSignature machinery (a type that is not in the
 *  dex yet is inserted at its sorted position first, then reuse
 *  the proto when it exists, insert a new proto record at its
 *  sorted position when it does not, append a type_list and
 *  insert a missing shorty as needed, and delete the old proto
 *  when nothing references it any more), verified by re-reading;
 *  the caller reloads its list when [onSaved] fires. An illegal
 *  or colliding new signature is refused before anything is
 *  written, and the save button stays disabled until the
 *  signature is valid. */
@Composable
fun DexSignatureScreen(
    dexFile: File,
    entryName: String,
    target: DexSignatureTarget,
    onBack: () -> Unit,
    onSaved: () -> Unit
) {
    var returnText by remember {
        mutableStateOf(descriptorToJava(target.oldReturnType))
    }
    var paramTexts by remember {
        mutableStateOf(target.oldParamTypes.map { descriptorToJava(it) })
    }
    var saving by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val saveScope = rememberCoroutineScope()
    val oldReturnText = descriptorToJava(target.oldReturnType)
    val oldParamTexts = target.oldParamTypes.map { descriptorToJava(it) }

    val info by produceState<DexSignatureInfo?>(
        initialValue = null,
        key1 = dexFile,
        key2 = target.methodIndex
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                DexFile.open(dexFile).use { dex ->
                    val protoIndex = dex.methodProtoIndex(target.methodIndex)
                    DexSignatureInfo(
                        protoKeys = (0 until dex.protoCount).map {
                            dex.protoReturnType(it) to dex.protoParamDescriptors(it)
                        },
                        typeIndices = (0 until dex.typeCount)
                            .associate { dex.typeAt(it) to it },
                        poolValues = dex.allStrings().toSet(),
                        siblingSignatures = dex
                            .methodIndicesOfClass(target.classDescriptor)
                            .filter { it != target.methodIndex }
                            .map { dex.methodName(it) to dex.methodProtoSig(it) },
                        protoRefCount = dex.protoRefCount(protoIndex),
                        hasDebugInfo = dex.methodHasDebugInfo(target.methodIndex),
                        hasParamAnnotations =
                            dex.methodHasParamAnnotations(target.methodIndex),
                        protoSorted = dex.protosSorted(),
                        typesSorted = dex.typesSorted(),
                        poolSorted = dex.poolSorted(),
                        hasMap = dex.hasMap
                    )
                }
            } catch (_: Exception) {
                null
            }
        }
    }

    // Changed means the descriptors differ, not the text: typing
    // "String" where the old type shows "java.lang.String" is the
    // same type, and saving it would record a change that never
    // happened. While the text does not convert yet, fall back to
    // the text comparison (save stays disabled by the validation
    // error either way).
    // v0.1.97: pass the dex's known types once loaded, so a dotted
    // inner-class name converts to the nested class the dex has
    // ("java.util.Map.Entry" -> "Ljava/util/Map$Entry;") instead of
    // a phantom top-level type. While info is still loading the
    // plain slash form is used, as before.
    val knownTypes = info?.typeIndices?.keys
    val newReturnDescEarly = javaToDescriptor(returnText, knownTypes)
    val newParamDescsEarly = paramTexts.map { javaToDescriptor(it, knownTypes) }
    val changed = if (newReturnDescEarly != null &&
        newParamDescsEarly.all { it != null }
    ) {
        newReturnDescEarly != target.oldReturnType ||
            newParamDescsEarly != target.oldParamTypes
    } else {
        returnText != oldReturnText || paramTexts != oldParamTexts
    }

    // Live validation: convert the Java-style texts to
    // descriptors first. A blank text is EMPTY_TYPE; a text that
    // is not a Java type at all is INVALID_DESCRIPTOR — both are
    // decided here, before the descriptor validator runs, so a
    // garbage return type on a constructor reports the format,
    // not the constructor rule.
    val loaded = info
    val newReturnDesc = newReturnDescEarly
    val newParamDescs = newParamDescsEarly
    val conversionProblem = when {
        returnText.isBlank() || paramTexts.any { it.isBlank() } ->
            DexSignatureProblem.EMPTY_TYPE
        newReturnDesc == null || newParamDescs.any { it == null } ->
            DexSignatureProblem.INVALID_DESCRIPTOR
        else -> null
    }
    val problem = if (conversionProblem != null) {
        conversionProblem
    } else if (loaded != null) {
        val ret = newReturnDesc!!
        val params = newParamDescs.map { it!! }
        validateDexSignature(
            methodName = target.methodName,
            newReturnType = ret,
            newParamTypes = params,
            oldParamCount = target.oldParamTypes.size,
            newReturnIdx = loaded.typeIndices[ret] ?: -1,
            newParamIdx = params.map { loaded.typeIndices[it] ?: -1 },
            siblingSignatures = loaded.siblingSignatures,
            hasDebugInfo = loaded.hasDebugInfo,
            hasParamAnnotations = loaded.hasParamAnnotations,
            protoSorted = loaded.protoSorted,
            typesSorted = loaded.typesSorted,
            poolSorted = loaded.poolSorted,
            hasMap = loaded.hasMap,
            targetProtoExists = loaded.protoKeys.any {
                it.first == ret && it.second == params
            },
            targetTypeListExists = params.isEmpty() ||
                loaded.protoKeys.any { it.second == params },
            shortyExists = loaded.poolValues.contains(dexShortyOf(ret, params)),
            // v0.1.44: a new type also needs its descriptor string
            // in the pool (unless it is already there).
            needsPoolInsert = (listOf(ret) + params).any {
                loaded.typeIndices[it] == null && !loaded.poolValues.contains(it)
            }
        )
    } else {
        null
    }
    val problemRes = when (problem) {
        DexSignatureProblem.EMPTY_TYPE -> R.string.dex_signature_error_empty
        DexSignatureProblem.INVALID_DESCRIPTOR ->
            R.string.dex_signature_error_invalid
        DexSignatureProblem.VOID_PARAMETER ->
            R.string.dex_signature_error_void_param
        DexSignatureProblem.TOO_MANY_PARAMS ->
            R.string.dex_signature_error_too_many
        DexSignatureProblem.TYPE_UNSORTED ->
            R.string.dex_signature_error_type_unsorted
        DexSignatureProblem.COLLISION ->
            R.string.dex_signature_error_collision
        DexSignatureProblem.INIT_RETURN ->
            R.string.dex_signature_error_init_return
        DexSignatureProblem.CLINIT ->
            R.string.dex_signature_error_clinit
        DexSignatureProblem.DEBUG_INFO ->
            R.string.dex_signature_error_debug
        DexSignatureProblem.PARAM_ANNOTATIONS ->
            R.string.dex_signature_error_param_annotations
        DexSignatureProblem.PROTO_UNSORTED ->
            R.string.dex_signature_error_proto_unsorted
        DexSignatureProblem.POOL_UNSORTED ->
            R.string.dex_signature_error_pool_unsorted
        DexSignatureProblem.NO_MAP ->
            R.string.dex_signature_error_no_map
        null -> null
    }

    fun tryLeave() {
        if (saving) return
        if (changed) showDiscard = true else onBack()
    }
    // System back must not skip the discard check or the edit page.
    BackHandler(enabled = true) { tryLeave() }

    // What saving will create: a proto record when no proto has
    // the new signature, a type_list when the parameter list is
    // new, a shorty string when it is not in the pool yet.
    val createParts = ArrayList<String>()
    val createNote = if (loaded != null && newReturnDesc != null &&
        newParamDescs.all { it != null }
    ) {
        val ret = newReturnDesc
        val params = newParamDescs.map { it!! }
        // v0.1.44: one note item per type that is not in the dex
        // yet — it will be created on save.
        for (desc in (listOf(ret) + params)
            .filter { loaded.typeIndices[it] == null }.distinct()
        ) {
            createParts.add(
                context.getString(
                    R.string.dex_signature_new_type, descriptorToJava(desc)
                )
            )
        }
        if (!loaded.protoKeys.any { it.first == ret && it.second == params }) {
            createParts.add(context.getString(R.string.dex_signature_new_proto))
        }
        if (params.isNotEmpty() &&
            !loaded.protoKeys.any { it.second == params }
        ) {
            createParts.add(context.getString(R.string.dex_signature_new_typelist))
        }
        if (!loaded.poolValues.contains(dexShortyOf(ret, params))) {
            createParts.add(context.getString(R.string.dex_signature_new_shorty))
        }
        createParts.isNotEmpty()
    } else {
        false
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.dex_signature_title),
            onBack = { tryLeave() },
            actions = {
                IconButton(
                    onClick = {
                        val ret = newReturnDesc ?: return@IconButton
                        val params = newParamDescs.map { it ?: return@IconButton }
                        saving = true
                        errorMessage = null
                        saveScope.launch(Dispatchers.IO) {
                            try {
                                backupDexFile(dexFile)
                                // editDexMethodSignature
                                // re-validates before writing, so a
                                // stale check in the UI can never
                                // write a bad signature.
                                editDexMethodSignature(
                                    dexFile,
                                    target.methodIndex,
                                    ret,
                                    params
                                )
                                // Record the change for the repack
                                // change list (v0.1.39). Recording
                                // must never fail the save itself.
                                try {
                                    val oldSig = "(" +
                                        target.oldParamTypes.joinToString("") +
                                        ")" + target.oldReturnType
                                    val newSig = "(" +
                                        params.joinToString("") + ")" + ret
                                    recordRepackChange(
                                        dexChangesFile(dexFile),
                                        RepackChange(
                                            RepackFile.DEX,
                                            "$entryName:${target.methodIndex}",
                                            context.getString(
                                                R.string.dex_signature_title
                                            ),
                                            target.methodName + oldSig,
                                            target.methodName + newSig
                                        )
                                    )
                                } catch (_: Exception) {
                                }
                                withContext(Dispatchers.Main) { onSaved() }
                            } catch (_: Exception) {
                                withContext(Dispatchers.Main) {
                                    errorMessage = R.string.arsc_edit_failed
                                    saving = false
                                }
                            }
                        }
                    },
                    enabled = changed && loaded != null && problem == null && !saving
                ) {
                    Icon(
                        Icons.Filled.Save, stringResource(R.string.save),
                        // v0.1.85: dim when disabled, like
                        // EditorBarIcon — a fixed white tint stays
                        // white when the button is disabled, so it
                        // looked tappable with nothing changed.
                        tint = if (changed && loaded != null && problem == null && !saving) {
                            Color.White
                        } else {
                            Color.White.copy(alpha = 0.38f)
                        }
                    )
                }
            }
        )
        val scroll = rememberScrollState()
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(scroll)
                .padding(12.dp)
        ) {
            Text(
                text = stringResource(R.string.dex_signature_original),
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = descriptorToJava(target.oldReturnType) + " " +
                    target.methodName + "(" +
                    target.oldParamTypes.joinToString(", ") { descriptorToJava(it) } +
                    ")",
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.dex_signature_return_type),
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            TextField(
                value = returnText,
                onValueChange = { returnText = it },
                placeholder = { Text(stringResource(R.string.dex_signature_return_hint)) },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = MtBlue,
                    unfocusedIndicatorColor = MtBlue
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.dex_signature_params),
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            paramTexts.forEachIndexed { i, paramText ->
                key(i) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TextField(
                            value = paramText,
                            onValueChange = { newValue ->
                                paramTexts = paramTexts.toMutableList()
                                    .also { it[i] = newValue }
                            },
                            singleLine = true,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = MtBlue,
                                unfocusedIndicatorColor = MtBlue
                            ),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "×",
                            fontSize = 20.sp,
                            color = MtBlue,
                            modifier = Modifier
                                .padding(start = 8.dp)
                                // v0.1.100: 12dp padding BEFORE
                                // clickable, so the whole 48dp-tall
                                // strip takes taps — before, only
                                // the glyph itself (~13x27dp) did.
                                .padding(12.dp)
                                .clickable {
                                    paramTexts = paramTexts.toMutableList()
                                        .also { it.removeAt(i) }
                                }
                        )
                    }
                }
            }
            if (paramTexts.size < 32) {
                Text(
                    text = stringResource(R.string.dex_signature_add_param),
                    fontSize = 13.sp,
                    color = MtBlue,
                    modifier = Modifier
                        // v0.1.100: vertical padding BEFORE
                        // clickable, like MtLoadMore — before, only
                        // the top 8dp + one line of text (~25dp
                        // tall) took taps.
                        .padding(vertical = 12.dp)
                        .clickable {
                            paramTexts = paramTexts + ""
                        }
                )
            }
            // A shared proto is not touched: only this method
            // moves to the new signature.
            if (loaded != null && loaded.protoRefCount > 1) {
                Text(
                    text = stringResource(
                        R.string.dex_signature_shared_proto,
                        loaded.protoRefCount
                    ),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (createNote) {
                Text(
                    text = stringResource(
                        R.string.dex_signature_create_note,
                        createParts.joinToString(
                            stringResource(R.string.list_separator)
                        )
                    ),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            val problemText = problemRes
            if (problemText != null) {
                Text(
                    text = stringResource(problemText),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            val error = errorMessage
            if (error != null) {
                Text(
                    text = stringResource(error),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (saving) {
                MtSquareProgress(null, Modifier.padding(top = 16.dp))
            }
        }
    }

    if (showDiscard) {
        MtDialog(
            onDismiss = { showDiscard = false },
            title = stringResource(R.string.arsc_edit_discard_title),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { showDiscard = false }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.arsc_edit_discard)) {
                    if (!saving) { showDiscard = false; onBack() }
                }
            }
        ) {
            Text(
                text = stringResource(R.string.arsc_edit_discard_text),
                fontSize = 14.sp
            )
        }
    }
}

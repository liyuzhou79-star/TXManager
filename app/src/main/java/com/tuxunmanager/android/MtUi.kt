package com.tuxunmanager.android

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import kotlin.math.roundToInt

/** MT's plain blue text, used for every dialog / bar button instead
 *  of the big rounded capsule buttons. */
val MtBlue = Color(0xFF1E88E5)

/** MT's dark top bar colour. */
val MtTopBar = Color(0xFF212121)
val MtTopBarSub = Color(0xFFBDBDBD)

/** MT's selected-row blue (sampled from frame_020: #66C1DE). */
val MtSelected = Color(0xFF66C1DE)

/** MT's prompt-bar background. */
private val MtSnackBg = Color(0xFF323232)

/** MT's dark top bar, two lines (title + subtitle), 84dp: measured
 *  from screenshots 5984/5985/5986 (dark region to ~238 image px,
 *  minus the status bar). The first study's 48dp only measured the
 *  text rows and was wrong. */
@Composable
fun MtTopBarTwoLine(
    title: String,
    subtitle: String,
    onBack: () -> Unit,
    actions: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MtTopBar)
            .statusBarsPadding()
            .height(84.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                stringResource(R.string.back_history),
                tint = Color.White
            )
        }
        Column(Modifier.weight(1f)) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 17.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                color = MtTopBarSub,
                fontSize = 11.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        actions()
    }
}

/** MT's dark top bar, one line (title only), 56dp: same height as
 *  the text editor's icon bar (v0.1.13, measured from frame_080). */
@Composable
fun MtTopBarOneLine(
    title: String,
    onBack: () -> Unit,
    actions: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MtTopBar)
            .statusBarsPadding()
            .height(56.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                stringResource(R.string.back_history),
                tint = Color.White
            )
        }
        Text(
            text = title,
            color = Color.White,
            fontSize = 17.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        actions()
    }
}

/** MT-style plain blue text button: no background, no border,
 *  no capsule. */
@Composable
fun MtTextButton(text: String, enabled: Boolean = true, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        enabled = enabled,
        colors = ButtonDefaults.textButtonColors(contentColor = MtBlue),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(
            horizontal = 8.dp, vertical = 4.dp
        )
    ) {
        Text(text)
    }
}

/** The small selection circle at the head of a batch-editable row
 *  (v0.1.70): an empty grey circle when unselected, a blue circle
 *  with a white tick when selected. Shared by the arsc, manifest
 *  and dex pages so the three batch selections look the same. */
@Composable
fun BatchSelectCircle(
    selected: Boolean,
    onToggle: () -> Unit
) {
    Icon(
        imageVector = if (selected) {
            Icons.Filled.CheckCircle
        } else {
            Icons.Outlined.RadioButtonUnchecked
        },
        contentDescription = null,
        tint = if (selected) {
            MtBlue
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        // v0.1.81: padding BEFORE clickable, so the whole 24dp
        // (20dp glyph + 2dp ring) takes taps — before, the 2dp
        // ring around the glyph was dead and a tap landing there
        // fell through to the row underneath (in select mode the
        // row toggles anyway; outside select mode it opened the
        // single edit page instead of selecting).
        modifier = Modifier
            .padding(2.dp)
            .size(20.dp)
            .clickable(onClick = onToggle)
    )
}

/** MT-style dialog: white card, square corners + thin outline,
 *  blue-underline input, plain blue text buttons (cancel on the left,
 *  actions on the right). No rounded corners, no animation. */
@Composable
fun MtDialog(
    onDismiss: () -> Unit,
    title: String,
    leftButton: @Composable RowScope.() -> Unit,
    rightButtons: @Composable RowScope.() -> Unit,
    content: @Composable () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RectangleShape,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(12.dp))
                content()
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row { leftButton() }
                    Row { rightButtons() }
                }
            }
        }
    }
}

/** MT-style search field: plain text, transparent background, blue
 *  underline, magnifier on the left, clear on the right. No rounded
 *  outline box. */
@Composable
fun MtSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier,
    onSearch: (() -> Unit)? = null
) {
    Column(modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Filled.Search, null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurface
                ),
                keyboardOptions = KeyboardOptions(
                    imeAction = if (onSearch != null) ImeAction.Search else ImeAction.Default
                ),
                keyboardActions = KeyboardActions(
                    onSearch = { onSearch?.invoke() }
                ),
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp),
                decorationBox = { inner ->
                    Box {
                        if (value.isEmpty()) {
                            Text(
                                text = hint,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                        inner()
                    }
                }
            )
            if (value.isNotEmpty()) {
                IconButton(
                    onClick = { onValueChange("") },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        Icons.Filled.Close, stringResource(R.string.cancel),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
        Box(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .height(1.dp)
                .background(MtBlue)
        )
    }
}

/** One expandable group header: 15sp title, grey count on the
 *  right, chevron on the left. */
@Composable
fun MtGroupHeader(
    title: String,
    countText: String?,
    expanded: Boolean,
    onClick: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp)
            // v0.1.81: padding BEFORE clickable, so the whole row
            // (not just the text line) takes taps — before, the
            // 10dp strips above and below the header were dead.
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            if (expanded) Icons.Filled.KeyboardArrowDown
            else Icons.Filled.KeyboardArrowRight,
            null,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = title,
            fontSize = 15.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            // v0.1.89: weight BEFORE the count, so a very long
            // title (a 100-char dex package name) truncates with
            // an ellipsis instead of pushing the count off-screen
            // — before, the title had no weight and no maxLines,
            // so it wrapped to the full row width and the Spacer
            // got 0. fill = false keeps short titles looking
            // exactly the same.
            modifier = Modifier
                .padding(start = 4.dp)
                .weight(1f, fill = false)
        )
        Spacer(Modifier.weight(1f))
        if (countText != null) {
            Text(
                text = countText,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/** "Load more": centred plain blue text. */
@Composable
fun MtLoadMore(text: String, onClick: () -> Unit) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            // v0.1.81: padding BEFORE clickable, so the whole row
            // takes taps — before, the 12dp strips above and below
            // the text were dead.
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, fontSize = 14.sp, color = MtBlue)
    }
}

/** One small grey statistics line under a search field. */
@Composable
fun MtSummaryLine(text: String) {
    Text(
        text = text,
        fontSize = 11.sp,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}

/** One prompt-bar state: plain text plus an optional blue action
 *  ("撤销"). A plain message hides itself after 3s, one with an
 *  action after 5s; tapping the action clears the bar first, then
 *  runs. */
data class MtSnack(
    val text: String,
    val actionText: String? = null,
    val onAction: (() -> Unit)? = null,
    val durationMs: Long = 3000L
)

/** MT-style prompt bar: dark square strip, white text, optional
 *  blue action. Appears and disappears instantly, no animation,
 *  no rounded pill, no shadow. */
@Composable
fun MtSnackbar(snack: MtSnack?, onDismiss: () -> Unit) {
    val current = snack ?: return
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MtSnackBg)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = current.text,
            color = Color.White,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
        val action = current.actionText
        if (action != null) {
            MtTextButton(action) {
                onDismiss()
                current.onAction?.invoke()
            }
        }
    }
}

/** Square thin progress bar: blue fill on a light-grey track.
 *  [fraction] null means indeterminate: a 40%-wide bar slides
 *  left and right (a loading indicator, not a page transition). */
@Composable
fun MtSquareProgress(fraction: Float?, modifier: Modifier = Modifier) {
    val track = Color(0xFFE0E0E0)
    if (fraction != null) {
        Box(modifier.fillMaxWidth().height(4.dp).background(track)) {
            Box(
                Modifier
                    .fillMaxWidth(fraction.coerceIn(0f, 1f))
                    .height(4.dp)
                    .background(MtBlue)
            )
        }
    } else {
        val infinite = rememberInfiniteTransition(label = "mt-progress")
        val pos = infinite.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(1200),
                repeatMode = RepeatMode.Reverse
            ),
            label = "mt-progress-pos"
        ).value
        BoxWithConstraints(modifier.fillMaxWidth().height(4.dp).background(track)) {
            val barWidth = maxWidth * 0.4f
            val travel = maxWidth - barWidth
            Box(
                Modifier
                    .width(barWidth)
                    .height(4.dp)
                    .background(MtBlue)
                    .offset {
                        IntOffset((pos * travel.toPx()).roundToInt(), 0)
                    }
            )
        }
    }
}

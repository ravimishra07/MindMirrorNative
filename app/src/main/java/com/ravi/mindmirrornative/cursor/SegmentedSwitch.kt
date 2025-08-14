package com.ravi.mindmirrornative.cursor

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.ravi.mindmirror.android.ui.components.common.Surfaces
import com.ravi.mindmirrornative.components.common.Dimens
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme

/**
 * Simple pill-styled segmented control intended for short discrete options.
 * - Stays consistent with the app's card/pill styling and color tokens.
 */
@Composable
fun SegmentedSwitch(
    options: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val inactiveBg = Color(0xFF1F2937) // same family as borders/neutral pills used in components
    val inactiveFg = Color(0xFF9CA3AF)
    val activeBg = MaterialTheme.colorScheme.tertiary
    val activeFg = MaterialTheme.colorScheme.onPrimary

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(Dimens.md),
        verticalAlignment = Alignment.CenterVertically
    ) {
        options.forEachIndexed { index, label ->
            val isActive = index == selectedIndex
            Row(
                modifier = Modifier
                    .clip(Dimens.shapePill)
                    .background(if (isActive) activeBg else inactiveBg)
                    .clickable { onSelected(index) }
                    .padding(horizontal = Dimens.lg, vertical = Dimens.sm),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label,
                    color = if (isActive) activeFg else inactiveFg,
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
private fun PreviewSegmentedSwitch_ThreeOptions() {
    MindMirrorNativeTheme(darkTheme = true) {
        var selected by remember { mutableStateOf(1) }
        SegmentedSwitch(
            options = listOf("Poor", "Okay", "Refreshed"),
            selectedIndex = selected,
            onSelected = { selected = it },
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = false)
@Composable
private fun PreviewSegmentedSwitch_TwoOptions() {
    MindMirrorNativeTheme(darkTheme = true) {
        var selected by remember { mutableStateOf(0) }
        Column(modifier = Modifier.padding(16.dp)) {
            SegmentedSwitch(
                options = listOf("No", "Yes"),
                selectedIndex = selected,
                onSelected = { selected = it }
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Selected: ${'$'}selected",
                color = Color(0xFFE5E7EB),
                fontSize = 14.sp
            )
        }
    }
}



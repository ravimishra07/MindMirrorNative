package com.ravi.mindmirrornative.cursor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.ravi.mindmirror.android.ui.components.common.AppCard
import com.ravi.mindmirrornative.components.common.Dimens
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme

/**
 * Sleep logging card matching the provided design using existing building blocks.
 */
@Composable
fun SleepCard(
    hoursLabel: String = "Hours",
    hours: String = "7h 30m",
    qualityOptions: List<String> = listOf("Poor", "Okay", "Refreshed"),
    selectedQualityIndex: Int = 1,
    onQualityChanged: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selected by remember { mutableStateOf(selectedQualityIndex.coerceIn(0, qualityOptions.lastIndex)) }

    AppCard(modifier = modifier.padding(horizontal = 12.dp)) {
        Column {
            Text(
                text = "Sleep",
                color = Color(0xFFE5E7EB),
                fontSize = 22.sp
            )
            Spacer(Modifier.height(Dimens.sm))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left: Hours column
                Column(horizontalAlignment = Alignment.Start) {
                    // Parse hours string like "7h 30m" for the SleepHours composable
                    val parts = hours.lowercase().replace("m", "").split("h").map { it.trim() }
                    val h = parts.getOrNull(0)?.toIntOrNull() ?: 0
                    val m = parts.getOrNull(1)?.toIntOrNull() ?: 0
                    SleepHours(hours = h, minutes = m, label = hoursLabel)
                }

                // Right: Quality segmented control
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Quality", color = Color(0xFF9CA3AF), fontSize = 16.sp)
                    Spacer(Modifier.height(Dimens.sm))
                    SegmentedSwitch(
                        options = qualityOptions,
                        selectedIndex = selected,
                        onSelected = {
                            selected = it
                            onQualityChanged(it)
                        }
                    )
                }
            }
        }

    }
}

@Preview(showBackground = false)
@Composable
private fun PreviewSleepCard_Default() {
    MindMirrorNativeTheme(darkTheme = true) {
        SleepCard(
            hoursLabel = "Hours",
            hours = "6h 05m",
            selectedQualityIndex = 2,
            qualityOptions = listOf("Poor", "Okay", "Refreshed"),
            onQualityChanged = {}
        )
    }
}

@Preview(showBackground = false)
@Composable
private fun PreviewSleepCard_Custom() {
    MindMirrorNativeTheme(darkTheme = true) {
        SleepCard(
            hoursLabel = "Hours",
            hours = "6h 05m",
            selectedQualityIndex = 2,
            qualityOptions = listOf("Poor", "Okay", "Refreshed"),
            onQualityChanged = {}
        )
    }
}



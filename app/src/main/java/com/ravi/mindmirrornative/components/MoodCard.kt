package com.ravi.mindmirrornative.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.ravi.mindmirror.android.ui.components.common.AppCard
import com.ravi.mindmirrornative.components.common.Dimens
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme
import com.ravi.mindmirrornative.ui.theme.TextColors
import com.ravi.mindmirrornative.ui.theme.PrimaryColors
import com.ravi.mindmirrornative.ui.theme.CardColors
import com.ravi.mindmirrornative.ui.theme.UtilityColors

/** Mood selection card with 10-step scale and emojis row */
@Composable
fun MoodCard(
    title: String,
    current: Int,
    onChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    AppCard(modifier = modifier) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(text = title, color = TextColors.Muted, fontSize = 16.sp)
            Spacer(Modifier.height(Dimens.lg))
            // Emojis row mock (could be icons in assets later)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf("😞","🙁","😐","🙂","😄").forEach { e ->
                    Text(e, fontSize = 18.sp)
                }
            }
            Spacer(Modifier.height(Dimens.sm))
            // 10 buttons 1..10
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(Dimens.sm)) {
                (1..10).forEach { i ->
                    val bg = if (i == current) PrimaryColors.BlueVariant else CardColors.Border
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(Dimens.shapeMd)
                            .background(bg)
                            .clickable { onChange(i) }
                            .padding(vertical = Dimens.md),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) { Text(i.toString(), color = UtilityColors.White, fontSize = 16.sp) }
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewMoodCard() {
    MindMirrorNativeTheme(darkTheme = true) {
        var value by remember { mutableStateOf(5) }
        MoodCard(title = "Mood at 00:27", current = value, onChange = { value = it })
    }
}

@Preview
@Composable
private fun PreviewMoodCardSelectedHigh() {
    MindMirrorNativeTheme(darkTheme = true) {
        MoodCard(title = "Mood at 12:00", current = 9, onChange = {})
    }
}



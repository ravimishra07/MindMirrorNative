package com.ravi.mindmirrornative.cursor

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.ravi.mindmirrornative.components.common.Dimens
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme

/**
 * Standalone Hours block used in Sleep card.
 * Values based on the provided Figma snippets: label 12sp/16 line-height (#A0AEC0),
 * time text in two sizes with lighter tint (#E6DFEF).
 */
@Composable
fun SleepHours(
    hours: Int,
    minutes: Int,
    modifier: Modifier = Modifier,
    label: String = "Hours",
    numberSizeSp: Int = 18,
    unitSizeSp: Int = 12
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            color = Color(0xFFA0AEC0),
            fontSize = 12.sp,
        )
        Spacer(Modifier.height(Dimens.md))

        val timeText = buildAnnotatedString {
            withStyle(SpanStyle(color = Color(0xFFE6DFEF), fontSize = numberSizeSp.sp, fontWeight = FontWeight.Normal)) {
                append(hours.toString())
            }
            withStyle(SpanStyle(color = Color(0xFFE6DFEF), fontSize = unitSizeSp.sp)) {
                append("h ")
            }
            withStyle(SpanStyle(color = Color(0xFFE6DFEF), fontSize = numberSizeSp.sp, fontWeight = FontWeight.Normal)) {
                append(minutes.toString().padStart(2, '0'))
            }
            withStyle(SpanStyle(color = Color(0xFFE6DFEF), fontSize = unitSizeSp.sp)) {
                append("m")
            }
        }

        Text(text = timeText)
    }
}

@Preview(showBackground = false)
@Composable
private fun PreviewSleepHours_Default() {
    MindMirrorNativeTheme(darkTheme = true) {
        SleepHours(hours = 7, minutes = 30)
    }
}

@Preview(showBackground = false)
@Composable
private fun PreviewSleepHours_Short() {
    MindMirrorNativeTheme(darkTheme = true) {
        SleepHours(hours = 6, minutes = 5)
    }
}



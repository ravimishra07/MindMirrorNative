package com.ravi.mindmirrornative.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ravi.mindmirrornative.components.common.Dimens
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DateChip(
    dateMillis: Long,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    colors: DateChipColors = DateChipDefaults.colors()
) {
    val text = SimpleDateFormat("EEE, dd MMM", Locale.getDefault()).format(Date(dateMillis))
    Row(
        modifier
            .background(brush = colors.background, shape = Dimens.shapePill)
            .border(BorderStroke(1.dp, colors.borderColor), shape = Dimens.shapePill)
            .padding(horizontal = Dimens.lg, vertical = Dimens.sm)
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Dimens.sm)
    ) {
        leadingIcon?.invoke()
        Text(text = text, color = colors.textColor, fontSize = 14.sp)
        trailingIcon?.invoke()
    }
}

data class DateChipColors(
    val background: Brush,
    val borderColor: Color,
    val textColor: Color,
)

object DateChipDefaults {
    fun colors(
        background: Brush = Brush.horizontalGradient(listOf(Color(0xFF6C2BD9), Color(0xFF9333EA))),
        borderColor: Color = Color(0xFF4C1D95),
        textColor: Color = Color(0xFFF5F3FF)
    ): DateChipColors = DateChipColors(background, borderColor, textColor)
}

@Preview
@Composable
private fun PreviewDateChip() {
    MindMirrorNativeTheme(darkTheme = true) {
        DateChip(System.currentTimeMillis())
    }
}

@Preview
@Composable
private fun PreviewDateChipAlt() {
    MindMirrorNativeTheme(darkTheme = true) {
        DateChip(
            System.currentTimeMillis(),
            colors = DateChipDefaults.colors(
                background = Brush.horizontalGradient(listOf(Color(0xFF0EA5E9), Color(0xFF22D3EE))),
                borderColor = Color(0xFF164E63),
                textColor = Color(0xFFE0F2FE)
            )
        )
    }
}



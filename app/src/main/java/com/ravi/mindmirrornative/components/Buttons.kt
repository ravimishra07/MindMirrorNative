package com.ravi.mindmirrornative.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.sp
import com.ravi.mindmirrornative.components.common.Dimens
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme

/** Common pill button that can be transparent and relies on passed icon */
@Composable
fun PillButton(
    text: String,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
    background: Color = Color.Transparent,
    contentColor: Color = Color(0xFFE5E7EB),
    onClick: () -> Unit
) {
    Row(
        modifier
            .background(background, shape = Dimens.shapePill)
            .clickable(onClick = onClick)
            .padding(horizontal = Dimens.lg, vertical = Dimens.sm),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leadingIcon != null) {
            Icon(imageVector = leadingIcon, contentDescription = null, tint = contentColor)
        }
        Text(text = text, color = contentColor, fontSize = 14.sp)
    }
}

@Preview
@Composable
private fun PreviewPillButton() {
    MindMirrorNativeTheme (darkTheme = true) {
        PillButton(text = "Quick log", background = Color(0xFF1F2937)) {}
    }
}

@Preview
@Composable
private fun PreviewPillButtonTransparent() {
    MindMirrorNativeTheme(darkTheme = true) {
        PillButton(text = "Transparent", background = Color.Transparent) {}
    }
}



package com.ravi.mindmirror.android.ui.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.unit.dp
import com.ravi.mindmirrornative.components.common.Dimens

/** Base surfaces with app look (dark slate + subtle border). */
object Surfaces {
    val CardBg = Color(0xFF111827)
    val Border = Color(0xFF1F2937)
}

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    contentPadding: androidx.compose.ui.unit.Dp = Dimens.lg,
    content: @Composable () -> Unit
) {
    Box(
        modifier
            .clip(Dimens.shapeLg)
            .background(Surfaces.CardBg)
            .border(BorderStroke(1.dp, Surfaces.Border), Dimens.shapeLg)
            .padding(contentPadding)
    ) { content() }
}

@Composable
fun AppPill(
    background: Color,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier
            .clip(Dimens.shapePill)
            .background(background)
            .padding(horizontal = Dimens.lg, vertical = Dimens.sm)
    ) { content() }
}



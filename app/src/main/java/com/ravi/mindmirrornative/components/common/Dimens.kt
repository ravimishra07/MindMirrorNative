package com.ravi.mindmirrornative.components.common

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * Centralized spacing and shape tokens for reusable components.
 */
object Dimens {
    // Spacing
    val xxs = 2.dp
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 20.dp

    // Shapes
    val radiusSm = 8.dp
    val radiusMd = 12.dp
    val radiusLg = 16.dp

    val shapeSm: Shape = RoundedCornerShape(radiusSm)
    val shapeMd: Shape = RoundedCornerShape(radiusMd)
    val shapeLg: Shape = RoundedCornerShape(radiusLg)
    val shapePill: Shape = RoundedCornerShape(50)
}



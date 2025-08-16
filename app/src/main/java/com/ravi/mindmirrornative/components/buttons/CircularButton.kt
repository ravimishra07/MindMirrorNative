package com.ravi.mindmirrornative.components.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ravi.mindmirrornative.ui.theme.BackgroundColors

/**
 * Circular button component that matches the design from the image.
 * Features:
 * - Dark circular background (0B0B12)
 * - Subtle shadow for depth
 * - Centered icon with proper sizing
 * - Clickable with optional ripple effect
 */
@Composable
fun CircularButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 50.dp,
    iconSize: Dp = 24.dp,
    backgroundColor: Color = BackgroundColors.DarkVariant,
    iconTint: Color = Color.White,
    enabled: Boolean = true
) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = backgroundColor,
        shadowElevation = 6.dp, // Increased shadow elevation
        tonalElevation = 2.dp, // Added tonal elevation
        onClick = onClick,
        enabled = enabled
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .padding(4.dp), // Added internal padding
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(iconSize),
                tint = iconTint
            )
        }
    }
}

/**
 * Alternative version without click handling for decorative purposes
 */
@Composable
fun CircularButtonStatic(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    iconSize: Dp = 24.dp,
    backgroundColor: Color = Color(0xFF0B0B12),
    iconTint: Color = Color.White
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(iconSize),
            tint = iconTint
        )
    }
}

// Preview with different sizes and states
@Preview(name = "Small Circular Button")
@Composable
fun PreviewCircularButtonSmall() {
    CircularButton(
        icon = Icons.Default.Add,
        onClick = {},
        size = 40.dp,
        iconSize = 20.dp
    )
}

@Preview(name = "Medium Circular Button")
@Composable
fun PreviewCircularButtonMedium() {
    CircularButton(
        icon = Icons.Default.Add,
        onClick = {},
        size = 48.dp,
        iconSize = 24.dp
    )
}

@Preview(name = "Large Circular Button")
@Composable
fun PreviewCircularButtonLarge() {
    CircularButton(
        icon = Icons.Default.Add,
        onClick = {},
        size = 56.dp,
        iconSize = 28.dp
    )
}

@Preview(name = "Static Circular Button")
@Composable
fun PreviewCircularButtonStatic() {
    CircularButtonStatic(
        icon = Icons.Default.Add,
        size = 48.dp,
        iconSize = 24.dp
    )
}

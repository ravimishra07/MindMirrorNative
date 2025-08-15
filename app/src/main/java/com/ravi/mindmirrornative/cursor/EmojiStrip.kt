package com.ravi.mindmirrornative.cursor

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ravi.mindmirrornative.R
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme
import kotlin.math.abs

/**
 * Horizontal strip of the 5 emoji icons (emo_1 .. emo_5) spaced across the width.
 * No other files are touched; this can be dropped into any screen.
 */
@Composable
fun EmojiStrip(
	selectedIndex: Int = -1,
	onSelected: (Int) -> Unit = {},
		modifier: Modifier = Modifier,
		sliderFraction: Float = 0f
) {
	val emojis = listOf(
		R.drawable.emo_1,
		R.drawable.emo_2,
		R.drawable.emo_3,
		R.drawable.emo_4,
		R.drawable.emo_5
	)

	Row(
		modifier = modifier.fillMaxWidth(),
		horizontalArrangement = Arrangement.SpaceBetween,
		verticalAlignment = Alignment.CenterVertically
	) {
			emojis.forEachIndexed { index, resId ->
				val isSelected = index == selectedIndex

				// Proximity-based target scale
				val center = index.toFloat() / (emojis.size - 1).toFloat()
				val distance = abs(sliderFraction.coerceIn(0f, 1f) - center)
				val influenceRadius = 0.28f
				val proximity = ((influenceRadius - distance) / influenceRadius).coerceIn(0f, 1f)
				val targetScale = 1f + 0.4f * (proximity * proximity)
                val animatedScale by animateFloatAsState(
                    targetValue = targetScale,
                    animationSpec = tween(durationMillis = 130, easing = FastOutSlowInEasing),
                    label = "emojiScale"
                )
			Box(
				modifier = Modifier
					.size(56.dp)
					.clip(CircleShape)
					.background(
						if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
						else Color.Transparent
					)
					.clickable { onSelected(index) },
				contentAlignment = Alignment.Center
			) {
				Image(
					painter = painterResource(id = resId),
					contentDescription = null,
						modifier = Modifier
							.size(36.dp)
							.scale(animatedScale)
				)
			}
		}
	}
}

/**
 * Stateful wrapper: manages selection internally so highlight changes on tap
 * without requiring the parent to hold state.
 */
@Composable
fun EmojiStripInteractive(
	modifier: Modifier = Modifier,
	initialSelectedIndex: Int = -1,
	onSelectedChange: (Int) -> Unit = {}
) {
	var selected by remember { mutableStateOf(initialSelectedIndex) }
	EmojiStrip(
		selectedIndex = selected,
		onSelected = { index ->
			selected = index
			onSelectedChange(index)
		},
		modifier = modifier
	)
}

@Preview(showBackground = false)
@Composable
private fun PreviewEmojiStrip_Unselected() {
	MindMirrorNativeTheme(darkTheme = true) {
		EmojiStrip(selectedIndex = 3)
	}
}

@Preview(showBackground = false)
@Composable
private fun PreviewEmojiStrip_Interactive() {
	MindMirrorNativeTheme(darkTheme = true) {
		EmojiStripInteractive(initialSelectedIndex = 2)
	}
}


@Preview(showBackground = false)
@Composable
private fun PreviewEmojiStrip_AnimatedProximity() {
    MindMirrorNativeTheme(darkTheme = true) {
        val transition = rememberInfiniteTransition(label = "fractionTransition")
        val fraction by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1600, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "fractionValue"
        )
        EmojiStrip(selectedIndex = -1, sliderFraction = fraction)
    }
}



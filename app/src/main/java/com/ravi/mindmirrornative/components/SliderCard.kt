package com.ravi.mindmirrornative.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SliderDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.ravi.mindmirrornative.cursor.EmojiStrip
import kotlin.math.roundToInt
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import com.ravi.mindmirrornative.ui.theme.SurfaceColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SliderCard(
    title: String = "How are you feeling?",
    min: Int = 1,
    max: Int = 10,
    initial: Int = 6,
    onValueChanged: (Int) -> Unit = {}
) {
    var value by remember(min, max, initial) { mutableStateOf(initial.coerceIn(min, max)) }

    val textPrimary = Color(0xFFEAF0FF) // light text
    val textSecondary = Color(0xFF94A3B8)
    val trackStart = Color(0xFF1F6FFF)
    val trackEnd = Color(0xFF23B1FF)

    Surface(
        color = SurfaceColors.DarkVariant,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, color = textPrimary, style = MaterialTheme.typography.bodyLarge)
                Text("$value/$max", color = textPrimary, style = MaterialTheme.typography.bodyLarge)
            }

            Spacer(Modifier.height(12.dp))
            // add the specfic view
            val fraction =
                if (max != min) ((value - min).toFloat() / (max - min).toFloat()).coerceIn(
                    0f,
                    1f
                ) else 0f
            EmojiStrip(sliderFraction = fraction)
            Spacer(Modifier.height(12.dp))

            // Labels 1 ... 10 (optional: show only ends)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
//                Text("$min", color = textSecondary, style = MaterialTheme.typography.labelSmall)
                Slider(
                    value = value.toFloat(),
                    onValueChange = { newValue ->
                        val clamped = newValue.coerceIn(min.toFloat(), max.toFloat())
                        value = clamped.roundToInt()
                        onValueChanged(value)
                    },
                    valueRange = min.toFloat()..max.toFloat(),
                    steps = (max - min - 1).coerceAtLeast(0),
                    modifier = Modifier.fillMaxWidth(),
                    colors = SliderDefaults.colors(
                        thumbColor = Color.White,
                        activeTrackColor = Color.Transparent,
                        inactiveTrackColor = Color(0xFF1B2A44)
                    ),
                    thumb = {
                        // Force a circular thumb
                        Box(
                            Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(Color.White)
                        )
                    },
                    track = { state ->
                        // Gradient for the active segment
                        val gradient = Brush.horizontalGradient(listOf(trackStart, trackEnd))

                        // Compute fraction manually: map current value to 0..1
                        val minV = min.toFloat()
                        val maxV = max.toFloat()
                        val current = state.value
                        val fraction = ((current - minV) / (maxV - minV)).coerceIn(0f, 1f)

                        Box(
                            Modifier
                                .height(8.dp)
                                .clip(RoundedCornerShape(999.dp))
                                .background(Color(0xFF0F203A)) // full inactive base
                        ) {
                            Box(
                                Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth()
                                    .background(gradient)
                            )
                        }
                    }

                )
//                Text("$max", color = textSecondary, style = MaterialTheme.typography.labelSmall)
            }


            // Slider


        }
    }
}

@Composable
fun MoodView() {
    val bg = Color(0xFF0E1523)          // dark card
    val textPrimary = Color(0xFFEAF0FF) // light text
    val textSecondary = Color(0xFF94A3B8)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        val icons = listOf(
            Icons.Outlined.Home,
            Icons.Outlined.Insights,
            Icons.Outlined.Settings,
            Icons.Outlined.FavoriteBorder,
            Icons.Outlined.AccountCircle
        )

        icons.forEach { icon ->
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier
                    .weight(1f)        // Equal width for each icon
                    .aspectRatio(1f)   // Make them square
                    .padding(4.dp)     // Optional inner padding
            )
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview
@androidx.compose.runtime.Composable
private fun MoodSliderPreview() {
    Column {
        SliderCard()
        MoodView()
    }

}

@androidx.compose.ui.tooling.preview.Preview(name = "Slider Card Animated", showBackground = true)
@androidx.compose.runtime.Composable
private fun PreviewSliderCardAnimated() {
    val min = 1
    val max = 10
    val transition = rememberInfiniteTransition(label = "sliderCardAnim")
    val fraction by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "fraction"
    )
    val animatedValue = (min + fraction * (max - min)).roundToInt()
    Column {
        SliderCard(initial = animatedValue, min = min, max = max)
    }
}
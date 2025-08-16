package com.ravi.mindmirrornative.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ravi.mindmirrornative.ui.theme.GradientColors
import com.ravi.mindmirrornative.ui.theme.PrimaryColors
import com.ravi.mindmirrornative.ui.theme.SurfaceColors
import com.ravi.mindmirrornative.ui.theme.UtilityColors

@Composable
fun DateCard(
    date: String,
    day: String,
    isSelected: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val backgroundColor = if (isSelected) {
        Brush.verticalGradient(
            colors = listOf(
                GradientColors.DateBlue,
                GradientColors.DatePurple
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(SurfaceColors.DarkVariant, SurfaceColors.DarkVariant)
        )
    }
    
    if (onClick != null) {
        Surface(
            modifier = modifier,
            shape = RoundedCornerShape(20.dp),
            color = Color.Transparent,
            shadowElevation = 8.dp,
            tonalElevation = 4.dp,
            onClick = onClick
        ) {
            Box(
                modifier = Modifier
                    .size(width = 70.dp, height = 85.dp)
                    .background(backgroundColor, RoundedCornerShape(20.dp))
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = date,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = UtilityColors.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = day,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = UtilityColors.White.copy(alpha = 0.9f)
                    )
                }
            }
        }
    } else {
        Box(
            modifier = modifier
                .size(width = 70.dp, height = 85.dp)
                .background(backgroundColor, RoundedCornerShape(20.dp))
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = date,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = UtilityColors.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = day,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = UtilityColors.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
fun DateCardRow(
    dates: List<Pair<String, String>>,
    selectedIndex: Int = 0,
    onDateSelected: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        dates.forEachIndexed { index, (date, day) ->
            DateCard(
                date = date,
                day = day,
                isSelected = index == selectedIndex,
                onClick = { onDateSelected(index) }
            )
        }
    }
}

@Preview
@Composable
fun PreviewDateCards() {
    val sampleDates = listOf(
        "25" to "Wed",
        "26" to "Thu",
        "27" to "Fri",
        "28" to "Sat"
    )
    
    DateCardRow(
        dates = sampleDates,
        selectedIndex = 1,
        onDateSelected = {}
    )
}

@Preview
@Composable
fun PreviewSingleDateCard() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        DateCard(
            date = "25",
            day = "Wed",
            isSelected = true
        )
        DateCard(
            date = "26",
            day = "Thu",
            isSelected = true
        )
    }
}

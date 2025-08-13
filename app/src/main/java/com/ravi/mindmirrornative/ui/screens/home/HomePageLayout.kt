package com.ravi.mindmirror.android.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.ui.graphics.Color
import com.ravi.mindmirrornative.components.DateCard
import com.ravi.mindmirrornative.components.SliderCard
import com.ravi.mindmirrornative.components.Toolbar

@Composable
fun HomePageLayout(
    modifier: Modifier = Modifier,
    onCalendarClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onDateSelected: (Int) -> Unit = {}
) {
    val today = remember { Date() }
    val dayFormat = remember { SimpleDateFormat("EEEE", Locale.getDefault()) }
    val dateFormat = remember { SimpleDateFormat("d MMMM", Locale.getDefault()) }
    
    var selectedDateIndex by remember { mutableStateOf(1) }
    
    val sampleDates = remember {
        listOf(
            "25" to "Wed",
            "26" to "Thu", 
            "27" to "Fri",
            "28" to "Sat",
            "29" to "Sun",
            "30" to "Mon"
        )
    }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 16.dp) // Simple top padding for preview compatibility
    ) {
        Toolbar(
            dayOfWeek = dayFormat.format(today),
            date = dateFormat.format(today),
            onCalendarClick = onCalendarClick,
            onSettingsClick = onSettingsClick
        )
        
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            itemsIndexed(sampleDates) { index, (date, day) ->
                DateCard(
                    date = date,
                    day = day,
                    isSelected = index == selectedDateIndex,
                    onClick = {
                        selectedDateIndex = index
                        onDateSelected(index)
                    }
                )
            }
        }

        SliderCard()
    }
}

@Preview(name = "HomePage Layout", showBackground = true, backgroundColor = 0xFF0B0B12)
@Composable
fun PreviewHomePageLayout() {
    Surface(
        color = Color(0xFF0B0B12)
    ) {
        HomePageLayout(
            onCalendarClick = { /* Handle calendar */ },
            onSettingsClick = { /* Handle settings */ },
            onDateSelected = { /* Handle date selection */ }
        )
    }
}


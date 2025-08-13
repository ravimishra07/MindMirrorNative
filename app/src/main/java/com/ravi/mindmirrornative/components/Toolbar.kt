package com.ravi.mindmirrornative.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ravi.mindmirrornative.components.buttons.CircularButton
import androidx.compose.material3.Surface
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun Toolbar(
    dayOfWeek: String,
    date: String,
    onCalendarClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Group first two items
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircularButton(
                icon = Icons.Default.CalendarToday,
                onClick = onCalendarClick,
                size = 50.dp,
                iconSize = 24.dp
            )

            Spacer(modifier = Modifier.width(8.dp))

            DateHeader(
                dayOfWeek = dayOfWeek,
                date = date
            )
        }

        Spacer(modifier = Modifier.weight(1f)) // Push settings button to end

        CircularButton(
            icon = Icons.Default.Settings,
            onClick = onSettingsClick,
            size = 50.dp,
            iconSize = 24.dp
        )
    }
}

@Composable
fun ToolbarToday(
    onCalendarClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val today = Date()
    val dayFormat = SimpleDateFormat("EEEE", Locale.getDefault())
    val dateFormat = SimpleDateFormat("d MMMM", Locale.getDefault())
    
    Toolbar(
        dayOfWeek = dayFormat.format(today),
        date = dateFormat.format(today),
        onCalendarClick = onCalendarClick,
        onSettingsClick = onSettingsClick,
        modifier = modifier
    )
}

@Preview(name = "Toolbar Preview", showBackground = true, backgroundColor = 0xFF0B0B12)
@Composable
fun PreviewToolbar() {
    Surface(
        color = Color(0xFF0B0B12)
    ) {
        Toolbar(
            dayOfWeek = "Saturday",
            date = "25 September",
            onCalendarClick = {},
            onSettingsClick = {}
        )
    }
}

@Preview(name = "Toolbar Today Preview", showBackground = true, backgroundColor = 0xFF0B0B12)
@Composable
fun PreviewToolbarToday() {
    Surface(
        color = Color(0xFF0B0B12)
    ) {
        ToolbarToday(
            onCalendarClick = {},
            onSettingsClick = {}
        )
    }
}

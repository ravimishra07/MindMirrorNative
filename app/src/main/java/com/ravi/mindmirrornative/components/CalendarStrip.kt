package com.ravi.mindmirrornative.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Week-based horizontally scrollable calendar strip styled to match the design.
 * - Exactly 7 tiles visible (Mon–Sun)
 * - Snaps page-by-page between weeks
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CalendarStrip(
    selectedDay: Long,
    onSelect: (Long) -> Unit,
    modifier: Modifier = Modifier,
    staticWeekdayHeader: Boolean = true,
    weeksEachSide: Int = CalendarTokens.defaultWeeksEachSide,
) {
    val weeks = remember(weeksEachSide) { generateWeeksAroundToday(centerWeeks = 0, weeksEachSide = weeksEachSide) }
    val initialPage = remember(selectedDay) { indexOfWeekContaining(weeks, selectedDay).coerceAtLeast(0) }
    val pagerState = rememberPagerState(initialPage = initialPage, pageCount = { weeks.size })

    Column(modifier = modifier) {
        if (staticWeekdayHeader) {
            WeekdayHeader(modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
        }
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 0.dp)
        ) { page ->
            val weekStart = weeks[page]
            val weekDays = remember(weekStart) { daysOfWeek(weekStart) }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(CalendarTokens.itemSpacing)
            ) {
                weekDays.forEach { day ->
                    Box(modifier = Modifier.weight(1f)) {
                        DayTile(
                            dayMillis = day,
                            selected = day == selectedDay,
                            onClick = { onSelect(day) },
                            modifier = Modifier.fillMaxWidth(),
                            showWeekday = !staticWeekdayHeader
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DayTile(
    dayMillis: Long,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showWeekday: Boolean = true,
) {
    val shape: Shape = CalendarTokens.tileShape
    val numberColor = if (selected) CalendarTokens.onSelection else CalendarTokens.dayNumber

    Surface(
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
        shape = shape,
        modifier = modifier
            .height(CalendarTokens.tileHeight)
            .clip(shape)
            .background(CalendarTokens.tileBackground)
            .border(BorderStroke(1.dp, if (selected) Color.Transparent else CalendarTokens.unselectedBorder), shape)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (showWeekday) {
                Text(
                    text = formatDayOfWeekLetter(dayMillis),
                    color = CalendarTokens.weekdayLabel,
                    fontSize = CalendarTokens.weekdayFontSize,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp
                )
                Spacer(Modifier.height(4.dp))
            } else {
                Spacer(Modifier.height(2.dp))
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = if (selected) {
                    Modifier
                        .size(CalendarTokens.selectionDiameter)
                        .clip(CircleShape)
                        .background(CalendarTokens.selectionBackground)
                } else {
                    Modifier.size(CalendarTokens.selectionDiameter)
                }
            ) {
                Text(
                    text = formatDayOfMonth(dayMillis),
                    color = numberColor,
                    fontSize = CalendarTokens.dayNumberFontSize,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

// region local date helpers (file-private, avoid leaking to other files)
private fun truncateToDayInternal(millis: Long): Long {
    val cal = Calendar.getInstance()
    cal.timeInMillis = millis
    cal.set(Calendar.HOUR_OF_DAY, 0)
    cal.set(Calendar.MINUTE, 0)
    cal.set(Calendar.SECOND, 0)
    cal.set(Calendar.MILLISECOND, 0)
    return cal.timeInMillis
}

private fun startOfWeekMonday(millis: Long): Long {
    val cal = Calendar.getInstance()
    cal.timeInMillis = truncateToDayInternal(millis)
    cal.firstDayOfWeek = Calendar.MONDAY
    while (cal.get(Calendar.DAY_OF_WEEK) != Calendar.MONDAY) {
        cal.add(Calendar.DAY_OF_YEAR, -1)
    }
    return cal.timeInMillis
}

private fun daysOfWeek(weekStart: Long): List<Long> {
    val cal = Calendar.getInstance()
    cal.timeInMillis = weekStart
    return buildList {
        repeat(7) {
            add(cal.timeInMillis)
            cal.add(Calendar.DAY_OF_YEAR, 1)
        }
    }
}

private fun generateWeeksAroundToday(centerWeeks: Int, weeksEachSide: Int): List<Long> {
    val todayWeekStart = startOfWeekMonday(System.currentTimeMillis())
    val startCal = Calendar.getInstance()
    startCal.timeInMillis = todayWeekStart
    startCal.add(Calendar.WEEK_OF_YEAR, -weeksEachSide + centerWeeks)
    return buildList {
        repeat(weeksEachSide * 2 + 1) {
            add(startCal.timeInMillis)
            startCal.add(Calendar.WEEK_OF_YEAR, 1)
        }
    }
}

private fun indexOfWeekContaining(weeks: List<Long>, dayMillis: Long): Int {
    val weekStart = startOfWeekMonday(dayMillis)
    return weeks.indexOfFirst { it == weekStart }
}

private fun formatDayOfWeekLetter(millis: Long): String {
    // Single-letter weekday (M, T, W, ...)
    val sdf = SimpleDateFormat("EEEEE", Locale.getDefault())
    return sdf.format(Date(millis)).first().toString().uppercase(Locale.getDefault())
}

private fun formatDayOfMonth(millis: Long): String =
    SimpleDateFormat("d", Locale.getDefault()).format(Date(millis))
// endregion

@Preview(showBackground = true, backgroundColor = 0xFF0B1220)
@Composable
private fun PreviewCalendarStrip() {
    MindMirrorNativeTheme(darkTheme = true) {
        var selected by remember { mutableStateOf(truncateToDayInternal(System.currentTimeMillis())) }
        CalendarStrip(selectedDay = selected, onSelect = { selected = it }, modifier = Modifier.padding(16.dp), staticWeekdayHeader = true)
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0B1220)
@Composable
private fun PreviewCalendarStripInlineWeekdays() {
    MindMirrorNativeTheme(darkTheme = true) {
        var selected by remember { mutableStateOf(truncateToDayInternal(System.currentTimeMillis())) }
        CalendarStrip(selectedDay = selected, onSelect = { selected = it }, modifier = Modifier.padding(16.dp), staticWeekdayHeader = false)
    }
}

@Composable
private fun WeekdayHeader(modifier: Modifier = Modifier) {
    val letters = weekdayLettersMondayStart()
    val textMuted = Color(0xFF6B7280)
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(CalendarTokens.itemSpacing)) {
        letters.forEach { l ->
            Box(modifier = Modifier.weight(1f)) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(
                        text = l,
                        color = textMuted,
                        fontSize = CalendarTokens.weekdayFontSize,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

private fun weekdayLettersMondayStart(): List<String> {
    val start = startOfWeekMonday(System.currentTimeMillis())
    val cal = Calendar.getInstance()
    cal.timeInMillis = start
    val out = mutableListOf<String>()
    repeat(7) {
        out += formatDayOfWeekLetter(cal.timeInMillis)
        cal.add(Calendar.DAY_OF_YEAR, 1)
    }
    return out
}

// Design tokens and defaults for CalendarStrip
private object CalendarTokens {
    // layout
    val itemSpacing = 8.dp
    val tileHeight = 60.dp
    val selectionDiameter = 24.dp
    val tileShape: Shape = RoundedCornerShape(12.dp)

    // typography
    val weekdayFontSize = 10.sp
    val dayNumberFontSize = 14.sp

    // colors
    val tileBackground = Color(0xFF111827)
    val unselectedBorder = Color(0xFF1F2937)
    val weekdayLabel = Color(0xFF9CA3AF)
    val dayNumber = Color(0xFFE5E7EB)
    val selectionBackground = Color.White
    val onSelection = Color(0xFF111827)

    // data window
    const val defaultWeeksEachSide: Int = 26
}



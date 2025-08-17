package com.ravi.mindmirrornative.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.patrykandpatrick.vico.compose.axis.horizontal.bottomAxis
import com.patrykandpatrick.vico.compose.axis.vertical.startAxis
import com.patrykandpatrick.vico.compose.chart.Chart
import com.patrykandpatrick.vico.compose.chart.line.lineChart
import com.patrykandpatrick.vico.core.entry.entryModelOf
import com.patrykandpatrick.vico.core.entry.entryOf
import com.ravi.mindmirrornative.ui.theme.PrimaryColors
import com.ravi.mindmirrornative.ui.theme.TextColors

@Composable
fun GraphCard() {
    val data = listOf(6f, 4f, 7f, 5f, 7f, 8f, 10f)
    val dates = listOf("Mar 14", "Mar 15", "Mar 16", "Mar 17", "Mar 18", "Mar 19", "Mar 20")
    3
    val chartEntries = data.mapIndexed { index, value ->
        entryOf(index.toFloat(), value)
    }
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Chart(
            chart = lineChart(),
            model = entryModelOf(chartEntries),
            startAxis = startAxis(),
            bottomAxis = bottomAxis(),
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            dates.forEach { date ->
                Text(
                    text = date,
                    color = TextColors.Secondary,
                    fontSize = 12.sp
                )
            }
        }
    }
}

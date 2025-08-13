package com.ravi.mindmirrornative.ui.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ravi.mindmirror.android.ui.components.HomePageLayout

@Composable
fun HomeScreen() {
    Surface(color = Color(0xFF0B0B0F), modifier = Modifier.fillMaxSize()) {
            val scrollState = rememberScrollState()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(16.dp)
            ) {
                HomePageLayout(
                    onCalendarClick = { /* Handle calendar */ },
                    onSettingsClick = { /* Handle settings */ },
                    onDateSelected = { /* Handle date selection */ }
                )
            }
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

package com.ravi.mindmirrornative.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Box
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ravi.mindmirrornative.components.HomePageLayout
import com.ravi.mindmirrornative.ui.theme.TextColors

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Surface(color = Color(0xFF0B0B0F), modifier = Modifier.fillMaxSize()) {
        when (uiState) {
            is HomeUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is HomeUiState.Success -> {
                val metrics = (uiState as HomeUiState.Success).metrics
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    HomePageLayout(
                        onCalendarClick = { /* Handle calendar */ },
                        onSettingsClick = { /* Handle settings */ },
                        onDateSelected = { /* Handle date selection */ }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Metrics: ${metrics.size}",
                        fontSize = 16.sp,
                        color = TextColors.Secondary
                    )
                }
            }
            is HomeUiState.Error -> {
                val message = (uiState as HomeUiState.Error).message
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Error: $message",
                        color = TextColors.Secondary
                    )
                }
            }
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

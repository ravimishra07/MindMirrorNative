package com.ravi.mindmirrornative.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ravi.mindmirrornative.components.EventListItem

@Composable
fun ProfileScreen() {
    Surface(color = Color(0xFF0B0B0F), modifier = Modifier.fillMaxSize()) {
        val titles = listOf(
            "Significant Events/Incidents",
            "Doctor Visits",
            "Medication Changes",
            "New Symptoms",
            "Lifestyle Changes",
            "Sleep Issues",
            "Diet Notes"
        ).shuffled().take(5)

        LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
            items(titles) { title ->
                EventListItem(title = title)
            }
        }
    }
}
@Preview
@Composable
fun ProfilePreview(){
    ProfileScreen()
}

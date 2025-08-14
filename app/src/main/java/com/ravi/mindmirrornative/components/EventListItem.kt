package com.ravi.mindmirrornative.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme

private val BackgroundDark = Color(0xFF0B0B0F)
private val OnDark = Color(0xFFB7B7C5)
private val AccentPurple = Color(0xFF6E56CF)

@Composable
fun EventListItem(
    title: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Column(modifier = modifier.fillMaxWidth()) {
        ListItem(
            leadingContent = {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(AccentPurple, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Warning,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            },
            headlineContent = {
                Text(text = title, color = Color.White, fontWeight = FontWeight.Medium)
            },
            trailingContent = {
                Icon(
                    imageVector = Icons.Outlined.ChevronRight,
                    contentDescription = null,
                    tint = OnDark
                )
            },
            modifier = Modifier
                .clickable(onClick = onClick)
                .padding(horizontal = 12.dp)
        )
        HorizontalDivider(
            modifier = Modifier
                .padding(start = 12.dp, end = 12.dp)
                .fillMaxWidth()
                .height(1.dp),
            thickness = DividerDefaults.Thickness, color = Color(0x14FFFFFF)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0B0B0F)
@Composable
private fun PreviewEventListItem() {
    MindMirrorNativeTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = BackgroundDark) {
            EventListItem(title = "Significant Events/Incidents")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewEventList() {
    val titles = listOf(
        "Significant Events/Incidents",
        "Doctor Visits",
        "Medication Changes",
        "New Symptoms",
        "Lifestyle Changes",
        "Sleep Issues",
        "Diet Notes"
    ).shuffled().take(5)

    MindMirrorNativeTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = BackgroundDark) {
            LazyColumn(
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(titles) { title ->
                    EventListItem(title = title)
                }
            }
        }
    }
}



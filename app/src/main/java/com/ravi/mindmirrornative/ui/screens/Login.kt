package com.ravi.mindmirrornative.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ravi.mindmirrornative.ui.theme.*

@Composable
fun Login() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        BackgroundColors.Dark,
                        BackgroundColors.DarkVariant
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier.fillMaxHeight()
        ) {
            BrandingArea()
            Spacer(modifier = Modifier.weight(1f))
            AuthenticationArea()
        }
    }
}

@Composable
private fun BrandingArea() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        
        AppTitle()
        Spacer(modifier = Modifier.height(8.dp))
        AppSubtitle()
        Spacer(modifier = Modifier.height(48.dp))
        
        FeatureCards()
        Spacer(modifier = Modifier.height(24.dp))
        PageIndicators()
    }
}

@Composable
private fun AuthenticationArea() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GoogleSignInButton()
        Spacer(modifier = Modifier.height(20.dp))
        OtherSignInOptions()
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun AppTitle() {
    Text(
        text = "MindMirror",
        fontSize = 40.sp,
        fontWeight = FontWeight.Bold,
        color = TextColors.Primary,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun AppSubtitle() {
    Text(
        text = "Your mental wellness companion",
        fontSize = 16.sp,
        color = TextColors.Muted,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun FeatureCards() {
    val cardList = getFeatureCardList()
    val listState = rememberLazyListState()
    
    LazyRow(
        state = listState,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        itemsIndexed(cardList) { _, text ->
            FeatureCard(text = text)
        }
    }
}

@Composable
private fun FeatureCard(text: String) {
    Card(
        modifier = Modifier
            .width(320.dp)
            .height(200.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColors.Background
        ),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(28.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontSize = 20.sp,
                color = TextColors.Primary,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun PageIndicators() {
    val listState = rememberLazyListState()
    val cardCount = getFeatureCardList().size
    
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        repeat(cardCount) { index ->
            val isSelected = listState.firstVisibleItemIndex == index
            PageIndicator(isSelected = isSelected)
        }
    }
}

@Composable
private fun PageIndicator(isSelected: Boolean) {
    Box(
        modifier = Modifier
            .padding(6.dp)
            .size(if (isSelected) 12.dp else 8.dp)
            .background(
                color = if (isSelected) PrimaryColors.Blue else TextColors.Muted3,
                shape = CircleShape
            )
    )
}

@Composable
private fun GoogleSignInButton() {
    Button(
        onClick = { },
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = androidx.compose.ui.graphics.Color.White,
            contentColor = androidx.compose.ui.graphics.Color.Black
        ),
        shape = RoundedCornerShape(16.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Google logo placeholder (you can add actual Google icon later)
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        color = androidx.compose.ui.graphics.Color(0xFF4285F4),
                        shape = CircleShape
                    )
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                "Sign in with Google",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun OtherSignInOptions() {
    Text(
        text = "Other sign-in options",
        fontSize = 15.sp,
        color = TextColors.Muted,
        textAlign = TextAlign.Center
    )
}

private fun getFeatureCardList(): List<String> {
    return listOf(
        "Track your daily mood and emotions",
        "Analyze sleep patterns and quality",
        "Get insights and personalized recommendations",
        "Monitor your mental wellness journey"
    )
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    MindMirrorNativeTheme {
        Login()
    }
}

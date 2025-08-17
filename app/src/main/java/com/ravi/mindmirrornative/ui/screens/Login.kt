package com.ravi.mindmirrornative.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import androidx.compose.ui.zIndex
import com.ravi.mindmirrornative.ui.theme.*
import com.ravi.mindmirrornative.R
import kotlin.math.absoluteValue

@Composable
fun Login() {
    Column (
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
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            BrandingArea(modifier = Modifier.weight(0.8f))
            AuthenticationArea(modifier = Modifier.weight(0.2f))
        }
    }
}

@Composable
private fun BrandingArea(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        FeatureCards()
        Spacer(modifier = Modifier.height(8.dp))
        PageIndicators()
    }
}

@Composable
private fun AuthenticationArea(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GoogleSignInButton()
        Spacer(modifier = Modifier.height(24.dp))
        OtherSignInOptions()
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
    val pagerState = rememberPagerState(pageCount = { 3 })
    PlantPager(pagerState = pagerState)
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PlantPager(
    pagerState: PagerState,
    modifier: Modifier = Modifier,
) {
    HorizontalPager(
        state = pagerState,
        pageSpacing = (-10).dp,
        contentPadding = PaddingValues(12.dp),
        modifier = modifier
    ) { page ->
        Box(
            Modifier.fillMaxHeight()
                .graphicsLayer {
                    val pageOffset = (
                            (pagerState.currentPage - page) + pagerState
                                .currentPageOffsetFraction
                            ).absoluteValue
                    val rotationAngle = if (page < pagerState.currentPage) {
                        lerp(start = -10f, stop = 0f, fraction = 1f - pageOffset.coerceIn(0f, 1f))
                    } else {
                        lerp(start = 10f, stop = 0f, fraction = 1f - pageOffset.coerceIn(0f, 1f))
                    }

                    rotationZ = rotationAngle

                    val scale = lerp(
                        start = 0.70f,
                        stop = 1f,
                        fraction = 1f - pageOffset.coerceIn(0f, 1f)
                    )
                    scaleX = scale
                    scaleY = scale
                }
                .zIndex(if (page == pagerState.currentPage) 1f else 0f)
                .size(325.dp, 464.dp)
                .blur(
                    radius = if (page == pagerState.currentPage) 0.dp else 5.dp
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(42.dp))
                    .background(color = CardColors.Background)
            ) {
                Image(
                    painter = painterResource(id = getDrawableResourceId(getFeatureCardList()[page].second)),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
            }
        }
    }
}

@Composable
private fun PageIndicators() {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val cardCount = getFeatureCardList().size
    
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        repeat(cardCount) { index ->
            val isSelected = pagerState.currentPage == index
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
                shape = androidx.compose.foundation.shape.CircleShape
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
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        color = androidx.compose.ui.graphics.Color(0xFF4285F4),
                        shape = androidx.compose.foundation.shape.CircleShape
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

private fun getFeatureCardList(): List<Pair<String, String>> {
    return listOf(
        "Track your daily mood and emotions" to "sam_onb_1",
        "Analyze sleep patterns and quality" to "sam_onb_2",
        "Get insights and personalized recommendations" to "sam_onb_3"
    )
}

private fun getDrawableResourceId(imageName: String): Int {
    return when (imageName) {
        "sam_onb_1" -> R.drawable.sam_onboarding_1
        "sam_onb_2" -> R.drawable.sam_onboarding_2
        "sam_onb_3" -> R.drawable.sam_onboarding_3
        else -> R.drawable.sam_onboarding_1
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    MindMirrorNativeTheme {
        Login()
    }
}

package com.ravi.mindmirrornative.components

import android.graphics.BlurMaskFilter
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ravi.mindmirrornative.ui.theme.MindMirrorNativeTheme

@Composable
fun DateHeader(
    dayOfWeek: String,
    date: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            modifier = Modifier.offset(y = 9.dp),
            text = dayOfWeek,
            style = MaterialTheme.typography.titleSmall.copy(
                fontSize = 16.sp,
                fontWeight = FontWeight.Thin,
                fontFamily = MaterialTheme.typography.headlineMedium.fontFamily,
                shadow = Shadow(
                    color = Color.White.copy(alpha = 0.6f), // glow color
                    offset = Offset(0f, 0f),                // no shift, pure glow
                    blurRadius = 4f                         // softness of glow
                )
            ),
            color = MaterialTheme.colorScheme.outlineVariant,//.copy(alpha = 0.8f),
            letterSpacing = 0.5.sp
        )

        Text(
            text = date,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold
            ),
            color = Color.White.copy(alpha = 0.8f), // slightly transparent for glassy feel
            letterSpacing = 0.3.sp,
            //modifier = Modifier.alpha(0.8f)
        )


    }
}

@Preview(name = "Date Header", showBackground = true, backgroundColor = 0xFF0B0B12)
@Composable
fun PreviewDateHeader() {
    MindMirrorNativeTheme {
        Surface(
            color = Color(0xFF0B0B12)
        ) {
            DateHeader(
                dayOfWeek = "Saturday",
                date = "25 September"
            )
        }
    }
}

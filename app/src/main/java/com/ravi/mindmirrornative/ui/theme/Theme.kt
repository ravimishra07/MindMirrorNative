package com.ravi.mindmirrornative.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
private val AppFontFamily: FontFamily = FontFamily.Default

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun MindMirrorNativeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        darkColorScheme(
            // Main background from image: 0B0B12
            surface = Color(0xFF01030C),
            background = Color(0xFF0B0B12),
            // Card background: slightly lighter than main background
            surfaceVariant = Color(0xFF161626),
            // Primary blue accent from image: 0EA5E9, 2563EB
            primary = Color(0xFF0EA5E9),
            onPrimary = Color(0xFFFFFFFF),
            // Secondary blue: 2F80ED
            secondary = Color(0xFF2F80ED),
            onSecondary = Color(0xFFFFFFFF),
            // Tertiary: 2563EB
            tertiary = Color(0xFF2563EB),
            onTertiary = Color(0xFFFFFFFF),
            // Text colors
            onSurface = Color(0xFFFFFFFF),
            onBackground = Color(0xFFFFFFFF),
            // Additional colors from image
            outline = Color(0xFF79797F),
            outlineVariant = Color(0xFF9CA3AF),
            // Enhanced color scheme for automatic application
            error = Color(0xFFEF4444),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFF7F1D1D),
            onErrorContainer = Color(0xFFFEE2E2),
            inversePrimary = Color(0xFF0EA5E9),
            inverseSurface = Color(0xFFE2E8F0),
            scrim = Color(0xFF000000),
            surfaceTint = Color(0xFF0EA5E9)
        )
    } else {
        lightColorScheme(
            // Light theme with similar color palette
            surface = Color(0xFFF8FAFC),
            background = Color(0xFFFFFFFF),
            surfaceVariant = Color(0xFFE2E8F0),
            primary = Color(0xFF0EA5E9),
            onPrimary = Color(0xFFFFFFFF),
            secondary = Color(0xFF2F80ED),
            onSecondary = Color(0xFFFFFFFF),
            tertiary = Color(0xFF2563EB),
            onTertiary = Color(0xFFFFFFFF),
            onSurface = Color(0xFF1E293B),
            onBackground = Color(0xFF1E293B),
            outline = Color(0xFF64748B),
            outlineVariant = Color(0xFF94A3B8),
            // Enhanced color scheme for automatic application
            error = Color(0xFFDC2626),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFEE2E2),
            onErrorContainer = Color(0xFF7F1D1D),
            inversePrimary = Color(0xFF0EA5E9),
            inverseSurface = Color(0xFF1E293B),
            scrim = Color(0xFF000000),
            surfaceTint = Color(0xFF0EA5E9)
        )
    }

    val typography = Typography(
        displayLarge = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp
        ),
        displayMedium = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 28.sp
        ),
        displaySmall = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 24.sp
        ),
        headlineLarge = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 22.sp
        ),
        headlineMedium = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 20.sp
        ),
        headlineSmall = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 18.sp
        ),
        titleLarge = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp
        ),
        titleMedium = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp
        ),
        titleSmall = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp
        ),
        bodySmall = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp
        ),
        labelLarge = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp
        ),
        labelMedium = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp
        ),
        labelSmall = TextStyle(
            fontFamily = AppFontFamily,
            fontWeight = FontWeight.Thin,
            fontSize = 10.sp
        )
    )

    val shapes = Shapes(
        small = RoundedCornerShape(8.dp),
        medium = RoundedCornerShape(12.dp),
        large = RoundedCornerShape(16.dp)
    )

    MaterialTheme(
        colorScheme = colors,
        typography = typography,
        shapes = shapes,
        content = content
    )


}
object MindMirrorColors {
    // Main background color from image: 0B0B12
    val BackgroundDark = Color(0xFF0B0B12)//0B0B12
    val BackgroundLight = Color(0xFFFFFFFF)

    // Card/surface colors
    val SurfaceDark = Color(0xFF1E1E34)
    val SurfaceLight = Color(0xFFE2E8F0)

    // Primary blue accents from image
    val PrimaryBlue = Color(0xFF0EA5E9)
    val SecondaryBlue = Color(0xFF2F80ED)
    val TertiaryBlue = Color(0xFF2563EB)

    // Text colors
    val TextPrimary = Color(0xFFFFFFFF)
    val TextSecondary = Color(0xFF9CA3AF)
    val TextDark = Color(0xFF1E293B)

    // Outline/border colors
    val Outline = Color(0xFF79797F)
    val OutlineVariant = Color(0xFF9CA3AF)

    // Status colors
    val Success = Color(0xFF10B981)
    val Warning = Color(0xFFF59E0B)
    val Error = Color(0xFFEF4444)
}

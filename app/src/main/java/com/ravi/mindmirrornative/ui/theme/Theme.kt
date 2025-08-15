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
            surface = SurfaceColors.Dark,
            background = BackgroundColors.Dark,
            // Card background: slightly lighter than main background
            surfaceVariant = SurfaceColors.DarkVariant,
            // Primary blue accent from image: 0EA5E9, 2563EB
            primary = PrimaryColors.Blue,
            onPrimary = UtilityColors.White,
            // Secondary blue: 2F80ED
            secondary = PrimaryColors.SecondaryBlue,
            onSecondary = UtilityColors.White,
            // Tertiary: 2563EB
            tertiary = PrimaryColors.TertiaryBlue,
            onTertiary = UtilityColors.White,
            // Text colors
            onSurface = TextColors.Primary,
            onBackground = TextColors.Primary,
            // Additional colors from image
            outline = OutlineColors.Primary,
            outlineVariant = OutlineColors.Secondary,
            // Enhanced color scheme for automatic application
            error = StatusColors.Error,
            onError = UtilityColors.White,
            errorContainer = StatusColors.ErrorContainer,
            onErrorContainer = StatusColors.ErrorContainerLight,
            inversePrimary = PrimaryColors.Blue,
            inverseSurface = SurfaceColors.LightVariant,
            scrim = UtilityColors.Scrim,
            surfaceTint = PrimaryColors.Blue
        )
    } else {
        lightColorScheme(
            // Light theme with similar color palette
            surface = SurfaceColors.Light,
            background = BackgroundColors.Light,
            surfaceVariant = SurfaceColors.LightVariant,
            primary = PrimaryColors.Blue,
            onPrimary = UtilityColors.White,
            secondary = PrimaryColors.SecondaryBlue,
            onSecondary = UtilityColors.White,
            tertiary = PrimaryColors.TertiaryBlue,
            onTertiary = UtilityColors.White,
            onSurface = TextColors.Dark,
            onBackground = TextColors.Dark,
            outline = OutlineColors.Light,
            outlineVariant = OutlineColors.LightVariant,
            // Enhanced color scheme for automatic application
            error = StatusColors.ErrorLight,
            onError = UtilityColors.White,
            errorContainer = StatusColors.ErrorContainerLight,
            onErrorContainer = StatusColors.ErrorContainer,
            inversePrimary = PrimaryColors.Blue,
            inverseSurface = TextColors.Dark,
            scrim = UtilityColors.Scrim,
            surfaceTint = PrimaryColors.Blue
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

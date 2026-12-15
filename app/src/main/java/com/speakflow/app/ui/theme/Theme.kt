package com.speakflow.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.Typography
import androidx.compose.ui.unit.dp
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val TealPrimary = Color(0xFF0F766E)
val TealContainer = Color(0xFFCCFBF1)
val OnTealContainer = Color(0xFF134E4A)

val IndigoSecondary = Color(0xFF4338CA)
val IndigoContainer = Color(0xFFE0E7FF)

val SurfaceBg = Color(0xFFFFFFFF)
val CardSurface = Color(0xFFFFFFFF)
val BorderSubtle = Color(0xFFE2E8F0)

/** Nền thẻ phẳng: tách khối bằng màu nền, không dùng viền. */
val FlatSurface = Color(0xFFF1F5F9)

val ScoreGreen = Color(0xFF15803D)
val ScoreGreenBg = Color(0xFFDCFCE7)
val ScoreAmber = Color(0xFFB45309)
val ScoreAmberBg = Color(0xFFFEF3C7)
val ScoreRed = Color(0xFFB91C1C)
val ScoreRedBg = Color(0xFFFEE2E2)

private val SpeakFlowLightScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = Color.White,
    primaryContainer = TealContainer,
    onPrimaryContainer = OnTealContainer,
    secondary = IndigoSecondary,
    onSecondary = Color.White,
    secondaryContainer = IndigoContainer,
    onSecondaryContainer = Color(0xFF1E1B4B),
    background = SurfaceBg,
    onBackground = Color(0xFF0F172A),
    surface = CardSurface,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF475569),
    outline = BorderSubtle
)

private val SpeakFlowTypography = Typography(
    headlineSmall = TextStyle(fontSize = 22.sp, fontWeight = FontWeight.Bold, lineHeight = 28.sp),
    titleLarge = TextStyle(fontSize = 19.sp, fontWeight = FontWeight.Bold, lineHeight = 25.sp),
    titleMedium = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold, lineHeight = 22.sp),
    bodyLarge = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Normal, lineHeight = 22.sp),
    bodyMedium = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Normal, lineHeight = 20.sp),
    labelMedium = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.SemiBold, lineHeight = 16.sp)
)

private val SpeakFlowShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp)
)

/** Hình dạng ô nhập phẳng, dùng chung cho mọi TextField. */
val FlatFieldShape = RoundedCornerShape(12.dp)

/** Ô nhập phẳng: nền xám nhạt, không gạch chân, không viền. */
@Composable
fun flatTextFieldColors(): TextFieldColors = TextFieldDefaults.colors(
    focusedContainerColor = FlatSurface,
    unfocusedContainerColor = FlatSurface,
    disabledContainerColor = FlatSurface,
    errorContainerColor = FlatSurface,
    focusedIndicatorColor = Color.Transparent,
    unfocusedIndicatorColor = Color.Transparent,
    disabledIndicatorColor = Color.Transparent,
    errorIndicatorColor = Color.Transparent
)

@Composable
fun SpeakFlowTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SpeakFlowLightScheme,
        typography = SpeakFlowTypography,
        shapes = SpeakFlowShapes,
        content = content
    )
}

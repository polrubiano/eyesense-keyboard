package pol.rubiano.eyesensekeyboard.app.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import pol.rubiano.eyesensekeyboard.R

val AppTypography = Typography()

val CondensedFontFamily = FontFamily(Font(R.font.regular))

val Int.toLineHeight get() = (this * 1.30).sp

val appFontDefault = TextStyle(
    fontFamily = CondensedFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 18.sp,
    lineHeight = 18.toLineHeight,
    letterSpacing = 0.sp
)

val appFontTopBarTitle = appFontDefault.copy(
    fontWeight = FontWeight.SemiBold,
    fontSize = 22.sp,
    letterSpacing = 0.5.sp,
    lineHeight = 22.toLineHeight
)

val appFontTitle = appFontDefault.copy(
    fontWeight = FontWeight.SemiBold,
    fontSize = 20.sp,
    letterSpacing = 0.5.sp,
    lineHeight = 20.toLineHeight
)

val appFontSettingsName = appFontDefault.copy(
    fontWeight = FontWeight.SemiBold,
    letterSpacing = 0.5.sp
)

val appFontSettingsSummary = appFontDefault.copy(
    fontSize = 16.sp,
    letterSpacing = 0.5.sp,
    lineHeight = 16.toLineHeight
)
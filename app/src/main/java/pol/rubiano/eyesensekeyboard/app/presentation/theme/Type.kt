package pol.rubiano.eyesensekeyboard.app.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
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

val appFontTitle: TextStyle
    @Composable
    get() {
        val fontSize = 22
        return appFontDefault.copy(
            fontWeight = FontWeight.SemiBold,
            fontSize = fontSize.sp,
            letterSpacing = 0.5.sp,
            lineHeight = fontSize.toLineHeight,
            color = MaterialTheme.colorScheme.primary
        )
    }
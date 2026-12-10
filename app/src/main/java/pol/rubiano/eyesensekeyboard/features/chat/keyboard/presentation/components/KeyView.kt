package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.KeyAssignment

@Composable
fun KeyScope.KeyView(assignment: KeyAssignment?) {
    if (assignment == null) return
    val colors = MaterialTheme.colorScheme
    val face = assignment.face()
    val (fill, onFill) = when (face.style) {
        KeyFace.Style.CHARACTER -> colors.surfaceVariant to colors.onSurfaceVariant
        KeyFace.Style.ACTION -> colors.primaryContainer to colors.onPrimaryContainer
    }
    Box(
        Modifier
            .fillMaxSize()
            .background(fill, shape)
            .border(1.dp, colors.outline, shape)
    )
    val contentSize = labelAreaSize * 0.45f
    when (val content = face.content) {
        is KeyFace.Content.Glyph -> Text(
            text = content.text,
            modifier = Modifier.alignToLabelCenter(),
            color = onFill,
            fontSize = with(LocalDensity.current) { contentSize.toSp() },
        )
        is KeyFace.Content.Icon -> Icon(
            painter = painterResource(content.drawable),
            contentDescription = stringResource(content.description),
            modifier = Modifier
                .alignToLabelCenter()
                .size(contentSize),
            tint = onFill,
        )
    }
}

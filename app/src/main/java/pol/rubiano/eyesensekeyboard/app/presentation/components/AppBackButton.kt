package pol.rubiano.eyesensekeyboard.app.presentation.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import pol.rubiano.eyesensekeyboard.R

@Composable
fun AppBackButton(
    onBackClick: () -> Unit
) {
    IconButton(
        onClick = onBackClick
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_back),
            contentDescription = stringResource(id = R.string.back),
            tint = MaterialTheme.colorScheme.primary
        )
    }
}
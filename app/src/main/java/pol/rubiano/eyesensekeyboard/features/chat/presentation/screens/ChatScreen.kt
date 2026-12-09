package pol.rubiano.eyesensekeyboard.features.chat.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import pol.rubiano.eyesensekeyboard.R
import pol.rubiano.eyesensekeyboard.app.presentation.theme.appFontTitle

@Composable
fun ChatScreen() = ChatScreenContent()

@Composable
fun ChatScreenContent(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = stringResource(R.string.chat),
            style = appFontTitle,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}
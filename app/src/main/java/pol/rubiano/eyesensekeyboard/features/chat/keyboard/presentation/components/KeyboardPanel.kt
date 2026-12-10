package pol.rubiano.eyesensekeyboard.features.chat.keyboard.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.keys.Key
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.writing.SpokenMessage
import pol.rubiano.eyesensekeyboard.features.chat.keyboard.domain.writing.Writing

@Composable
fun KeyboardPanel(
    state: Writing,
    onKeyClick: (Key) -> Unit,
    onClearText: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val keyboard = state.keyboard

    Column(modifier.fillMaxSize()) {
        Box(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.BottomCenter,
        ) {
            Column(
                Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.Bottom),
            ) {
                SpokenLog(state.spoken, Modifier.weight(1f, fill = false))
                MessageField(
                    text = state.text,
                    onClear = onClearText,
                    pictogram = state.emotion?.pictogram,
                )
            }
        }

        KeyGridView(
            keyGrid = keyboard.keyGrid,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(8.dp),
            onKeyClick = onKeyClick,
        ) { key ->
            KeyView(keyboard.assignmentOf(key))
        }
    }
}

@Composable
private fun SpokenLog(messages: List<SpokenMessage>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        reverseLayout = true,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        items(messages.asReversed()) { message ->
            Text(
                text = message.payload,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

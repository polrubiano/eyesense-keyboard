package pol.rubiano.eyesensekeyboard.app.presentation.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import pol.rubiano.eyesensekeyboard.app.presentation.navigation.BottomBarDestination
import pol.rubiano.eyesensekeyboard.app.presentation.navigation.BottomBarItem

@Composable
fun AppBottomBar(
    selected: BottomBarDestination?,
    onSelect: (BottomBarDestination) -> Unit,
) {
    NavigationBar {
        BottomBarItem.entries.forEach { item ->
            NavigationBarItem(
                selected = item.route == selected,
                onClick = { onSelect(item.route) },
                icon = {
                    // null: the label below already names the tab, TalkBack reads it once
                    Icon(painter = painterResource(item.icon), contentDescription = null)
                },
                label = { Text(text = stringResource(item.label)) },
            )
        }
    }
}
package pol.rubiano.eyesensekeyboard.app.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextOverflow
import pol.rubiano.eyesensekeyboard.app.presentation.theme.appFontTopBarTitle

@Composable
fun AppTopBar(
    scrollBehavior: TopAppBarScrollBehavior,
    hasNavigationIcon: Boolean = false,
    onNavigationIconClick: () -> Unit,
    title: String,
) {
    TopAppBar(
        scrollBehavior = scrollBehavior,
        navigationIcon = {
            if (hasNavigationIcon) AppBackButton(onBackClick = onNavigationIconClick)
        },
        title = {
            Text(
                text = title,
                style = appFontTopBarTitle,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
        actions = { }
    )
}
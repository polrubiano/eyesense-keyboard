package pol.rubiano.eyesensekeyboard.app.presentation.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll

@Composable
fun AppScaffold(
    title: String,
    modifier: Modifier = Modifier,
    showTopBar: Boolean = true,
    hasNavigationIcon: Boolean = false,
    onNavigationIconClick: () -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(),
    bottomBar: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            if (showTopBar) {
                AppTopBar(
                    scrollBehavior = scrollBehavior,
                    hasNavigationIcon = hasNavigationIcon,
                    onNavigationIconClick = onNavigationIconClick,
                    title = title
                )
            }
        },
        bottomBar = bottomBar,
        content = content
    )
}
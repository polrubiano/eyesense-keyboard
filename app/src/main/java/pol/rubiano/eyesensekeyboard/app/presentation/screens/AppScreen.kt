package pol.rubiano.eyesensekeyboard.app.presentation.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.rememberNavBackStack
import pol.rubiano.eyesensekeyboard.app.presentation.components.AppBottomBar
import pol.rubiano.eyesensekeyboard.app.presentation.components.AppScaffold
import pol.rubiano.eyesensekeyboard.app.presentation.navigation.AppNavHost
import pol.rubiano.eyesensekeyboard.app.presentation.navigation.AppRoute
import pol.rubiano.eyesensekeyboard.app.presentation.navigation.BottomBarDestination
import pol.rubiano.eyesensekeyboard.app.presentation.navigation.HomeRoute
import pol.rubiano.eyesensekeyboard.app.presentation.theme.AppTheme
import pol.rubiano.eyesensekeyboard.features.settings.presentation.SettingsViewModel

@Composable
fun AppScreen() {
    val settingsViewModel: SettingsViewModel = hiltViewModel()
    val themeState by settingsViewModel.themeState.collectAsStateWithLifecycle()
    val theme = themeState ?: return

    AppTheme(
        darkTheme = theme.darkTheme,
        dynamicColor = theme.dynamicColor,
        mediumContrast = theme.mediumContrast,
        highContrast = theme.highContrast,
    ) {
        val startRoute = HomeRoute
        val backStack = rememberNavBackStack(startRoute)
        val currentRoute = backStack.lastOrNull() as? AppRoute
        val currentTab = backStack.lastOrNull { it is BottomBarDestination } as? BottomBarDestination
        val isFullScreen = currentRoute?.isFullScreen == true

        AppScaffold(
            title = currentRoute?.let { stringResource(it.title) }.orEmpty(),
            showTopBar = !isFullScreen,
            hasNavigationIcon = currentRoute !is BottomBarDestination,
            onNavigationIconClick = { backStack.removeLastOrNull() },
            bottomBar = {
                if (!isFullScreen) {
                    AppBottomBar(
                        selected = currentTab,
                        onSelect = { tab ->
                            if (tab != currentTab) {
                                while (backStack.size > 1) backStack.removeLastOrNull()
                                if (tab != startRoute) backStack.add(tab)
                            }
                        }
                    )
                }
            }
        ) { innerPadding ->
            AppNavHost(
                backStack = backStack,
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(if (isFullScreen) 0.dp else 16.dp)
            )
        }
    }
}

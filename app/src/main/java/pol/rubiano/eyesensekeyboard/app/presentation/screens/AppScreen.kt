package pol.rubiano.eyesensekeyboard.app.presentation.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.rememberNavBackStack
import pol.rubiano.eyesensekeyboard.app.presentation.components.AppScaffold
import pol.rubiano.eyesensekeyboard.app.presentation.navigation.AppNavHost
import pol.rubiano.eyesensekeyboard.app.presentation.navigation.AppRoute
import pol.rubiano.eyesensekeyboard.app.presentation.navigation.SettingsRoute
import pol.rubiano.eyesensekeyboard.app.presentation.theme.AppTheme
import pol.rubiano.eyesensekeyboard.features.settings.presentation.SettingsViewModel

@Composable
fun AppScreen() {
    val settingsViewModel: SettingsViewModel = hiltViewModel()
    val darkTheme by settingsViewModel.darkThemeEnabled.collectAsStateWithLifecycle()
    val dynamicColor by settingsViewModel.dynamicColorEnabled.collectAsStateWithLifecycle()
    val mediumContrast by settingsViewModel.mediumContrastEnabled.collectAsStateWithLifecycle()
    val highContrast by settingsViewModel.highContrastEnabled.collectAsStateWithLifecycle()

    AppTheme(
        darkTheme = darkTheme,
        dynamicColor = dynamicColor,
        mediumContrast = mediumContrast,
        highContrast = highContrast,
    ) {
        val backStack = rememberNavBackStack(SettingsRoute)
        val currentRoute = backStack.lastOrNull() as? AppRoute

        AppScaffold(
            title = currentRoute?.let { stringResource(it.title) }.orEmpty(),
            hasNavigationIcon = backStack.size > 1,
            onNavigationIconClick = { backStack.removeLastOrNull() }
        ) { innerPadding ->
            AppNavHost(
                backStack = backStack,
                settingsViewModel = settingsViewModel,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

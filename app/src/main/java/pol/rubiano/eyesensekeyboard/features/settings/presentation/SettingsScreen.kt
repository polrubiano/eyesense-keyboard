package pol.rubiano.eyesensekeyboard.features.settings.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import pol.rubiano.eyesensekeyboard.R
import pol.rubiano.eyesensekeyboard.app.presentation.theme.appFontSettingsName
import pol.rubiano.eyesensekeyboard.app.presentation.theme.appFontSettingsSummary
import pol.rubiano.eyesensekeyboard.app.presentation.theme.appFontTitle

@Composable
fun SettingsScreen(
    settingsViewModel: SettingsViewModel = hiltViewModel()
) {

    val darkThemeEnabled by settingsViewModel.darkThemeEnabled.collectAsStateWithLifecycle()
    val dynamicColorEnabled by settingsViewModel.dynamicColorEnabled.collectAsStateWithLifecycle()
    val mediumContrastEnabled by settingsViewModel.mediumContrastEnabled.collectAsStateWithLifecycle()
    val highContrastEnabled by settingsViewModel.highContrastEnabled.collectAsStateWithLifecycle()

    SettingsScreenContent(
        darkThemeEnabled = darkThemeEnabled,
        dynamicColorEnabled = dynamicColorEnabled,
        mediumContrastEnabled = mediumContrastEnabled,
        highContrastEnabled = highContrastEnabled,
        onCheckedDarkTheme = settingsViewModel::setDarkThemeEnabled,
        onCheckedDynamicColor = settingsViewModel::setDynamicColorEnabled,
        onCheckedMediumContrast = settingsViewModel::setMediumContrastEnabled,
        onCheckedHighContrast = settingsViewModel::setHighContrastEnabled,
    )
}

@Composable
fun SettingsScreenContent(
    darkThemeEnabled: Boolean,
    dynamicColorEnabled: Boolean,
    mediumContrastEnabled: Boolean,
    highContrastEnabled: Boolean,
    onCheckedDarkTheme: (Boolean) -> Unit,
    onCheckedDynamicColor: (Boolean) -> Unit,
    onCheckedMediumContrast: (Boolean) -> Unit,
    onCheckedHighContrast: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        SettingsCategory(title = stringResource(R.string.appearance))

        SettingsSwitchItem(
            title = stringResource(R.string.dark_theme),
            summary = stringResource(R.string.dark_theme_desc),
            checked = darkThemeEnabled,
            onCheckedChange = onCheckedDarkTheme
        )

        HorizontalDivider()

        SettingsSwitchItem(
            title = stringResource(R.string.dynamic_color),
            summary = stringResource(R.string.dynamic_color_desc),
            checked = dynamicColorEnabled,
            onCheckedChange = onCheckedDynamicColor
        )

        HorizontalDivider()

        SettingsSwitchItem(
            title = stringResource(R.string.medium_contrast),
            summary = stringResource(R.string.medium_contrast_desc),
            checked = mediumContrastEnabled,
            onCheckedChange = onCheckedMediumContrast
        )

        HorizontalDivider()

        SettingsSwitchItem(
            title = stringResource(R.string.high_contrast),
            summary = stringResource(R.string.high_contrast_desc),
            checked = highContrastEnabled,
            onCheckedChange = onCheckedHighContrast
        )
    }
}

@Composable
fun SettingsCategory(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 0.dp),
        style = appFontTitle,
        color = MaterialTheme.colorScheme.secondary,
    )
}

@Composable
fun SettingsSwitchItem(
    modifier: Modifier = Modifier,
    title: String,
    summary: String? = null,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {

            Text(
                text = title,
                style = appFontSettingsName,
            )

            if (summary != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = summary,
                    style = appFontSettingsSummary,
                )
            }
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

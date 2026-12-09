package pol.rubiano.eyesensekeyboard.app.presentation.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import pol.rubiano.eyesensekeyboard.R

enum class BottomBarItem(
    val route: BottomBarDestination,
    @param:DrawableRes val icon: Int,
    @param:StringRes val label: Int
) {
    CHAT(
        route = ChatRoute,
        icon = R.drawable.ic_chat,
        label = R.string.chat
    ),
    SETTINGS(
        route = SettingsRoute,
        icon = R.drawable.ic_settings,
        label = R.string.settings
    )
}
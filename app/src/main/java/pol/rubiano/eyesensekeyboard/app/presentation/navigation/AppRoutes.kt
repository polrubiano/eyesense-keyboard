package pol.rubiano.eyesensekeyboard.app.presentation.navigation

import androidx.annotation.StringRes
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import pol.rubiano.eyesensekeyboard.R

@Serializable sealed interface AppRoute : NavKey {
    @get:StringRes
    val title: Int
}

@Serializable sealed interface BottomBarDestination : AppRoute

@Serializable data object HomeRoute : BottomBarDestination {
    override val title get() = R.string.home
}

@Serializable data object ChatRoute : BottomBarDestination {
    override val title get() = R.string.chat
}

@Serializable data object SettingsRoute : BottomBarDestination {
    override val title get() = R.string.settings
}

package io.music_assistant.client.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.music_assistant.client.settings.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class ThemeViewModel(
    private val settingsRepository: SettingsRepository,
    private val homeTheme: HomeThemeRepository,
) : ViewModel() {
    // Fork (HW-65): the person's home mode, once known, replaces upstream's theme setting.
    val hasHomeTheme = homeTheme.effective.map { it != null }
        .stateIn(viewModelScope, SharingStarted.Eagerly, homeTheme.effective.value != null)
    val theme = combine(homeTheme.effective, settingsRepository.theme, ::themeSetting)
        .stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            themeSetting(homeTheme.effective.value, settingsRepository.theme.value),
        )

    private fun themeSetting(home: HomeEffective?, own: ThemeSetting) = home?.mode?.themeSetting() ?: own

    fun setTheme(theme: ThemeSetting) = settingsRepository.setTheme(theme)
    val accentColor = settingsRepository.accentColor
    fun setAccentColor(accent: AccentColor) = settingsRepository.setAccentColor(accent)
}

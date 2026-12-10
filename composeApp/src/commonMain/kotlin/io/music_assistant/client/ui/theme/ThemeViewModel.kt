package io.music_assistant.client.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.music_assistant.client.settings.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class ThemeViewModel(
    private val settingsRepository: SettingsRepository,
    private val homeTheme: HomeThemeRepository,
) : ViewModel() {
    // Fork (HW-65): the person's home mode forces light/dark once known; null follows the system.
    val darkOverride = homeTheme.effective.map { it?.mode?.darkOverride() }
        .stateIn(viewModelScope, SharingStarted.Eagerly, homeTheme.effective.value?.mode?.darkOverride())

    val accentColor = settingsRepository.accentColor
    fun setAccentColor(accent: AccentColor) = settingsRepository.setAccentColor(accent)
}

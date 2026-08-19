package com.example.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.di.AppContainer
import com.example.domain.model.AppSettings
import com.example.domain.model.ConnectionHistory
import com.example.domain.model.DataUsage
import com.example.domain.model.Device
import com.example.domain.model.NotificationSettings
import com.example.domain.model.SecuritySettings
import com.example.domain.model.ThemeMode
import com.example.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settingsRepository: SettingsRepository = AppContainer.settingsRepository
) : ViewModel() {

    val appSettings: StateFlow<AppSettings> = settingsRepository.appSettings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppSettings())

    val securitySettings: StateFlow<SecuritySettings> = settingsRepository.securitySettings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SecuritySettings())

    val notificationSettings: StateFlow<NotificationSettings> = settingsRepository.notificationSettings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NotificationSettings())

    val devices: StateFlow<List<Device>> = settingsRepository.devices
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val connectionHistory: StateFlow<List<ConnectionHistory>> = settingsRepository.connectionHistory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val dataUsage: StateFlow<DataUsage> = settingsRepository.dataUsage
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DataUsage())

    fun updateThemeMode(themeMode: ThemeMode) {
        viewModelScope.launch {
            settingsRepository.updateThemeMode(themeMode)
        }
    }

    fun updateSecuritySettings(settings: SecuritySettings) {
        viewModelScope.launch {
            settingsRepository.updateSecuritySettings(settings)
        }
    }

    fun updateNotificationSettings(settings: NotificationSettings) {
        viewModelScope.launch {
            settingsRepository.updateNotificationSettings(settings)
        }
    }

    fun removeDevice(deviceId: String) {
        viewModelScope.launch {
            settingsRepository.removeDevice(deviceId)
        }
    }

    fun removeAllOtherDevices() {
        viewModelScope.launch {
            settingsRepository.removeAllOtherDevices()
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            settingsRepository.clearHistory()
        }
    }
}

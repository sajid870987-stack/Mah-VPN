package com.example.domain.repository

import com.example.domain.model.AppSettings
import com.example.domain.model.ConnectionHistory
import com.example.domain.model.DataUsage
import com.example.domain.model.Device
import com.example.domain.model.NotificationSettings
import com.example.domain.model.SecuritySettings
import com.example.domain.model.ThemeMode
import kotlinx.coroutines.flow.StateFlow

interface SettingsRepository {
    val appSettings: StateFlow<AppSettings>
    val securitySettings: StateFlow<SecuritySettings>
    val notificationSettings: StateFlow<NotificationSettings>
    val devices: StateFlow<List<Device>>
    val connectionHistory: StateFlow<List<ConnectionHistory>>
    val dataUsage: StateFlow<DataUsage>

    suspend fun updateThemeMode(themeMode: ThemeMode)
    suspend fun updateSecuritySettings(settings: SecuritySettings)
    suspend fun updateNotificationSettings(settings: NotificationSettings)
    suspend fun removeDevice(deviceId: String)
    suspend fun removeAllOtherDevices()
    suspend fun clearHistory()
}

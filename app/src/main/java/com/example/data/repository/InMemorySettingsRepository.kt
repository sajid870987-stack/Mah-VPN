package com.example.data.repository

import com.example.domain.model.AppSettings
import com.example.domain.model.ConnectionHistory
import com.example.domain.model.DataUsage
import com.example.domain.model.Device
import com.example.domain.model.NotificationSettings
import com.example.domain.model.SecuritySettings
import com.example.domain.model.ThemeMode
import com.example.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class InMemorySettingsRepository : SettingsRepository {

    private val _appSettings = MutableStateFlow(AppSettings())
    override val appSettings: StateFlow<AppSettings> = _appSettings.asStateFlow()

    private val _securitySettings = MutableStateFlow(SecuritySettings())
    override val securitySettings: StateFlow<SecuritySettings> = _securitySettings.asStateFlow()

    private val _notificationSettings = MutableStateFlow(NotificationSettings())
    override val notificationSettings: StateFlow<NotificationSettings> = _notificationSettings.asStateFlow()

    private val initialDevices = listOf(
        Device(
            id = "dev_1",
            name = "This device",
            model = "Infinix X6871 • Android 15",
            platform = "Android",
            isCurrentDevice = true,
            lastActiveFormatted = "Current Device"
        ),
        Device(
            id = "dev_2",
            name = "Android Tablet",
            model = "Pixel Tablet • Android 14",
            platform = "Android",
            isCurrentDevice = false,
            lastActiveFormatted = "Last active: 2 days ago"
        ),
        Device(
            id = "dev_3",
            name = "Windows PC",
            model = "ThinkPad X1 • Windows 11",
            platform = "Windows",
            isCurrentDevice = false,
            lastActiveFormatted = "Last active: 5 days ago"
        ),
        Device(
            id = "dev_4",
            name = "MacBook Air",
            model = "M2 Air • macOS 15",
            platform = "macOS",
            isCurrentDevice = false,
            lastActiveFormatted = "Last active: 1 week ago"
        )
    )
    private val _devices = MutableStateFlow(initialDevices)
    override val devices: StateFlow<List<Device>> = _devices.asStateFlow()

    private val initialHistory = listOf(
        ConnectionHistory(
            id = "hist_1",
            serverName = "Singapore #01",
            country = "Singapore",
            countryCode = "SG",
            timestampFormatted = "May 18, 2025 10:30 AM",
            durationFormatted = "00:15:34",
            downloadFormatted = "142 MB",
            uploadFormatted = "18 MB"
        ),
        ConnectionHistory(
            id = "hist_2",
            serverName = "United States #01",
            country = "United States",
            countryCode = "US",
            timestampFormatted = "May 18, 2025 08:10 AM",
            durationFormatted = "00:25:10",
            downloadFormatted = "320 MB",
            uploadFormatted = "42 MB"
        ),
        ConnectionHistory(
            id = "hist_3",
            serverName = "Germany #01",
            country = "Germany",
            countryCode = "DE",
            timestampFormatted = "May 17, 2025 08:45 PM",
            durationFormatted = "00:30:45",
            downloadFormatted = "410 MB",
            uploadFormatted = "65 MB"
        ),
        ConnectionHistory(
            id = "hist_4",
            serverName = "Japan #01",
            country = "Japan",
            countryCode = "JP",
            timestampFormatted = "May 17, 2025 07:25 PM",
            durationFormatted = "00:20:15",
            downloadFormatted = "195 MB",
            uploadFormatted = "22 MB"
        ),
        ConnectionHistory(
            id = "hist_5",
            serverName = "United Kingdom #01",
            country = "United Kingdom",
            countryCode = "GB",
            timestampFormatted = "May 17, 2025 03:10 PM",
            durationFormatted = "00:18:33",
            downloadFormatted = "230 MB",
            uploadFormatted = "31 MB"
        ),
        ConnectionHistory(
            id = "hist_6",
            serverName = "Canada #01",
            country = "Canada",
            countryCode = "CA",
            timestampFormatted = "May 17, 2025 05:05 PM",
            durationFormatted = "00:22:01",
            downloadFormatted = "280 MB",
            uploadFormatted = "39 MB"
        )
    )
    private val _connectionHistory = MutableStateFlow(initialHistory)
    override val connectionHistory: StateFlow<List<ConnectionHistory>> = _connectionHistory.asStateFlow()

    private val _dataUsage = MutableStateFlow(DataUsage())
    override val dataUsage: StateFlow<DataUsage> = _dataUsage.asStateFlow()

    override suspend fun updateThemeMode(themeMode: ThemeMode) {
        _appSettings.value = _appSettings.value.copy(themeMode = themeMode)
    }

    override suspend fun updateSecuritySettings(settings: SecuritySettings) {
        _securitySettings.value = settings
    }

    override suspend fun updateNotificationSettings(settings: NotificationSettings) {
        _notificationSettings.value = settings
    }

    override suspend fun removeDevice(deviceId: String) {
        _devices.value = _devices.value.filter { it.id != deviceId }
    }

    override suspend fun removeAllOtherDevices() {
        _devices.value = _devices.value.filter { it.isCurrentDevice }
    }

    override suspend fun clearHistory() {
        _connectionHistory.value = emptyList()
    }
}

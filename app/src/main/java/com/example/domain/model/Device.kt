package com.example.domain.model

data class Device(
    val id: String,
    val name: String,
    val model: String,
    val platform: String, // Android, Windows, macOS, iOS, Linux
    val isCurrentDevice: Boolean = false,
    val lastActiveFormatted: String = "Active now",
    val ipAddress: String = "192.168.1.45"
)

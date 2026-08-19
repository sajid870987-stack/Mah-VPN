package com.example.domain.model

data class ConnectionHistory(
    val id: String,
    val serverName: String,
    val country: String,
    val countryCode: String,
    val timestampFormatted: String,
    val durationFormatted: String,
    val downloadFormatted: String,
    val uploadFormatted: String,
    val status: String = "Completed"
)

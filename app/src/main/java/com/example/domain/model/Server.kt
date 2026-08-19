package com.example.domain.model

data class Server(
    val id: String,
    val name: String,
    val country: String,
    val countryCode: String,
    val city: String,
    val pingMs: Int,
    val loadPercent: Int,
    val isPremium: Boolean = false,
    val isFavorite: Boolean = false,
    val ipAddress: String = "103.21.244.XX",
    val protocol: String = "WireGuard",
    val uptimePercent: Double = 99.9,
    val isOnline: Boolean = true,
    val isRecommended: Boolean = false
) {
    val flagEmoji: String
        get() = countryCodeToEmoji(countryCode)

    companion object {
        val AUTO_SELECT = Server(
            id = "auto_select",
            name = "Auto Select",
            country = "Fastest Location",
            countryCode = "AUTO",
            city = "Smart Connection",
            pingMs = 28,
            loadPercent = 35,
            isRecommended = true
        )

        fun countryCodeToEmoji(code: String): String {
            if (code == "AUTO" || code.length != 2) return "⚡"
            val firstChar = Character.codePointAt(code.uppercase(), 0) - 0x41 + 0x1F1E6
            val secondChar = Character.codePointAt(code.uppercase(), 1) - 0x41 + 0x1F1E6
            return String(Character.toChars(firstChar)) + String(Character.toChars(secondChar))
        }
    }
}

enum class ServerCategory {
    RECOMMENDED,
    ALL,
    FAVORITES,
    PREMIUM
}

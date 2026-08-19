package com.example.domain.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val username: String,
    val isPremium: Boolean = false,
    val memberSince: String = "May 18, 2025",
    val activeDevicesCount: Int = 2,
    val isAnonymous: Boolean = false
) {
    companion object {
        val GUEST = User(
            id = "guest_user",
            name = "Guest User",
            email = "guest@mahvpn.app",
            username = "guest",
            isPremium = false,
            isAnonymous = true
        )

        val DEFAULT_USER = User(
            id = "user_mah_102",
            name = "Mah User",
            email = "mahuser@example.com",
            username = "mahuser",
            isPremium = false,
            memberSince = "May 18, 2025",
            activeDevicesCount = 2,
            isAnonymous = false
        )
    }
}

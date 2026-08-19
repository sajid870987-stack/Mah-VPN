package com.example.presentation.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Onboarding : Screen("onboarding")
    data object Main : Screen("main")
    data object ServerDetails : Screen("server_details/{serverId}") {
        fun createRoute(serverId: String) = "server_details/$serverId"
    }
    data object Favorites : Screen("favorites")
    data object Premium : Screen("premium_screen")
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object ForgotPassword : Screen("forgot_password")
    data object Profile : Screen("profile")
    data object SecuritySettings : Screen("security_settings")
    data object ConnectionHistory : Screen("connection_history")
    data object DataUsage : Screen("data_usage")
    data object Devices : Screen("devices")
    data object Notifications : Screen("notifications")
    data object HelpFaq : Screen("help_faq")
    data object PrivacyPolicy : Screen("privacy_policy")
    data object TermsOfService : Screen("terms_of_service")
}

enum class BottomNavTab(val route: String, val label: String) {
    HOME("tab_home", "Home"),
    SERVERS("tab_servers", "Servers"),
    PREMIUM("tab_premium", "Premium"),
    SETTINGS("tab_settings", "Settings")
}

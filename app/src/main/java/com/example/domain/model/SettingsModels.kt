package com.example.domain.model

enum class ThemeMode(val label: String) {
    SYSTEM("System Default"),
    DARK("Dark Theme"),
    LIGHT("Light Theme")
}

enum class VpnProtocol(val title: String, val description: String) {
    WIREGUARD("WireGuard (Fastest)", "Next-generation high-speed encryption with minimal battery usage"),
    OPENVPN_UDP("OpenVPN UDP", "Balanced speed and security for streaming and gaming"),
    OPENVPN_TCP("OpenVPN TCP", "Reliable connection designed to bypass strict network firewalls"),
    IKEV2("IKEv2 / IPsec", "Fast reconnection when switching between Wi-Fi and mobile networks")
}

data class SecuritySettings(
    val autoConnect: Boolean = true,
    val killSwitch: Boolean = true,
    val protocol: VpnProtocol = VpnProtocol.WIREGUARD,
    val dnsProtection: Boolean = true,
    val ipv6LeakProtection: Boolean = true,
    val splitTunnelingEnabled: Boolean = false,
    val customDnsEnabled: Boolean = false,
    val customDnsAddress: String = "1.1.1.1"
)

data class NotificationSettings(
    val generalNotifications: Boolean = true,
    val promotionalAlerts: Boolean = false,
    val newServerAlerts: Boolean = true,
    val connectionAlerts: Boolean = true,
    val emailNotifications: Boolean = false
)

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.DARK,
    val startOnBoot: Boolean = false,
    val appLanguage: String = "English",
    val analyticsEnabled: Boolean = false
)

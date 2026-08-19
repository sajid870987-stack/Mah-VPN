package com.example.domain.model

/**
 * Real VPN State representation for MahVPN.
 *
 * NOTE: For Stage 1, the architecture stub will cycle through Disconnected,
 * Preparing, and Connecting, but will NEVER emit Connected. Only future Stage 3
 * real VPN service implementation can emit Connected.
 */
sealed interface VpnConnectionState {
    data object Disconnected : VpnConnectionState
    data object Preparing : VpnConnectionState
    data object Connecting : VpnConnectionState
    data object Connected : VpnConnectionState
    data object Disconnecting : VpnConnectionState
    data class Error(val message: String, val code: Int? = null) : VpnConnectionState

    val isConnectingOrDisconnecting: Boolean
        get() = this is Preparing || this is Connecting || this is Disconnecting

    val isConnected: Boolean
        get() = this is Connected

    val displayName: String
        get() = when (this) {
            is Disconnected -> "Disconnected"
            is Preparing -> "Preparing..."
            is Connecting -> "Securing your connection..."
            is Connected -> "Protected"
            is Disconnecting -> "Disconnecting..."
            is Error -> "Connection Error"
        }
}

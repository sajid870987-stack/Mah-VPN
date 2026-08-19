package com.example.domain.repository

import com.example.domain.model.VpnConnectionState
import kotlinx.coroutines.flow.StateFlow

/**
 * Core interface for VPN control.
 *
 * In Stage 1: Stage1VpnControllerStub handles user interaction safely without ever
 * reporting Connected.
 * In Stage 3: Real Android VpnService implementation will replace the stub.
 */
interface VpnController {
    val state: StateFlow<VpnConnectionState>
    val statusMessage: StateFlow<String?>
    val durationSeconds: StateFlow<Long>
    val downloadBytes: StateFlow<Long>
    val uploadBytes: StateFlow<Long>
    val connectedServerId: StateFlow<String?>

    suspend fun connect(serverId: String)
    suspend fun disconnect()
    fun clearMessage()
}

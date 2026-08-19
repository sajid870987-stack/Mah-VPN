package com.example.data.vpn

import com.example.domain.model.VpnConnectionState
import com.example.domain.repository.VpnController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Stage 1 Development Stub Implementation of [VpnController].
 *
 * CRITICAL ARCHITECTURAL GUARANTEE:
 * - This stub will NEVER report [VpnConnectionState.Connected] or emit protected traffic state.
 * - Simulates the preparing -> connecting lifecycle stages for UI responsiveness and testing.
 * - After connecting attempt, gracefully halts and notifies user that the real VpnService
 *   will be integrated in Stage 3.
 */
class Stage1VpnControllerStub(
    private val scope: CoroutineScope = CoroutineScope(Dispatchers.Default)
) : VpnController {

    private val _state = MutableStateFlow<VpnConnectionState>(VpnConnectionState.Disconnected)
    override val state: StateFlow<VpnConnectionState> = _state.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    override val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _durationSeconds = MutableStateFlow(0L)
    override val durationSeconds: StateFlow<Long> = _durationSeconds.asStateFlow()

    private val _downloadBytes = MutableStateFlow(0L)
    override val downloadBytes: StateFlow<Long> = _downloadBytes.asStateFlow()

    private val _uploadBytes = MutableStateFlow(0L)
    override val uploadBytes: StateFlow<Long> = _uploadBytes.asStateFlow()

    private val _connectedServerId = MutableStateFlow<String?>(null)
    override val connectedServerId: StateFlow<String?> = _connectedServerId.asStateFlow()

    private var connectJob: Job? = null

    override suspend fun connect(serverId: String) {
        connectJob?.cancel()
        _connectedServerId.value = serverId

        // Transition through Preparing -> Connecting
        _state.value = VpnConnectionState.Preparing
        delay(600)

        _state.value = VpnConnectionState.Connecting
        delay(1200)

        // Stage 1 stub strictly halts and reports the architecture status.
        // It NEVER enters VpnConnectionState.Connected!
        _state.value = VpnConnectionState.Disconnected
        _statusMessage.value = "VPN service is not configured yet. (Stage 1 Architecture Stub: Real VPN infrastructure connects in Stage 3)"
        _connectedServerId.value = null
    }

    override suspend fun disconnect() {
        connectJob?.cancel()
        if (_state.value is VpnConnectionState.Disconnected) return

        _state.value = VpnConnectionState.Disconnecting
        delay(400)
        _state.value = VpnConnectionState.Disconnected
        _connectedServerId.value = null
        _durationSeconds.value = 0L
    }

    override fun clearMessage() {
        _statusMessage.value = null
    }
}

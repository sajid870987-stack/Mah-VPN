package com.example.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.di.AppContainer
import com.example.domain.model.Server
import com.example.domain.model.VpnConnectionState
import com.example.domain.repository.BillingRepository
import com.example.domain.repository.ServerRepository
import com.example.domain.repository.VpnController
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val vpnController: VpnController = AppContainer.vpnController,
    private val serverRepository: ServerRepository = AppContainer.serverRepository,
    private val billingRepository: BillingRepository = AppContainer.billingRepository
) : ViewModel() {

    val vpnState: StateFlow<VpnConnectionState> = vpnController.state
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), VpnConnectionState.Disconnected)

    val statusMessage: StateFlow<String?> = vpnController.statusMessage
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val selectedServer: StateFlow<Server> = serverRepository.getSelectedServer()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), Server.AUTO_SELECT)

    val isPremium: StateFlow<Boolean> = billingRepository.isPremium
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val durationSeconds: StateFlow<Long> = vpnController.durationSeconds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    val downloadBytes: StateFlow<Long> = vpnController.downloadBytes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    val uploadBytes: StateFlow<Long> = vpnController.uploadBytes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    fun onConnectToggle() {
        viewModelScope.launch {
            if (vpnState.value is VpnConnectionState.Disconnected) {
                vpnController.connect(selectedServer.value.id)
            } else {
                vpnController.disconnect()
            }
        }
    }

    fun dismissStatusMessage() {
        vpnController.clearMessage()
    }
}

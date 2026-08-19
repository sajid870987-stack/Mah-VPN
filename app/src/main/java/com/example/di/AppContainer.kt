package com.example.di

import com.example.data.repository.InMemorySettingsRepository
import com.example.data.repository.MockAuthRepository
import com.example.data.repository.MockBillingRepository
import com.example.data.repository.MockServerRepository
import com.example.data.repository.SmartServerSelector
import com.example.data.vpn.Stage1VpnControllerStub
import com.example.domain.repository.AuthRepository
import com.example.domain.repository.BillingRepository
import com.example.domain.repository.ServerRepository
import com.example.domain.repository.ServerSelector
import com.example.domain.repository.SettingsRepository
import com.example.domain.repository.VpnController

/**
 * Dependency injection container for MahVPN.
 * Keeps singletons and interfaces organized for seamless transition
 * to Stage 2 (Auth/Backend) and Stage 3 (Real VpnService).
 */
object AppContainer {
    val vpnController: VpnController by lazy { Stage1VpnControllerStub() }
    val serverRepository: ServerRepository by lazy { MockServerRepository() }
    val serverSelector: ServerSelector by lazy { SmartServerSelector() }
    val authRepository: AuthRepository by lazy { MockAuthRepository() }
    val billingRepository: BillingRepository by lazy { MockBillingRepository() }
    val settingsRepository: SettingsRepository by lazy { InMemorySettingsRepository() }
}

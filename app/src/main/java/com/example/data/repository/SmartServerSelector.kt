package com.example.data.repository

import com.example.domain.model.Server
import com.example.domain.repository.ServerSelector

/**
 * Smart server selector that chooses the lowest ping & load server.
 */
class SmartServerSelector : ServerSelector {
    override suspend fun selectOptimalServer(servers: List<Server>, isUserPremium: Boolean): Server {
        val eligible = servers.filter { isUserPremium || !it.isPremium }
        return eligible.minByOrNull { it.pingMs + (it.loadPercent / 2) } ?: servers.firstOrNull() ?: Server.AUTO_SELECT
    }
}

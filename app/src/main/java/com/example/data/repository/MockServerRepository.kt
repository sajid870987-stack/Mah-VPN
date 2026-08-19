package com.example.data.repository

import com.example.domain.model.Server
import com.example.domain.repository.ServerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

/**
 * Mock Server Repository providing high-speed server list for Stage 1.
 * Supports favorites toggling, search, category filtering, and selection.
 */
class MockServerRepository : ServerRepository {

    private val initialServers = listOf(
        Server(
            id = "sg_01",
            name = "Singapore #01",
            country = "Singapore",
            countryCode = "SG",
            city = "Singapore",
            pingMs = 32,
            loadPercent = 42,
            isPremium = false,
            isFavorite = true,
            ipAddress = "103.21.244.18",
            protocol = "WireGuard",
            uptimePercent = 99.9,
            isRecommended = true
        ),
        Server(
            id = "jp_01",
            name = "Japan #01",
            country = "Japan",
            countryCode = "JP",
            city = "Tokyo",
            pingMs = 48,
            loadPercent = 39,
            isPremium = false,
            isFavorite = true,
            ipAddress = "133.242.18.92",
            protocol = "WireGuard",
            uptimePercent = 99.8,
            isRecommended = true
        ),
        Server(
            id = "us_01",
            name = "United States #01",
            country = "United States",
            countryCode = "US",
            city = "New York",
            pingMs = 76,
            loadPercent = 48,
            isPremium = false,
            isFavorite = true,
            ipAddress = "198.51.100.44",
            protocol = "WireGuard",
            uptimePercent = 99.9,
            isRecommended = true
        ),
        Server(
            id = "de_01",
            name = "Germany #01",
            country = "Germany",
            countryCode = "DE",
            city = "Frankfurt",
            pingMs = 91,
            loadPercent = 30,
            isPremium = false,
            isFavorite = true,
            ipAddress = "194.168.12.8",
            protocol = "WireGuard",
            uptimePercent = 99.9,
            isRecommended = true
        ),
        Server(
            id = "gb_01",
            name = "United Kingdom #01",
            country = "United Kingdom",
            countryCode = "GB",
            city = "London",
            pingMs = 85,
            loadPercent = 41,
            isPremium = false,
            isFavorite = true,
            ipAddress = "185.120.45.10",
            protocol = "WireGuard",
            uptimePercent = 99.7,
            isRecommended = true
        ),
        Server(
            id = "ca_01",
            name = "Canada #01",
            country = "Canada",
            countryCode = "CA",
            city = "Toronto",
            pingMs = 90,
            loadPercent = 40,
            isPremium = false,
            isFavorite = false,
            ipAddress = "192.0.2.78",
            protocol = "WireGuard",
            uptimePercent = 99.6,
            isRecommended = false
        ),
        Server(
            id = "nl_01",
            name = "Netherlands #01",
            country = "Netherlands",
            countryCode = "NL",
            city = "Amsterdam",
            pingMs = 88,
            loadPercent = 25,
            isPremium = false,
            isFavorite = false,
            ipAddress = "195.88.22.14",
            protocol = "WireGuard",
            uptimePercent = 99.9,
            isRecommended = true
        ),
        Server(
            id = "ch_01",
            name = "Switzerland #01",
            country = "Switzerland",
            countryCode = "CH",
            city = "Zurich",
            pingMs = 95,
            loadPercent = 22,
            isPremium = true,
            isFavorite = false,
            ipAddress = "178.63.88.9",
            protocol = "WireGuard (Dedicated)",
            uptimePercent = 100.0,
            isRecommended = true
        ),
        Server(
            id = "kr_01",
            name = "South Korea #01",
            country = "South Korea",
            countryCode = "KR",
            city = "Seoul",
            pingMs = 62,
            loadPercent = 50,
            isPremium = false,
            isFavorite = false,
            ipAddress = "211.234.11.5",
            protocol = "WireGuard",
            uptimePercent = 99.8,
            isRecommended = false
        ),
        Server(
            id = "au_01",
            name = "Australia #01",
            country = "Australia",
            countryCode = "AU",
            city = "Sydney",
            pingMs = 135,
            loadPercent = 55,
            isPremium = true,
            isFavorite = false,
            ipAddress = "139.130.4.5",
            protocol = "WireGuard (Dedicated)",
            uptimePercent = 99.9,
            isRecommended = false
        ),
        Server(
            id = "fr_01",
            name = "France #01",
            country = "France",
            countryCode = "FR",
            city = "Paris",
            pingMs = 92,
            loadPercent = 38,
            isPremium = false,
            isFavorite = false,
            ipAddress = "195.154.12.3",
            protocol = "WireGuard",
            uptimePercent = 99.7,
            isRecommended = false
        ),
        Server(
            id = "br_01",
            name = "Brazil #01",
            country = "Brazil",
            countryCode = "BR",
            city = "São Paulo",
            pingMs = 160,
            loadPercent = 45,
            isPremium = true,
            isFavorite = false,
            ipAddress = "200.147.67.1",
            protocol = "WireGuard (Dedicated)",
            uptimePercent = 99.5,
            isRecommended = false
        )
    )

    private val _servers = MutableStateFlow(initialServers)
    private val _selectedServer = MutableStateFlow(Server.AUTO_SELECT)

    override fun getServers(): Flow<List<Server>> = _servers.asStateFlow()

    override fun getServerById(id: String): Flow<Server?> {
        return _servers.map { list ->
            if (id == Server.AUTO_SELECT.id) Server.AUTO_SELECT
            else list.find { it.id == id }
        }
    }

    override fun getFavoriteServers(): Flow<List<Server>> {
        return _servers.map { list -> list.filter { it.isFavorite } }
    }

    override suspend fun toggleFavorite(serverId: String) {
        _servers.value = _servers.value.map { server ->
            if (server.id == serverId) server.copy(isFavorite = !server.isFavorite)
            else server
        }
    }

    override suspend fun refreshServers() {
        // Stage 1 refresh simulation: slight ping fluctuation for realism
        _servers.value = _servers.value.map { server ->
            val delta = (-2..2).random()
            server.copy(pingMs = (server.pingMs + delta).coerceAtLeast(15))
        }
    }

    override fun getSelectedServer(): Flow<Server> = _selectedServer.asStateFlow()

    override suspend fun setSelectedServer(server: Server) {
        _selectedServer.value = server
    }
}

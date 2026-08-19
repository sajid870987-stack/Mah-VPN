package com.example.domain.repository

import com.example.domain.model.Server
import kotlinx.coroutines.flow.Flow

interface ServerRepository {
    fun getServers(): Flow<List<Server>>
    fun getServerById(id: String): Flow<Server?>
    fun getFavoriteServers(): Flow<List<Server>>
    suspend fun toggleFavorite(serverId: String)
    suspend fun refreshServers()
    fun getSelectedServer(): Flow<Server>
    suspend fun setSelectedServer(server: Server)
}

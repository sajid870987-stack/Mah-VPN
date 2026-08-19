package com.example.domain.repository

import com.example.domain.model.Server

interface ServerSelector {
    suspend fun selectOptimalServer(servers: List<Server>, isUserPremium: Boolean): Server
}

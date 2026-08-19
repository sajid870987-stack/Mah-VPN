package com.example.presentation.servers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.di.AppContainer
import com.example.domain.model.Server
import com.example.domain.model.ServerCategory
import com.example.domain.repository.BillingRepository
import com.example.domain.repository.ServerRepository
import com.example.domain.repository.ServerSelector
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ServersViewModel(
    private val serverRepository: ServerRepository = AppContainer.serverRepository,
    private val serverSelector: ServerSelector = AppContainer.serverSelector,
    private val billingRepository: BillingRepository = AppContainer.billingRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow(ServerCategory.RECOMMENDED)
    val selectedCategory: StateFlow<ServerCategory> = _selectedCategory.asStateFlow()

    val isPremium: StateFlow<Boolean> = billingRepository.isPremium
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val selectedServer: StateFlow<Server> = serverRepository.getSelectedServer()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), Server.AUTO_SELECT)

    val filteredServers: StateFlow<List<Server>> = combine(
        serverRepository.getServers(),
        _searchQuery,
        _selectedCategory
    ) { servers, query, category ->
        servers.filter { server ->
            val matchesQuery = query.isBlank() ||
                    server.name.contains(query, ignoreCase = true) ||
                    server.country.contains(query, ignoreCase = true) ||
                    server.city.contains(query, ignoreCase = true)

            val matchesCategory = when (category) {
                ServerCategory.RECOMMENDED -> server.isRecommended
                ServerCategory.ALL -> true
                ServerCategory.FAVORITES -> server.isFavorite
                ServerCategory.PREMIUM -> server.isPremium
            }

            matchesQuery && matchesCategory
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteServers: StateFlow<List<Server>> = combine(
        serverRepository.getFavoriteServers(),
        _searchQuery
    ) { favs, query ->
        if (query.isBlank()) favs
        else favs.filter {
            it.name.contains(query, ignoreCase = true) ||
            it.country.contains(query, ignoreCase = true) ||
            it.city.contains(query, ignoreCase = true)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onCategorySelected(category: ServerCategory) {
        _selectedCategory.value = category
    }

    fun onToggleFavorite(serverId: String) {
        viewModelScope.launch {
            serverRepository.toggleFavorite(serverId)
        }
    }

    fun onSelectServer(server: Server) {
        viewModelScope.launch {
            serverRepository.setSelectedServer(server)
        }
    }

    fun onSelectAutoServer() {
        viewModelScope.launch {
            val allServers = filteredServers.value
            val optimal = serverSelector.selectOptimalServer(allServers, isPremium.value)
            serverRepository.setSelectedServer(optimal)
        }
    }
}

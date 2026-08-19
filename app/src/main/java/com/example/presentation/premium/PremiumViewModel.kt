package com.example.presentation.premium

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.di.AppContainer
import com.example.domain.model.SubscriptionPlan
import com.example.domain.repository.BillingRepository
import com.example.domain.repository.PurchaseResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PremiumViewModel(
    private val billingRepository: BillingRepository = AppContainer.billingRepository
) : ViewModel() {

    val plans: StateFlow<List<SubscriptionPlan>> = billingRepository.subscriptionPlans
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SubscriptionPlan.DEFAULT_PLANS)

    val isPremium: StateFlow<Boolean> = billingRepository.isPremium
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    private val _purchaseMessage = MutableStateFlow<String?>(null)
    val purchaseMessage: StateFlow<String?> = _purchaseMessage.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun selectPlan(productId: String) {
        viewModelScope.launch {
            billingRepository.selectPlan(productId)
        }
    }

    fun purchaseSelectedPlan() {
        val selected = plans.value.find { it.isSelected } ?: return
        viewModelScope.launch {
            _isLoading.value = true
            when (val result = billingRepository.purchasePlan(selected.productId)) {
                is PurchaseResult.Success -> {
                    _purchaseMessage.value = "Congratulations! You have unlocked MahVPN Premium."
                }
                is PurchaseResult.Error -> {
                    _purchaseMessage.value = "Purchase failed: ${result.message}"
                }
                PurchaseResult.Cancelled -> {
                    _purchaseMessage.value = "Purchase cancelled."
                }
            }
            _isLoading.value = false
        }
    }

    fun restorePurchases() {
        viewModelScope.launch {
            _isLoading.value = true
            when (val result = billingRepository.restorePurchases()) {
                is PurchaseResult.Success -> {
                    _purchaseMessage.value = "Purchases restored successfully."
                }
                is PurchaseResult.Error -> {
                    _purchaseMessage.value = "Restore failed: ${result.message}"
                }
                PurchaseResult.Cancelled -> {}
            }
            _isLoading.value = false
        }
    }

    fun clearMessage() {
        _purchaseMessage.value = null
    }
}

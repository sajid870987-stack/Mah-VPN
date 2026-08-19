package com.example.domain.repository

import com.example.domain.model.SubscriptionPlan
import kotlinx.coroutines.flow.StateFlow

sealed interface PurchaseResult {
    data object Success : PurchaseResult
    data class Error(val message: String) : PurchaseResult
    data object Cancelled : PurchaseResult
}

interface BillingRepository {
    val subscriptionPlans: StateFlow<List<SubscriptionPlan>>
    val isPremium: StateFlow<Boolean>
    suspend fun selectPlan(productId: String)
    suspend fun purchasePlan(productId: String): PurchaseResult
    suspend fun restorePurchases(): PurchaseResult
}

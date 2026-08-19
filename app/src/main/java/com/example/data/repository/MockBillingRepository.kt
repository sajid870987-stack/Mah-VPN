package com.example.data.repository

import com.example.domain.model.SubscriptionPlan
import com.example.domain.repository.BillingRepository
import com.example.domain.repository.PurchaseResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Mock Billing Repository for Stage 1.
 * Plans are referenced by clean product IDs:
 * - [SubscriptionPlan.PRODUCT_ID_MONTHLY]
 * - [SubscriptionPlan.PRODUCT_ID_YEARLY]
 * In Stage 4, Google Play Billing Client will replace this implementation.
 */
class MockBillingRepository : BillingRepository {

    private val _subscriptionPlans = MutableStateFlow(SubscriptionPlan.DEFAULT_PLANS)
    override val subscriptionPlans: StateFlow<List<SubscriptionPlan>> = _subscriptionPlans.asStateFlow()

    private val _isPremium = MutableStateFlow(false)
    override val isPremium: StateFlow<Boolean> = _isPremium.asStateFlow()

    override suspend fun selectPlan(productId: String) {
        _subscriptionPlans.value = _subscriptionPlans.value.map { plan ->
            plan.copy(isSelected = plan.productId == productId)
        }
    }

    override suspend fun purchasePlan(productId: String): PurchaseResult {
        delay(800)
        _isPremium.value = true
        return PurchaseResult.Success
    }

    override suspend fun restorePurchases(): PurchaseResult {
        delay(600)
        _isPremium.value = true
        return PurchaseResult.Success
    }
}

package com.example

import com.example.data.repository.MockAuthRepository
import com.example.data.repository.MockBillingRepository
import com.example.data.repository.MockServerRepository
import com.example.data.repository.SmartServerSelector
import com.example.data.vpn.Stage1VpnControllerStub
import com.example.domain.model.SubscriptionPlan
import com.example.domain.model.VpnConnectionState
import com.example.domain.repository.AuthResult
import com.example.domain.repository.PurchaseResult
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MahVpnUnitTests {

    @Test
    fun vpnController_stage1NeverEmitsConnected() = runTest {
        val controller = Stage1VpnControllerStub()
        
        // Initial state is Disconnected
        assertEquals(VpnConnectionState.Disconnected, controller.state.value)
        
        // Connect attempt in Stage 1 cycles through stub and finishes as Disconnected
        controller.connect("server_1")
        
        // State must remain Disconnected (never Connected)
        assertNotEquals(VpnConnectionState.Connected, controller.state.value)
        assertEquals(VpnConnectionState.Disconnected, controller.state.value)
        
        // Status message must inform about Stage 1 stub
        val message = controller.statusMessage.value
        assertNotNull(message)
        assertTrue(message!!.contains("Stage 1"))
    }

    @Test
    fun serverRepository_loadServersAndFavorites() = runTest {
        val repository = MockServerRepository()
        val servers = repository.getServers().first()

        assertTrue(servers.isNotEmpty())
        assertTrue(servers.any { it.isRecommended })
        assertTrue(servers.any { it.isPremium })

        // Toggle Favorite
        val firstServer = servers.first()
        val initialFav = firstServer.isFavorite
        repository.toggleFavorite(firstServer.id)

        val updatedServers = repository.getServers().first()
        val updatedServer = updatedServers.find { it.id == firstServer.id }
        assertEquals(!initialFav, updatedServer?.isFavorite)
    }

    @Test
    fun serverSelector_selectsOptimalServer() = runTest {
        val repository = MockServerRepository()
        val selector = SmartServerSelector()
        val servers = repository.getServers().first()

        val optimalFree = selector.selectOptimalServer(servers, isUserPremium = false)
        assertFalse(optimalFree.isPremium)

        val optimalPremium = selector.selectOptimalServer(servers, isUserPremium = true)
        assertNotNull(optimalPremium)
    }

    @Test
    fun billingRepository_planSelectionAndPurchase() = runTest {
        val billing = MockBillingRepository()
        
        // Default not premium
        assertFalse(billing.isPremium.value)

        // Select yearly plan
        billing.selectPlan(SubscriptionPlan.PRODUCT_ID_YEARLY)
        val plans = billing.subscriptionPlans.value
        val yearly = plans.find { it.productId == SubscriptionPlan.PRODUCT_ID_YEARLY }
        assertTrue(yearly?.isSelected == true)

        // Purchase plan
        val result = billing.purchasePlan(SubscriptionPlan.PRODUCT_ID_YEARLY)
        assertTrue(result is PurchaseResult.Success)
        assertTrue(billing.isPremium.value)
    }

    @Test
    fun authRepository_loginAndValidation() = runTest {
        val auth = MockAuthRepository()

        // Empty validation
        val invalidResult = auth.login("", "")
        assertTrue(invalidResult is AuthResult.Error)

        // Successful login
        val validResult = auth.login("testuser@mahvpn.app", "password123")
        assertTrue(validResult is AuthResult.Success)
        assertTrue(auth.isAuthenticated.value)
        assertEquals("testuser@mahvpn.app", auth.currentUser.value?.email)
    }
}

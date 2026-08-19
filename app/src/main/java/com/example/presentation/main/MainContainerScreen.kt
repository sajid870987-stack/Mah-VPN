package com.example.presentation.main

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.presentation.home.HomeScreen
import com.example.presentation.navigation.BottomNavTab
import com.example.presentation.navigation.MainBottomNav
import com.example.presentation.premium.PremiumScreen
import com.example.presentation.servers.ServersScreen
import com.example.presentation.settings.SettingsScreen

@Composable
fun MainContainerScreen(
    onNavigateToServerDetails: (String) -> Unit,
    onNavigateToFavorites: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToSecurity: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToDataUsage: () -> Unit,
    onNavigateToDevices: () -> Unit,
    onNavigateToHelpFaq: () -> Unit,
    onNavigateToPrivacy: () -> Unit,
    onNavigateToTerms: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(BottomNavTab.HOME) }

    Scaffold(
        bottomBar = {
            MainBottomNav(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = selectedTab,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "bottom_tab_transition"
            ) { tab ->
                when (tab) {
                    BottomNavTab.HOME -> {
                        HomeScreen(
                            onNavigateToServers = { selectedTab = BottomNavTab.SERVERS },
                            onNavigateToProfile = onNavigateToProfile,
                            onNavigateToNotifications = onNavigateToNotifications,
                            onNavigateToPremium = { selectedTab = BottomNavTab.PREMIUM }
                        )
                    }
                    BottomNavTab.SERVERS -> {
                        ServersScreen(
                            onServerDetails = onNavigateToServerDetails,
                            onNavigateToFavorites = onNavigateToFavorites,
                            onNavigateBackToHome = { selectedTab = BottomNavTab.HOME }
                        )
                    }
                    BottomNavTab.PREMIUM -> {
                        PremiumScreen(
                            onNavigateToLogin = onNavigateToLogin
                        )
                    }
                    BottomNavTab.SETTINGS -> {
                        SettingsScreen(
                            onNavigateToSecurity = onNavigateToSecurity,
                            onNavigateToHistory = onNavigateToHistory,
                            onNavigateToDataUsage = onNavigateToDataUsage,
                            onNavigateToDevices = onNavigateToDevices,
                            onNavigateToNotifications = onNavigateToNotifications,
                            onNavigateToHelpFaq = onNavigateToHelpFaq,
                            onNavigateToPrivacy = onNavigateToPrivacy,
                            onNavigateToTerms = onNavigateToTerms
                        )
                    }
                }
            }
        }
    }
}

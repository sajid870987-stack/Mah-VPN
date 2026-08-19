package com.example.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.presentation.auth.ForgotPasswordScreen
import com.example.presentation.auth.LoginScreen
import com.example.presentation.auth.RegisterScreen
import com.example.presentation.main.MainContainerScreen
import com.example.presentation.onboarding.OnboardingScreen
import com.example.presentation.premium.PremiumScreen
import com.example.presentation.profile.ProfileScreen
import com.example.presentation.servers.FavoritesScreen
import com.example.presentation.servers.ServerDetailsScreen
import com.example.presentation.settings.DataUsageScreen
import com.example.presentation.settings.DevicesScreen
import com.example.presentation.settings.HelpFaqScreen
import com.example.presentation.settings.HistoryScreen
import com.example.presentation.settings.NotificationsScreen
import com.example.presentation.settings.PrivacyPolicyScreen
import com.example.presentation.settings.SecuritySettingsScreen
import com.example.presentation.settings.TermsOfServiceScreen
import com.example.presentation.splash.SplashScreen

@Composable
fun MahVpnNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier,
        enterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300)) },
        exitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300)) },
        popEnterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300)) },
        popExitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300)) }
    ) {
        // 1. Splash Screen
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // 2. Onboarding Screen (3-screens with illustrations)
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onFinished = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        // 3. Main Screen (Home, Servers, Premium, Settings)
        composable(Screen.Main.route) {
            MainContainerScreen(
                onNavigateToServerDetails = { serverId ->
                    navController.navigate(Screen.ServerDetails.createRoute(serverId))
                },
                onNavigateToFavorites = {
                    navController.navigate(Screen.Favorites.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                onNavigateToNotifications = {
                    navController.navigate(Screen.Notifications.route)
                },
                onNavigateToSecurity = {
                    navController.navigate(Screen.SecuritySettings.route)
                },
                onNavigateToHistory = {
                    navController.navigate(Screen.ConnectionHistory.route)
                },
                onNavigateToDataUsage = {
                    navController.navigate(Screen.DataUsage.route)
                },
                onNavigateToDevices = {
                    navController.navigate(Screen.Devices.route)
                },
                onNavigateToHelpFaq = {
                    navController.navigate(Screen.HelpFaq.route)
                },
                onNavigateToPrivacy = {
                    navController.navigate(Screen.PrivacyPolicy.route)
                },
                onNavigateToTerms = {
                    navController.navigate(Screen.TermsOfService.route)
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route)
                }
            )
        }

        // 4. Server Details Screen
        composable(
            route = Screen.ServerDetails.route,
            arguments = listOf(navArgument("serverId") { type = NavType.StringType })
        ) { backStackEntry ->
            val serverId = backStackEntry.arguments?.getString("serverId") ?: "sg_01"
            ServerDetailsScreen(
                serverId = serverId,
                onBack = { navController.popBackStack() },
                onConnectWithServer = {
                    navController.popBackStack()
                }
            )
        }

        // 5. Favorites Screen
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onBack = { navController.popBackStack() },
                onSelectServer = { serverId ->
                    navController.navigate(Screen.ServerDetails.createRoute(serverId))
                }
            )
        }

        // 6. Premium Screen (Standalone route)
        composable(Screen.Premium.route) {
            PremiumScreen(
                onNavigateToLogin = { navController.navigate(Screen.Login.route) }
            )
        }

        // 7. Login Screen
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                onNavigateToForgotPassword = { navController.navigate(Screen.ForgotPassword.route) },
                onLoginSuccess = { navController.popBackStack() }
            )
        }

        // 8. Register Screen
        composable(Screen.Register.route) {
            RegisterScreen(
                onBackToLogin = { navController.popBackStack() },
                onRegisterSuccess = { navController.navigate(Screen.Main.route) { popUpTo(Screen.Login.route) { inclusive = true } } },
                onNavigateToTerms = { navController.navigate(Screen.TermsOfService.route) },
                onNavigateToPrivacy = { navController.navigate(Screen.PrivacyPolicy.route) }
            )
        }

        // 9. Forgot Password Screen
        composable(Screen.ForgotPassword.route) {
            ForgotPasswordScreen(
                onBackToLogin = { navController.popBackStack() }
            )
        }

        // 10. Profile Screen
        composable(Screen.Profile.route) {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onNavigateToPremium = { navController.navigate(Screen.Premium.route) },
                onNavigateToDevices = { navController.navigate(Screen.Devices.route) },
                onNavigateToSecurity = { navController.navigate(Screen.SecuritySettings.route) },
                onNavigateToHistory = { navController.navigate(Screen.ConnectionHistory.route) },
                onNavigateToDataUsage = { navController.navigate(Screen.DataUsage.route) },
                onNavigateToLogin = { navController.navigate(Screen.Login.route) }
            )
        }

        // 11. Security Settings
        composable(Screen.SecuritySettings.route) {
            SecuritySettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // 12. Connection History
        composable(Screen.ConnectionHistory.route) {
            HistoryScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // 13. Data Usage
        composable(Screen.DataUsage.route) {
            DataUsageScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // 14. Connected Devices
        composable(Screen.Devices.route) {
            DevicesScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // 15. Notifications
        composable(Screen.Notifications.route) {
            NotificationsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // 16. Help & FAQ
        composable(Screen.HelpFaq.route) {
            HelpFaqScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // 17. Privacy Policy
        composable(Screen.PrivacyPolicy.route) {
            PrivacyPolicyScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // 18. Terms of Service
        composable(Screen.TermsOfService.route) {
            TermsOfServiceScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}

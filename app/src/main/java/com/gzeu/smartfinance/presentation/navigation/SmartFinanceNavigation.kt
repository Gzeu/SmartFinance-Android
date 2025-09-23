package com.gzeu.smartfinance.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gzeu.smartfinance.presentation.screens.dashboard.DashboardScreen
import com.gzeu.smartfinance.presentation.screens.welcome.WelcomeScreen

/**
 * Navigația principală a aplicației SmartFinance
 * Folosește Jetpack Navigation Compose
 */
@Composable
fun SmartFinanceNavigation() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onNavigateToDashboard = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Dashboard.route) {
            DashboardScreen()
        }
    }
}

/**
 * Sealed class pentru definirea ecranelor aplicației
 */
sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Dashboard : Screen("dashboard")
    object Transactions : Screen("transactions")
    object Analytics : Screen("analytics")
    object Profile : Screen("profile")
}
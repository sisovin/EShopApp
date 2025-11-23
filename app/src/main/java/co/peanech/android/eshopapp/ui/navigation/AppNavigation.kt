package co.peanech.android.eshopapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import co.peanech.android.eshopapp.ui.screens.HomeScreen
import co.peanech.android.eshopapp.ui.screens.NotificationsScreen
import co.peanech.android.eshopapp.ui.screens.SigninScreen
import co.peanech.android.eshopapp.ui.screens.SignupScreen
import co.peanech.android.eshopapp.ui.screens.WelcomeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(navController)
        }
        composable("signin") {
            SigninScreen(navController)
        }
        composable("signup") {
            SignupScreen(navController)
        }
        composable("home") {
            HomeScreen(navController)
        }
        composable("notifications") {
            NotificationsScreen()
        }
    }
}

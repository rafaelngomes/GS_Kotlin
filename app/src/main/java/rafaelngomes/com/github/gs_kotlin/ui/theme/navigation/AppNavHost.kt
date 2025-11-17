package rafaelngomes.com.github.gs_kotlin.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import rafaelngomes.com.github.gs_kotlin.ui.screens.*

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Menu : Screen("menu")
    object Imc : Screen("imc")
    object Team : Screen("team")
}

@Composable
fun AppNavHost(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {

        composable(Screen.Login.route) {
            LoginScreen(onLoginSuccess = {
                navController.navigate(Screen.Menu.route)
            })
        }

        composable(Screen.Menu.route) {
            MenuScreen(
                onImc = { navController.navigate(Screen.Imc.route) },
                onTeam = { navController.navigate(Screen.Team.route) },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Menu.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Imc.route) {
            ImcScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Team.route) {
            TeamScreen(onBack = { navController.popBackStack() })
        }
    }
}

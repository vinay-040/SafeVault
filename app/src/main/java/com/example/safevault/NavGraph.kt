package com.example.safevault

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.safevault.ui.screen.LandingScreen
import com.example.safevault.ui.screen.LoginScreen
import com.example.safevault.ui.screen.SignUpScreen

sealed class Screen(val route: String) {
    object Landing : Screen("landing")
    object Login : Screen("login")
    object SignUp : Screen("signup")
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Landing.route) {
        composable(Screen.Landing.route) {
            LandingScreen(onTimeout = { navController.navigate(Screen.Login.route) })
        }
        composable(Screen.Login.route) {
            LoginScreen(onSignUpClick = { navController.navigate(Screen.SignUp.route) })
        }
        composable(Screen.SignUp.route) {
            SignUpScreen(onLoginClick = { navController.navigate(Screen.Login.route) })
        }
    }
}
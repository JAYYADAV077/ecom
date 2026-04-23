package com.example.ecom.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ecom.ui.screen.CartScreen
import com.example.ecom.ui.screen.DetailScreen
import com.example.ecom.ui.screen.FavoriteScreen
import com.example.ecom.ui.screen.HomeScreen
import com.example.ecom.ui.screen.ProfileScreen

@Composable
fun NavGraph(navController: NavController) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "home") {

        composable("home") {
            HomeScreen(navController)
        }

        composable("cart") {
            CartScreen()
        }

        composable("favorite") {
            FavoriteScreen()
        }

        composable("profile") {
            ProfileScreen()
        }

        composable("detail/{image}/{title}/{price}/{desc}") { backStack ->
            DetailScreen(
                image = backStack.arguments?.getString("image") ?: "",
                title = backStack.arguments?.getString("title") ?: "",
                price = backStack.arguments?.getString("price") ?: "",
                desc = backStack.arguments?.getString("desc") ?: ""
            )
        }
    }
}
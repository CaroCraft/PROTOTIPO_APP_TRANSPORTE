package com.example.transporte.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.transporte.Coments
import com.example.transporte.Incident
import com.example.transporte.SplashScreen
import com.example.transporte.Login
import com.example.transporte.MainScreen
import com.example.transporte.Products

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController =navController,
        startDestination = AppScreens.SplashScreen.route
    ){
        composable(AppScreens.SplashScreen.route){
            SplashScreen(navController)
        }
        composable(AppScreens.Login.route){
            Login(navController)
        }

        composable(AppScreens.Products.route){
            Products(navController)

        }
        composable(AppScreens.MainScreen.route){
            MainScreen(navController)
        }

        composable(AppScreens.Coments.route){
            Coments(navController)
        }
        composable(AppScreens.Incident.route){
            Incident(navController)
        }
    }
}
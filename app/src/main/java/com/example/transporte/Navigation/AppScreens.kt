package com.example.transporte.Navigation

sealed class AppScreens (val route:String){
    object SplashScreen: AppScreens("splash_screen")
    object Login: AppScreens("login")
    object MainScreen: AppScreens("main_screen")
    object Products: AppScreens("products_screen")
    object Coments: AppScreens("coments_screen")
    object Incident: AppScreens("incident_screen")


}
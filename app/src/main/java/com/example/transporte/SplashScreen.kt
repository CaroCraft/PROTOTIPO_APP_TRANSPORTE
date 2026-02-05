package com.example.transporte

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.transporte.Navigation.AppScreens
import kotlinx.coroutines.delay


// Pantalla de carga.

@Composable
fun SplashScreen(navController: NavHostController){
    val context = LocalContext.current

    LaunchedEffect(key1 = true) {
        delay(2000) // Espera 2 segundos antes de navegar
        navController.navigate(AppScreens.Login.route) {
            popUpTo(AppScreens.SplashScreen.route) {
                inclusive = true
            }
        }
    }

    Image(
        painter = painterResource(id = R.drawable.splash),
        contentDescription = "Splash",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Fit
    )
}



@Preview(showBackground = true)
@Composable
fun SplashScreenPreview(){
    val navController = rememberNavController()
    SplashScreen(navController)
}
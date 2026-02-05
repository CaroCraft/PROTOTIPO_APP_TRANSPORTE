package com.example.transporte

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.transporte.Navigation.AppScreens

@Composable
fun Login(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo/Título
        Text(
            text = "VIAJABUS",
            fontSize = 32.sp,
            fontWeight = FontWeight.Normal,
            color = Color.Black,
            letterSpacing = 2.sp,
            modifier = Modifier.padding(bottom = 48.dp)
        )

        // CORREO
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "CORREO",
                fontSize = 20.sp,
                color = Color.Black,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))


            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(25.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFE3F2FD),
                    focusedContainerColor = Color(0xFFE3F2FD),
                    unfocusedBorderColor = Color(0xFF1976D2),
                    focusedBorderColor = Color(0xFF1976D2),
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // CONTRASEÑA
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "CONTRASEÑA",
                fontSize = 20.sp,
                color = Color.Black,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))


            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(25.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFE3F2FD),
                    focusedContainerColor = Color(0xFFE3F2FD),
                    unfocusedBorderColor = Color(0xFF1976D2),
                    focusedBorderColor = Color(0xFF1976D2),
                ),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(34.dp))

        // INICIAR SESION
        Button(
            onClick = {
                navController.navigate(AppScreens.MainScreen.route)
            },
            modifier = Modifier
                .width(180.dp)
                .height(45.dp),
            shape = RoundedCornerShape(25.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color.Black)
        ) {
            Text(
                text = "INICIAR SESIÓN",
                color = Color.Black,
                fontSize = 16.sp,
                letterSpacing = 0.5.sp
            )
        }

        Spacer(modifier = Modifier.height(36.dp))

        // GOOGLE
        OutlinedButton(
            onClick = {
                navController.navigate(AppScreens.MainScreen.route)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray)
        ) {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(Color.Transparent)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.googleic),
                        contentDescription = "Google Icon",
                        modifier = Modifier.size(24.dp)
                    )

                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = "CONTINUAR CON GOOGLE",
                    color = Color.Black,
                    fontSize = 16.sp,
                    letterSpacing = 0.5.sp
                )
            }
        }
    }
}
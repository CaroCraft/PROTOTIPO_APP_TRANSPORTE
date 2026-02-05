package com.example.transporte

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.transporte.Navigation.AppScreens

@Composable
fun MainScreen(navController: NavHostController) {
    var partida by remember { mutableStateOf("") }
    var destino by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(100.dp))

        // PARTIDA
        OutlinedTextField(
            value = partida,
            onValueChange = { partida = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(27.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFB3D9FF),
                focusedContainerColor = Color(0xFFB3D9FF),
                unfocusedBorderColor = Color.Black,
                focusedBorderColor = Color.Black,
            ),
            placeholder = {
                Text(
                    text = "PARTIDA",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            },
            textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // DESTINO
        OutlinedTextField(
            value = destino,
            onValueChange = { destino = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(27.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFB3D9FF),
                focusedContainerColor = Color(0xFFB3D9FF),
                unfocusedBorderColor = Color.Black,
                focusedBorderColor = Color.Black,
            ),
            placeholder = {
                Text(
                    text = "DESTINO",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            },
            textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(64.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Ubicación en tiempo real activa", color = Color.Blue, fontSize = 16.sp,  textAlign = TextAlign.Center)
        }

        Spacer(modifier = Modifier.height(36.dp))


        // MAPA
        Image(
            painter = painterResource(id = R.drawable.mapa),
            contentDescription = "Mapa con rutas",
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
        )

        Spacer(modifier = Modifier.height(36.dp))

        // SECCIÓN DE RUTA
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "RUTA",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // BOTÓN QUE APARECE SI ESTA LA PARTIDA Y EL DESTINO
            if (partida.isNotBlank() && destino.isNotBlank()) {
                Button(
                    onClick = {
                        navController.navigate(AppScreens.Products.route)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFFFFF)
                    )

                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.bus),
                            contentDescription = "Icono autobús",
                            modifier = Modifier.size(60.dp)
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(
                            horizontalAlignment = Alignment.Start
                        ) {
                            Text(
                                text = "AUTOBÚS 1",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                            Text(
                                text = "CALLE PRINCIPAL",
                                fontSize = 12.sp,
                                color = Color.Black
                            )
                            Text(
                                text = "SALIDAS - 08:50 / 18:50",
                                fontSize = 12.sp,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}
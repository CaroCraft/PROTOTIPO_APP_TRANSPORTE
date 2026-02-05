package com.example.transporte

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavHostController
import com.example.transporte.Navigation.AppScreens

@Composable
fun Products(navController: NavHostController) {
    var showDialog by remember { mutableStateOf(false) }

    var calificacionLimpiezaOriginal by remember { mutableStateOf(3.5f) }
    var calificacionSeguridadOriginal by remember { mutableStateOf(2f) }

    // CALIFICACIÓN DE USUARIO
    var miCalificacionLimpieza by remember { mutableStateOf(0) }
    var miCalificacionSeguridad by remember { mutableStateOf(0) }

    // PROMEDIO CALC
    fun calcularPromedio(original: Float, miVoto: Int): Float {
        return if (miVoto > 0) {
            (original + miVoto) / 2f
        } else {
            original
        }
    }

    val promedioLimpieza = calcularPromedio(calificacionLimpiezaOriginal, miCalificacionLimpieza)
    val promedioSeguridad = calcularPromedio(calificacionSeguridadOriginal, miCalificacionSeguridad)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(100.dp))

        // RUTA TEXT
        Text(
            text = "RUTA",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Top
        ) {
            // INFO
            IconButton(
                onClick = { showDialog = true },
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Info,
                    contentDescription = "Información",
                    modifier = Modifier.size(32.dp),
                    tint = Color.Black
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // INFO AUTOBÚS
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bus),
                    contentDescription = "Icono autobús",
                    modifier = Modifier.size(60.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "AUTOBÚS 1",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = "CALLE PRINCIPAL",
                    fontSize = 14.sp,
                    color = Color.Black
                )
                Text(
                    text = "SALIDAS - 08:50 / 18:50",
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // ALARMA
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                IconButton(
                    onClick = { /* Acción de alarma */ },
                    modifier = Modifier.size(50.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Notifications,
                        contentDescription = "Alarma",
                        modifier = Modifier.size(32.dp),
                        tint = Color.Black
                    )
                }
                Text(
                    text = "PROGRAMAR",
                    fontSize = 10.sp,
                    color = Color.Black
                )
                Text(
                    text = "ALARMA",
                    fontSize = 10.sp,
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("ADVERTENCIA: UNIDAD SATURADA DE 14:30 A 15:30", color = Color.Red, textAlign = TextAlign.Center)

        }

        Spacer(modifier = Modifier.height(32.dp))


        // LIMPIEZA
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "LIMPIEZA - ${String.format("%.1f", promedioLimpieza)}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ESTRELLAS
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(5) { index ->
                    Icon(
                        imageVector = if (index < miCalificacionLimpieza) Icons.Filled.Star else Icons.Outlined.Star,
                        contentDescription = "Estrella ${index + 1}",
                        modifier = Modifier
                            .size(32.dp)
                            .clickable {
                                miCalificacionLimpieza = index + 1
                            },
                        tint = if (index < miCalificacionLimpieza) Color.Black else Color.LightGray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // SEGURIDAD
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "SEGURIDAD - ${String.format("%.1f", promedioSeguridad)}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ESTRELLAS
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(5) { index ->
                    Icon(
                        imageVector = if (index < miCalificacionSeguridad) Icons.Filled.Star else Icons.Outlined.Star,
                        contentDescription = "Estrella ${index + 1}",
                        modifier = Modifier
                            .size(32.dp)
                            .clickable {
                                miCalificacionSeguridad = index + 1
                            },
                        tint = if (index < miCalificacionSeguridad) Color.Black else Color.LightGray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(64.dp))

        // COMENTARIOS
        OutlinedButton(
            onClick = {
                navController.navigate(AppScreens.Coments.route)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(25.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color.Black)
        ) {
            Text(
                text = "COMENTARIOS",
                color = Color.Black,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                letterSpacing = 0.5.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // INCIDENTE
        Button(
            onClick = {
                navController.navigate(AppScreens.Incident.route)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(25.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFD54F) // Color amarillo
            )
        ) {
            Text(
                text = "REPORTAR UN INCIDENTE",
                color = Color.Black,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                letterSpacing = 0.5.sp
            )
        }

        Spacer(modifier = Modifier.weight(1f))
    }

    // INFO DEL CONDUCTOR
    if (showDialog) {
        Dialog(onDismissRequest = { showDialog = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // X
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        IconButton(
                            onClick = { showDialog = false },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Cerrar",
                                tint = Color.Black
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Image(
                        painter = painterResource(id = R.drawable.conductor),
                        contentDescription = "Foto del conductor",
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .border(2.dp, Color.Black, CircleShape),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Juan Pérez",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Conductor profesional con 10 años de experiencia. Especializado en rutas urbanas y con excelente récord de seguridad.",
                        fontSize = 14.sp,
                        color = Color.Black,
                        textAlign = TextAlign.Center,
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}
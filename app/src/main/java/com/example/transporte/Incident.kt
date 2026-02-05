package com.example.transporte

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import java.text.SimpleDateFormat
import java.util.*

data class Incidente(
    val tipo: String,
    val fecha: String,
    val descripcion: String
)

@Composable
fun Incident(navController: NavHostController) {
    var tipoSeleccionado by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }

    // LISTA DE INCIDENTES
    val incidentesAnteriores = remember {
        mutableStateListOf(
            Incidente(
                tipo = "LIMPIEZA",
                fecha = "29/01/2026",
                descripcion = "LA UNIDAD ESTABA MUY SUCIA"
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(100.dp))

        // TITULO
        Text(
            text = "INCIDENTE",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        // TIPO
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "TIPO",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // TIPOS OP
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // LIMPIEZA
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = tipoSeleccionado == "LIMPIEZA",
                        onClick = { tipoSeleccionado = "LIMPIEZA" },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = Color.Black,
                            unselectedColor = Color.Gray
                        )
                    )
                    Text(
                        text = "LIMPIEZA",
                        fontSize = 12.sp,
                        color = Color.Black
                    )
                }

                // SEGURIDAD
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = tipoSeleccionado == "SEGURIDAD",
                        onClick = { tipoSeleccionado = "SEGURIDAD" },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = Color.Black,
                            unselectedColor = Color.Gray
                        )
                    )
                    Text(
                        text = "SEGURIDAD",
                        fontSize = 12.sp,
                        color = Color.Black
                    )
                }

                // TIEMPO
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = tipoSeleccionado == "TIEMPO",
                        onClick = { tipoSeleccionado = "TIEMPO" },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = Color.Black,
                            unselectedColor = Color.Gray
                        )
                    )
                    Text(
                        text = "TIEMPO",
                        fontSize = 12.sp,
                        color = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(36.dp))

        // DESCRIPCIÓN
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "DESCRIPCIÓN",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // DESC Y ENV
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = descripcion,
                    onValueChange = { descripcion = it },
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp),
                    shape = RoundedCornerShape(30.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color(0xFFE8F4FF),
                        focusedContainerColor = Color(0xFFE8F4FF),
                        unfocusedBorderColor = Color.Black,
                        focusedBorderColor = Color.Black,
                    ),
                    placeholder = {
                        Text(
                            text = "AÑADIR DESCRIPCIÓN",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    },
                    singleLine = true
                )

                // BOTÓN DE ENVIAR
                IconButton(
                    onClick = {
                        if (descripcion.isNotBlank() && tipoSeleccionado.isNotBlank()) {
                            val fechaActual = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

                            // AGREGA EL INCIDENTE
                            incidentesAnteriores.add(
                                Incidente(
                                    tipo = tipoSeleccionado,
                                    fecha = fechaActual,
                                    descripcion = descripcion.uppercase()
                                )
                            )

                            descripcion = ""
                            tipoSeleccionado = ""
                        }
                    },
                    modifier = Modifier.size(50.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Enviar incidente",
                        modifier = Modifier.size(32.dp),
                        tint = Color.Black
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // OTROS INCIDENTES
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Text(
                text = "OTROS INCIDENTES",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.height(36.dp))

            // LIST DE INCIDENTES
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(incidentesAnteriores) { incidente ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFB3D9FF)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                text = "TIPO: ${incidente.tipo} ${incidente.fecha}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = incidente.descripcion,
                                fontSize = 12.sp,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
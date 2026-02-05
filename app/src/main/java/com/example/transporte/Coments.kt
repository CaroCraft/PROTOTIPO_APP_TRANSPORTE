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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun Coments(navController: NavHostController) {
    var nuevoComentario by remember { mutableStateOf("") }

    val comentarios = remember {
        mutableStateListOf(
            "BUEN SERVICIO",
            "EL CONDUCTOR ES AMABLE",
            "POCOS ASIENTOS"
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

        // TÍTULO
        Text(
            text = "COMENTARIOS",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            letterSpacing = 1.sp
        )

        Spacer(modifier = Modifier.height(36.dp))

        // COMENTARIOS
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            items(comentarios) { comentario ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFB3D9FF)
                    )
                ) {
                    Text(
                        text = comentario,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        fontSize = 14.sp,
                        color = Color.Black,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Normal
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(34.dp))

        // AÑADIR COMENTARIO
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = nuevoComentario,
                onValueChange = { nuevoComentario = it },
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
                        text = "AÑADIR COMENTARIO",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                },
                singleLine = true
            )

            // ENVIAR
            IconButton(
                onClick = {
                    if (nuevoComentario.isNotBlank()) {
                        comentarios.add(nuevoComentario.uppercase())
                        nuevoComentario = ""
                    }
                },
                modifier = Modifier.size(50.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Enviar comentario",
                    modifier = Modifier.size(32.dp),
                    tint = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
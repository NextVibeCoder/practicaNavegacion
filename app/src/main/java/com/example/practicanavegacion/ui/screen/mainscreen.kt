package com.example.practicanavegacion.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicanavegacion.Habito

@Composable
fun mainscreen(onLogout: () -> Unit) {
    val habitos = remember { mutableStateListOf<Habito>() }
    var nuevoHabitoNombre by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Mis Hábitos", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = nuevoHabitoNombre,
                onValueChange = { nuevoHabitoNombre = it },
                label = { Text("Nuevo hábito") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                if (nuevoHabitoNombre.isNotBlank()) {
                    habitos.add(Habito(nuevoHabitoNombre))
                    nuevoHabitoNombre = ""
                }
            }, colors = ButtonDefaults.buttonColors(containerColor = Color.Magenta)) {
                Text("Añadir")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val habitosOrdenados = habitos.sortedBy { it.completado }

            items(habitosOrdenados) { habito ->
                HabitoItem(
                    habito = habito,
                    onToggle = {
                        val index = habitos.indexOf(habito)
                        if (index != -1) {
                            habitos[index] = habito.copy(completado = !habito.completado)
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
            Text("Cerrar sesión")
        }
    }
}

@Composable
fun HabitoItem(habito: Habito, onToggle: () -> Unit) {
        val backgroundColor = if (habito.completado) Color(0xFF3EF73B) else Color(0xFFF3FC3F)
    val textColor = if (habito.completado) Color.Gray else Color.Black

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = habito.completado,
                onCheckedChange = { onToggle() }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = habito.nombre,
                fontSize = 18.sp,
                color = textColor,
                modifier = Modifier.weight(1f)
            )
            if (habito.completado) {
                Text("¡Hecho!", fontSize = 12.sp, color = Color.DarkGray)
            }
        }
    }
}

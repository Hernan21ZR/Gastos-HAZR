package com.example.actividadsemanaa2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.sp
import com.example.actividadsemanaa2.ui.theme.Actividadsemanaa2Theme
import com.example.actividadsemanaa2.Transaccion

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Actividadsemanaa2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val transacciones = listOf(
                        Transaccion("Prestamo", "28/08/2025", "S/ 10.00", "EGRESO"),
                        Transaccion("Devolucion", "29/08/2025", "S/ 10.00", "INGRESO"),
                        Transaccion("Devolucion", "29/08/2025", "S/ 10.00", "INGRESO"),
                        Transaccion("Prestamo", "28/08/2025", "S/ 10.00", "EGRESO")
                    )

                    LazyColumn (
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp)
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ){
                        items(transacciones){tx ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RectangleShape,
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                            ) {
                                Column (modifier = Modifier.padding(12.dp)){
                                    Text(text = tx.titulo, fontSize = 18.sp)

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Row (
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = tx.fecha,
                                            fontSize = 14.sp,
                                            color = Color.Gray
                                        )

                                        val colorMonto =
                                            if (tx.tipo == "INGRESO") Color(0xFF2E7D32)
                                            else Color(0xFFD32F2F)

                                        Text(
                                            text = tx.monto,
                                            fontSize = 16.sp,
                                            color = colorMonto
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


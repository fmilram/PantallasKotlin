package com.example.pantalla3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Pantalla3() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Row(modifier = Modifier.weight(1f)) {
                BloqueInfo(
                    titulo = "Text composable",
                    descripcion = "Displays text and follows the recommended Material Design guidelines."
                )
                BloqueInfo(
                    titulo = "Image composable",
                    descripcion = "Creates a composable that lays out and draws a given Painter class object."
                )
            }
            Row(modifier = Modifier.weight(1f)) {
                BloqueInfo(
                    titulo = "Row composable",
                    descripcion = "A layout composable that places its children in a horizontal sequence."
                )
                BloqueInfo(
                    titulo = "Column composable",
                    descripcion = "A layout composable that places its children in a vertical sequence."
                )
            }
        }
    }
}

@Composable
fun BloqueInfo(titulo: String, descripcion: String) {
    Box(
        modifier = Modifier
            .fillMaxHeight()
            .background(Color(0xFFD1C4E9))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = descripcion,
                fontSize = 14.sp,
                color = Color.DarkGray,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Pantalla3Preview() {
    Pantalla3()
}
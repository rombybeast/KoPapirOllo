package com.example.kopapirollo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.kopapirollo.ui.theme.KoPapirOlloTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KoPapirOlloTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { belsoPadding ->
                    KoPapirOllo(modifier = Modifier.padding(belsoPadding))
                }
            }
        }
    }
}

@Composable
fun KoPapirOllo(modifier: Modifier = Modifier) {
    var jatekosValasztasa by remember { mutableStateOf("") }
    var gepValasztasa by remember { mutableStateOf("") }
    var vegeredmeny by remember { mutableStateOf("") }
    var gyozelmekSzama by remember { mutableStateOf(0) }

    val lehetosegek = listOf("Kő", "Papír", "Olló")

    val hatterszin = when (vegeredmeny) {
        "Nyertél" -> Color(0xFFB9FBC0)
        "Vesztettél" -> Color(0xFFFFC1C1)
        "Döntetlen" -> Color(0xFFD3D3D3)
        else -> Color.White
    }

    fun jatek(valasztas: String) {
        val gep = lehetosegek.random()
        jatekosValasztasa = valasztas
        gepValasztasa = gep

        vegeredmeny = when {
            valasztas == gep -> "Döntetlen"
            (valasztas == "Kő" && gep == "Olló") ||
                    (valasztas == "Papír" && gep == "Kő") ||
                    (valasztas == "Olló" && gep == "Papír") -> {
                gyozelmekSzama++
                "Nyertél"
            }
            else -> "Vesztettél"
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(hatterszin)
            .padding(24.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text(
                text = "Kő – Papír – Olló",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.Black
            )
            Text(text = "Te választottad: $jatekosValasztasa", color = Color.Black)
            Text(text = "Gép választása: $gepValasztasa", color = Color.Black)
            Text(text = "Eredmény: $vegeredmeny", color = Color.Black)
            Text(text = "Győzelmek: $gyozelmekSzama", color = Color.Black)

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { jatek("Kő") }) {
                    Text("Kő", color = Color.Black)
                }
                Button(onClick = { jatek("Papír") }) {
                    Text("Papír", color = Color.Black)
                }
                Button(onClick = { jatek("Olló") }) {
                    Text("Olló", color = Color.Black)
                }
            }
        }
    }
}

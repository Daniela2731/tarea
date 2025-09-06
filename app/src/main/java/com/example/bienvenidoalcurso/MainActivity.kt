package com.example.bienvenidoalcurso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PacmanApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PacmanApp() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "PAC-MAN MENU",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 22.sp,
                        color = Color.Yellow
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFF000000) // Fondo negro clásico Pac-Man
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Acción */ },
                containerColor = Color.Yellow
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Jugar",
                    tint = Color.Black
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(padding)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxSize()
            ) {
                // Logo Pac-Man (img.png en drawable)
                Surface(
                    color = Color.Black,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .padding(12.dp)
                        .size(150.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img), // usa img.png en drawable
                        contentDescription = "Logo Pacman",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }

                Spacer(Modifier.height(20.dp))

                // Botones estilo arcade
                MenuButtons()

                Spacer(Modifier.height(24.dp))

                // Información / Opciones
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.padding(8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("OPCIONES", color = Color.Yellow, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("Sonido: Activado", color = Color.White)
                        Text("Dificultad: Normal", color = Color.White)
                        Text("Modo Fantasmas: ON", color = Color.White)
                    }
                }

                Spacer(Modifier.height(24.dp))

                // Representación simple de puntos Pac-Man
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    repeat(10) {
                        Box(
                            modifier = Modifier
                                .padding(4.dp)
                                .size(20.dp)
                                .background(Color.Yellow, CircleShape)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MenuButtons() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        BlockButton("JUGAR", Color.Yellow, Color.Black)
        BlockButton("PUNTUACIONES", Color.Cyan, Color.Black)
        BlockButton("SALIR", Color.Red, Color.White)
    }
}

@Composable
fun BlockButton(text: String, color: Color, textColor: Color) {
    Button(
        onClick = { /* acción */ },
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth(0.7f)
            .padding(6.dp)
            .height(50.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
    ) {
        Text(text, color = textColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun PacmanPreview() {
    PacmanApp()
}

package ni.edu.uam.proyectoeco

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UAMApp()
        }
    }
}

@Composable
fun UAMApp() {
    val navController = rememberNavController()

    MaterialTheme {
        NavHost(navController = navController, startDestination = "library") {

            composable("library") {
                IsoLibraryScreen(navController)
            }

            composable("leaderboard") {
                LeaderboardScreen(navController)
            }
        }
    }
}

//////////////////////////////////////////////////////////
// 📚 ISO LIBRARY
//////////////////////////////////////////////////////////

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IsoLibraryScreen(navController: NavController) {

    var searchText by remember { mutableStateOf("") }

    val documents = listOf(
        Document("Protocolo de Residuos Químicos", "PDF"),
        Document("Manual ISO 14001", "Guía"),
        Document("Uso eficiente de energía", "Video")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ISO Library") },
                actions = {
                    IconButton(onClick = {
                        navController.navigate("leaderboard")
                    }) {
                        Icon(Icons.Default.EmojiEvents, contentDescription = "Leaderboard")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            // 🔍 Buscador
            SearchBar(
                query = searchText,
                onQueryChange = { searchText = it },
                onSearch = {},
                active = false,
                onActiveChange = {},
                placeholder = { Text("Buscar documentos...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {}

            // 🚨 Banner de emergencia
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Red),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Text(
                    text = "⚠️ Derrame químico: evacuar, reportar y usar kit",
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
            }

            // 📄 Lista
            LazyColumn {
                items(documents) { doc ->

                    ListItem(
                        headlineContent = { Text(doc.title) },
                        supportingContent = { Text("V.2024 - Actualizado") },
                        leadingContent = {
                            Icon(
                                imageVector = when (doc.type) {
                                    "PDF" -> Icons.Default.PictureAsPdf
                                    "Video" -> Icons.Default.PlayCircle
                                    else -> Icons.Default.Description
                                },
                                contentDescription = null
                            )
                        },
                        modifier = Modifier.clickable { }
                    )

                    Divider()
                }
            }
        }
    }
}

//////////////////////////////////////////////////////////
// 🏆 LEADERBOARD
//////////////////////////////////////////////////////////

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderboardScreen(navController: NavController) {

    val faculties = listOf(
        Faculty("Ingeniería", 120),
        Faculty("Medicina", 100),
        Faculty("Diseño", 80)
    )

    val challenges = listOf(
        "Semana Cero Plástico",
        "Recicla 5 botellas",
        "Ahorro energético"
    )

    val rewards = listOf(
        "Cupón Librería",
        "Prioridad trámites",
        "Descuento cafetería"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Leaderboard UAM") },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            // 🥇 Ranking
            Text(
                text = "Ranking Facultades",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(8.dp)
            )

            faculties.sortedByDescending { it.points }
                .forEachIndexed { index, faculty ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("${index + 1}. ${faculty.name}")
                            Text("${faculty.points} pts")
                        }
                    }
                }

            // 🎯 Retos
            Text(
                text = "Retos",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(8.dp)
            )

            LazyRow {
                items(challenges) { challenge ->
                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .width(200.dp)
                    ) {
                        Text(
                            text = challenge,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }

            // 🎁 Recompensas
            Text(
                text = "Recompensas",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(8.dp)
            )

            LazyRow {
                items(rewards) { reward ->
                    AssistChip(
                        onClick = { },
                        label = { Text(reward) },
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}

//////////////////////////////////////////////////////////
// 📊 MODELOS
//////////////////////////////////////////////////////////

data class Document(
    val title: String,
    val type: String
)

data class Faculty(
    val name: String,
    val points: Int
)
package ni.edu.uam.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ni.edu.uam.myapplication.ui.theme.MyApplicationTheme
class UamColors {
    val CelesteFuerte = Color(0xFF00BFFF)
    val Blanco = Color.White
    val GrisClaro = Color(0xFFF5F5F5)
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        UamLoginScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun UamLoginScreen() {
    val UamColors = UamColors()
    var cif by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    // Diálogo de éxito
    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = false },
            title = {
                Text(
                    text = "¡Inicio de Sesión Exitoso!",
                    fontWeight = FontWeight.Bold,
                    color = UamColors.CelesteFuerte
                )
            },
            text = {
                Text(
                    text = "Bienvenido a la plataforma de la Universidad Americana (UAM)",
                    textAlign = TextAlign.Center
                )
            },
            confirmButton = {
                Button(
                    onClick = { showSuccessDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = UamColors.CelesteFuerte)
                ) {
                    Text("Continuar")
                }
            },
            containerColor = UamColors.Blanco
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(UamColors.Blanco),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Logo UAM
            Image(
                painter = painterResource(id = R.drawable.uam_logo),
                contentDescription = "Logo UAM",
                modifier = Modifier.size(120.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = "Universidad Americana (UAM)",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = UamColors.CelesteFuerte
            )

            Text(
                text = "Iniciar Sesión",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.DarkGray
            )

            // Campo CIF
            OutlinedTextField(
                value = cif,
                onValueChange = { cif = it },
                label = { Text("CIF") },
                placeholder = { Text("Ej: 12345678") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = UamColors.GrisClaro,
                    unfocusedContainerColor = UamColors.GrisClaro,
                    focusedIndicatorColor = UamColors.CelesteFuerte,
                    focusedLabelColor = UamColors.CelesteFuerte
                ),
                shape = RoundedCornerShape(12.dp)
            )

            // Campo PIN
            OutlinedTextField(
                value = pin,
                onValueChange = { pin = it },
                label = { Text("PIN") },
                placeholder = { Text("Ingresa tu PIN") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = UamColors.GrisClaro,
                    unfocusedContainerColor = UamColors.GrisClaro,
                    focusedIndicatorColor = UamColors.CelesteFuerte,
                    focusedLabelColor = UamColors.CelesteFuerte
                ),
                shape = RoundedCornerShape(12.dp)
            )

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    fontSize = 14.sp
                )
            }

            // Botón Iniciar Sesión
            Button(
                onClick = {
                    errorMessage = ""
                    isLoading = true

                    // Simulación de login
                    kotlinx.coroutines.MainScope().launch {
                        delay(2000)  // Simula tiempo de procesamiento

                        val loginSuccess = (cif.trim() == "12345678" && pin.trim() == "1234")

                        isLoading = false

                        if (loginSuccess) {
                            showSuccessDialog = true
                        } else {
                            errorMessage = "CIF o PIN incorrecto. Inténtalo de nuevo."
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = !isLoading,
                colors = ButtonDefaults.buttonColors(containerColor = UamColors.CelesteFuerte),
                shape = RoundedCornerShape(12.dp)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                } else {
                    Text(
                        text = "INICIAR SESIÓN",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Enlaces
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(onClick = { /* Olvidé mi PIN */ }) {
                    Text("¿Olvidaste tu PIN?", color = UamColors.CelesteFuerte)
                }
                TextButton(onClick = { /* Ayuda */ }) {
                    Text("Ayuda", color = UamColors.CelesteFuerte)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "©  Universidad Americana - UAM\nManagua, Nicaragua",
                fontSize = 12.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
    }


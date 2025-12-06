package com.hendra.benerbenerrealalp.ui.view

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hendra.benerbenerrealalp.ui.theme.BenerbenerrealALPTheme
import com.hendra.benerbenerrealalp.ui.viewmodel.AuthUiState
import com.hendra.benerbenerrealalp.ui.viewmodel.AuthViewModel

// Warna Konsisten
private val BDark = Color(0xFF1F1F1F)
private val InputDark = Color(0xFF2C2C2E)
private val ButtonGrey = Color(0xFF616161)
private val TWhite = Color(0xFFFFFFFF)
private val TextBlue = Color(0xFF64B5F6)

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: AuthViewModel = viewModel(factory = AuthViewModel.Factory)
) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // State Validasi Lokal
    var isError by remember { mutableStateOf(false) }
    var localErrorMsg by remember { mutableStateOf("") }

    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current


    LaunchedEffect(Unit) { viewModel.resetState() }

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) {
            Toast.makeText(context, "Register Berhasil! Silakan Login", Toast.LENGTH_SHORT).show()
            onRegisterSuccess()
        }
    }

    Scaffold(
        containerColor = BDark
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Register",
                style = MaterialTheme.typography.headlineLarge,
                color = TWhite,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(40.dp))

            // --- PERBAIKAN DI SINI (Ganti 'it' dengan 'newValue ->') ---
            CustomTextsField(
                value = username,
                onValueChange = { newValue -> username = newValue },
                placeholder = "Username"
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomTextsField(
                value = email,
                onValueChange = { newValue -> email = newValue },
                placeholder = "Email",
                keyboardType = KeyboardType.Email
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomTextsField(
                value = password,
                onValueChange = { newValue -> password = newValue },
                placeholder = "Password",
                isPassword = true
            )
            // -----------------------------------------------------------

            Spacer(modifier = Modifier.height(32.dp))

            // Tombol Submit dengan Validasi
            if (uiState is AuthUiState.Loading) {
                CircularProgressIndicator(color = TWhite)
            } else {
                Button(
                    onClick = {
                        // Validasi Lokal Sebelum Kirim ke Server
                        if (username.isBlank() || email.isBlank() || password.isBlank()) {
                            isError = true
                            localErrorMsg = "Semua kolom harus diisi!"
                        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                            isError = true
                            localErrorMsg = "Format email tidak valid!"
                        } else if (password.length < 6) {
                            isError = true
                            localErrorMsg = "Password minimal 6 karakter!"
                        } else {
                            isError = false
                            viewModel.register(username, email, password)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ButtonGrey)
                ) {
                    Text("Submit", color = TWhite, fontSize = 16.sp)
                }
            }

            // Tampilkan Pesan Error (Lokal atau dari Server)
            if (isError) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = localErrorMsg, color = Color.Red, fontSize = 14.sp)
            }

            if (uiState is AuthUiState.Error) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = (uiState as AuthUiState.Error).msg,
                    color = Color.Red,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Link Login
            Row {
                Text("Sudah punya akun? ", color = TWhite, fontSize = 12.sp)
                Text(
                    text = "Login",
                    color = TextBlue,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToLogin() }
                )
            }
        }
    }
}

// --- Pastikan Fungsi ini ada di file yang sama (di bagian bawah) ---
@Composable
private fun CustomTextsField(
    value: String,
    onValueChange: (String) -> Unit, // Ini mendefinisikan bahwa lambda menerima String
    placeholder: String,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange, // Langsung pass lambda ke OutlinedTextField
        placeholder = { Text(placeholder, color = Color.Gray) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = InputDark,
            unfocusedContainerColor = InputDark,
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent,
            cursorColor = TWhite,
            focusedTextColor = TWhite,
            unfocusedTextColor = TWhite
        ),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = true
    )
}

@Preview
@Composable
fun RegisterScreenPreview() {
    BenerbenerrealALPTheme {
        RegisterScreen(
            onRegisterSuccess = {},
            onNavigateToLogin = {}
        )
    }
}
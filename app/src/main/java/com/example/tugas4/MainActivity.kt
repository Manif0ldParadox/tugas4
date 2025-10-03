package com.example.tugas4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tugas4.ui.theme.Tugas4Theme

data class RegistrationData(
    val nim: String = "",
    val nama: String = "",
    val email: String = "",
    val alamat: String = ""
)

sealed class Dest(val route: String) {
    data object Login : Dest("login")
    data object Register : Dest("register")
    data object Detail : Dest("detail")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Tugas4Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNav()
                }
            }
        }
    }
}

@Composable
fun AppNav() {
    val navController: NavHostController = rememberNavController()

    var formData by remember { mutableStateOf(RegistrationData()) }

    NavHost(
        navController = navController,
        startDestination = Dest.Login.route
    ) {
        composable(Dest.Login.route) {
            LoginScreen(
                onLogin = { emailLogin, _ ->
                    if (formData.email.isBlank()) {
                        formData = formData.copy(email = emailLogin)
                    }
                    navController.navigate(Dest.Detail.route)
                },
                onDaftar = { navController.navigate(Dest.Register.route) }
            )
        }

        composable(Dest.Register.route) {
            RegistrationScreen(
                formData = formData,
                onFormChange = { formData = it },
                onSubmit = {                    navController.navigate(Dest.Detail.route)
                }
            )
        }

        composable(Dest.Detail.route) {
            DetailScreen(
                data = formData,
                onDaftarClick = { navController.navigate(Dest.Register.route) }
            )
        }
    }
}

@Composable
fun LoginScreen(
    onLogin: (email: String, password: String) -> Unit,
    onDaftar: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(id = R.string.login_title),
            style = MaterialTheme.typography.titleLarge
        )

        FormInput(
            value = email,
            onValueChange = { email = it },
            label = stringResource(id = R.string.email_label)
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(stringResource(id = R.string.password_label)) },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { onLogin(email, password) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(id = R.string.login_button))
        }

        OutlinedButton(
            onClick = onDaftar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(id = R.string.register_button)) // tombol DAFTAR
        }
    }
}

@Composable
fun RegistrationScreen(
    formData: RegistrationData = RegistrationData(),
    onFormChange: (RegistrationData) -> Unit = {},
    onSubmit: () -> Unit = {}
) {
    var localData by remember { mutableStateOf(formData) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(id = R.string.form_title),
            style = MaterialTheme.typography.titleLarge
        )

        FormInput(
            value = localData.nim,
            onValueChange = {
                localData = localData.copy(nim = it)
                onFormChange(localData)
            },
            label = stringResource(id = R.string.nim_label)
        )

        FormInput(
            value = localData.nama,
            onValueChange = {
                localData = localData.copy(nama = it)
                onFormChange(localData)
            },
            label = stringResource(id = R.string.name_label)
        )

        FormInput(
            value = localData.email,
            onValueChange = {
                localData = localData.copy(email = it)
                onFormChange(localData)
            },
            label = stringResource(id = R.string.email_label)
        )

        FormInput(
            value = localData.alamat,
            onValueChange = {
                localData = localData.copy(alamat = it)
                onFormChange(localData)
            },
            label = stringResource(id = R.string.address_label)
        )

        Button(
            onClick = { onSubmit() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(id = R.string.register_button))
        }
    }
}

@Composable
fun DetailScreen(
    data: RegistrationData,
    onDaftarClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(id = R.string.detail_title),
            style = MaterialTheme.typography.titleLarge
        )

        Text(text = "NIM: ${data.nim}")
        Text(text = "Nama: ${data.nama}")
        Text(text = "Email: ${data.email}")
        Text(text = "Alamat: ${data.alamat}")

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = onDaftarClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(id = R.string.register_button)) // tombol DAFTAR
        }
    }
}



@Composable
fun FormInput(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true)
@Composable
fun RegistrationScreenPreview() {
    Tugas4Theme {
        RegistrationScreen()
    }
}

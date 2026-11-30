package com.example.citaclaraapp.ui.screens.main

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.citaclaraapp.ui.utils.scaffoldEstilo

/**
 * Pantalla principal: una caja de texto para introducir un id y dos
 * botones.
 *  - "Ver todos los posts" navega a la pantalla de listado (LazyColumn).
 *  - "Buscar por id" navega a la pantalla de detalle con el id escrito.
 *  - "Crear post" navega a la pantalla de registro.
 */
@Composable
fun MainScreen(
    viewModel: MainViewModel = viewModel(),
    onRegistrarseClick: () -> Unit,
    onOlvidarPassClick: () -> Unit,
    onLoginCorrecto: () -> Unit
) {

    val email = rememberTextFieldState()
    val pass = rememberTextFieldState()
    val mensaje by viewModel.mensaje.collectAsState()

    // ADDITION 001 - ISMAEL
    //Variable la cual esconde el Text de Olvidar contraseña
    //y hace que se pueda ver al tener un num de intentos >= 3
    var intentos by remember { mutableIntStateOf(0) }


    scaffoldEstilo("Iniciar Sesión"){
        innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Inicia sesión para entrar",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(22.dp))

            TextField(
                state = email,
                label = { Text("Email") }
            )

            Spacer(modifier = Modifier.height(12.dp))

            TextField(
                state = pass,
                label = { Text("Contraseña") }
            )

            Spacer(modifier = Modifier.height(6.dp))

            //Si es >= 3 se muetra el olvidar contraseña
            if (intentos >= 3){

                Text(
                    modifier = Modifier.clickable{
                        onOlvidarPassClick()
                    },
                    color = Color.Blue,
                    text = "¿Olvidaste la contraseña?"
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    //cada vez que da un click, se suma 1
                    intentos++
                    viewModel.iniciarSesion(email.text.toString().trim(),pass.text.toString().trim(), onLoginCorrecto)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Iniciar sesion")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                color = Color.Red,
                text = mensaje,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "¿No tienes una cuenta?    "
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {

                        onRegistrarseClick()

                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Registrate")
                }

            }

//        Button(
//            onClick = { onListUser() },
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text(text = "Ver todos los USUARIOS")
//        }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }

}





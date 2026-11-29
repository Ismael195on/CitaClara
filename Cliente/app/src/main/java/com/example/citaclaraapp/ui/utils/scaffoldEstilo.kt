package com.example.citaclaraapp.ui.utils

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.citaclaraapp.R
import com.example.citaclaraapp.data.model.User
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
//TITULO siempre obligatorio si lo quieres usar, y siempre habrá una top bar
//todo lo demas es opcional
fun scaffoldEstilo(
    titulo: String,
    bottomVisible: Boolean = false,
    drawerVisible: Boolean = false,
    actionButtonVisible: Boolean = false,
    //usuario, cuando hay, sino a null
    user: User? = null,
    //acciones
    onCerrarSesion: () -> Unit = {},
    onListaUsuarios: () -> Unit = {},
    onCrearUAdminClick: () -> Unit = {},
    onJuegosClick: () -> Unit = {},
    onRankingClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    //coso para que no se pongan los textos y demas por encima del menu hamburguesa
    content: @Composable (PaddingValues) -> Unit = {}
){

    var menuAbierto by remember { mutableStateOf(false) }
    var presses by remember { mutableIntStateOf(0) }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        gesturesEnabled = drawerVisible,
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Menú",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.titleLarge
                    )
                    HorizontalDivider()

                    NavigationDrawerItem(
                        label = { Text("Juegos") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            onJuegosClick()
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Ranking") },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            onRankingClick()
                        }
                    )
                    NavigationDrawerItem(
                        label = { Text("Cerrar sesión") },
                        selected = false,
                        onClick = {
                            onCerrarSesion()
                        }
                    )
                }
            }
        }
    ) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.onBackground,
            topBar = {
                TopAppBar(
                    colors = topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ),
                    title = {
                        Text(titulo)
                    },
                    navigationIcon = {
                        if (drawerVisible) {
                            IconButton(onClick = {
                                scope.launch {
                                    if (drawerState.isClosed) drawerState.open() else drawerState.close()
                                }
                            }) {
                                Icon(
                                    painter = painterResource(id = R.drawable.menu),
                                    contentDescription = "Menu"
                                )
                            }
                        }

                    },
                    actions = {
                        if (user != null && user.rol.lowercase() == "admin") {
                            IconButton(onClick = { menuAbierto = true }) {
                                Icon(
                                    painter = painterResource(id = R.drawable.puntitos3),
                                    contentDescription = "Más opciones"
                                )
                            }
                            DropdownMenu(
                                expanded = menuAbierto,
                                onDismissRequest = { menuAbierto = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Lista de usuarios") },
                                    onClick = {
                                        menuAbierto = false
                                        onListaUsuarios()
                                    }
                                )
                            }
                        }
                    }

                )
            },
            bottomBar = {
                if (bottomVisible){
                    BottomAppBar(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    ) {
                        IconButton(
                            modifier = Modifier.weight(1f),
                            onClick = { onHomeClick() }
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.home),
                                contentDescription = "Home"
                            )
                        }
                        IconButton(
                            modifier = Modifier.weight(1f),
                            onClick = { onJuegosClick() }
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.game),
                                contentDescription = "Game"
                            )
                        }
                    }
                }

            },
            floatingActionButton = {
                if (actionButtonVisible){
                    if (user != null){
                        if (user!!.rol.lowercase() == "admin"){
                            FloatingActionButton(onClick = {
                                presses++
                                onCrearUAdminClick()
                            }) {
                                Icon(
                                    painter = painterResource(id = R.drawable.add),
                                    contentDescription = "Add"
                                )
                            }
                        }
                    }
                }

            }
        ) { innerPadding ->
            content(innerPadding)
        }
    }
}


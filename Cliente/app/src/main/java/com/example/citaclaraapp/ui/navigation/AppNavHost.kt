package com.example.citaclaraapp.ui.navigation
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.citaclaraapp.ui.screens.main.MainScreen

/**
 * Rutas de navegación de la app.
 */
object Destinations {
    const val MAIN = "main"

}

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.MAIN,
        modifier = modifier
    ) {

        composable(com.example.citaclaraapp.ui.navigation.Destinations.MAIN) {
            MainScreen(
                onRegistrarseClick = {  },
                onOlvidarPassClick = {  },
                onLoginCorrecto = {  }
            )
        }

    }
}

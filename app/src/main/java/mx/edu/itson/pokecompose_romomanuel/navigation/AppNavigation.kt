package mx.edu.itson.pokecompose_romomanuel.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import mx.edu.itson.pokecompose_romomanuel.ui.screens.LoginScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    // Aquí se definen las rutas
    NavHost(navController = navController, startDestination = Routes.LOGIN_SCREEN){
        // Esto es una especie de swtich, que define que va a renderizar segun la ruta (login, list, etc).
        composable(Routes.LOGIN_SCREEN){
            LoginScreen(onLogginSucces =
                {navController.navigate(Routes.POKEMON_LIST_SCREEN)})
        }

        //composable(Routes.POKEMON_LIST_SCREEN) {PokeDex(onPokemonClick){pokemonNum -> } }
    }

}

object Routes{

    const val LOGIN_SCREEN = "login"
    const val POKEMON_LIST_SCREEN = "list"
    const val POKEMON_DETAIL = "detail"

}

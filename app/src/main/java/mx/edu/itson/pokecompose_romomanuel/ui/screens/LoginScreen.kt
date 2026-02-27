package mx.edu.itson.pokecompose_romomanuel.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun LoginScreen(

    // Se agrega como parámetro de la función LoginScreen (función  lambda),
    // es una función la que recibe.

    // Por eso la define el controldor de navegación

    // En este caso no devuelve nada, por eso " -> Unit"
    onLogginSucces: () -> Unit

){

    // Esto es un "traspaso" para que lso valores que contiene dentro... para que no sea necesario poner ".value",
    // sino que la misma variable representa el valor
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Se puede llamar porque todas las funciones composables pueden llamar a otras funciones composables
    Column(

        // Algunos modificadores ya existen, como fillMaxSize o padding, o padding,
        // otros son
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
            verticalArrangement = Arrangement.Center


    ){
        Text(text = "Inicio de sesión")
        Spacer(modifier = Modifier.height(6.dp))

        // Muchos componentes son de Material 3
        OutlinedTextField(
            value = username,
            // Esto es para que cuando el campo de texto cambie (cuando el usuario escriba)
            // el valor de "username" también se actualice.
            // Si esto no se hace, el valor siempre será el mismo.
            onValueChange ={username = it},
            // Placeholder
            label = {Text(text = "Nombre de usuario")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = password,
            onValueChange ={password = it},
            label = {Text(text = "Contraseña")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Recomendación: Modificadores siempre al inicio o al final de los parámetros.
        Button(

            onClick = {onLogginSucces()},
            modifier = Modifier.fillMaxWidth()

        ) {

            Text(text = "Iniciar sesión")

        }

    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview(){
    LoginScreen()
}
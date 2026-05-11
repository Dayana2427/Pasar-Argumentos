package com.example.pasargumentos.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pasargumentos.screens.PantallaDetalle
import com.example.pasargumentos.screens.PantallaInicio

@Composable
fun NavGraph(
    navController: NavHostController,
    padding: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = "pantallaInicio",
        modifier = Modifier.padding(padding)
    ) {
        composable("pantallaInicio") {
            PantallaInicio(navController)
        }

        composable(
            route = "pantallaDetalle/{nombreUsuario}",
            arguments = listOf(
                navArgument("nombreUsuario") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val nombre = backStackEntry.arguments?.getString("nombreUsuario") ?: "Desconocido "

            PantallaDetalle(nombreUsuario = nombre)

        }
    }
}



















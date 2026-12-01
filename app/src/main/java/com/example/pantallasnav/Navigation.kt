package com.example.pantallasnav

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun NavegacionApp() {
    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {
        composable("inicio") {
            PantallaInicio(
                onNavegar = {
                    navController.navigate("detalles")
                },
                onNavegarCompositor = { nombre ->
                    val nombreCodificado = Uri.encode(nombre)
                    navController.navigate("compositor/$nombreCodificado")
                })
        }

        composable("detalles") {
            PantallaDetalles(onVolver = {
                navController.popBackStack()
            })
        }

        composable(
            "compositor/{nombre}",
            arguments = listOf(
                navArgument("nombre") {
                    type = NavType.StringType
                }
            )

        ) { backStackEntry ->
            val nombre = backStackEntry.arguments

                ?.getString("nombre") ?: ""
            PantallaCompositor(nombre = nombre, onVolver = { navController.popBackStack() })
        }
    }
}
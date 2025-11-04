package com.turingalan.examen.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.turingalan.examen.ui.Route
import com.turingalan.examen.ui.detail.BookDetail
import com.turingalan.examen.ui.results.BookList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val startDestination = Route.List.route

    Scaffold(
    ) { paddingValues ->
        Modifier.padding(paddingValues)


        NavHost(
            navController = navController,
            startDestination = startDestination
        ) {
            composable(Route.List.route) {
                BookList(
                    onShowDetail = { id ->
                        navController.navigate("BookDetail/$id")
                    }
                )
            }
            composable(
                route = "BookDetail/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getLong("id") ?: 0
                BookDetail(
                    bookId = id
                )
            }
        }
    }
}

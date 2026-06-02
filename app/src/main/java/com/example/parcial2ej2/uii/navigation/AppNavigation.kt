package com.example.parcial2ej2.uii.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.parcial2ej2.uii.screens.AddBookScreen
import com.example.parcial2ej2.uii.screens.BookListScreen
import com.example.parcial2ej2.uii.screens.DetailBookScreen
import com.example.parcial2ej2.viewmodel.BookViewModel
import kotlinx.serialization.Serializable

@Serializable
object RutaBookList

@Serializable
object RutaAddBook

@Serializable
data class RutaBookDetail(
    val bookId: Int
)

@Composable
fun AppNavigation(
    viewModel: BookViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = RutaBookList
    ) {
        composable<RutaBookList> {
            BookListScreen(
                viewModel = viewModel,
                onAddBookClick = {
                    navController.navigate(RutaAddBook)
                },
                onBookClick = { id ->
                    navController.navigate(RutaBookDetail(bookId = id))
                }
            )
        }

        composable<RutaAddBook> {
            AddBookScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<RutaBookDetail> { backStackEntry ->
            val detalle: RutaBookDetail = backStackEntry.toRoute()

            DetailBookScreen(
                bookId = detalle.bookId,
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
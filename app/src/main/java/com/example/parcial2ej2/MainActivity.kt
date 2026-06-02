package com.example.parcial2ej2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.parcial2ej2.data.local.Bookdb
import com.example.parcial2ej2.data.repository.BookRepository
import com.example.parcial2ej2.ui.theme.Parcial2ej2Theme
import com.example.parcial2ej2.uii.navigation.AppNavigation
import com.example.parcial2ej2.viewmodel.BookViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            Bookdb::class.java,
            "book_database"
        ).build()

        val repository = BookRepository(db.bookDao())

        enableEdgeToEdge()

        setContent {
            Parcial2ej2Theme {
                val bookViewModel: BookViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return BookViewModel(repository) as T
                        }
                    }
                )

                AppNavigation(viewModel = bookViewModel)
            }
        }
    }
}
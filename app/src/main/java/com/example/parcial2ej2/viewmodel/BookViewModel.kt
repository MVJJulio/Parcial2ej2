package com.example.parcial2ej2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parcial2ej2.data.local.Book
import com.example.parcial2ej2.data.local.BookNote
import com.example.parcial2ej2.data.local.BookWithNotes
import com.example.parcial2ej2.data.repository.BookRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class BookViewModel(
    private val repository: BookRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    val books: StateFlow<List<Book>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) {
                repository.getAllBooks()
            } else {
                repository.searchBooks(query)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun getBookWithNotes(bookId: Int): Flow<BookWithNotes?> {
        return repository.getBookWithNotes(bookId)
    }

    fun addBook(title: String, author: String, synopsis: String) {
        if (title.isBlank() || author.isBlank() || synopsis.isBlank()) return

        viewModelScope.launch {
            repository.insertBook(
                Book(
                    title = title.trim(),
                    author = author.trim(),
                    synopsis = synopsis.trim()
                )
            )
        }
    }

    fun addNote(bookId: Int, content: String) {
        if (content.isBlank()) return

        viewModelScope.launch {
            repository.insertNote(
                BookNote(
                    bookId = bookId,
                    content = content.trim(),
                    dateTimestamp = System.currentTimeMillis()
                )
            )
        }
    }
}
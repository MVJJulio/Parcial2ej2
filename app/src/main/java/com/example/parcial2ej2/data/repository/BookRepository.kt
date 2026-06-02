package com.example.parcial2ej2.data.repository

import com.example.parcial2ej2.data.local.Book
import com.example.parcial2ej2.data.local.BookDAO
import com.example.parcial2ej2.data.local.BookNote
import com.example.parcial2ej2.data.local.BookWithNotes
import kotlinx.coroutines.flow.Flow

class BookRepository(
    private val dao: BookDAO
) {
    fun getAllBooks(): Flow<List<Book>> {
        return dao.getAllBooks()
    }

    fun searchBooks(query: String): Flow<List<Book>> {
        return dao.searchBooks(query)
    }

    fun getBookWithNotes(bookId: Int): Flow<BookWithNotes?> {
        return dao.getBookWithNotes(bookId)
    }

    suspend fun insertBook(book: Book) {
        dao.insertBook(book)
    }

    suspend fun insertNote(note: BookNote) {
        dao.insertNote(note)
    }
}
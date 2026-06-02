package com.example.parcial2ej2.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDAO{
    @Query("SELECT * FROM books ORDER BY title ASC")
    fun getAllBooks(): Flow<List<Book>>

    @Query("""
        SELECT * FROM books 
        WHERE title LIKE '%' || :query || '%' 
        OR author LIKE '%' || :query || '%'
        ORDER BY title ASC
    """)
    fun searchBooks(query: String): Flow<List<Book>>

    @Insert
    suspend fun insertBook(book: Book)

    @Insert
    suspend fun insertNote(note: BookNote)

    @Transaction
    @Query("SELECT * FROM books WHERE id = :bookId")
    fun getBookWithNotes(bookId: Int): Flow<BookWithNotes?>
}
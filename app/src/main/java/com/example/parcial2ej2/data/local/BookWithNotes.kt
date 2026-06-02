package com.example.parcial2ej2.data.local

import androidx.room.Embedded
import androidx.room.Relation


data class BookWithNotes(
    @Embedded val book: Book,

    @Relation(
        parentColumn = "id",
        entityColumn = "bookId"
    )
    val notes: List<BookNote>
)
package com.example.parcial2ej2.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Book::class, BookNote::class],
    version = 1
) abstract class Bookdb : RoomDatabase() {
    abstract fun bookDao(): BookDAO
}
package com.turingalan.examen.data.repository

import com.turingalan.examen.data.model.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {

    suspend fun searchBooks(search:String): List<Book>
    suspend fun readOne(id:Long): Flow<Book?>
    suspend fun readAll():Flow<List<Book>>
}
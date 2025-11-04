package com.turingalan.examen.ui.detail

import androidx.compose.foundation.layout.*
import com.turingalan.examen.data.model.Book
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle



@Composable
fun BookDetail(
    bookId: Long,
    viewModel: BookDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when(uiState){
        is DetailUiState.New -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            viewModel.readOne(bookId)
        }
        is DetailUiState.Loaded -> {
            val book = (uiState as DetailUiState.Loaded).book

            BookDetailScreen(
                book = book,
            )
        }
        is DetailUiState.Error -> {
            val errorMessage = (uiState as DetailUiState.Error).message
            BookDetailScreen(
                error = errorMessage,
            )
        }
    }
}


@Composable
fun BookDetailScreen(
    book: Book?=null,
    error : String?=null
) {
    if(book!=null){
        Scaffold { paddingValues ->

            Card(
                modifier = Modifier
                    .padding(top = 60.dp, start = 8.dp, end = 8.dp)
                    .padding(paddingValues)
                    .fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = book.author,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = book.editorial,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = book.isbn,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = book.publicationYear.toString(),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = book.editionYear.toString(),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }else {
        Text( modifier = Modifier
            .padding(top = 90.dp),
            text = error!!)
    }
}
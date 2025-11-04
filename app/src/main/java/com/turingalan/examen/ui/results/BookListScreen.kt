package com.turingalan.examen.ui.results

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.turingalan.examen.data.model.Book


@Composable
fun BookList(
    onShowDetail: (Int) -> Unit,
    viewModel: BookListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when(uiState){

        is ListlUiState.New -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            viewModel.readAll()
        }
        is ListlUiState.Loaded -> {
            val book = (uiState as ListlUiState.Loaded).books

            BookListScreen(
                books = book,
                modifier = Modifier,
                onShowDetail= onShowDetail

            )
        }
        is ListlUiState.Error -> {
            val errorMessage = (uiState as ListlUiState.Error).message
            BookListScreen(
                error = errorMessage,
                modifier = Modifier,
            )
        }
    }
}

@Composable
fun BookListScreen(
    books : List<Book>?=null,
    modifier: Modifier = Modifier,
    onShowDetail: (Int) -> Unit?= {},
    error:String?=null
) {
    if(books!=null){
        Scaffold { paddingValues ->
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(8.dp, top=60.dp)
            ) {
                items(
                    items = books,
                    key = { it.id }
                ) { book ->
                    Card(
                        modifier = modifier
                            .padding(8.dp)
                            .fillMaxWidth()
                            .clickable { onShowDetail(book.id.toInt()) },
                        elevation = CardDefaults.cardElevation(defaultElevation = 16.dp)
                    ) {
                        Row {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = book.title,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = book.author,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = book.editorial,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }else{
        Text( modifier = Modifier
            .padding(top = 90.dp),
            text = error!!)
    }

}
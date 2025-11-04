package com.turingalan.examen.ui.results

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookListViewModel @Inject constructor(
    private val _repository: BookRepository
): ViewModel() {

    private val _uiState = MutableStateFlow<ListlUiState>(ListlUiState.New)

    val uiState: StateFlow<ListlUiState>
        get() = _uiState.asStateFlow()

    fun readAll() {
        viewModelScope.launch {
            _uiState.value = ListlUiState.New
            delay(1000)
            _repository.readAll()
                .catch { exception ->
                    _uiState.value = ListlUiState.Error(exception.message ?: "Error desconocido")
                }
                .collect { booksLista ->
                    _uiState.value = ListlUiState.Loaded(booksLista)
                }
        }
    }
}

sealed class ListlUiState(){
    object New: ListlUiState()
    data class Error(val message : String): ListlUiState()
    data class Loaded(val books: List<Book> ) : ListlUiState()
}

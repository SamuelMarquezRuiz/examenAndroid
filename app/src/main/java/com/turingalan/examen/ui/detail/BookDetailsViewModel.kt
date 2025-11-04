package com.turingalan.examen.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

@HiltViewModel
class BookDetailViewModel @Inject constructor(
    private val _repository: BookRepository
): ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.New)

    val uiState: StateFlow<DetailUiState>
        get() = _uiState.asStateFlow()

    fun readOne(id: Long) {
        viewModelScope.launch {
            _uiState.value = DetailUiState.New
            delay(1000)
            _repository.readOne(id)
                .catch { exception ->
                    _uiState.value = DetailUiState.Error(exception.message ?: "Error desconocido")
                }
                .collect { book ->
                    if (book != null) {
                        _uiState.value = DetailUiState.Loaded(book)
                    } else {
                        _uiState.value = DetailUiState.Error("Libro no encontrado con id: $id")
                    }
                }
        }

    }

}


sealed class DetailUiState(){
    object New: DetailUiState()
    data class Error(val message : String): DetailUiState()
    data class Loaded(val book: Book) : DetailUiState()
}

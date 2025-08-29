package com.example.books

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.books.components.BookEvent
import com.example.books.components.SortByAuthor
import com.example.books.components.SortByFictional
import com.example.books.components.SortByRead
import com.example.books.components.SortByTitle
import com.example.books.components.SortOrder
import com.example.books.utils.getBooks
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class ListBooksViewModel :ViewModel() {
    private val _books: MutableState<List<BookVM>> = mutableStateOf(emptyList())
    var books: State<List<BookVM>> = _books

    private val _sortOrder: MutableState<SortOrder> = mutableStateOf(SortByAuthor)
    var sortOrder: State<SortOrder> = _sortOrder

    init {
        loadBooks(sortOrder.value)
    }

    private fun loadBooks(sortOrder: SortOrder){
         getBooks(sortOrder).onEach { books ->
             _books.value = books
         }.launchIn(viewModelScope)
    }
    fun onEvent(event: BookEvent){
        when(event){
            is BookEvent.Delete -> {deleteBook(event.book)}
            is BookEvent.Order -> {
                _sortOrder.value = event.order
                sortBooks(_books.value, event.order)
            }
        }
    }

    private fun deleteBook(book: BookVM) {
        _books.value = _books.value.filter { it != book }
    }
    fun addOrUpdateBook(book: BookVM) {
        val currentList = _books.value.toMutableList()
        val index = currentList.indexOfFirst { it.id == book.id }
        if (index != -1) {
            currentList[index] = book
        } else {
            currentList.add(book.copy(id = generateBookId()))
        }
        _books.value = currentList
    }

    private fun generateBookId(): Int {
        return (_books.value.maxOfOrNull { it.id } ?: 0) + 1
    }


}
private fun sortBooks(books: List<BookVM>, sortOrder: SortOrder): List<BookVM> {
    return when (sortOrder) {
        is SortByAuthor -> books.sortedBy { it.author }
        is SortByTitle -> books.sortedBy { it.title.lowercase() }
        is SortByFictional -> books.sortedBy { it.bookType == Fiction }
        is SortByRead -> books.sortedBy { it.read }
    }
}
package com.example.books.addedit

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.books.BookVM
import com.example.books.ListBooksViewModel
import com.example.books.components.SortByAuthor
import com.example.books.utils.getBook
import com.example.books.utils.getBooks
import kotlinx.coroutines.launch

class AddEditBookViewModel( bookId: Int = -1,private val listBooksViewModel: ListBooksViewModel) : ViewModel() { //val dao: BooksDao

    private val _book = mutableStateOf(BookVM())
    val book:  State<BookVM> = _book

    private fun findBook(bookId: Int){
        _book.value = getBook(bookId) ?:BookVM()
//        viewModelScope.launch {
//            val bookEntity = dao.getBook(bookId)
//            _book.value = bookEntity?.let{BookVM.fromEntity(it)} ?: BookVM()
//        }
    }
    init {
        findBook(bookId)
    }

    fun onEvent(event: AddEditBookEvent) {
        when (event) {
            is AddEditBookEvent.EnteredAuthor -> {
                _book.value = book.value.copy(author = event.author)
            }

            is AddEditBookEvent.EnteredTitle -> {
                _book.value = book.value.copy(title = event.title)
            }

            is AddEditBookEvent.BookRead -> _book.value = _book.value.copy(read = !_book.value.read)
            is AddEditBookEvent.TypeChanged -> {
                _book.value = book.value.copy(bookType = event.bookType)
            }

            AddEditBookEvent.SaveBook -> {
//                viewModelScope.launch {
//                    if (book.value.title.isEmpty() || book.value.author.isEmpty()){
//                        _eventFlow.emit(AddEditBookUiEvent.ShowMessage("Unable to save book"))
//                    }else{
//                        val entity = book.value.toEntity()
//                        dao.upsertBook(entity)
//                        _eventFlow.emit(AddEditBookUiEvent.SavedBook)
//                    }
//                }
                listBooksViewModel.addOrUpdateBook(book.value)
            }
        }
    }
}
    // Simulated in-memory book list
//    private val books = mutableListOf<BookVM>()
//
//    private fun addOrUpdateBook(book: BookVM) {
//        val index = books.indexOfFirst { it.id == book.id }
//        if (index != -1) {
//            // Update existing book
//            books[index] = book
//        } else {
//            // Add new book with a generated ID
//            val newBook = book.copy(id = generateBookId())
//            books.add(newBook)
//        }
//    }
//
//
//
//    // Simple ID generator (you can improve this)
//    fun generateBookId(): Int {
//        return (books.maxOfOrNull { it.id } ?: 0) + 1
//    }
//
//}
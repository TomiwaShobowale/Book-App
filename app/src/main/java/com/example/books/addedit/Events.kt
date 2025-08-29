package com.example.books.addedit

import com.example.books.BookType

sealed class AddEditBookEvent {
    data class EnteredAuthor(val author: String) : AddEditBookEvent()
    data class EnteredTitle(val title: String) : AddEditBookEvent()
    object BookRead : AddEditBookEvent()
    data class TypeChanged(val bookType: BookType) : AddEditBookEvent()
    object SaveBook : AddEditBookEvent()
}

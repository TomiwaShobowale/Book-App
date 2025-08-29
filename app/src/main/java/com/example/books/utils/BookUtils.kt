package com.example.books.utils

import com.example.books.BookVM
import com.example.books.Fiction
import com.example.books.NonFiction
import com.example.books.components.SortByAuthor
import com.example.books.components.SortByFictional
import com.example.books.components.SortByRead
import com.example.books.components.SortByTitle
import com.example.books.components.SortOrder
import kotlinx.coroutines.flow.flow

private val booksList:MutableList<BookVM> = mutableListOf(
    BookVM(100,"Catch-22", author = "Joseph Heller", read= true),
    BookVM(101,"To kill a Mockingbird", author = "Harper Lee", read =true),
    BookVM(102,"A Tale Of Two Cities", author = "Charles Dickens", read =false),
    BookVM(103,"On the Origin of Species", author = "Charles Darwin", read =false, bookType = NonFiction),
    BookVM(104,"A Brief History Of Time", author = "Stephen Hawkins", read =true, bookType = NonFiction),
)
fun getBook(bookId:Int): BookVM?{
    return booksList.find { it.id == bookId }
}
fun getBooks(orderBy:SortOrder) = flow{
//    val books: List<BookVM> = listOf(
//        BookVM(100,"Catch-22", author = "Joseph Heller", read= true),
//        BookVM(101,"To kill a Mockingbird", author = "Harper Lee", read =true),
//        BookVM(102,"A Tale Of Two Cities", author = "Charles Dickens", read =false),
//        BookVM(103,"On the Origin of Species", author = "Charles Darwin", read =false, bookType = NonFiction),
//        BookVM(ASD\`104,"A Brief History Of Time", author = "Stephen Hawkins", read =true, bookType = NonFiction),
//    )
    emit( when(orderBy){
        SortByAuthor -> booksList.sortedBy { it.author}
        SortByFictional ->booksList.sortedBy { it.bookType == Fiction }
        SortByRead -> booksList.sortedBy { it.read }
        SortByTitle-> booksList.sortedBy { it.title.lowercase() }

    })
}
//fun addOrUpdateBook(book:BookVM){
//    val existingBook = booksList.find { it.id == book.id}
//
//    existingBook ?.let {
//        booksList.remove(it)
//    }
//    booksList.add(book)
//}
//fun deleteBook(book: BookVM) {
//    booksList.removeIf { it.id == book.id }
//}
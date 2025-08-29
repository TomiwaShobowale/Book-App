package com.example.books.utils

//import kotlinx.serialization.Serializable

//@Serializable
//object BooksListScreen
//@Serializable
//data class AddEditBookScreen(val bookId: Int)
sealed class Screen(val route: String){
    data object BooksListScreen:Screen ("books_list_screen")
    data class AddEditBookScreen(val bookId: Int) : Screen("add_edit_book_screen/$bookId"){
        companion object {
            const val routeWithArg = "add_edit_book_screen/{bookId}"
        }
    }

}

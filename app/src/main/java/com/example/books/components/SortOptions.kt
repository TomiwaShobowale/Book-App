package com.example.books.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.books.BookVM

@Composable
fun SortOptions(bookOrder: SortOrder, onSortOrderChange:(SortOrder)-> Unit){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButtonWithLabel(
            label = "Author",
            selected = bookOrder is SortByAuthor,
            onClick = { onSortOrderChange(SortByAuthor) }
        )
        RadioButtonWithLabel(
            label = "Title",
            selected = bookOrder is SortByTitle,
            onClick = { onSortOrderChange(SortByTitle) }
        )
        RadioButtonWithLabel(
            label = "Fictional",
            selected = bookOrder is SortByFictional,
            onClick = { onSortOrderChange(SortByFictional) }
        )
        RadioButtonWithLabel(
            label = "Read",
            selected = bookOrder is SortByRead,
            onClick = { onSortOrderChange(SortByRead) }
        )
    }
}

@Composable
fun RadioButtonWithLabel(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick
        )
        androidx.compose.material3.Text(text = label)
    }
}


sealed class SortOrder{
}
data object SortByAuthor : SortOrder()
data object SortByTitle : SortOrder()
data object SortByRead : SortOrder()
data object SortByFictional : SortOrder()


data class NotesState(
    val books: List<BookVM> = emptyList(),
    val bookOrder: SortOrder = SortByAuthor,
)

sealed class BookEvent{
    data class Order(val order: SortOrder): BookEvent()
    data class Delete(val book: BookVM): BookEvent()
}
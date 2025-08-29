package com.example.books

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.books.components.BookCard
import com.example.books.components.BookEvent
import com.example.books.components.SortByAuthor
import com.example.books.components.SortOptions

import com.example.books.components.SortOrder
//import com.example.books.utils.AddEditBookScreen
import com.example.books.utils.Screen
import kotlinx.coroutines.launch


@Composable
fun ListBookScreen(navController: NavController, booksViewModel: ListBooksViewModel) {
    val  snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Screen.AddEditBookScreen(-1).route)
                },
                modifier = Modifier.background(Color.White)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add a book")
            }
        }
    ) { contentPadding ->
        Column(
            modifier = Modifier
                .padding(contentPadding)
                .padding(horizontal = 8.dp)
                .fillMaxSize()
        ) {
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                textAlign = TextAlign.Center,
                text = stringResource(id = R.string.app_name),
                style = TextStyle(fontSize = 32.sp)
            )


            SortOptions(bookOrder = booksViewModel.sortOrder.value, onSortOrderChange = { order ->
                booksViewModel.onEvent(BookEvent.Order(order))
            })



            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn {
                items(
                    items = booksViewModel.books.value,
                    key = { it.id })
                { book ->
                    BookCard(
                        book, onDeleteClick = {
                            booksViewModel.onEvent(BookEvent.Delete(book))
                            scope.launch {
                                snackbarHostState.showSnackbar("Deleted Book Successfully")
                            }

                        },
                        modifier = Modifier.clickable {
                            navController.navigate(Screen.AddEditBookScreen(book.id).route)
                        })
                    Spacer(modifier = Modifier.height(8.dp))

                }

            }
        }
    }
}
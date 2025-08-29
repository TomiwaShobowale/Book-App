package com.example.books.addedit

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.books.BookVM
import com.example.books.Fiction
import com.example.books.NonFiction

import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.ui.text.style.TextAlign
//import com.example.books.utils.BooksListScreen
import com.example.books.utils.Screen


@Composable
fun AddEditBookScreen(
    navController: NavHostController,
    viewModel: AddEditBookViewModel
){
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewModel.onEvent(AddEditBookEvent.SaveBook)
                    navController.navigate(Screen.BooksListScreen.route)
                }, 
            )
            {
                Icon(imageVector = Icons.Default.Save, contentDescription = "Save book")
            }
        }
    ) { contentPadding ->
        val book = viewModel.book.value
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
                .background(color = book.bookType.backgroundColor)
        ){
            Text(
                style = MaterialTheme.typography.headlineLarge,
                text = "Add/Edit Book",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                textAlign = TextAlign.Center
                //STIL DOING IT ???
            )
            OutlinedTextField(
                value = book.author,
                label = { Text("Author") },
                onValueChange = {
                    viewModel.onEvent(AddEditBookEvent.EnteredAuthor(it))
                },
                singleLine = true,
                textStyle = MaterialTheme.typography.headlineMedium.copy(color = book.bookType.foregroundColor),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = book.title,
                label = { Text("Title") },
                onValueChange = {
                    viewModel.onEvent(AddEditBookEvent.EnteredTitle(it))
                },
                singleLine = true,
                textStyle = MaterialTheme.typography.headlineMedium.copy(color = book.bookType.foregroundColor),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Read",
                    modifier = Modifier.align(Alignment.CenterVertically),
                    style = MaterialTheme.typography.headlineMedium.copy(color = book.bookType.foregroundColor),
                )
                Checkbox(
                    checked = book.read,
                    onCheckedChange = {
                        viewModel.onEvent(AddEditBookEvent.BookRead)
                    }
                )
            }
            Row (modifier = Modifier.fillMaxWidth()){
                HorizontalTextRadioButton(
                    selected = book.bookType::class == Fiction::class,
                    text = "Fiction",
//                    color = book.bookType.foregroundColor,
                    onOptionSelected ={
                        viewModel.onEvent(AddEditBookEvent.TypeChanged(Fiction))
                    })
                HorizontalTextRadioButton(
                    selected = book.bookType::class == NonFiction::class,
                    text = "Non-Fiction",
//                    color = book.bookType.foregroundColor,
                    onOptionSelected = {
                        viewModel.onEvent(AddEditBookEvent.TypeChanged(NonFiction))
                    })
            }
        }
    }
}
@Composable
fun HorizontalTextRadioButton(
    selected: Boolean,
    text: String,
//    color: Color,
    onOptionSelected: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(end = 16.dp)
            .clickable { onOptionSelected() }
    ) {
        RadioButton(
            selected = selected,
            onClick = onOptionSelected,
//            colors = RadioButtonDefaults.colors(selectedColor = color)
        )
        Text(
            text = text,
//            color = color,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start = 4.dp)
        )
    }
}

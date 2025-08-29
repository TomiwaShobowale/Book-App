package com.example.books.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.books.BookVM
import com.example.books.R

@Composable
fun BookCard(book: BookVM, onDeleteClick:(BookVM)-> Unit, modifier: Modifier){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(127.dp)
            .background(
                color = book.bookType.backgroundColor,
                shape = RoundedCornerShape(10.dp)
            )
            .padding(16.dp)
            .then(modifier)
    ) {


        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
//                Text(
//                    text = book.title,
//                    style = TextStyle(fontSize = 32.sp, color = book.bookType.foregroundColor),
//                    maxLines = 1,
//                    overflow = TextOverflow.Ellipsis
//                )
                Column {
                    Text(
                        text = book.title,
                        style = TextStyle(fontSize = 32.sp, color = book.bookType.foregroundColor),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (book.read) {
                    Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = stringResource(id = R.string.delete)
                    )

                }
            }
            Text(
                book.author,
                style = TextStyle(fontSize = 32.sp, color = book.bookType.foregroundColor),
                maxLines = 10,
                overflow = TextOverflow.Ellipsis
            )
            IconButton(
                onClick = {onDeleteClick(book)},
                modifier = Modifier.align(Alignment.End)
            ) {
                Icon(imageVector = Icons.Default.Delete,
                    contentDescription = stringResource(id = R.string.delete),
                    tint = Color.White

                )
            }

        }
    }
}
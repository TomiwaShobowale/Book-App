package com.example.books

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.toRoute
import com.example.books.addedit.AddEditBookScreen
import com.example.books.addedit.AddEditBookViewModel
import com.example.books.ui.theme.BooksTheme
import com.example.books.utils.Screen

//import com.example.books.utils.AddEditBookScreen
//import com.example.books.utils.BooksListScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BooksTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    val listBooksViewModel = viewModel<ListBooksViewModel>()
                    NavHost(
                        navController = navController,
                        startDestination = Screen.BooksListScreen.route ,
                        modifier = Modifier.padding(innerPadding)
                    ){
                        composable( route = Screen.BooksListScreen.route){
//                            val books = viewModel<ListBooksViewModel>()
                            ListBookScreen(navController, listBooksViewModel)
                    }
                        composable(
                            route = Screen.AddEditBookScreen.routeWithArg,
                            arguments = listOf(navArgument("bookId") { type = NavType.IntType })
                        ) { navBackStackEntry ->
                            val bookId = navBackStackEntry.arguments?.getInt("bookId") ?: -1
                            val addEditBookViewModel = remember {
                                AddEditBookViewModel(bookId, listBooksViewModel)
                            }
                            AddEditBookScreen(
                                navController = navController,
                                viewModel = addEditBookViewModel
                            )
                        }
//                            val addEditViewModel = viewModel<AddEditBookViewModel>()
//                            AddEditBookScreen(navController = navController, viewModel = addEditViewModel)
                        }

                    }

                }
            }
        }
    }

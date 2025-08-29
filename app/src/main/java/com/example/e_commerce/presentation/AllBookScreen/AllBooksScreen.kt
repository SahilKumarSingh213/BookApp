//package com.example.e_commerce.presentation.AllBookScreen
//
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.ui.Modifier
//import androidx.hilt.navigation.compose.hiltViewModel
//import androidx.navigation.NavHostController
//import com.example.e_commerce.presentation.Effects_Folder.AnimateShimmer
//import com.example.e_commerce.presentation.UI_Components.BookCart
//import com.example.e_commerce.presentation.ViewModel
//
//@Composable
//
//fun AllBooksScreen(navHostController: NavHostController,
//     modifier: Modifier = Modifier,
//     viewModel: ViewModel = hiltViewModel(),
//
//) {
//
//    LaunchedEffect(Unit) {
//
//        viewModel.BringAllBooks()
//    }
//
//    val res = viewModel.state.value
//
//    when {
//        res.isLoading -> {
//
//            Column(
//                modifier = modifier.fillMaxSize()
//            ) {
//                LazyColumn {
//                    items(count = 10) {
//                        AnimateShimmer()
//                    }
//                }
//            }
//        }
//        res.error.isNotEmpty() -> {
//            Text(text = res.error,modifier=modifier)
//        }
//
//        res.items.isNotEmpty()->{
//
//            Column(
//                modifier = modifier.fillMaxSize()
//            ) {
//                LazyColumn(modifier = modifier.fillMaxSize()) {
//                    items(res.items) {
//
//                        BookCart(
//                            author = it.boookAuthor,
//                            imageUrl = it.image,
//                            title = it.bookName,
//                            description = it.bookDescription,
//                            navHostController = navHostController,
//                            bookUrl = it.bookUrl
//                        )
//
//                    }
//
//                }
//            }
//        }
//        else -> Text(text = "No Book Available",modifier=modifier)
//
//    }
//
//
//}

package com.example.e_commerce.presentation.AllBookScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.e_commerce.presentation.Effects_Folder.AnimateShimmer
import com.example.e_commerce.presentation.UI_Components.BookCart
import com.example.e_commerce.presentation.ViewModel

@Composable
fun AllBooksScreen(
    navHostController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: ViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.BringAllBooks()
    }

    val res = viewModel.state.value

    when {
        res.isLoading -> {
            Column(modifier = modifier.fillMaxSize()) {
                LazyColumn {
                    items(10) {
                        AnimateShimmer()
                    }
                }
            }
        }

        res.error.isNotEmpty() -> {
            Text(text = res.error, modifier = modifier)
        }

        res.items.isNotEmpty() -> {
            Column(modifier = modifier.fillMaxSize()) {
                LazyColumn(modifier = modifier.fillMaxSize()) {
                    items(res.items) {
                        BookCart(
                            author = it.bookAuthor,
                            imageUrl = it.imageUrl,
                            title = it.bookName,
                            description = it.bookDescription,
                            navHostController = navHostController,
                            bookUrl = it.bookUrl
                        )
                    }
                }
            }
        }

        else -> Text(text = "No Book Available", modifier = modifier)
    }
}


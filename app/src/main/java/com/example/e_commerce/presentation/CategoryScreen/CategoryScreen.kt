package com.example.e_commerce.presentation.CategoryScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.e_commerce.presentation.Effects_Folder.categoryShimmer
import com.example.e_commerce.presentation.UI_Components.BookCategoryCard
import com.example.e_commerce.presentation.ViewModel

@Composable
fun CategoryScreen(
    viewModel: ViewModel = hiltViewModel(),
    navHostController: NavHostController
) {
    LaunchedEffect(Unit) {
        viewModel.BringCategory()
    }

    val res = viewModel.state.value

    Column(modifier = Modifier.fillMaxSize()) {
        when {
            res.isLoading -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(10) {
                        categoryShimmer()
                    }
                }
            }

            res.error.isNotEmpty() -> {
                Text(text = res.error)
            }

            res.category.isNotEmpty() -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(res.category) { category ->
                        BookCategoryCard(
                            imageUrl = category.categoryImageUrl,
                            category = category.name,
                            navHostController = navHostController
                        )
                    }
                }
            }
        }
    }
}



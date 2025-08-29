package com.example.e_commerce.domain.repo

import com.example.e_commerce.common.BookCategoryModel
import com.example.e_commerce.common.BookModel
import com.example.e_commerce.common.ResultState
import kotlinx.coroutines.flow.Flow

interface AllBookRepo {

  fun getAllBooks(): Flow<ResultState<List<BookModel>>>
  fun getBookByCategory(): Flow<ResultState<List<BookCategoryModel>>>
  fun getAllBookByCategory(category: String): Flow<ResultState<List<BookModel>>>

}
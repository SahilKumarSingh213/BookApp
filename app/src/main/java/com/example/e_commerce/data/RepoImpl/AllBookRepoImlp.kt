package com.example.e_commerce.data.RepoImpl

import android.R.attr.value
import com.example.e_commerce.common.BookCategoryModel
import com.example.e_commerce.common.BookModel
import com.example.e_commerce.common.ResultState
import com.example.e_commerce.domain.repo.AllBookRepo
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class AllBookRepoImlp @Inject constructor(val firebaseDatabase: FirebaseDatabase) : AllBookRepo {

    override fun getAllBooks(): Flow<ResultState<List<BookModel>>> = callbackFlow {

        trySend(ResultState.Loading)

        val valueEvent = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                var items: List<BookModel> = emptyList()
                items = snapshot.children.map { value ->
                    value.getValue<BookModel>()!!
                }
                trySend(ResultState.Success(items))
            }

            override fun onCancelled(error: DatabaseError) {

                trySend(ResultState.Error(error.toException()))
            }
        }

        firebaseDatabase.reference.child("Books").addValueEventListener(valueEvent)

        awaitClose() {
            firebaseDatabase.reference.removeEventListener(valueEvent)
            close()
        }
    }

    override fun getBookByCategory(): Flow<ResultState<List<BookCategoryModel>>> = callbackFlow {

        trySend(ResultState.Loading)

        val valueEvent = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                var items: List<BookCategoryModel> = emptyList()
                items = snapshot.children.map { value ->
                    value.getValue<BookCategoryModel>()!!
                }

                trySend(ResultState.Success(items))
            }

            override fun onCancelled(error: DatabaseError) {
                trySend(ResultState.Error(error.toException()))
            }


        }
        firebaseDatabase.reference.child("BooksCategory").addValueEventListener(valueEvent)

        awaitClose {
            firebaseDatabase.reference.removeEventListener(valueEvent)
            close()
        }
    }

    override fun getAllBookByCategory(category: String): Flow<ResultState<List<BookModel>>> =
        callbackFlow {
            trySend(ResultState.Loading)
            val valueEvent = object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot){

                    var items: List<BookModel> = emptyList()
                    items = snapshot.children.filter { value ->
                        value.getValue<BookModel>()!!.Category == category
                    }.map { value ->
                        value.getValue<BookModel>()!!
                    }
                    trySend(ResultState.Success(items))

                }
                override fun onCancelled(error: DatabaseError) {
                    trySend(ResultState.Error(error.toException()))
                }


            }

            firebaseDatabase.reference.child("Books").addValueEventListener(valueEvent)
            awaitClose {
                firebaseDatabase.reference.removeEventListener(valueEvent)
                close()
            }


        }

}

//
//package com.example.e_commerce.data.RepoImpl
//
//import com.example.e_commerce.common.BookCategoryModel
//import com.example.e_commerce.common.BookModel
//import com.example.e_commerce.common.ResultState
//import com.example.e_commerce.domain.repo.AllBookRepo
//import com.google.firebase.database.*
//import com.google.firebase.database.ktx.getValue
//import kotlinx.coroutines.channels.awaitClose
//import kotlinx.coroutines.flow.Flow
//import kotlinx.coroutines.flow.callbackFlow
//import javax.inject.Inject
//
//class AllBookRepoImpl @Inject constructor(
//    private val firebaseDatabase: FirebaseDatabase
//) : AllBookRepo {
//
//    override fun getAllBooks(): Flow<ResultState<List<BookModel>>> = callbackFlow {
//        trySend(ResultState.Loading)
//
//        val valueEvent = object : ValueEventListener {
//            override fun onDataChange(snapshot: DataSnapshot) {
//                val items = snapshot.children.mapNotNull { it.getValue<BookModel>() }
//                trySend(ResultState.Success(items))
//            }
//
//            override fun onCancelled(error: DatabaseError) {
//                trySend(ResultState.Error(error.toException()))
//            }
//        }
//
//        firebaseDatabase.reference.child("Books").addValueEventListener(valueEvent)
//
//        awaitClose {
//            firebaseDatabase.reference.removeEventListener(valueEvent)
//            close()
//        }
//    }
//
//    override fun getBookByCategory(): Flow<ResultState<List<BookCategoryModel>>> = callbackFlow {
//        trySend(ResultState.Loading)
//
//        val valueEvent = object : ValueEventListener {
//            override fun onDataChange(snapshot: DataSnapshot) {
//                val items = snapshot.children.mapNotNull { it.getValue<BookCategoryModel>() }
//                trySend(ResultState.Success(items))
//            }
//
//            override fun onCancelled(error: DatabaseError) {
//                trySend(ResultState.Error(error.toException()))
//            }
//        }
//
//        firebaseDatabase.reference.child("BooksCategory").addValueEventListener(valueEvent)
//
//        awaitClose {
//            firebaseDatabase.reference.removeEventListener(valueEvent)
//            close()
//        }
//    }
//
//    override fun getAllBookByCategory(category: String): Flow<ResultState<List<BookModel>>> =
//        callbackFlow {
//            trySend(ResultState.Loading)
//
//            val valueEvent = object : ValueEventListener {
//                override fun onDataChange(snapshot: DataSnapshot) {
//                    val items = snapshot.children
//                        .mapNotNull { it.getValue<BookModel>() }
//                        .filter { it.category == category }
//
//                    trySend(ResultState.Success(items))
//                }
//
//                override fun onCancelled(error: DatabaseError) {
//                    trySend(ResultState.Error(error.toException()))
//                }
//            }
//
//            firebaseDatabase.reference.child("Books").addValueEventListener(valueEvent)
//
//            awaitClose {
//                firebaseDatabase.reference.removeEventListener(valueEvent)
//                close()
//            }
//        }
//}

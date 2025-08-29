package com.example.e_commerce.data.di

import com.example.e_commerce.data.RepoImpl.AllBookRepoImlp
import com.example.e_commerce.domain.repo.AllBookRepo
import com.google.firebase.Firebase
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.database
import com.google.firebase.storage.FirebaseStorage
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object HiltModule{

    @Provides
    @Singleton
    fun provideRealTimeDatabase() : FirebaseDatabase{
        return FirebaseDatabase.getInstance()
    }

    @Provides
    @Singleton
    fun provideFirebaseStorage() : FirebaseStorage{

        return FirebaseStorage.getInstance()
    }

    @Provides
    @Singleton
    fun provideAllBookRepo(firebaseDatabase: FirebaseDatabase) : AllBookRepo {

              return AllBookRepoImlp(firebaseDatabase)
    }
    }

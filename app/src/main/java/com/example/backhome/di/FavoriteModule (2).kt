package com.example.backhome.di

import com.example.backhome.data.repository.FavoriteRepositoryImpl
import com.example.backhome.domain.repository.FavoriteRepository
import com.example.backhome.viewmodel.favorite.FavoriteViewModel
import com.google.firebase.firestore.FirebaseFirestore
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val favoriteModule = module {
    single { FirebaseFirestore.getInstance() }
    single<FavoriteRepository> { FavoriteRepositoryImpl(get()) }

    // 👈 تحديد الحقن بدقة عشان Koin ما يتلخبطش بين الـ parameters
    viewModel { FavoriteViewModel(repository = get(), firebaseAuth = get()) }
}
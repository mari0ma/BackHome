package com.example.backhome.di


import com.example.backhome.data.repository.LoginRepoImp
import com.example.backhome.domain.repository.LoginRepository
import com.example.backhome.viewmodel.auth.LoginViewModel
import com.google.firebase.auth.FirebaseAuth
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val authModule = module {
    single { FirebaseAuth.getInstance() }

    single<LoginRepository> { LoginRepoImp(get()) }
    viewModel { LoginViewModel(get()) }

}
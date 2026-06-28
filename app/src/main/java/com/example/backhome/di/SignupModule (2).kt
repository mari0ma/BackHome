package com.example.backhome.di

import com.example.backhome.data.repository.SignupRepoImp
import com.example.backhome.domain.repository.SignupRepository
import com.example.backhome.viewmodel.auth.SignupViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val signupModule = module {
    single<SignupRepository> { SignupRepoImp(get()) }

    // 🔥 السطر ده عشان Koin يفهم الـ SignupViewModel
    viewModel { SignupViewModel(get()) }
}
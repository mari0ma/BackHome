package com.example.backhome.di

import com.example.backhome.data.repository.ForgotPassRepoImp
import com.example.backhome.domain.repository.ForgotPassRepository
import com.example.backhome.viewmodel.auth.ForgotPasswordViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val forgotPassModule = module {
    single<ForgotPassRepository> { ForgotPassRepoImp(get()) }

    viewModel { ForgotPasswordViewModel(get()) }
}
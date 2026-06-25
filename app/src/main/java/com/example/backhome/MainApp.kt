package com.example.backhome

import android.app.Application
import com.example.backhome.di.favoriteModule
import com.example.backhome.di.authModule
 import com.example.backhome.di.signupModule
import com.example.backhome.di.forgotPassModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            // تسجيل الـ Context والـ Logger بتوع Koin
            androidLogger()
            androidContext(this@MainApplication)

            // هنا بنجمع كل الموديولات بتاعة المشروع في لستة واحدة
            modules(
                listOf(
                    authModule,         // موديول الـ Auth والـ Login
                    signupModule,       // موديول الـ Sign Up
                    forgotPassModule,   // موديول الـ Forgot Password
                    favoriteModule      // موديول الـ Favorites الجديد
                )
            )
        }
    }
}
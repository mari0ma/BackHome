package com.example.backhome.ui.theme.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash_screen") // 👈 إضافة الـ Splash
    object Login : Screen("login_screen")
    object Register : Screen("register_screen")
    object ForgotPassword : Screen("forgot_password_screen")
    object EmailVerification : Screen("email_verification_screen")
    object Home : Screen("home_screen")
    object Search : Screen("search_screen")
    object Favorites : Screen("favorites_screen")
    object Details : Screen("details_screen/{petId}") { // 👈 إضافة الـ Details بـ Argument
        fun createRoute(petId: String) = "details_screen/$petId"
    }
}
package com.example.backhome.ui.theme.navigation


sealed class Screen(val route: String) {
    object Splash    : Screen("splash")
    object Login     : Screen("login")
    object Register  : Screen("register")
    object ForgetPassword : Screen("forgetPassword")
    object Home      : Screen("home")
    object Search    : Screen("search")
    object Favorites : Screen("favorites")

    // Details needs a petId argument
    object Details : Screen("details/{petId}") {
        fun createRoute(petId: String) = "details/$petId"
    }
}
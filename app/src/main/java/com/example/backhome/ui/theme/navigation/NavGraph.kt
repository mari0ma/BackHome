package com.example.backhome.ui.theme.navigation
import com.example.backhome.ui.theme.auth.ForgetPasswordScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.backhome.data.model.samplePets
import com.example.backhome.ui.theme.auth.LoginScreen
import com.example.backhome.ui.theme.auth.RegisterScreen
import com.example.backhome.ui.theme.details.DetailsScreen
import com.example.backhome.ui.theme.favorite.FavoriteScreen
import com.example.backhome.ui.theme.Home.HomeScreen
import com.example.backhome.ui.theme.Search.SearchScreen
import com.example.lostpets.ui.theme.splash.SplashScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController    = navController,
        startDestination = Screen.Splash.route
    ) {
        // ── Splash ────────────────────────────────────────────────────────
        composable(Screen.Splash.route) {
            SplashScreen(
                onTimeout = {
                    // TODO: once AuthViewModel exists, check login state here
                    // and navigate to Home instead of Login if already signed in.
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // ── Auth ──────────────────────────────────────────────────────────
        composable(Screen.Login.route) {
            LoginScreen(

                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },


                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },


                onForgotPassword = {
                    navController.navigate(Screen.ForgetPassword.route)
                }

            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.ForgetPassword.route) {

            ForgetPasswordScreen(

                onSendResetEmail = {

                    // Firebase reset email later

                }

            )

        }

        // ── Main tabs ─────────────────────────────────────────────────────
        composable(Screen.Home.route) {
            // TODO: replace samplePets with HomeViewModel state once API is wired up
            HomeScreen(
                pets = samplePets,
                onPetClick = { pet ->
                    navController.navigate(Screen.Details.createRoute(pet.id))
                }
            )
        }

        composable(Screen.Search.route) {
            // TODO: replace samplePets with SearchViewModel state once API is wired up
            SearchScreen(
                results = samplePets,
                onPetClick = { pet ->
                    navController.navigate(Screen.Details.createRoute(pet.id))
                }
            )
        }

        composable(Screen.Favorites.route) {
            // TODO: replace with FavoriteViewModel state
            FavoriteScreen(
                favorites = samplePets.take(1),
                onPetClick = { pet ->
                    navController.navigate(Screen.Details.createRoute(pet.id))
                }
            )
        }

        // ── Details (takes a petId argument) ────────────────────────────
        composable(
            route     = Screen.Details.route,
            arguments = listOf(navArgument("petId") { type = NavType.StringType })
        ) { backStackEntry ->
            val petId = backStackEntry.arguments?.getString("petId")
            // TODO: replace with DetailsViewModel.getPetById(petId) once API is wired up
            val pet = samplePets.find { it.id == petId } ?: samplePets.first()

            DetailsScreen(
                pet = pet,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
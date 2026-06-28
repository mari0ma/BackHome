package com.example.backhome.ui.theme.navigation

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.backhome.ui.theme.auth.ForgetPasswordScreen
import com.example.backhome.ui.theme.auth.LoginScreen
import com.example.backhome.ui.theme.auth.RegisterScreen
import com.example.backhome.ui.theme.details.DetailsScreen
import com.example.backhome.ui.theme.favorite.FavoriteScreen
import com.example.backhome.ui.theme.Home.HomeScreen
import com.example.backhome.ui.theme.Search.SearchScreen
import com.example.backhome.viewmodel.details.DetailsViewModel
import com.example.backhome.viewmodel.favorite.FavoriteViewModel
import com.example.backhome.viewmodel.Home.HomeViewModel
import com.example.backhome.viewmodel.search.SearchViewModel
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

        // ── Auth (not touched — owned separately) ──────────────────────────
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

        // ── Main tabs (wired to real ViewModels via hiltViewModel(), samplePets removed) ─
        composable(Screen.Home.route) {
            val viewModel: HomeViewModel = hiltViewModel()
            val uiState by viewModel.uiState.collectAsState()

            HomeScreen(

                pets = uiState.pets,

                isLoading = uiState.isLoading,

                errorMessage = uiState.errorMessage,


                favoriteIds = uiState.favorites,


                onFavoriteClick = viewModel::toggleFavorite,


                onPetClick = { pet ->

                    navController.navigate(
                        Screen.Details.createRoute(pet.id)
                    )

                }

            )
        }
        composable(Screen.Search.route) {

            val viewModel: SearchViewModel = hiltViewModel()

            val uiState by viewModel.uiState.collectAsState()


            val homeViewModel: HomeViewModel = hiltViewModel()

            val homeState by homeViewModel.uiState.collectAsState()



            SearchScreen(


                query = uiState.query,


                selectedFilter = uiState.selectedFilter,


                results = uiState.results,


                isLoading = uiState.isLoading,


                errorMessage = uiState.errorMessage,



                favoriteIds = homeState.favorites,



                onFavoriteClick = homeViewModel::toggleFavorite,



                onQueryChange = viewModel::onQueryChange,



                onFilterChange = viewModel::onFilterChange,



                onPetClick = { pet ->

                    navController.navigate(
                        Screen.Details.createRoute(pet.id)
                    )

                }

            )

        }
        composable(Screen.Favorites.route) {
            val viewModel: FavoriteViewModel = hiltViewModel()
            val favorites by viewModel.favorites.collectAsState()

            FavoriteScreen(
                favorites = favorites,
                onPetClick = { pet ->
                    navController.navigate(Screen.Details.createRoute(pet.id))
                }
            )
        }

        // ── Details (takes a petId argument, resolves via DetailsViewModel) ─
        composable(
            route     = Screen.Details.route,
            arguments = listOf(navArgument("petId") { type = NavType.StringType })
        ) { backStackEntry ->
            val petId = backStackEntry.arguments?.getString("petId") ?: return@composable

            val viewModel: DetailsViewModel = hiltViewModel()
            val uiState by viewModel.uiState.collectAsState()

            // Load once per petId (not on every recomposition)
            LaunchedEffect(petId) {
                viewModel.loadPet(petId)
            }

            val pet = uiState.pet
            when {
                pet != null -> {
                    val context = LocalContext.current

                    DetailsScreen(
                        pet = pet,

                        isFavorite = uiState.isFavorite,

                        onFavoriteClick = viewModel::toggleFavorite,

                        onBackClick = {
                            navController.popBackStack()
                        },

                        onAdoptClick = {

                            Toast.makeText(
                                context,
                                "Adoption request sent successfully ❤️",
                                Toast.LENGTH_SHORT
                            ).show()

                        }
                    )
                }
                uiState.notFound -> {
                    // Pet wasn't in the cache — e.g. deep link before Home/Search ever loaded.
                    Text(
                        text = "Pet not found",
                        modifier = Modifier.padding(16.dp)
                    )
                }
                // else: still loading on first composition before LaunchedEffect runs — render nothing.
            }
        }
    }
}
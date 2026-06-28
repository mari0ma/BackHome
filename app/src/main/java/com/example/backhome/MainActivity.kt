package com.example.backhome

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.backhome.ui.theme.components.BottomNavBar
import com.example.backhome.ui.theme.navigation.NavGraph
import com.example.backhome.ui.theme.navigation.Screen
import dagger.hilt.android.AndroidEntryPoint

/**
 * @AndroidEntryPoint is required here because hiltViewModel() inside
 * NavGraph needs an Activity-level Hilt component to attach to. Without it,
 * Hilt has no way to provide HomeViewModel/SearchViewModel/etc. and the app
 * crashes on the first screen that calls hiltViewModel().
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                BackHomeApp()
            }
        }
    }
}


private val routesWithBottomBar = setOf(
    Screen.Home.route,
    Screen.Search.route,
    Screen.Favorites.route
)

@Composable
fun BackHomeApp() {
    val navController = rememberNavController()
    val backStack    by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute in routesWithBottomBar) {
                BottomNavBar(navController)
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavGraph(navController = navController)
        }
    }
}
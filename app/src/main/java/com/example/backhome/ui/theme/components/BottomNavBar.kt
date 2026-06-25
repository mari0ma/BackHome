package com.example.backhome.ui.theme.components



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.backhome.R
import com.example.backhome.ui.theme.navigation.Screen

// Change this to make the bar more or less rounded
private val NavBarRadius = 28.dp

/**
 * Bottom navigation bar shown on Home / Search / Favorites.
 * Not shown on Login, Register, or Details.
 *
 * Rendered as a floating rounded pill with margin around it, rather than
 * a full-width edge-to-edge bar.
 */
@Composable
fun BottomNavBar(navController: NavController) {
    val backStack    by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    val items = listOf(
        Triple(Screen.Home.route,      stringResource(R.string.home),      Icons.Default.Home),
        Triple(Screen.Search.route,    stringResource(R.string.search),    Icons.Default.Search),
        Triple(Screen.Favorites.route, stringResource(R.string.favorites), Icons.Default.Favorite)
    )

    NavigationBar(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 12.dp)   // floating margin around the bar
            .clip(RoundedCornerShape(NavBarRadius)),         // rounds all four corners
        containerColor = colorResource(R.color.bottom_nav_background),
        tonalElevation = 0.dp
    ) {
        items.forEach { (route, label, icon) ->
            val selected = currentRoute == route
            NavigationBarItem(
                selected = selected,
                onClick  = {
                    if (!selected) {
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState    = true
                        }
                    }
                },
                icon  = { Icon(icon, contentDescription = label) },
                label = { Text(label, fontSize = 10.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor   = colorResource(R.color.nav_selected_green),
                    selectedTextColor   = colorResource(R.color.nav_selected_green),
                    unselectedIconColor = colorResource(R.color.nav_unselected),
                    unselectedTextColor = colorResource(R.color.nav_unselected),
                    indicatorColor      = Color.Transparent
                )
            )
        }
    }
}
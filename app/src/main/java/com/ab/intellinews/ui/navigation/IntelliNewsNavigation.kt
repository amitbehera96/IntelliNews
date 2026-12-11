package com.ab.intellinews.ui.navigation


import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ab.intellinews.ui.bookmarks.BookmarksScreen
import com.ab.intellinews.ui.home.HomeScreen
import com.ab.intellinews.ui.search.SearchScreen
import com.ab.intellinews.ui.settings.SettingsScreen

@Composable
fun IntelliNewsNavigation() {
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route

    val destinations = listOf(
        NewsDestination.Home,
        NewsDestination.Search,
        NewsDestination.Bookmarks,
        NewsDestination.Settings,
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                destinations.forEach { destination ->
                    val selected = currentRoute == destination.route

                    val icon = when (destination) {
                        NewsDestination.Home -> Icons.Default.Home
                        NewsDestination.Search -> Icons.Default.Search
                        NewsDestination.Bookmarks -> Icons.Default.Bookmarks
                        NewsDestination.Settings -> Icons.Default.Settings
                    }

                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = icon,
                                contentDescription = destination.title
                            )
                        },
                        label = {
                            Text(destination.title)
                        }
                    )

                }
            }
        }
    ) { innerPadding  ->

        NavHost(
            navController =navController,
            startDestination = NewsDestination.Home.route,
            modifier = Modifier.padding(innerPadding)
        ){
            composable(
                NewsDestination.Home.route
            ){
                HomeScreen()
            }

            composable(
                NewsDestination.Search.route
            ){
                SearchScreen()
            }

            composable(
                NewsDestination.Bookmarks.route
            ){
                BookmarksScreen()
            }

            composable(
                NewsDestination.Settings.route
            ){
                SettingsScreen()
            }
        }
    }

}
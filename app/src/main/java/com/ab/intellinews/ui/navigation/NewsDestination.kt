package com.ab.intellinews.ui.navigation

sealed class NewsDestination (
    val route : String,
    val title : String
){
    data object Home : NewsDestination("home" , "Home")
    data object Search : NewsDestination("search" , "Search")
    data object Bookmarks : NewsDestination("bookmarks" , "Bookmarks")
    data object Settings : NewsDestination("settings" , "Settings")
}
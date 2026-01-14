package com.sambhav.fitlife.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Checklist

val navigationItems = listOf(
    NavigationItem(
        title = "Home",
        icon = Icons.Default.Home,
        route = Screen.Home.rout
    ),
    NavigationItem(
        title = "WeeklyRoutine",
        icon = Icons.Default.Event,
        route = Screen.Weekly.rout
    ),
    NavigationItem(
        title = "Checklist",
        icon = Icons.Default.Checklist,
        route = Screen.Checklist.rout
    ),
    NavigationItem(
        title = "Profile",
        icon = Icons.Default.Person,
        route = Screen.Profile.rout
    ),
)



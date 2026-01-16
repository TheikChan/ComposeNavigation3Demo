package com.theikchan.composenavigation3demo

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay

sealed class Screen {
    object Login : Screen()
    object Detail : Screen()
}

@Composable
fun AppNavigation() {

    // Default Login Screen
    val backStack = remember { mutableStateListOf<Screen>(Screen.Login) }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                Screen.Login -> NavEntry(key) { LoginView(backStack) }
                is Screen.Detail -> NavEntry(key) {
                    DetailView(backStack)
                }
            }
        })
}
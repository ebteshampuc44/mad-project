package com.example.mad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.mad.ui.theme.MadTheme

// ─── Navigation Screens ───────────────────────────────────────────────────────

sealed class Screen {
    data object Login  : Screen()
    data object Signup : Screen()
    data object Home   : Screen()
}

// ─── Activity ─────────────────────────────────────────────────────────────────

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MadTheme {
                AppNavigation()
            }
        }
    }
}

// ─── Navigation Host ──────────────────────────────────────────────────────────

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Login) }

    when (currentScreen) {
        is Screen.Login  -> LoginScreen(
            onLoginSuccess   = { currentScreen = Screen.Home   },
            onNavigateSignup = { currentScreen = Screen.Signup }
        )
        is Screen.Signup -> SignupScreen(
            onSignupSuccess  = { currentScreen = Screen.Home  },
            onNavigateLogin  = { currentScreen = Screen.Login }
        )
        is Screen.Home   -> HomeScreen(
            onLogout = { currentScreen = Screen.Login }
        )
    }
}
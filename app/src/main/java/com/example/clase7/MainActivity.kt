package com.example.clase7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clase7.ui.theme.Clase7Theme
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.auth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        if (FirebaseApp.getApps(this).isEmpty()) {
            FirebaseApp.initializeApp(this)
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Clase7Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        MainScreens()
                    }
                }
            }
        }
    }
}

@Composable
fun MainScreens() {
    val navController = rememberNavController()

    // Nombres de rutas como recursos
    val loginScreen = stringResource(R.string.screen_login)
    val registerScreen = stringResource(R.string.screen_register)
    val logSuccessScreen = stringResource(R.string.screen_log_success)
    val usersScreen = stringResource(R.string.screen_users)
    val usersFormScreen = stringResource(R.string.screen_users_form)

    var initialScreen: String = loginScreen

    val auth = com.google.firebase.auth.FirebaseAuth.getInstance()
    val currentUser = auth.currentUser

    if (currentUser != null) {
        initialScreen = logSuccessScreen
    }

    NavHost(navController = navController, startDestination = initialScreen) {
        composable(loginScreen) { LoginScreen(navController) }
        composable(registerScreen) { RegisterScreen(navController) }
        composable(logSuccessScreen) { SuccessScreen(navController) }
        composable(usersScreen) { UserScreen(navController) }
        composable(usersFormScreen) { UsersFormScreen(navController) }
    }
}



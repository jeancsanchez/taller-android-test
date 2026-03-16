package com.github.jeancsanchez.testing

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.github.jeancsanchez.testing.presention.LoginScreen
import com.github.jeancsanchez.testing.presention.LoginViewModel
import com.github.jeancsanchez.testing.ui.theme.TestingTheme

class MainActivity : ComponentActivity() {

    private val vm by viewModels<LoginViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(
                navController = navController,
                startDestination = "login"
            ) {
                composable("login") {
                    TestingTheme {
                        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                            LoginScreen(
                                paddingValues = innerPadding,
                                viewModel = vm,
                                navController = navController
                            )
                        }
                    }
                }

                composable("welcome") {
                    WelcomeScreen()
                }
            }
        }
    }
}
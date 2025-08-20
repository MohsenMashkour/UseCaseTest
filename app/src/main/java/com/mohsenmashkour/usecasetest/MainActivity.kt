package com.mohsenmashkour.usecasetest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.mohsenmashkour.usecasetest.ui.theme.UseCaseTestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Create repository
        val userRepository = UserRepositoryImpl()

        // Create use case
        val loginUseCase = LoginUseCase(userRepository)

        // Create ViewModel
        val loginViewModel = LoginViewModel(loginUseCase)

        setContent {
            UseCaseTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   LoginScreen(
                       modifier = Modifier.padding(innerPadding),
                       viewModel = loginViewModel
                   )
                }
            }
        }
    }
}


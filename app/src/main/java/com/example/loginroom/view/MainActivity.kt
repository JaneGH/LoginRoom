package com.example.loginroom.view

import AppNavGraph
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.navigation.compose.rememberNavController
import com.example.loginroom.local.AppDatabase
import com.example.loginroom.repository.RepositoryImpl
import com.example.loginroom.ui.theme.LoginRoomTheme

class MainActivity : ComponentActivity() {

    private val vm: LoginViewModel by viewModels {
        UserViewModelFactory(
            RepositoryImpl(
                AppDatabase.getInstance(this).userDao()
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            LoginRoomTheme {
                AppNavGraph(
                    navController = navController,
                    viewModel = vm
                )
            }
        }
    }
}



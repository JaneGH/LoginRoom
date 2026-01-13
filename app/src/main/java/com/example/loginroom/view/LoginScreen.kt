package com.example.loginroom.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun LoginScreen(navController: NavHostController, vm: LoginViewModel) {
    val uiState by vm.stateLogin.collectAsState()

    LaunchedEffect(uiState.isLoggedIn) {
        if (uiState.isLoggedIn) {
            navController.navigate("home") {
                popUpTo("login") { inclusive = true }
            }
        }
    }


    Column(
        modifier = Modifier.systemBarsPadding()
            .padding(horizontal = 10.dp)
    ) {
        Box(
            modifier = Modifier.padding(top = 10.dp)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                modifier = Modifier.padding(top = 10.dp),
                text = "Registration",
                style = MaterialTheme.typography.titleLarge
            )
        }
        OutlinedTextField(
            modifier = Modifier
                .padding(top = 20.dp)
                .fillMaxWidth()
            ,

            value = uiState.email,
            onValueChange = { value ->
                vm.setEmail(value)
            },
            label = {
                Text(
                    text = "email",
                    color = Color.Blue
                )
            },
        )

        OutlinedTextField(
            modifier = Modifier
                .padding(top = 20.dp)
                .fillMaxWidth()
            ,
            label = {
                Text(text = "password", color = Color.Blue)
            },
            value = uiState.password,
            onValueChange = { value->
               vm.setPassword(value)
            }
        )

        Button(
            modifier = Modifier.padding(top = 20.dp),
            onClick = { vm.login(uiState.email, uiState.password) }
        ) {
            Text(
                text = "Login"
            )
        }
//        OutlinedTextField(
//            modifier = Modifier
//                .padding(top = 20.dp)
//                .fillMaxWidth()
//            ,
//            label = {
//                Text(text = "name", color = Color.Blue)
//            },
//            value = uiState.name,
//            onValueChange = {
//
//            }
//        )
//
//
//
//        OutlinedTextField(
//            modifier = Modifier
//                .padding(top = 20.dp)
//                .fillMaxWidth()
//            ,
//            label = {
//                Text(text = "Age", color = Color.Blue)
//            },
//            value = uiState.age?.toString() ?:"",
//            onValueChange = {
//
//            }
//        )
//
//
        if (uiState.error!="") {
            Text(text = uiState.error, color = Color.Red)
        }
    }

    }
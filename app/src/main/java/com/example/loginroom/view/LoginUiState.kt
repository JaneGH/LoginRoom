package com.example.loginroom.view

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val name: String = "",
    val age: Int? = null,
    val error: String = "",
    val isLoggedIn: Boolean = false
)

package com.example.loginroom.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loginroom.repository.RepositoryImpl
import com.example.loginroom.local.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class LoginViewModel(private val repository: RepositoryImpl) : ViewModel() {
    private val _stateLoginUi = MutableStateFlow(LoginUiState())
    var stateLogin: StateFlow<LoginUiState> = _stateLoginUi.asStateFlow()

    init {
        fillDb()
    }

    fun fillDb(){
        val userHelen = User(name = "Helen", email = "helen@gmail.com", password = "123", age = 35)
        val userPol = User(name = "Pol", email = "pol@gmail.com", password = "123", age = 20)

        viewModelScope.launch {
            repository.clearDb()
            repository.insertUser(userHelen)
            repository.insertUser(userPol)
        }
    }

    fun login(email:String, password : String){
        viewModelScope.launch {
            repository.findUserByEmailPassword(email, password).collectLatest { userList ->
                val user = userList.firstOrNull()
               if (user!=null){
                   _stateLoginUi.value = _stateLoginUi.value.copy(
                       name = user.name,
                       age = user.age,
                       error = "",
                       isLoggedIn = true
                   )
               }else{
                   _stateLoginUi.value = _stateLoginUi.value.copy(
                       name = "",
                       age = null,
                       error = "User not found",
                       isLoggedIn = false
                   )
               }

            }
        }
    }

    fun setEmail(email: String) {
        _stateLoginUi.value = _stateLoginUi.value.copy(
            email = email
        )
    }

    fun setPassword(password: String) {
        _stateLoginUi.value = _stateLoginUi.value.copy(
            password = password
        )
    }

}
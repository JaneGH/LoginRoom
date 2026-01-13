package com.example.loginroom.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.loginroom.repository.RepositoryImpl

class UserViewModelFactory (val repositoryImpl: RepositoryImpl): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LoginViewModel(repository = repositoryImpl) as T
    }
}
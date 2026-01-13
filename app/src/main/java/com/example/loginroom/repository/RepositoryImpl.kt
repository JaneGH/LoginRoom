package com.example.loginroom.repository

import com.example.loginroom.local.User
import com.example.loginroom.local.entity.DaoUser
import kotlinx.coroutines.flow.Flow

class RepositoryImpl (val userDao: DaoUser){
    fun findUserByEmailPassword(email: String, password: String): Flow<List<User>> {
       return userDao.findUserByEmailPassword(email, password)
    }

    suspend fun insertUser(user: User) {
        return userDao.insertUser(user)
    }

    suspend fun clearDb(){
       userDao.clearDb()
    }
}
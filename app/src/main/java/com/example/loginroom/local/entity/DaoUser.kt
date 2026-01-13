package com.example.loginroom.local.entity

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.loginroom.local.User
import kotlinx.coroutines.flow.Flow

@Dao
interface DaoUser {
    @Query("SELECT * FROM user WHERE email = :email AND password = :password")
    fun findUserByEmailPassword(email: String, password: String): Flow<List<User>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertUser(user: User)

    @Query("DELETE FROM user")
    suspend fun clearDb()

}
package com.example.loginroom.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user")
data class User (
    @PrimaryKey(autoGenerate = true)
    var id : Int = 0,
    var name:String,
    var email:String,
    var password:String,
    var age:Int
)
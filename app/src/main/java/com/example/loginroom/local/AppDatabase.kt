package com.example.loginroom.local
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.loginroom.local.User
import com.example.loginroom.local.entity.DaoUser

@Database(version = 1, entities = [User::class])
abstract class AppDatabase : RoomDatabase(){
    abstract fun userDao(): DaoUser
    companion object {
        @Volatile
        private var INSTANCE : AppDatabase?=null

        fun getInstance(context: Context):AppDatabase{
             return INSTANCE?:synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "my_db"

                ).build()
                 INSTANCE = instance
                 instance
            }
        }
    }
}
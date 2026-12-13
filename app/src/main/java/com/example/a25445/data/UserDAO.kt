package com.example.a25445.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDAO{






    @Query("select * from User")
    suspend fun getAll() : List<User>


    @Query("select * from user where id = :id")
    suspend fun get(id:Long) : User?

    @Insert
    suspend fun insert (user : User) : Long

    @Query("select * from user where username =:username")

   suspend fun findByUsername(username: String ) : User?





    @Query ("select * from user where email =:email")

    suspend fun findByEmail(email: String ) : User?







}
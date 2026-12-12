package com.example.a25445.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class User(


    val email: String,
    val username: String,
    val salt: String,
    val passwordHash: String,
    @PrimaryKey(autoGenerate = true) val id: Long = 0,

    )


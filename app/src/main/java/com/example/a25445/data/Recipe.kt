package com.example.a25445.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(foreignKeys = [ForeignKey(
    entity = User::class,
    parentColumns = ["id"],
    childColumns = ["userId"],
    onDelete = ForeignKey.CASCADE
)],
    indices = [Index("userId")])

data class Recipe (
    val title: String,
    val description: String,
    val userId: Long,
    @PrimaryKey(autoGenerate = true) val id: Long = 0


)
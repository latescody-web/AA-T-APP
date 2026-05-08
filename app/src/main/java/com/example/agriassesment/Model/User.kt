package com.example.agriassesment.Model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey
    val email: String = "",
    val fullName: String = "",
    val phone: String = "",
    val password: String = ""
)

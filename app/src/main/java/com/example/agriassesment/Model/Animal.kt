package com.example.agriassesment.Model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "animals")
data class Animal(
    @PrimaryKey
    val id: String,
    val species: String, // e.g., Cow, Goat
    val condition: String,
    val lastScan: String,
    val imageUri: String? = null
)

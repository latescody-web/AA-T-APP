package com.example.agriassesment

import android.app.Application
import com.example.agriassesment.data.AppDatabase
import com.example.agriassesment.data.UserRepository
import com.example.agriassesment.data.AnimalRepository

class ShambaDocApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { UserRepository(database.userDao()) }
    val animalRepository by lazy { AnimalRepository(database.animalDao()) }
}

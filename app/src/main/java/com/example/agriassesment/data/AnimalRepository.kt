package com.example.agriassesment.data

import com.example.agriassesment.Model.Animal
import kotlinx.coroutines.flow.Flow

class AnimalRepository(private val animalDao: AnimalDao) {
    fun getAllAnimals(): Flow<List<Animal>> = animalDao.getAllAnimals()

    suspend fun insertAnimal(animal: Animal) {
        animalDao.insert(animal)
    }

    suspend fun deleteAnimal(animal: Animal) {
        animalDao.delete(animal)
    }
}

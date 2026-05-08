package com.example.agriassesment.data

import androidx.room.*
import com.example.agriassesment.Model.Animal
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimalDao {
    @Query("SELECT * FROM animals")
    fun getAllAnimals(): Flow<List<Animal>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(animal: Animal)

    @Delete
    suspend fun delete(animal: Animal)
}

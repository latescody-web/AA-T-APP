package com.example.agriassesment.data

import com.example.agriassesment.Model.User
import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {
    fun getAllUsers(): Flow<List<User>> = userDao.getAllUsers()
    
    fun getUserById(id: String): Flow<User?> = userDao.getUserById(id)

    suspend fun getUserByEmail(email: String): User? = userDao.getUserByEmail(email)
    
    suspend fun insertUser(user: User) {
        userDao.insert(user)
    }
}

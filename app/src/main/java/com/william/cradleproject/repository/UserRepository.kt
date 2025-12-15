package com.william.cradleproject.repository

import com.william.cradleproject.data.UserDao
import com.william.cradleproject.model.User

class UserRepository(private val userDao: UserDao) {

    suspend fun registerUser(user: User) {
        userDao.registerUser(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return userDao.loginUser(email, password)
    }

    // ✅ New method to load logged-in user from local storage/database
    suspend fun getLoggedInUser(): User? {
        return userDao.getLoggedInUser()
    }
}

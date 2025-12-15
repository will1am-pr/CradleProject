package com.william.cradleproject.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.william.cradleproject.model.User

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun registerUser(user: User)

    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    suspend fun loginUser(email: String, password: String): User?

    // ✅ New method to get currently "logged-in" user (placeholder logic)
    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getLoggedInUser(): User?
}

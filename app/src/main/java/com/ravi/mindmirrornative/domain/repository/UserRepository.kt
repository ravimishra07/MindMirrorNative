package com.ravi.mindmirrornative.domain.repository

import com.ravi.mindmirrornative.core.Result
import com.ravi.mindmirrornative.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getAllUsers(): Flow<Result<List<User>>>
    suspend fun getUserById(userId: String): Result<User?>
    suspend fun insertUser(user: User): Result<Unit>
    suspend fun updateUser(user: User): Result<Unit>
    suspend fun deleteUser(user: User): Result<Unit>
}

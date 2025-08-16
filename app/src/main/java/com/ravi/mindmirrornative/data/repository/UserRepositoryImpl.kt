package com.ravi.mindmirrornative.data.repository

import com.ravi.mindmirrornative.core.Result
import com.ravi.mindmirrornative.data.local.dao.UserDao
import com.ravi.mindmirrornative.data.local.entity.UserEntity
import com.ravi.mindmirrornative.domain.model.User
import com.ravi.mindmirrornative.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {

    override fun getAllUsers(): Flow<Result<List<User>>> = userDao.getAllUsers().map { entities ->
        try {
            Result.Success(entities.map { it.toDomain() })
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun getUserById(userId: String): Result<User?> = try {
        val entity = userDao.getUserById(userId)
        Result.Success(entity?.toDomain())
    } catch (e: Exception) {
        Result.Error(e)
    }

    override suspend fun insertUser(user: User): Result<Unit> = try {
        userDao.insertUser(user.toEntity())
        Result.Success(Unit)
    } catch (e: Exception) {
        Result.Error(e)
    }

    override suspend fun updateUser(user: User): Result<Unit> = try {
        userDao.updateUser(user.toEntity())
        Result.Success(Unit)
    } catch (e: Exception) {
        Result.Error(e)
    }

    override suspend fun deleteUser(user: User): Result<Unit> = try {
        userDao.deleteUser(user.toEntity())
        Result.Success(Unit)
    } catch (e: Exception) {
        Result.Error(e)
    }

    private fun UserEntity.toDomain(): User = User(
        id = id,
        name = name,
        email = email,
        createdAt = createdAt
    )

    private fun User.toEntity(): UserEntity = UserEntity(
        id = id,
        name = name,
        email = email,
        createdAt = createdAt
    )
}

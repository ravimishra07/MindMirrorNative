package com.ravi.mindmirrornative.domain.usecase

import com.ravi.mindmirrornative.core.Result
import com.ravi.mindmirrornative.domain.model.User
import com.ravi.mindmirrornative.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    operator fun invoke(): Flow<Result<List<User>>> = userRepository.getAllUsers()
}

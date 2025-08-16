package com.ravi.mindmirrornative.di

import com.ravi.mindmirrornative.data.repository.UserRepositoryImpl
import com.ravi.mindmirrornative.data.repository.MetricDefinitionRepositoryImpl
import com.ravi.mindmirrornative.domain.repository.UserRepository
import com.ravi.mindmirrornative.domain.repository.MetricDefinitionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository

    @Binds
    abstract fun bindMetricDefinitionRepository(
        metricDefinitionRepositoryImpl: MetricDefinitionRepositoryImpl
    ): MetricDefinitionRepository
}

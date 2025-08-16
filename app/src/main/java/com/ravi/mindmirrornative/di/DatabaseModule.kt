package com.ravi.mindmirrornative.di

import android.content.Context
import androidx.room.Room
import com.ravi.mindmirrornative.core.Constants
import com.ravi.mindmirrornative.data.local.AppDatabase
import com.ravi.mindmirrornative.data.local.dao.UserDao
import com.ravi.mindmirrornative.data.local.dao.MetricDefinitionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            Constants.DATABASE_NAME
        ).build()
    }

    @Provides
    fun provideUserDao(database: AppDatabase): UserDao {
        return database.userDao()
    }

    @Provides
    fun provideMetricDefinitionDao(database: AppDatabase): MetricDefinitionDao {
        return database.metricDefinitionDao()
    }
}

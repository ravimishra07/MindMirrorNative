package com.ravi.mindmirrornative.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.ravi.mindmirrornative.core.Constants
import com.ravi.mindmirrornative.data.local.converter.StringListConverter
import com.ravi.mindmirrornative.data.local.dao.UserDao
import com.ravi.mindmirrornative.data.local.dao.MetricDefinitionDao
import com.ravi.mindmirrornative.data.local.entity.UserEntity
import com.ravi.mindmirrornative.data.local.entity.MetricDefinitionEntity

@Database(
    entities = [UserEntity::class, MetricDefinitionEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(StringListConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun metricDefinitionDao(): MetricDefinitionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    Constants.DATABASE_NAME
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

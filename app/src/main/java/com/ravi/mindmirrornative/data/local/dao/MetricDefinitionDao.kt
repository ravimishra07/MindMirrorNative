package com.ravi.mindmirrornative.data.local.dao

import androidx.room.*
import com.ravi.mindmirrornative.data.local.entity.MetricDefinitionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MetricDefinitionDao {
    @Query("SELECT * FROM metric_definitions")
    fun getAllMetricDefinitions(): Flow<List<MetricDefinitionEntity>>

    @Query("SELECT * FROM metric_definitions WHERE id = :metricId")
    suspend fun getMetricDefinitionById(metricId: String): MetricDefinitionEntity?

    @Query("SELECT * FROM metric_definitions WHERE type = :type")
    fun getMetricDefinitionsByType(type: String): Flow<List<MetricDefinitionEntity>>

    @Query("SELECT * FROM metric_definitions WHERE tags LIKE '%' || :tag || '%'")
    fun getMetricDefinitionsByTag(tag: String): Flow<List<MetricDefinitionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMetricDefinition(metricDefinition: MetricDefinitionEntity)

    @Update
    suspend fun updateMetricDefinition(metricDefinition: MetricDefinitionEntity)

    @Delete
    suspend fun deleteMetricDefinition(metricDefinition: MetricDefinitionEntity)

    @Query("DELETE FROM metric_definitions WHERE id = :metricId")
    suspend fun deleteMetricDefinitionById(metricId: String)
}

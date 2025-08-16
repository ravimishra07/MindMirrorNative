package com.ravi.mindmirrornative.domain.repository

import com.ravi.mindmirrornative.core.Result
import com.ravi.mindmirrornative.domain.model.MetricDefinition
import kotlinx.coroutines.flow.Flow

interface MetricDefinitionRepository {
    fun getAllMetricDefinitions(): Flow<Result<List<MetricDefinition>>>
    suspend fun getMetricDefinitionById(metricId: String): Result<MetricDefinition?>
    fun getMetricDefinitionsByType(type: String): Flow<Result<List<MetricDefinition>>>
    fun getMetricDefinitionsByTag(tag: String): Flow<Result<List<MetricDefinition>>>
    suspend fun insertMetricDefinition(metricDefinition: MetricDefinition): Result<Unit>
    suspend fun updateMetricDefinition(metricDefinition: MetricDefinition): Result<Unit>
    suspend fun deleteMetricDefinition(metricDefinition: MetricDefinition): Result<Unit>
}

package com.ravi.mindmirrornative.data.repository

import com.ravi.mindmirrornative.core.Result
import com.ravi.mindmirrornative.data.local.dao.MetricDefinitionDao
import com.ravi.mindmirrornative.data.local.entity.MetricDefinitionEntity
import com.ravi.mindmirrornative.domain.model.MetricDefinition
import com.ravi.mindmirrornative.domain.repository.MetricDefinitionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MetricDefinitionRepositoryImpl @Inject constructor(
    private val metricDefinitionDao: MetricDefinitionDao
) : MetricDefinitionRepository {

    override fun getAllMetricDefinitions(): Flow<Result<List<MetricDefinition>>> = metricDefinitionDao.getAllMetricDefinitions().map { entities ->
        try {
            Result.Success(entities.map { it.toDomain() })
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun getMetricDefinitionById(metricId: String): Result<MetricDefinition?> = try {
        val entity = metricDefinitionDao.getMetricDefinitionById(metricId)
        Result.Success(entity?.toDomain())
    } catch (e: Exception) {
        Result.Error(e)
    }

    override fun getMetricDefinitionsByType(type: String): Flow<Result<List<MetricDefinition>>> = metricDefinitionDao.getMetricDefinitionsByType(type).map { entities ->
        try {
            Result.Success(entities.map { it.toDomain() })
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override fun getMetricDefinitionsByTag(tag: String): Flow<Result<List<MetricDefinition>>> = metricDefinitionDao.getMetricDefinitionsByTag(tag).map { entities ->
        try {
            Result.Success(entities.map { it.toDomain() })
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun insertMetricDefinition(metricDefinition: MetricDefinition): Result<Unit> = try {
        metricDefinitionDao.insertMetricDefinition(metricDefinition.toEntity())
        Result.Success(Unit)
    } catch (e: Exception) {
        Result.Error(e)
    }

    override suspend fun updateMetricDefinition(metricDefinition: MetricDefinition): Result<Unit> = try {
        metricDefinitionDao.updateMetricDefinition(metricDefinition.toEntity())
        Result.Success(Unit)
    } catch (e: Exception) {
        Result.Error(e)
    }

    override suspend fun deleteMetricDefinition(metricDefinition: MetricDefinition): Result<Unit> = try {
        metricDefinitionDao.deleteMetricDefinition(metricDefinition.toEntity())
        Result.Success(Unit)
    } catch (e: Exception) {
        Result.Error(e)
    }

    private fun MetricDefinitionEntity.toDomain(): MetricDefinition = MetricDefinition(
        id = id,
        name = name,
        description = description,
        type = type,
        unit = unit,
        min = min,
        max = max,
        options = options,
        tags = tags,
        isRequired = isRequired,
        notes = notes,
        source = source,
        createdAt = createdAt
    )

    private fun MetricDefinition.toEntity(): MetricDefinitionEntity = MetricDefinitionEntity(
        id = id,
        name = name,
        description = description,
        type = type,
        unit = unit,
        min = min,
        max = max,
        options = options,
        tags = tags,
        isRequired = isRequired,
        notes = notes,
        source = source,
        createdAt = createdAt
    )
}

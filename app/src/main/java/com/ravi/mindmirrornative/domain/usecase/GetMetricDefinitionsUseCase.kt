package com.ravi.mindmirrornative.domain.usecase

import com.ravi.mindmirrornative.core.Result
import com.ravi.mindmirrornative.domain.model.MetricDefinition
import com.ravi.mindmirrornative.domain.repository.MetricDefinitionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMetricDefinitionsUseCase @Inject constructor(
    private val metricDefinitionRepository: MetricDefinitionRepository
) {
    operator fun invoke(): Flow<Result<List<MetricDefinition>>> = metricDefinitionRepository.getAllMetricDefinitions()
}

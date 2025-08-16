package com.ravi.mindmirrornative.ui.screens.home

import com.ravi.mindmirrornative.domain.model.MetricDefinition

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val metrics: List<MetricDefinition>) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

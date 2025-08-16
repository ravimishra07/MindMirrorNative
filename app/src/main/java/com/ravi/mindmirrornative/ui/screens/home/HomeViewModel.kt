package com.ravi.mindmirrornative.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ravi.mindmirrornative.domain.usecase.GetMetricDefinitionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getMetricDefinitionsUseCase: GetMetricDefinitionsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadMetrics()
    }

    private fun loadMetrics() {
        viewModelScope.launch {
            getMetricDefinitionsUseCase().collect { result ->
                _uiState.value = when (result) {
                    is com.ravi.mindmirrornative.core.Result.Loading -> HomeUiState.Loading
                    is com.ravi.mindmirrornative.core.Result.Success -> HomeUiState.Success(result.data)
                    is com.ravi.mindmirrornative.core.Result.Error -> HomeUiState.Error(result.exception.message ?: "Unknown error")
                }
            }
        }
    }
}

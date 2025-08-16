package com.ravi.mindmirrornative.domain.model

data class MetricDefinition(
    val id: String,
    val name: String,
    val description: String,
    val type: String,
    val unit: String?,
    val min: Float?,
    val max: Float?,
    val options: List<String>,
    val tags: List<String>,
    val isRequired: Boolean,
    val notes: List<String>,
    val source: String?,
    val createdAt: Long
)

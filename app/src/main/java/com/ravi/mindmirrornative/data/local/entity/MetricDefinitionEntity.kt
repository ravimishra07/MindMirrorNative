package com.ravi.mindmirrornative.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.ravi.mindmirrornative.data.local.converter.StringListConverter

@Entity(tableName = "metric_definitions")
@TypeConverters(StringListConverter::class)
data class MetricDefinitionEntity(
    @PrimaryKey val id: String,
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

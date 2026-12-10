package com.schmitzzr.geostudy.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "known_items",
    primaryKeys = ["countryCode", "topic"]
)
data class KnownItemEntity(
    val countryCode: String,
    val topic: String
)

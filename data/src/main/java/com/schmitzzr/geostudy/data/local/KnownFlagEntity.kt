package com.schmitzzr.geostudy.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "known_flags")
data class KnownFlagEntity(
    @PrimaryKey val countryCode: String
)

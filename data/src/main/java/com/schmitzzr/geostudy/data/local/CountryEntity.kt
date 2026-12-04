package com.schmitzzr.geostudy.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "countries")
data class CountryEntity(
    @PrimaryKey val code: String,
    val name: String,
    val capital: String,
    val population: Long,
    val flagImgUrl: String,
    val isoStatusOfficial: Boolean,
    val region: String,
    val subregion: String,
    val continents: String,
    val sovereign: Boolean,
)

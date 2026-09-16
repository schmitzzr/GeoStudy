package com.schmitzzr.geostudy.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface CountryDao {

    @Query("SELECT * FROM countries WHERE isoStatusOfficial = 1 ORDER BY name ASC")
    fun observeAllCountries(): Flow<List<CountryEntity>>

    @Query("SELECT * FROM countries WHERE code = :code LIMIT 1")
    fun observeCountryByCode(code: String): Flow<CountryEntity?>

    @Query("SELECT COUNT(*) FROM countries")
    suspend fun countCountries(): Int

    @Upsert
    suspend fun upsertAllCountries(countries: List<CountryEntity>)

    @Query("DELETE FROM countries")
    suspend fun deleteAllCountries()

    @Query("SELECT flagImgUrl FROM countries")
    suspend fun getAllFlagUrls(): List<String>
}
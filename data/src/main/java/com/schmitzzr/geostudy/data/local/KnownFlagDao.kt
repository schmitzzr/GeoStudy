package com.schmitzzr.geostudy.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface KnownFlagDao {
    @Query("SELECT countryCode FROM known_flags")
    fun observeKnownCodes(): Flow<List<String>>

    @Upsert
    suspend fun upsertKnown(entity: KnownFlagEntity)

    @Query("DELETE FROM known_flags WHERE countryCode = :countryCode")
    suspend fun deleteKnown(countryCode: String)

    @Query("DELETE FROM known_flags")
    suspend fun deleteAllKnown()
}
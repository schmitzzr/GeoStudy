package com.schmitzzr.geostudy.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface SyncMetaDao {
    @Query("SELECT countriesSyncedAtEpochMs FROM sync_meta WHERE id = 0")
    suspend fun getCountriesSyncedAt() : Long?

    @Upsert
    suspend fun upsert(meta: SyncMetaEntity)
}
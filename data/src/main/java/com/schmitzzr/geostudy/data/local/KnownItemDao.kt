package com.schmitzzr.geostudy.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.schmitzzr.geostudy.domain.model.StudyTopic
import kotlinx.coroutines.flow.Flow

@Dao
interface KnownItemDao {
    @Query("SELECT countryCode FROM known_items WHERE topic = :topic")
    fun observeKnownCodes(topic: String): Flow<List<String>>

    @Upsert
    suspend fun upsertKnown(entity: KnownItemEntity)

    @Query("DELETE FROM known_items WHERE countryCode = :countryCode AND topic = :topic")
    suspend fun deleteKnown(countryCode: String, topic: String)

    @Query("DELETE FROM known_items")
    suspend fun deleteAllKnown()
}
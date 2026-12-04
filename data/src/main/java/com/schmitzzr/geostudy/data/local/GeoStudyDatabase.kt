package com.schmitzzr.geostudy.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [CountryEntity::class, SyncMetaEntity::class, KnownFlagEntity::class],
    version = 5,
    exportSchema = false // set true + schema dir later for production
)
abstract class GeoStudyDatabase : RoomDatabase() {
    abstract fun countryDao() : CountryDao
    abstract fun syncMetaDao() : SyncMetaDao
    abstract fun knownFlagDao(): KnownFlagDao
}
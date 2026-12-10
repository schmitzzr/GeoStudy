package com.schmitzzr.geostudy.domain

import kotlinx.coroutines.flow.Flow

interface StudyPreferences {
    val sovereignOnly: Flow<Boolean>
    suspend fun setSovereignOnly(enabled: Boolean)
}
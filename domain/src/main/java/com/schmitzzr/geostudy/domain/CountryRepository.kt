package com.schmitzzr.geostudy.domain

import com.schmitzzr.geostudy.domain.model.Country
import com.schmitzzr.geostudy.domain.model.StudyTopic
import kotlinx.coroutines.flow.Flow

interface CountryRepository {
    /** Source of truth for the UI. Emits cached countries; updates after sync. */
    fun observeCountries() : Flow<List<Country>>

    /** Pull from network into Room.  Safe to call when offline (should fail softly). */
    suspend fun syncCountries() : Result<Unit>

    /** Optional helpers for quizzes / detail. */
    fun observeCountry(code: String) : Flow<Country?>

    /** App-start entry point: empty -> sync now; stale -> sync without blocking reads. */
    suspend fun refreshIfNeeded()

    /** Check which countries are known. */
    fun observeKnownCodes(topic: StudyTopic): Flow<Set<String>>

    /** Set a country as known or unknown. */
    suspend fun setKnown(topic: StudyTopic, code: String, known: Boolean)

    /** Resets progress on known flags. */
    suspend fun clearAllKnown()
}
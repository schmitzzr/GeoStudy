package com.schmitzzr.geostudy.data

import com.schmitzzr.geostudy.data.appconst.ExcludedCountryCodes
import com.schmitzzr.geostudy.data.local.CountryDao
import com.schmitzzr.geostudy.data.local.KnownFlagDao
import com.schmitzzr.geostudy.data.local.KnownFlagEntity
import com.schmitzzr.geostudy.data.local.SyncMetaDao
import com.schmitzzr.geostudy.data.local.SyncMetaEntity
import com.schmitzzr.geostudy.data.local.toDomain
import com.schmitzzr.geostudy.data.local.toEntity
import com.schmitzzr.geostudy.data.remote.RestCountriesApi
import com.schmitzzr.geostudy.data.remote.toDomain
import com.schmitzzr.geostudy.domain.Country
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.domain.FlagImagePreloader
import com.schmitzzr.geostudy.domain.StudyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlin.time.Duration.Companion.days

class CountryRepositoryImpl(
    private val api: RestCountriesApi,
    private val countryDao: CountryDao,
    private val syncMetaDao: SyncMetaDao,
    private val knownFlagDao: KnownFlagDao,
    private val flagImagePreloader: FlagImagePreloader,
    private val studyPreferences: StudyPreferences
) : CountryRepository {

    private val staleAfterMs = 7.days.inWholeMilliseconds

    override fun observeCountries(): Flow<List<Country>> =
        combine(
            countryDao.observeAllCountries(),
            studyPreferences.sovereignOnly
        ) { rows, sovereignOnly ->
            rows.map { it.toDomain() }
                .filter { country -> !sovereignOnly || country.sovereign }
        }

    override fun observeCountry(code: String): Flow<Country?> =
        countryDao.observeCountryByCode(code = code).map { it?.toDomain() }

    override fun observeKnownCodes(): Flow<Set<String>> =
        knownFlagDao.observeKnownCodes().map { it.toSet() }

    override suspend fun setFlagKnown(code: String, known: Boolean) {
        if (known) knownFlagDao.upsertKnown(entity = KnownFlagEntity(countryCode = code))
        else knownFlagDao.deleteKnown(countryCode = code)
    }

    override suspend fun clearKnownFlags() {
        knownFlagDao.deleteAllKnown()
    }

    override suspend fun refreshIfNeeded() {
        val count = countryDao.countCountries()
        val lastSync = syncMetaDao.getCountriesSyncedAt()
        val now = System.currentTimeMillis()
        val isStale = lastSync == null || now - lastSync > staleAfterMs

        when {
            count == 0 -> syncCountries()
            isStale -> syncCountries()
            else -> flagImagePreloader.preload(countryDao.getAllFlagUrls())
        }
    }

    override suspend fun syncCountries(): Result<Unit> = runCatching {
        val allCountries = mutableListOf<Country>()
        var offset = 0
        val limit = 100

        while (true) {
            val response = api.getCountries(limit = limit, offset = offset)
            val objects = response.data?.objects.orEmpty()
            allCountries += objects
                .mapNotNull { it.toDomain() }
                .filterNot { it.code in ExcludedCountryCodes.reusesParentFlag }
            //if (response.meta?.more != true || page.isEmpty()) break
            if (objects.size < limit) break
            offset += limit
        }

        countryDao.deleteAllCountries()
        countryDao.upsertAllCountries(allCountries.map { it.toEntity() })

        syncMetaDao.upsert(
            meta = SyncMetaEntity(countriesSyncedAtEpochMs = System.currentTimeMillis())
        )

        flagImagePreloader.preload(allCountries.map { it.flagImgUrl })
    }
}
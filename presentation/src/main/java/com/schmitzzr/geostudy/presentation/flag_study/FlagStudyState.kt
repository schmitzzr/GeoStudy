package com.schmitzzr.geostudy.presentation.flag_study

import com.schmitzzr.geostudy.presentation.common.CountryUi

data class FlagStudyState(
    val isLoading: Boolean = true,
    val currentCountry: CountryUi? = null,
    val isFlipped: Boolean = false,
    val isDialogOpen: Boolean = false,
    val knownCount: Int = 0,
    val totalCount: Int = 0,
    val selectionLabel: String = ""
) {
    val allKnown: Boolean
        get() = !isLoading && currentCountry == null
}

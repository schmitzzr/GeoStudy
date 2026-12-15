package com.schmitzzr.geostudy.presentation.study

import com.schmitzzr.geostudy.domain.model.StudyTopic
import com.schmitzzr.geostudy.presentation.common.CountryUi

data class StudyState(
    val topic: StudyTopic = StudyTopic.Flags,
    val isLoading: Boolean = true,
    val currentCountry: CountryUi? = null,
    val canUndo: Boolean = false,
    val isFlipped: Boolean = false,
    val isDialogOpen: Boolean = false,
    val knownCount: Int = 0,
    val totalCount: Int = 0,
    val selectionLabel: String = ""
) {
    val allKnown: Boolean
        get() = !isLoading && currentCountry == null
}

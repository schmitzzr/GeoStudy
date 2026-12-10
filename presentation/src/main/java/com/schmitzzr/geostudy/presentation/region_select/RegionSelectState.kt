package com.schmitzzr.geostudy.presentation.region_select

import com.schmitzzr.geostudy.domain.model.StudyTopic
import com.schmitzzr.geostudy.presentation.region_select.model.RegionChoice

data class RegionSelectState(
    val isLoading: Boolean = true,
    val regions: List<RegionChoice> = emptyList(),
    val topic: StudyTopic = StudyTopic.Flags
)

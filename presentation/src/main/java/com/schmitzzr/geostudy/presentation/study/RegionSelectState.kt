package com.schmitzzr.geostudy.presentation.study

import com.schmitzzr.geostudy.domain.model.StudyTopic
import com.schmitzzr.geostudy.presentation.study.model.RegionChoice

data class RegionSelectState(
    val isLoading: Boolean = true,
    val regions: List<RegionChoice> = emptyList(),
    val topic: StudyTopic = StudyTopic.Flags
)

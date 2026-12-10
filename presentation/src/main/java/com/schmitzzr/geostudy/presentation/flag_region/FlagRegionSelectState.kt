package com.schmitzzr.geostudy.presentation.flag_region

import com.schmitzzr.geostudy.presentation.flag_region.model.RegionChoice

data class FlagRegionSelectState(
    val isLoading: Boolean = true,
    val regions: List<RegionChoice> = emptyList()
)

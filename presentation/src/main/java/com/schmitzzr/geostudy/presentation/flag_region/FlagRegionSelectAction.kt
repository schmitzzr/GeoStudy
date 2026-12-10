package com.schmitzzr.geostudy.presentation.flag_region

sealed interface FlagRegionSelectAction {
    data object OnBack: FlagRegionSelectAction
    data object OnSelectAll: FlagRegionSelectAction
    data class OnToggleRegion(val name: String): FlagRegionSelectAction
    data class OnStart(val regions: String): FlagRegionSelectAction
}
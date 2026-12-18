package com.schmitzzr.geostudy.presentation.study

sealed interface RegionSelectAction {
    data object OnBack: RegionSelectAction
    data object OnSelectAll: RegionSelectAction
    data class OnToggleRegion(val name: String): RegionSelectAction
    data class OnStart(val regions: String): RegionSelectAction
}
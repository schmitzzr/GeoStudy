package com.schmitzzr.geostudy.presentation.flag_study

import com.schmitzzr.geostudy.presentation.common.CountryUi

interface FlagStudyAction {
    data object OnExit : FlagStudyAction
    data class OnClickCard(val country: CountryUi) : FlagStudyAction
    data object OnNext : FlagStudyAction
    data object OnMarkKnown : FlagStudyAction
    data object OnResetProgress: FlagStudyAction
}
package com.schmitzzr.geostudy.presentation.study

interface StudyAction {
    data object OnExit : StudyAction
    data object OnClickCard : StudyAction
    data object OnNext : StudyAction
    data object OnMarkKnown : StudyAction
    data object OnUndo : StudyAction
    data object OnResetProgress : StudyAction
    data object OnConfirmResetDialog : StudyAction
    data object OnDismissResetDialog : StudyAction
}
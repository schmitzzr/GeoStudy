package com.schmitzzr.geostudy.presentation.study.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.schmitzzr.geostudy.domain.model.StudyTopic
import com.schmitzzr.geostudy.presentation.R

data class StudyTopicText(
    val screenTitle: String = "",
    val dialogTitle: String = "",
    val dialogSubtitle: String = "",
    val allKnownText: String = "",
)

@Composable
fun StudyTopic.getText(): StudyTopicText =
    when (this) {
        StudyTopic.Flags -> StudyTopicText(
            screenTitle = stringResource(R.string.flag_study_title),
            dialogTitle = stringResource(R.string.reset_all_progress),
            dialogSubtitle = stringResource(R.string.reset_region_flag_subtitle),
            allKnownText = stringResource(R.string.all_known_flags)
        )
        StudyTopic.Capitals -> StudyTopicText(
            screenTitle = stringResource(R.string.capital_study_title),
            dialogTitle = stringResource(R.string.reset_all_progress),
            dialogSubtitle = stringResource(R.string.reset_region_capital_subtitle),
            allKnownText = stringResource(R.string.all_known_capitals)
        )
    }

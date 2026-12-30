package com.schmitzzr.geostudy.presentation.navigation

import com.schmitzzr.geostudy.domain.model.StudyTopic
import com.schmitzzr.geostudy.presentation.common.QuizTopic
import kotlinx.serialization.Serializable

@Serializable
object TitleRoute

@Serializable
object CountryListRoute

@Serializable
data class CountryDetailRoute(val countryCode: String)

@Serializable
data class StudyRoute(val topic: StudyTopic, val regions: String)

@Serializable
data class RegionSelectRoute(val topic: StudyTopic)

@Serializable
object SettingsRoute

@Serializable
object NotificationsRoute

@Serializable
object QuizSelectRoute

@Serializable
data class QuizRoute(val numQuestions: Int, val quizTopic: QuizTopic)

@Serializable
object QuizResultRoute

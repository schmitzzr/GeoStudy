package com.schmitzzr.geostudy.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.schmitzzr.geostudy.domain.model.StudyTopic
import com.schmitzzr.geostudy.presentation.CountriesViewModel
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.components.LocalOnBack
import com.schmitzzr.geostudy.presentation.country_list.CountryDetailScreen
import com.schmitzzr.geostudy.presentation.country_list.CountryListScreen
import com.schmitzzr.geostudy.presentation.quiz.QuizScreen
import com.schmitzzr.geostudy.presentation.quiz.QuizSelectScreen
import com.schmitzzr.geostudy.presentation.settings.notifications.NotificationsScreen
import com.schmitzzr.geostudy.presentation.study.RegionSelectScreen
import com.schmitzzr.geostudy.presentation.study.StudyScreen
import com.schmitzzr.geostudy.presentation.settings.SettingsScreen
import com.schmitzzr.geostudy.presentation.title.TitleScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun GeoStudyNavHost(
    modifier: Modifier = Modifier,
    viewModel: CountriesViewModel = koinViewModel()
) {
    val navController = rememberNavController()
    val countries by viewModel.countries.collectAsStateWithLifecycle()

    val onBack: () -> Unit = remember(navController) {
        {
            val entry = navController.currentBackStackEntry
            if (entry?.lifecycle?.currentState == Lifecycle.State.RESUMED) {
                navController.navigateUp()
            }
        }
    }

    CompositionLocalProvider(LocalOnBack provides onBack) {
        NavHost(
            modifier = modifier,
            navController = navController,
            startDestination = TitleRoute
        ) {
            composable<TitleRoute> {
                TitleScreen(
                    onClickCountryList = { navController.navigate(CountryListRoute) },
                    onClickStudyFlags = { navController.navigate(RegionSelectRoute(StudyTopic.Flags)) },
                    onClickStudyCapitals = { navController.navigate(RegionSelectRoute(StudyTopic.Capitals)) },
                    onClickQuiz = { navController.navigate(QuizSelectRoute) },
                    onClickSettings = { navController.navigate(SettingsRoute) },
                    modifier = modifier
                )
            }
            composable<RegionSelectRoute> {
                RegionSelectScreen(
                    onStart = { topic, regions ->
                        navController.navigate(StudyRoute(topic, regions))
                    },
                    modifier = modifier
                )
            }
            composable<StudyRoute> {
                StudyScreen(
                    modifier = modifier
                )
            }
            composable<CountryListRoute> {
                CountryListScreen(
                    onCountryClick = { code ->
                        navController.navigate(CountryDetailRoute(code))
                    },
                    modifier = modifier
                )
            }
            composable<CountryDetailRoute> { backStackEntry ->
                val route = backStackEntry.toRoute<CountryDetailRoute>()
                val country = countries.find { it.code == route.countryCode } ?: CountryUi()
                CountryDetailScreen(
                    country = country,
                    modifier = modifier
                )
            }
            composable<SettingsRoute> {
                SettingsScreen(
                    onOpenNotifications = { navController.navigate(NotificationsRoute) },
                    modifier = modifier
                )
            }
            composable<NotificationsRoute> {
                NotificationsScreen(
                    modifier = modifier
                )
            }
            composable<QuizSelectRoute> {
                QuizSelectScreen(
                    onStartQuiz = { numQuestions, quizTopic ->
                        navController.navigate(QuizRoute(numQuestions, quizTopic))
                    },
                    modifier = modifier
                )
            }
            composable<QuizRoute> {
                QuizScreen(
                    onExit = { navController.navigate(TitleRoute) },
                    modifier = modifier
                )
            }
        }
    }
}


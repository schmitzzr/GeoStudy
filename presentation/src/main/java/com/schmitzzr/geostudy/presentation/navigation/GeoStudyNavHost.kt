package com.schmitzzr.geostudy.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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

    val popBack: (NavBackStackEntry) -> Unit = { entry ->
        if (entry.lifecycle.currentState == Lifecycle.State.RESUMED) {
            navController.navigateUp()
        }
    }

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
        composable<RegionSelectRoute> { backStackEntry ->
            RegionSelectScreen(
                onBack = { popBack(backStackEntry) },
                onStart = { topic, regions ->
                    navController.navigate(StudyRoute(topic, regions))
                },
                modifier = modifier
            )
        }
        composable<StudyRoute> { backStackEntry ->
            StudyScreen(
                onBack = { popBack(backStackEntry) },
                modifier = modifier
            )
        }
        composable<CountryListRoute> { backStackEntry ->
            CountryListScreen(
                onCountryClick = { code ->
                    navController.navigate(CountryDetailRoute(code))
                },
                onBackClick = { popBack(backStackEntry) },
                modifier = modifier
            )
        }
        composable<CountryDetailRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<CountryDetailRoute>()
            val country = countries.find { it.code == route.countryCode } ?: CountryUi()
            CountryDetailScreen(
                country = country,
                onBackClick = { popBack(backStackEntry) },
                modifier = modifier
            )
        }
        composable<SettingsRoute> { backStackEntry ->
            SettingsScreen(
                onBack = { popBack(backStackEntry) },
                onOpenNotifications = { navController.navigate(NotificationsRoute) },
                modifier = modifier
            )
        }
        composable<NotificationsRoute> { backStackEntry ->
            NotificationsScreen(
                onBack = { popBack(backStackEntry) },
                modifier = modifier
            )
        }
        composable<QuizSelectRoute> { backStackEntry ->
            QuizSelectScreen(
                onBack = { popBack(backStackEntry) },
                onStartQuiz = { numQuestions, quizTopic ->
                    navController.navigate(QuizRoute(numQuestions, quizTopic))
                },
                modifier = modifier
            )
        }
        composable<QuizRoute> { backStackEntry ->
            QuizScreen(
                onBack = { popBack(backStackEntry) },
                modifier = modifier
            )
        }
    }
}


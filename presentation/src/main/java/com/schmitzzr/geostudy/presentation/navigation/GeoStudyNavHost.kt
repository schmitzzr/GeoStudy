package com.schmitzzr.geostudy.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.schmitzzr.geostudy.presentation.CountriesViewModel
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.country_detail.CountryDetailScreen
import com.schmitzzr.geostudy.presentation.country_list.CountryListScreen
import com.schmitzzr.geostudy.presentation.flag_region.FlagRegionSelectScreen
import com.schmitzzr.geostudy.presentation.flag_study.FlagStudyScreen
import com.schmitzzr.geostudy.presentation.title.TitleScreen
import org.koin.androidx.compose.koinViewModel

@Composable
fun GeoStudyNavHost(
    modifier: Modifier = Modifier,
    viewModel: CountriesViewModel = koinViewModel()
) {
    val navController = rememberNavController()
    val countries by viewModel.countries.collectAsStateWithLifecycle()

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = TitleRoute
    ) {
        composable<TitleRoute> {
            TitleScreen(
                onClickCountryList = { navController.navigate(CountryListRoute) },
                onClickStudyFlags = { navController.navigate(FlagRegionSelectRoute) },
                onClickSettings = { },
                modifier = modifier
            )
        }
        composable<FlagRegionSelectRoute> {
            FlagRegionSelectScreen(
                onBack = { navController.popBackStack() },
                onStart = { regions ->
                    navController.navigate(CountryFlagsRoute(regions))
                },
                modifier = modifier
            )
        }
        composable<CountryFlagsRoute> {
            FlagStudyScreen(
                onBack = { navController.popBackStack() },
                modifier = modifier
            )
        }
        composable<CountryListRoute> {
            CountryListScreen(
                onCountryClick = { code ->
                    navController.navigate(CountryDetailRoute(code))
                },
                onBackClick = { navController.popBackStack() },
                modifier = modifier
            )
        }
        composable<CountryDetailRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<CountryDetailRoute>()
            val country = countries.find { it.code == route.countryCode } ?: CountryUi()
            CountryDetailScreen(
                country = country,
                onBackClick = { navController.popBackStack() },
                modifier = modifier
            )
        }
    }
}

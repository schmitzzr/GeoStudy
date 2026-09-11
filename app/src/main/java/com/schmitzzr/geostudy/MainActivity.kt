package com.schmitzzr.geostudy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.schmitzzr.geostudy.data.FakeCountryRepository
import com.schmitzzr.geostudy.presentation.GeoStudyApp
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeoStudyTheme {
                val country = FakeCountryRepository().getSampleCountry()
                GeoStudyApp(
                    text = country.name
                )
            }
        }
    }
}
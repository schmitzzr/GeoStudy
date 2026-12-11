package com.schmitzzr.geostudy.presentation.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.schmitzzr.geostudy.domain.model.ColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.CoastalDarkColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.CoastalLightColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.ForestDarkColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.ForestLightColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.OceanDarkColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.OceanLightColorScheme

@Composable
fun GeoStudyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    colorScheme: ColorScheme = ColorScheme.COASTAL,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> colorScheme.getColorScheme(true)
        else -> colorScheme.getColorScheme(false)
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

private fun ColorScheme.getColorScheme(darkTheme: Boolean) =
    when (this) {
        ColorScheme.COASTAL -> {
            if (darkTheme) CoastalDarkColorScheme else CoastalLightColorScheme
        }
        ColorScheme.FOREST -> {
            if (darkTheme) ForestDarkColorScheme else ForestLightColorScheme
        }
        ColorScheme.OCEAN -> {
            if (darkTheme) OceanDarkColorScheme else OceanLightColorScheme
        }
    }
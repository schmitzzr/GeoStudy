package com.schmitzzr.geostudy.presentation.settings.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.domain.model.ColorScheme
import com.schmitzzr.geostudy.presentation.common.components.DropdownListItem
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.CoastalDarkColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.CoastalLightColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.ForestDarkColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.ForestLightColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.OceanDarkColorScheme
import com.schmitzzr.geostudy.presentation.ui.theme.color_schemes.OceanLightColorScheme

@Composable
fun ColorSchemeListItem(
    colorScheme: ColorScheme,
    onSetColorScheme: (ColorScheme) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownListItem(
        title = "Set color scheme",
        subtitle = "Choose between preset color schemes",
        selected = colorScheme,
        options = ColorScheme.entries,
        label = { it.label() },
        onSelect = onSetColorScheme,
        modifier = modifier,
        leadingIcon = { ColorSchemeIcon(colorScheme = it) }
    )
}

@Composable
private fun ColorSchemeIcon(
    colorScheme: ColorScheme,
    modifier: Modifier = Modifier,
    size: Dp = 20.dp,
    shape: Shape = RoundedCornerShape(4.dp)
) {
    val (lightPrimary, darkPrimary) = when (colorScheme) {
        ColorScheme.COASTAL -> {
            CoastalLightColorScheme.primary to CoastalDarkColorScheme.primary
        }
        ColorScheme.FOREST -> {
            ForestLightColorScheme.primary to ForestDarkColorScheme.primary
        }
        ColorScheme.OCEAN -> {
            OceanLightColorScheme.primary to OceanDarkColorScheme.primary
        }
    }

    Canvas(
        modifier = modifier
            .size(size)
            .clip(shape)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, shape)
    ) {
        drawRect(color = lightPrimary)

        val bottomRightTriangle = Path().apply {
            moveTo(this@Canvas.size.width, 0f)
            lineTo(this@Canvas.size.width, this@Canvas.size.height)
            lineTo(0f, this@Canvas.size.height)
            close()
        }

        drawPath(path = bottomRightTriangle, color = darkPrimary)
    }
}

private fun ColorScheme.label(): String = when(this) {
    ColorScheme.COASTAL -> "Coastal"
    ColorScheme.FOREST -> "Forest"
    ColorScheme.OCEAN -> "Ocean"
}


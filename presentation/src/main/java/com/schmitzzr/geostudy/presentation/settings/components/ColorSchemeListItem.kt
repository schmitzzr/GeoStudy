package com.schmitzzr.geostudy.presentation.settings.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.domain.model.ColorScheme
import com.schmitzzr.geostudy.presentation.R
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
    var menuExpanded by remember { mutableStateOf(false) }

    ListItem(
        headlineContent = { Text("Set color scheme") },
        supportingContent = { Text("Choose between preset color schemes") },
        trailingContent = {
            Box(
                modifier = Modifier
                    .width(140.dp)
                    .border(1.dp, MaterialTheme.colorScheme.onBackground)
            ) {
                TextButton(onClick = { menuExpanded = true }) {
                    ColorSchemeIcon(colorScheme = colorScheme)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = colorScheme.label(),
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.arrow_dropdown),
                        contentDescription = null
                    )
                }
            }
            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false },
                modifier = Modifier.width(140.dp)
            ) {
                ColorScheme.entries.forEach { scheme ->
                    DropdownMenuItem(
                        text = { Text(scheme.label()) },
                        onClick = {
                            onSetColorScheme(scheme)
                            menuExpanded = false
                        },
                        leadingIcon = {
                            ColorSchemeIcon(colorScheme = scheme)
                        }
                    )
                }
            }
        },
        modifier = modifier.clickable { menuExpanded = true }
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


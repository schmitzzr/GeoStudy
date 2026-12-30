package com.schmitzzr.geostudy.presentation.common.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

val LocalOnBack = staticCompositionLocalOf<() -> Unit> { {} }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeoStudyScaffold(
    title: String,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = LocalOnBack.current,
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable ((PaddingValues) -> Unit)
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = title)
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            painter = painterResource(id = R.drawable.arrow_back),
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                actions = actions
            )
        },
        modifier = modifier
    ) { paddingValues ->
        content(paddingValues)
    }
}

@Preview
@Composable
private fun GeoStudyScaffoldPreview() {
    GeoStudyTheme {
        GeoStudyScaffold(
            title = "Title",
            onBackClick = {},
            content = {}
        )
    }
}
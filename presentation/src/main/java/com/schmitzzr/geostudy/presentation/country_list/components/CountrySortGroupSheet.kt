package com.schmitzzr.geostudy.presentation.country_list.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.country_list.CountryGroup
import com.schmitzzr.geostudy.presentation.country_list.CountrySort
import com.schmitzzr.geostudy.presentation.country_list.model.label
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountrySortGroupSheet(
    sort: CountrySort,
    group: CountryGroup,
    onSortChange: (CountrySort) -> Unit,
    onGroupChange: (CountryGroup) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        dragHandle = null
    ) {
        SheetContent(
            sort = sort,
            group = group,
            onSortChange = onSortChange,
            onGroupChange = onGroupChange,
            onDismiss = onDismiss,
            modifier = modifier
        )
    }
}

@Composable
private fun SheetContent(
    sort: CountrySort,
    group: CountryGroup,
    onSortChange: (CountrySort) -> Unit,
    onGroupChange: (CountryGroup) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(bottom = 32.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Sort & Group",
                style = MaterialTheme.typography.titleLarge
            )
            IconButton(onClick = onDismiss) {
                Icon(
                    painter = painterResource(id = R.drawable.close),
                    contentDescription = "Close"
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "SORT BY",
            style = MaterialTheme.typography.labelLarge
        )
        CountrySort.entries.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onSortChange(option)
                    }
            ) {
                RadioButton(
                    selected = sort == option,
                    onClick = { onSortChange(option) }
                )
                Text(
                    text = option.label,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "GROUP BY",
            style = MaterialTheme.typography.labelLarge
        )
        CountryGroup.entries.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onGroupChange(option)
                    }
            ) {
                RadioButton(
                    selected = group == option,
                    onClick = { onGroupChange(option) }
                )
                Text(
                    text = option.label,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

@Preview
@Composable
private fun CountrySortGroupSheetPreview() {
    GeoStudyTheme() {
        SheetContent(
            sort = CountrySort.NameAsc,
            group = CountryGroup.None,
            onSortChange = {},
            onGroupChange = {},
            onDismiss = {}
        )
    }
}
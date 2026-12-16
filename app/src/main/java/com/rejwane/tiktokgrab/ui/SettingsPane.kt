package com.rejwane.tiktokgrab.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class SettingsRow(
    val title: String = "",
    val value: String = "",
    val section: String = "",
    val onClick: () -> Unit = {}
)

@Composable
fun SettingsPane(rows: List<SettingsRow>, modifier: Modifier = Modifier) {
    val sections = rows.groupBy { it.section.ifBlank { "Other" } }
    LazyColumn(modifier = modifier.fillMaxSize()) {
        sections.forEach { (section, itemsInSection) ->
            item(key = "h:$section") {
                Text(
                    text = section,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 18.dp, bottom = 6.dp)
                )
            }
            items(itemsInSection, key = { "${it.section}|${it.title}|${it.value}|${it.onClick.hashCode()}" }) { row ->
                Column(modifier = Modifier.fillMaxWidth().clickable { row.onClick() }.padding(horizontal = 16.dp, vertical = 14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(row.title, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                        if (row.value.isNotBlank()) {
                            Spacer(Modifier.padding(start = 12.dp))
                            Text(row.value, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
            }
        }
        item { Spacer(Modifier.height(20.dp)) }
    }
}

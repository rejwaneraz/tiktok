package com.rejwane.tiktokgrab.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputPane(
    input: String,
    onInputChange: (String) -> Unit,
    counts: List<String>,
    countIndex: Int,
    onCountChange: (Int) -> Unit,
    loadEnabled: Boolean,
    onLoad: () -> Unit,
    hint: String,
    loadLabel: String
) {
    var expanded by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = onInputChange,
            modifier = Modifier.weight(1f),
            placeholder = { Text(hint) },
            singleLine = true
        )
        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
            OutlinedTextField(
                value = counts.getOrElse(countIndex) { counts.firstOrNull().orEmpty() },
                onValueChange = {},
                readOnly = true,
                modifier = Modifier.menuAnchor().widthIn(min = 96.dp, max = 120.dp),
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                counts.forEachIndexed { index, label ->
                    DropdownMenuItem(text = { Text(label) }, onClick = { onCountChange(index); expanded = false })
                }
            }
        }
        Button(onClick = onLoad, enabled = loadEnabled) { Text(loadLabel) }
    }
}

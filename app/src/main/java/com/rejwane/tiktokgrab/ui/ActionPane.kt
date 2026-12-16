package com.rejwane.tiktokgrab.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class ActionUiState(
    val status: String = "",
    val estimate: String = "",
    val selection: String = "Nothing selected",
    val progress: Int = 0,
    val selectMode: Boolean = false,
    val downloadLabel: String = "Download",
    val downloadEnabled: Boolean = false,
    val retryVisible: Boolean = false,
    val retryLabel: String = "Retry failed",
    val loadEnabled: Boolean = true,
    val orderLabel: String = "Latest \u25BE"
)

@Composable
fun ActionPane(
    state: ActionUiState,
    onOrder: () -> Unit,
    onSelectAll: () -> Unit,
    onOnlyNew: () -> Unit,
    onRetry: () -> Unit,
    onDownload: () -> Unit,
    onExit: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(state.estimate, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
            OutlinedButton(onClick = onOrder) { Text(state.orderLabel) }
        }
        if (state.status.isNotBlank()) {
            Text(state.status, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(state.selection, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        LinearProgressIndicator(progress = { (state.progress.coerceIn(0, 100) / 100f) }, modifier = Modifier.fillMaxWidth())
        if (state.selectMode) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onSelectAll, modifier = Modifier.weight(1f)) { Text("Select all") }
                OutlinedButton(onClick = onOnlyNew, modifier = Modifier.weight(1f)) { Text("Only new") }
                if (state.retryVisible) {
                    OutlinedButton(onClick = onRetry, modifier = Modifier.weight(1f)) { Text(state.retryLabel) }
                }
                Button(onClick = onDownload, enabled = state.downloadEnabled, modifier = Modifier.weight(1f)) { Text(state.downloadLabel) }
                OutlinedButton(onClick = onExit, modifier = Modifier.weight(1f)) { Text("Exit") }
            }
        } else {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (state.retryVisible) {
                    OutlinedButton(onClick = onRetry, modifier = Modifier.weight(1f)) { Text(state.retryLabel) }
                }
                Button(onClick = onDownload, enabled = state.downloadEnabled, modifier = Modifier.weight(1f)) { Text(state.downloadLabel) }
            }
        }
    }
}

package com.rejwane.tiktokgrab.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.rejwane.tiktokgrab.LocalVideo

data class LibraryUiState(
    val items: List<LocalVideo> = emptyList(),
    val totalCount: Int = 0,
    val totalBytesLabel: String = "",
    val query: String = "",
    val filterLabel: String = "All",
    val sortLabel: String = "Newest first",
    val selectionMode: Boolean = false,
    val selectedKeys: Set<String> = emptySet(),
    val collectionName: String = ""
)

@Composable
fun LibraryPane(
    state: LibraryUiState,
    onQueryChange: (String) -> Unit,
    onFilterClick: () -> Unit,
    onSortClick: () -> Unit,
    onCollectClick: () -> Unit,
    onOpen: (LocalVideo) -> Unit,
    onMenu: (LocalVideo) -> Unit,
    onToggle: (LocalVideo) -> Unit,
    onAddToCollection: () -> Unit,
    onShare: () -> Unit,
    onDelete: () -> Unit,
    onCancelSelection: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${state.totalCount} clips · ${state.totalBytesLabel}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            FilterChip(text = state.filterLabel, onClick = onFilterClick)
            Spacer(Modifier.width(8.dp))
            FilterChip(text = "${state.sortLabel} ▾", onClick = onSortClick)
            Spacer(Modifier.width(8.dp))
            FilterChip(text = "+ Collect", onClick = onCollectClick, accent = true)
        }

        OutlinedTextField(
            value = state.query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            placeholder = { Text("Search saved clips") },
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            if (state.items.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("No videos in this library", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Paste a link in the Link tab to download videos.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 120.dp),
                    contentPadding = PaddingValues(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(state.items, key = { it.key }) { video ->
                        val key = videoKey(video)
                        val selected = state.selectionMode && key in state.selectedKeys
                        LibraryCard(
                            video = video,
                            selected = selected,
                            selectionMode = state.selectionMode,
                            onOpen = { if (state.selectionMode) onToggle(video) else onOpen(video) },
                            onLong = { if (state.selectionMode) onToggle(video) else onMenu(video) }
                        )
                    }
                }
            }
        }

        AnimatedVisibility(visible = state.selectionMode, enter = fadeIn(), exit = fadeOut()) {
            Surface(tonalElevation = 2.dp, shadowElevation = 4.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val label = if (state.collectionName.isBlank()) "${state.selectedKeys.size} selected"
                        else "${state.selectedKeys.size} selected · ${state.collectionName}"
                    Text(label, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                    if (state.collectionName.isNotBlank()) {
                        Button(onClick = onAddToCollection, enabled = state.selectedKeys.isNotEmpty()) { Text("Add") }
                        Spacer(Modifier.width(6.dp))
                    }
                    OutlinedButton(onClick = onShare, enabled = state.selectedKeys.isNotEmpty()) { Text("Share") }
                    Spacer(Modifier.width(6.dp))
                    OutlinedButton(onClick = onDelete, enabled = state.selectedKeys.isNotEmpty()) { Text("Delete") }
                    Spacer(Modifier.width(6.dp))
                    OutlinedButton(onClick = onCancelSelection) { Text("Cancel") }
                }
            }
        }
    }
}

@Composable
private fun FilterChip(text: String, onClick: () -> Unit, accent: Boolean = false) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 0.dp
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            color = if (accent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun LibraryCard(
    video: LocalVideo,
    selected: Boolean,
    selectionMode: Boolean,
    onOpen: () -> Unit,
    onLong: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = Modifier
            .clip(shape)
            .then(if (selected) Modifier.border(2.dp, MaterialTheme.colorScheme.primary, shape) else Modifier)
            .background(MaterialTheme.colorScheme.surface)
            .combinedClickable(onClick = onOpen, onLongClick = onLong)
    ) {
        Box(modifier = Modifier.fillMaxWidth().aspectRatio(9f / 16f)) {
            AsyncImage(
                model = video.uri,
                contentDescription = video.caption,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceVariant)
            )
            Text(
                text = "@${video.author}",
                color = Color.White,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .padding(6.dp)
                    .background(Color.Black.copy(alpha = 0.45f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            )
            if (selectionMode) {
                Text(
                    text = if (selected) "✓" else "○",
                    color = if (selected) MaterialTheme.colorScheme.primary else Color.White,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .background(Color.Black.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }
        Text(
            text = video.caption.ifBlank { video.name.substringBeforeLast('.') },
            style = MaterialTheme.typography.labelMedium,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(8.dp)
        )
    }
}

private fun videoKey(video: LocalVideo): String = video.clipId.ifBlank { "file:${video.name}" }

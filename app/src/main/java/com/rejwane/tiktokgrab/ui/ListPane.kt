package com.rejwane.tiktokgrab.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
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
import com.rejwane.tiktokgrab.Clip

data class ListUiState(
    val items: List<Clip> = emptyList(),
    val selectedIds: Set<String> = emptySet(),
    val selectMode: Boolean = false,
    val doneIds: Set<String> = emptySet()
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ListPane(
    state: ListUiState,
    onOpen: (Clip) -> Unit,
    onToggle: (Clip) -> Unit,
    onLong: (Clip) -> Unit,
    modifier: Modifier = Modifier
) {
    if (state.items.isEmpty()) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                Text("No videos found", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Paste a TikTok or Instagram link, then tap Load.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    } else {
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 120.dp),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = modifier.fillMaxSize()
        ) {
            items(state.items, key = { it.id }) { clip ->
                val selected = clip.id in state.selectedIds
                val done = clip.id in state.doneIds
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .combinedClickable(
                            onClick = { if (state.selectMode) onToggle(clip) else onOpen(clip) },
                            onLongClick = { if (state.selectMode) onToggle(clip) else onLong(clip) }
                        )
                ) {
                    Box(Modifier.fillMaxWidth().aspectRatio(3f / 4f)) {
                        AsyncImage(
                            model = clip.cover,
                            contentDescription = clip.caption,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceVariant)
                        )
                        if (state.selectMode) {
                            Text(
                                text = if (selected) "✓" else "○",
                                color = if (selected) MaterialTheme.colorScheme.primary else Color.White,
                                modifier = Modifier.align(Alignment.TopEnd).padding(6.dp)
                                    .background(Color.Black.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        if (done) {
                            Text(
                                "Saved",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.align(Alignment.BottomStart).padding(6.dp)
                                    .background(Color.Black.copy(alpha = 0.45f), RoundedCornerShape(8.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Text(
                        text = clip.caption.ifBlank { "@${clip.author}" },
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}

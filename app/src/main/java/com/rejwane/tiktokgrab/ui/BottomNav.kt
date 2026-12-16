package com.rejwane.tiktokgrab.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rejwane.tiktokgrab.R

enum class GrabTab(val labelRes: Int, val iconRes: Int) {
    Library(R.string.tab_library, R.drawable.ic_library),
    Offline(R.string.tab_offline, R.drawable.ic_offline),
    Link(R.string.clip_button, R.drawable.ic_paste),
    List(R.string.tab_list, R.drawable.ic_grid),
    Settings(R.string.tab_settings, R.drawable.ic_settings)
}

@Composable
fun GrabBottomNav(
    selected: GrabTab?,
    onSelect: (GrabTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val tabs = GrabTab.entries
    var rowWidthPx by remember { mutableIntStateOf(0) }
    val density = LocalDensity.current

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        tonalElevation = 2.dp,
        shadowElevation = 8.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp)
        ) {
            val itemWidthPx = if (tabs.isNotEmpty() && rowWidthPx > 0) rowWidthPx / tabs.size else 0
            val selectedIndex = tabs.indexOf(selected).coerceAtLeast(0)
            val indicatorOffset by animateDpAsState(
                targetValue = with(density) { (itemWidthPx * selectedIndex).toDp() },
                animationSpec = spring(dampingRatio = 0.82f, stiffness = 450f),
                label = "nav-pill"
            )
            if (selected == GrabTab.Library || selected == GrabTab.List || selected == GrabTab.Settings) {
                Box(
                    modifier = Modifier
                        .offset { IntOffset(with(density) { indicatorOffset.roundToPx() }, 0) }
                        .width(with(density) { itemWidthPx.toDp() })
                        .height(56.dp)
                        .padding(horizontal = 10.dp, vertical = 2.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.10f))
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .onSizeChanged { rowWidthPx = it.width },
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                tabs.forEach { tab ->
                    val isSelected = tab == selected
                    val isAccent = tab == GrabTab.Link
                    val tint by animateColorAsState(
                        targetValue = when {
                            isAccent -> MaterialTheme.colorScheme.primary
                            isSelected -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        animationSpec = spring(dampingRatio = 0.9f, stiffness = 500f),
                        label = "nav-tint"
                    )
                    val scale by animateDpAsState(
                        targetValue = if (isSelected || isAccent) 1.dp else 0.dp,
                        animationSpec = spring(dampingRatio = 0.7f, stiffness = 500f),
                        label = "nav-scale"
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) { onSelect(tab) }
                            .padding(vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .then(if (isAccent) Modifier.background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f), CircleShape) else Modifier)
                                .padding(if (isAccent) 6.dp else 2.dp)
                        ) {
                            Icon(
                                painter = painterResource(tab.iconRes),
                                contentDescription = stringResource(tab.labelRes),
                                tint = tint,
                                modifier = Modifier.size(24.dp + (scale * 2))
                            )
                        }
                        Text(
                            text = stringResource(tab.labelRes),
                            color = tint,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected || isAccent) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

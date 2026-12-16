package com.rejwane.tiktokgrab.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rejwane.tiktokgrab.R

enum class OfflineTab { Home, Explore, Add, Me }

@Composable
fun OfflineBottomNav(
    selected: OfflineTab,
    onSelect: (OfflineTab) -> Unit
) {
    val items = listOf(
        OfflineTab.Home to (R.drawable.ic_home to R.string.nav_home),
        OfflineTab.Explore to (R.drawable.ic_grid to R.string.nav_explore),
        OfflineTab.Add to (R.drawable.ic_add to R.string.nav_add),
        OfflineTab.Me to (R.drawable.ic_profile to R.string.nav_me),
    )
    Surface(color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f), tonalElevation = 2.dp) {
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp), horizontalArrangement = Arrangement.SpaceAround) {
            items.forEach { (tab, pair) ->
                val (icon, label) = pair
                val isSelected = tab == selected
                val isAdd = tab == OfflineTab.Add
                val tint = when {
                    isAdd -> MaterialTheme.colorScheme.onPrimary
                    isSelected -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
                Column(
                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(16.dp)).clickable { onSelect(tab) }.padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = if (isAdd) Modifier.background(MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)).padding(horizontal = 10.dp, vertical = 4.dp) else Modifier.padding(4.dp)
                    ) {
                        Icon(painterResource(icon), contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
                    }
                    Text(text = androidx.compose.ui.res.stringResource(label), color = if (isSelected || isAdd) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal)
                }
            }
        }
    }
}

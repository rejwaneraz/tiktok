package com.rejwane.tiktokgrab.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class ProfileTab { Videos, Shuffle, Liked }

@Composable
fun ProfileTabsBar(
    selected: ProfileTab,
    onSelect: (ProfileTab) -> Unit,
    onSort: () -> Unit
) {
    Row(modifier = Modifier.fillMaxWidth().padding(top = 4.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
        TabItem("Videos", selected == ProfileTab.Videos, { onSelect(ProfileTab.Videos) }, showSort = true, onSort = onSort, modifier = Modifier.weight(1f))
        TabItem("Shuffle", selected == ProfileTab.Shuffle, { onSelect(ProfileTab.Shuffle) }, modifier = Modifier.weight(1f))
        TabItem("Liked", selected == ProfileTab.Liked, { onSelect(ProfileTab.Liked) }, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun TabItem(label: String, selected: Boolean, onClick: () -> Unit, showSort: Boolean = false, onSort: () -> Unit = {}, modifier: Modifier = Modifier) {
    Column(modifier = modifier.clickable { onClick() }.padding(top = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(label, color = MaterialTheme.colorScheme.onBackground, fontSize = 14.sp, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
            if (showSort) {
                Text("  ▾", color = MaterialTheme.colorScheme.onBackground, fontSize = 12.sp, modifier = Modifier.clickable { onSort() })
            }
        }
        Box(Modifier.padding(top = 6.dp).height(2.dp).width(34.dp).background(if (selected) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onBackground.copy(alpha = 0f)))
    }
}

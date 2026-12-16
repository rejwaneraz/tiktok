package com.rejwane.tiktokgrab.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rejwane.tiktokgrab.R

@Composable
fun FeedTopBar(
    forYouSelected: Boolean,
    onFollowing: () -> Unit,
    onForYou: () -> Unit,
    onSearch: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
        Text(
            text = "Following",
            color = if (!forYouSelected) Color.White else Color.White.copy(alpha = 0.65f),
            fontSize = 17.sp,
            fontWeight = if (!forYouSelected) FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.clickable { onFollowing() }.padding(horizontal = 10.dp, vertical = 4.dp)
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text = "For You",
            color = if (forYouSelected) Color.White else Color.White.copy(alpha = 0.65f),
            fontSize = 17.sp,
            fontWeight = if (forYouSelected) FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.clickable { onForYou() }.padding(horizontal = 10.dp, vertical = 4.dp)
        )
        Spacer(Modifier.width(14.dp))
        Icon(
            painter = painterResource(R.drawable.ic_search),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(24.dp).clickable { onSearch() }
        )
    }
}

package com.ace.aurora

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddressBar(address: String, onAskPally: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            Modifier.weight(1f).height(46.dp).clip(RoundedCornerShape(23.dp)).background(A.Card).border(1.dp, A.Line, RoundedCornerShape(23.dp)).padding(start = 14.dp, end = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LockIcon(A.Emerald, Modifier.size(15.dp))
            Spacer(Modifier.width(8.dp))
            Text(address, color = A.Text, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
        }
        Spacer(Modifier.width(8.dp))
        Row(
            Modifier.height(46.dp).clip(RoundedCornerShape(23.dp)).background(Brush.horizontalGradient(listOf(A.Emerald, Color(0xFF25B06C)))).clickable { onAskPally() }.padding(horizontal = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SparkIcon(A.EmeraldDeep, Modifier.size(15.dp))
            Spacer(Modifier.width(5.dp))
            Text("Ask Pally", color = A.EmeraldDeep, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PageTabs(page: Int, onPick: (Int) -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 5.dp).height(40.dp).clip(RoundedCornerShape(20.dp)).background(A.Card2).border(1.dp, A.Line, RoundedCornerShape(20.dp)).padding(3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TabPill("Home", page == 0, Modifier.weight(1f)) { onPick(0) }
        TabPill("YouTube", page == 1, Modifier.weight(1f)) { onPick(1) }
    }
}

@Composable
fun TabPill(label: String, selected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier.height(34.dp).clip(RoundedCornerShape(17.dp)).background(if (selected) A.Emerald else Color.Transparent).clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(label, color = if (selected) A.EmeraldDeep else A.Muted, fontSize = 13.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun BottomNav(onBack: () -> Unit, onForward: () -> Unit, onHome: () -> Unit, onTabs: () -> Unit, onDownloads: () -> Unit, onMore: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 6.dp).clip(RoundedCornerShape(22.dp)).background(A.Card2).border(1.dp, A.Line, RoundedCornerShape(22.dp)).padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavBtn("Back", Modifier.weight(1f), onClick = onBack) { BackIcon(A.Muted, Modifier.size(21.dp)) i	
        NavBtn("Forward", Modifier.weight(1f), onClick = onForward) { ForwardIcon(A.Muted, Modifier.size(21.dp)) }
        NavBtn("Home", Modifier.weight(1f), onClick = onHome) { HomeIcon(A.Emerald, Modifier.size(21.dp)) }
        NavBtn("Tabs", Modifier.weight(1f), badge = "7", onClick = onTabs) { TabsIcon(A.Text, Modifier.size(21.dp)) i
        NavBtn("Downloads", Modifier.weight(1f), onClick = onDownloads) { DownloadIcon(A.Muted, Modifier.size(21.dp)) i
        NavBtn("More", Modifier.weight(1f), onClick = onMore) { MoreIcon(A.Gold, Modifier.size(21.dp)) i
    }
}

@Composable
fun NavBtn(label: String, modifier: Modifier = Modifier, badge: String? = null, onClick: () -> Unit, icon: @Composable () -> Unit) {
    Column(
        modifier.clip(RoundedCornerShape(14.dp)).clickable { onClick() }.padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box {
            icon()
            if (badge != null) {
                Box(
                    Modifier.align(Alignment.TopEnd).size(16.dp).clip(CircleShape).background(A.Gold),
                    contentAlignment = Alignment.Center
                ) {
                    Text(badge, color = A.Ink, fontSize = 10.sp, fontWeight = FontWeight.Black)
                }
            }
        }
        Spacer(Modifier.height(3.dp))
        Text(label, color = A.Muted, fontSize = 9.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
fun FooterLine(text: String) {
    Text(
        text = text,
        color = A.Muted.copy(alpha = 0.75f),
        fontSize = 11.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
    )
}

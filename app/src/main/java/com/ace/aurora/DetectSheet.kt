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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DetectSheet(onClose: () -> Unit, onDownload: () -> Unit) {
    val shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    Column(
        Modifier.fillMaxWidth().clip(shape).background(Color(0xFF0C1420)).border(1.dp, A.Line, shape)
            .verticalScroll(rememberScrollState()).navigationBarsPadding().padding(horizontal = 14.dp, vertical = 10.dp)
    ) {
        Box(Modifier.align(Alignment.CenterHorizontally).width(42.dp).height(4.dp).clip(RoundedCornerShape(2.dp)).background(Color(0xFF2A3648)))
        Spacer(Modifier.height(10.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Detect videos", color = A.Text, fontFamily = A.Serif, fontWeight = FontWeight.Black, fontSize = 24.sp)
                Text("Scanned this page · 3 found", color = A.Muted, fontSize = 12.sp)
            }
            Box(
                Modifier.size(34.dp).clip(CircleShape).background(A.Card).border(1.dp, A.Line, CircleShape).clickable { onClose() },
                contentAlignment = Alignment.Center
            ) {
                Text("✕", color = A.Muted, fontSize = 15.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        VideoFoundRow(1, "Hazbin Hotel - Alastor Season 1 Recap Song", "MP4 · video", "3:22 · 720p", "38.4 MB")
        Spacer(Modifier.height(8.dp))
        VideoFoundRow(2, "Alastor Recap (audio track)", "M4A · audio", "3:22 · 128 kbps", "3.1 MB")
        Spacer(Modifier.height(8.dp))
        VideoFoundRow(3, "Recap stream (.m3u8)", "HLS · adaptive", "3:22 · up to 720p", "size n/a")
        Spacer(Modifier.height(14.dp))
        Box(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(A.Emerald).clickable { onDownload() }.padding(vertical = 13.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Download with Sonar?", color = A.EmeraldDeep, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
        Spacer(Modifier.height(8.dp))
        Box(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(A.Card).border(1.dp, A.Line, RoundedCornerShape(16.dp)).clickable { onClose() }.padding(vertical = 11.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Not now", color = A.Muted, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        }
        Spacer(Modifier.height(10.dp))
        FooterLine("Demo scan: a real scan reads video/audio tags, iframes, .m3u8/.mpd, embeds and JSON-LD contentUrl")
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
fun VideoFoundRow(index: Int, title: String, kind: String, meta: String, size: String) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(A.Card).border(1.dp, A.Line, RoundedCornerShape(14.dp)).padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(24.dp).clip(CircleShape).background(A.Emerald.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
            Text(index.toString(), color = A.Emerald, fontSize = 12.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = A.Text, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 2, lineHeight = 16.sp)
            Spacer(Modifier.height(2.dp))
            Text(kind, color = A.Muted, fontSize = 11.sp)
        }
        Spacer(Modifier.width(8.dp))
        Column(horizontalAlignment = Alignment.End) {
            Text(meta, color = A.Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text(size, color = A.Muted, fontSize = 11.sp)
        }
    }
}

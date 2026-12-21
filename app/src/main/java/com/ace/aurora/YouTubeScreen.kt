package com.ace.aurora

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun YouTubeScreen(onDownloadSonar: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 14.dp)) {
        Spacer(Modifier.height(4.dp))
        PlayerCard()
        Spacer(Modifier.height(14.dp))
        Text(
            "Hazbin Hotel - Alastor Season 1 Recap Song | Prime Video",
            color = A.Text,
            fontFamily = A.Serif,
            fontWeight = FontWeight.Bold,
            fontSize = 19.sp,
            lineHeight = 25.sp
        )
        Spacer(Modifier.height(8.dp))
        ChannelRow()
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("720p")
            Chip("3:22")
            Chip("Music")
            Chip("Recap")
        }
        Spacer(Modifier.height(14.dp))
        SonarChip(onDownloadSonar)
        Spacer(Modifier.height(16.dp))
        Text("Comments", color = A.Text, fontFamily = A.Serif, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(Modifier.height(8.dp))
        CommentLine("Demo page: nothing here loads from the internet.")
        Spacer(Modifier.height(6.dp))
        CommentLine("Tap the glowing chip above: it shows Sent to Sonar queue.")
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
fun PlayerCard() {
    val t = rememberInfiniteTransition(label = "playerPulse")
    val pulse by t.animateFloat(
        initialValue = 0.86f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1500, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pulse"
    )
    Box(
        Modifier.fillMaxWidth().aspectRatio(16f / 9f).clip(RoundedCornerShape(20.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF131C2B), Color(0xFF0A0F18), Color(0xFF1A1220))))
            .border(1.dp, A.Line, RoundedCornerShape(20.dp))
    ) {
        Canvas(Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            drawCircle(brush = Brush.radialGradient(colors = listOf(Color(0xFFC2243F).copy(alpha = 0.35f), Color.Transparent), center = Offset(w * 0.28f, h * 0.36f), radius = w * 0.36f), radius = w * 0.36f, center = Offset(w * 0.28f, h * 0.36f))
            drawCircle(brush = Brush.radialGradient(colors = listOf(A.Gold.copy(alpha = 0.25f), Color.Transparent), center = Offset(w * 0.74f, h * 0.56f), radius = w * 0.32f), radius = w * 0.32f, center = Offset(w * 0.74f, h * 0.56f))
        }
        Box(
            Modifier.align(Alignment.Center).size(64.dp).clip(CircleShape).background(A.Emerald.copy(alpha = 0.10f + 0.14f * pulse)).border(2.dp, A.Emerald, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            PlayIcon(A.Emerald, Modifier.size(26.dp))
        }
        Box(
            Modifier.align(Alignment.TopStart).padding(12.dp).clip(RoundedCornerShape(8.dp)).background(Color(0x99070B12)).padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text("720p", color = A.Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
        Column(Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp)) {
            Box(Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)).background(Color(0xFF243044))) {
                Box(Modifier.fillMaxWidth(0.35f).height(4.dp).clip(RoundedCornerShape(2.dp)).background(A.Emerald))
            }
            Spacer(Modifier.height(6.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("1:11", color = A.Muted, fontSize = 10.sp)
                Text("3:22", color = A.Muted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
fun ChannelRow() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.size(30.dp).clip(CircleShape).background(Brush.linearGradient(listOf(A.Gold, Color(0xFFB9862E)))),
            contentAlignment = Alignment.Center
        ) {
            Text("PV", color = A.Ink, fontSize = 10.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.width(8.dp))
        Text("Prime Video", color = A.Text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.width(8.dp))
        Box(Modifier.size(5.dp).clip(CircleShape).background(A.Muted))
        Spacer(Modifier.width(8.dp))
        Text("Official channel", color = A.Muted, fontSize = 12.sp)
    }
}

@Composable
fun Chip(label: String) {
    Box(
        Modifier.clip(RoundedCornerShape(10.dp)).background(A.Card).border(1.dp, A.Line, RoundedCornerShape(10.dp)).padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Text(label, color = A.Text, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun SonarChip(onClick: () -> Unit) {
    val t = rememberInfiniteTransition(label = "sonarPulse")
    val pulse by t.animateFloat(
        initialValue = 0.55f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1400, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pulse"
    )
    val shape = RoundedCornerShape(16.dp)
    Row(
        Modifier.fillMaxWidth().clip(shape)
            .background(Brush.horizontalGradient(listOf(Color(0xFF103522), Color(0xFF0E2A1D))))
            .border(1.5.dp, A.Emerald.copy(alpha = pulse), shape)
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(28.dp).clip(CircleShape).background(A.Emerald.copy(alpha = 0.18f)), contentAlignment = Alignment.Center) {
            DownloadIcon(A.Emerald, Modifier.size(15.dp))
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text("Video found · 3:22 · 720p", color = A.Emerald, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text("Download with Sonar", color = A.Text, fontFamily = A.Serif, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        Spacer(Modifier.width(8.dp))
        Box(Modifier.size(10.dp).clip(CircleShape).background(A.Emerald.copy(alpha = pulse)))
    }
}

@Composable
fun CommentLine(text: String) {
    Text(text, color = A.Muted, fontSize = 12.sp, lineHeight = 17.sp)
}

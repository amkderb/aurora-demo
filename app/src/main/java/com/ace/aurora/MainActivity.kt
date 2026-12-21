package com.ace.aurora

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                AuroraApp()
            }
        }
    }
}

@Composable
fun AuroraApp() {
    val ctx = LocalContext.current
    var page by remember { mutableStateOf(0) }
    var sheet by remember { mutableStateOf(false) }
    var detect by remember { mutableStateOf(false) }
    var blockAds by remember { mutableStateOf(true) }

    fun tip(msg: String) {
        Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show()
    }

    Box(Modifier.fillMaxSize().background(A.Ink)) {
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
            AddressBar(
                address = if (page == 0) "aurora://home" else "m.youtube.com/watch?v=alastor-recap",
                onAskPally = { tip("Ask Pally") }
            )
            Box(Modifier.weight(1f)) {
                if (page == 0) {
                    HomeScreen(
                        onContinue = { page = 1 },
                        onShortcut = { name -> if (name == "YouTube") page = 1 else tip(name + " · demo shortcut") },
                        onPill = { name -> tip(name + " · demo shortcut") }
                    )
                } else {
                    YouTubeScreen(onDownloadSonar = { tip("Sent to Sonar queue") })
                }
            }
            PageTabs(page = page, onPick = { page = it })
            BottomNav(
                onBack = { if (page == 1) page = 0 else tip("Back") },
                onForward = { tip("Forward") },
                onHome = { page = 0 },
                onTabs = { tip("7 tabs open") },
                onDownloads = { tip("Downloads · demo") },
                onMore = { sheet = true }
            )
        }

        AnimatedVisibility(visible = sheet || detect, enter = fadeIn(tween(180)), exit = fadeOut(tween(160))) {
            Box(
                Modifier.fillMaxSize().background(Color(0x99000000)).clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) {
                    sheet = false
                    detect = false
                }
            )
        }

        AnimatedVisibility(
            visible = sheet,
            modifier = Modifier.align(Alignment.BottomCenter),
            enter = slideInVertically(tween(260)) { it } + fadeIn(tween(160)),
            exit = slideOutVertically(tween(220)) { it } + fadeOut(tween(140))
        ) {
            MoreSheet(
                blockAds = blockAds,
                onToggleAds = {
                    blockAds = !blockAds
                    tip(if (blockAds) "Block ads on" else "Block ads off")
                },
                onDetectVideos = {
                    sheet = false
                    detect = true
                },
                onClose = { sheet = false },
                onItem = { name ->
                    sheet = false
                    tip(name + " · demo")
                }
            )
        }

        AnimatedVisibility(
            visible = detect,
            modifier = Modifier.align(Alignment.BottomCenter),
            enter = slideInVertically(tween(260)) { it } + fadeIn(tween(160)),
            exit = slideOutVertically(tween(220)) { it } + fadeOut(tween(140))
        ) {
            DetectSheet(
                onClose = { detect = false },
                onDownload = {
                    detect = false
                    tip("Sent to Sonar queue")
                }
            )
        }
    }
}

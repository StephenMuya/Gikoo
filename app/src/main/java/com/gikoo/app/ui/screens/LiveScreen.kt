package com.gikoo.app.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gikoo.app.model.LiveChatEvent
import com.gikoo.app.model.LiveSession
import com.gikoo.app.model.ShoeItem
import com.gikoo.app.model.formatKes
import com.gikoo.app.ui.components.EditorialShoeImage
import com.gikoo.app.ui.components.QaVerifiedBadge
import com.gikoo.app.ui.theme.BorderSand
import com.gikoo.app.ui.theme.DarkLiveOverlay
import com.gikoo.app.ui.theme.DeepCharcoal
import com.gikoo.app.ui.theme.DeepForestGreen
import com.gikoo.app.ui.theme.MonoTagStyle
import com.gikoo.app.ui.theme.MutedSlate
import com.gikoo.app.ui.theme.PureWhite
import com.gikoo.app.ui.theme.SoftSageTint
import com.gikoo.app.ui.theme.SoftTerracottaTint
import com.gikoo.app.ui.theme.TabularPriceStyle
import com.gikoo.app.ui.theme.TerracottaBorder
import com.gikoo.app.ui.theme.WarmAlabaster
import com.gikoo.app.ui.theme.WarmStone
import com.gikoo.app.ui.theme.WarmTerracotta

@Composable
fun LiveScreen(
    sessions: List<LiveSession>,
    activeSession: LiveSession,
    featuredShoe: ShoeItem?,
    showBidDrawer: Boolean,
    onSelectSession: (String) -> Unit,
    onOpenBidDrawer: (Boolean) -> Unit,
    onPlaceBid: (Int) -> Unit,
    onBuyNow: () -> Unit,
    onSendChat: (String) -> Unit,
    onInspectFeaturedShoe: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var chatDraft by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(WarmAlabaster)
            .statusBarsPadding()
            .padding(bottom = 76.dp)
    ) {
        // Header + Zero-follower badge
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Gikoo Live Drops",
                    style = MaterialTheme.typography.headlineMedium.copy(fontSize = 21.sp)
                )
                Text(
                    text = "Direct from Gikomba stalls • Zero follower barrier",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            LivePulseBadge()
        }

        // Active Stalls Switcher Stories Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            sessions.forEach { session ->
                val isSelected = session.id == activeSession.id
                Surface(
                    onClick = { onSelectSession(session.id) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (isSelected) DeepCharcoal else PureWhite,
                    border = BorderStroke(
                        1.dp,
                        if (isSelected) DeepCharcoal else BorderSand
                    ),
                    modifier = Modifier.testTag("live_session_${session.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(WarmTerracotta)
                        )
                        Column {
                            Text(
                                text = session.title,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = 12.sp,
                                    color = if (isSelected) PureWhite else DeepCharcoal
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${session.vendorName} • ${session.viewerCount} watching",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = 10.5.sp,
                                    color = if (isSelected) WarmStone else MutedSlate
                                )
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Vertical Interactive Live Drop Stage
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 14.dp)
                .padding(bottom = 10.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(DarkLiveOverlay)
        ) {
            // Stage Visual
            EditorialShoeImage(
                imageUrl = activeSession.stageImageUrl,
                fallbackDrawable = activeSession.stageFallbackDrawable,
                contentDescription = "${activeSession.title} live showcase",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Editorial top & bottom scrim for high legibility
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.0f to DarkLiveOverlay.copy(alpha = 0.65f),
                            0.28f to Color.Transparent,
                            0.55f to DarkLiveOverlay.copy(alpha = 0.45f),
                            1.0f to DarkLiveOverlay.copy(alpha = 0.92f)
                        )
                    )
            )

            // Top Stream Status Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = DarkLiveOverlay.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(999.dp),
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.22f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            AudioWaveIndicator()
                            Column {
                                Text(
                                    text = activeSession.vendorName,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = PureWhite,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${activeSession.marketSection} • ${activeSession.stallCode}",
                                    style = MonoTagStyle.copy(
                                        fontSize = 9.5.sp,
                                        color = PureWhite.copy(alpha = 0.8f)
                                    )
                                )
                            }
                        }
                    }
                }

                Surface(
                    color = DarkLiveOverlay.copy(alpha = 0.72f),
                    shape = RoundedCornerShape(999.dp),
                    border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.22f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Visibility,
                            contentDescription = "Viewer count",
                            tint = PureWhite,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = activeSession.viewerCount.toString(),
                            style = MonoTagStyle.copy(color = PureWhite, fontWeight = FontWeight.SemiBold)
                        )
                    }
                }
            }

            // Bottom Overlay: Live Ticker + Quick Chat + Pinned Item Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                // Live scrolling chat & bid ticker (latest 4 events)
                val visibleEvents = remember(activeSession.chatEvents) {
                    activeSession.chatEvents.takeLast(4)
                }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    visibleEvents.forEach { event ->
                        LiveTickerBubble(event = event)
                    }
                }

                // Quick live question input
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = DarkLiveOverlay.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(999.dp),
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.22f)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(modifier = Modifier.weight(1f)) {
                                if (chatDraft.isEmpty()) {
                                    Text(
                                        text = "Ask vendor about sole, sizing…",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = PureWhite.copy(alpha = 0.68f)
                                        )
                                    )
                                }
                                BasicTextField(
                                    value = chatDraft,
                                    onValueChange = { chatDraft = it },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.bodySmall.copy(color = PureWhite),
                                    cursorBrush = SolidColor(PureWhite),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("live_chat_input")
                                )
                            }
                        }
                    }
                    Surface(
                        color = PureWhite.copy(alpha = 0.92f),
                        shape = CircleShape,
                        modifier = Modifier.size(38.dp)
                    ) {
                        IconButton(
                            onClick = {
                                if (chatDraft.isNotBlank()) {
                                    onSendChat(chatDraft)
                                    chatDraft = ""
                                }
                            },
                            modifier = Modifier.testTag("live_chat_send")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Send,
                                contentDescription = "Send live chat message",
                                tint = DeepCharcoal,
                                modifier = Modifier.size(17.dp)
                            )
                        }
                    }
                }

                // Pinned Live Item Card
                if (featuredShoe != null) {
                    PinnedLiveItemCard(
                        shoe = featuredShoe,
                        session = activeSession,
                        onInspect = { onInspectFeaturedShoe(featuredShoe.id) },
                        onOpenBid = { onOpenBidDrawer(true) },
                        onBuyNow = onBuyNow
                    )
                }
            }
        }
    }

    if (showBidDrawer && featuredShoe != null) {
        LiveBiddingDrawer(
            session = activeSession,
            shoe = featuredShoe,
            onDismiss = { onOpenBidDrawer(false) },
            onPlaceBid = onPlaceBid,
            onBuyNow = onBuyNow
        )
    }
}

@Composable
private fun LivePulseBadge() {
    val transition = rememberInfiniteTransition(label = "live_pulse")
    val alphaState = transition.animateFloat(
        initialValue = 1f,
        targetValue = 0.35f,
        animationSpec = infiniteRepeatable(
            animation = tween(750, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_alpha"
    )
    Surface(
        color = SoftTerracottaTint,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, TerracottaBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .graphicsLayer { alpha = alphaState.value }
                    .clip(CircleShape)
                    .background(WarmTerracotta)
            )
            Text(
                text = "LIVE NOW",
                style = MonoTagStyle.copy(
                    color = WarmTerracotta,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                )
            )
        }
    }
}

@Composable
private fun AudioWaveIndicator() {
    val transition = rememberInfiniteTransition(label = "audio_wave")
    val s1 = transition.animateFloat(
        initialValue = 0.32f, targetValue = 0.95f,
        animationSpec = infiniteRepeatable(tween(420), RepeatMode.Reverse),
        label = "w1"
    )
    val s2 = transition.animateFloat(
        initialValue = 0.90f, targetValue = 0.38f,
        animationSpec = infiniteRepeatable(tween(340), RepeatMode.Reverse),
        label = "w2"
    )
    val s3 = transition.animateFloat(
        initialValue = 0.45f, targetValue = 1.0f,
        animationSpec = infiniteRepeatable(tween(480), RepeatMode.Reverse),
        label = "w3"
    )
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        modifier = Modifier.height(18.dp)
    ) {
        WaveBar(scaleState = s1)
        WaveBar(scaleState = s2)
        WaveBar(scaleState = s3)
    }
}

@Composable
private fun WaveBar(scaleState: androidx.compose.runtime.State<Float>) {
    Box(
        modifier = Modifier
            .width(2.5.dp)
            .height(16.dp)
            .graphicsLayer {
                scaleY = scaleState.value
                transformOrigin = TransformOrigin.Center
            }
            .clip(RoundedCornerShape(2.dp))
            .background(WarmTerracotta)
    )
}

@Composable
private fun LiveTickerBubble(event: LiveChatEvent) {
    val bg = when {
        event.isSystem -> DeepForestGreen.copy(alpha = 0.86f)
        event.isUser -> PureWhite.copy(alpha = 0.92f)
        event.bidKes != null -> WarmTerracotta.copy(alpha = 0.88f)
        else -> DarkLiveOverlay.copy(alpha = 0.62f)
    }
    val textColor = if (event.isUser) DeepCharcoal else PureWhite

    Surface(
        color = bg,
        shape = RoundedCornerShape(10.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = event.sender,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
            )
            Text(
                text = event.message,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 11.sp,
                    color = textColor.copy(alpha = 0.92f)
                ),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun PinnedLiveItemCard(
    shoe: ShoeItem,
    session: LiveSession,
    onInspect: () -> Unit,
    onOpenBid: () -> Unit,
    onBuyNow: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = PureWhite.copy(alpha = 0.97f),
        border = BorderStroke(1.dp, BorderSand),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pinned_live_item_card")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onInspect),
                horizontalArrangement = Arrangement.spacedBy(11.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                EditorialShoeImage(
                    imageUrl = shoe.thumbnailUrl,
                    fallbackDrawable = shoe.fallbackDrawable,
                    contentDescription = shoe.title,
                    targetSizePx = 220,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        QaVerifiedBadge(compact = true)
                        Surface(
                            color = SoftTerracottaTint,
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Text(
                                text = "${session.remainingLeft} Left",
                                style = MonoTagStyle.copy(
                                    fontSize = 9.5.sp,
                                    color = WarmTerracotta,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Text(
                        text = "${shoe.brand} ${shoe.title}",
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "EU ${shoe.euSize} (${shoe.ukSize}) • Current Bid ${formatKes(session.currentBidKes)}",
                        style = TabularPriceStyle.copy(
                            fontSize = 12.5.sp,
                            color = DeepForestGreen
                        )
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onOpenBid,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, DeepCharcoal),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = DeepCharcoal),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("live_open_bid_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Gavel,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Place Bid", style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp))
                }

                Button(
                    onClick = onBuyNow,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeepCharcoal,
                        contentColor = PureWhite
                    ),
                    modifier = Modifier
                        .weight(1.2f)
                        .height(44.dp)
                        .testTag("live_buy_now_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Bolt,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = "Buy Now • ${formatKes(session.buyNowKes)}",
                        style = TabularPriceStyle.copy(fontSize = 12.5.sp, color = PureWhite)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LiveBiddingDrawer(
    session: LiveSession,
    shoe: ShoeItem,
    onDismiss: () -> Unit,
    onPlaceBid: (Int) -> Unit,
    onBuyNow: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = WarmAlabaster,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 18.dp)
                .padding(bottom = 22.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Live Stall Auction",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "${shoe.brand} ${shoe.title} • EU ${shoe.euSize}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                LivePulseBadge()
            }

            // Current Highest Bid Box
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = PureWhite,
                border = BorderStroke(1.dp, BorderSand),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "CURRENT HIGHEST BID",
                            style = MonoTagStyle.copy(color = MutedSlate, fontSize = 10.sp)
                        )
                        Text(
                            text = formatKes(session.currentBidKes),
                            style = TabularPriceStyle.copy(fontSize = 24.sp, color = DeepCharcoal)
                        )
                    }
                    Surface(
                        color = SoftSageTint,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "Buy Now\n${formatKes(session.buyNowKes)}",
                            style = MonoTagStyle.copy(color = DeepForestGreen),
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            // Recent Live Bid Feed
            Text(
                text = "Live Bid Activity",
                style = MaterialTheme.typography.titleSmall
            )
            val reversedEvents = remember(session.chatEvents) {
                session.chatEvents.asReversed()
            }
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = PureWhite,
                border = BorderStroke(1.dp, BorderSand),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    items(
                        items = reversedEvents,
                        key = { it.id },
                        contentType = { "chat_event" }
                    ) { event ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${event.sender}: ${event.message}",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = if (event.isUser) DeepForestGreen else DeepCharcoal,
                                    fontWeight = if (event.isUser || event.bidKes != null) FontWeight.SemiBold else FontWeight.Normal
                                ),
                                modifier = Modifier.weight(1f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = event.timeAgo,
                                style = MonoTagStyle.copy(fontSize = 10.sp, color = MutedSlate)
                            )
                        }
                    }
                }
            }

            HorizontalDivider(thickness = 1.dp, color = BorderSand)

            // Quick Bid Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(100, 200, 500).forEach { inc ->
                    Button(
                        onClick = { onPlaceBid(inc) },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DeepForestGreen,
                            contentColor = PureWhite
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("live_bid_plus_$inc")
                    ) {
                        Text(
                            text = "+KES $inc",
                            style = TabularPriceStyle.copy(fontSize = 12.5.sp, color = PureWhite)
                        )
                    }
                }
            }

            OutlinedButton(
                onClick = onBuyNow,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, DeepCharcoal),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = DeepCharcoal),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("live_drawer_buy_now")
            ) {
                Text(
                    text = "Skip Bidding — Buy Now for ${formatKes(session.buyNowKes)}",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

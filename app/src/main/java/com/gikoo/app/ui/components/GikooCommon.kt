package com.gikoo.app.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.LiveTv
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.gikoo.app.model.DeliveryZone
import com.gikoo.app.model.GikooTab
import com.gikoo.app.model.formatKes
import com.gikoo.app.ui.theme.BorderSand
import com.gikoo.app.ui.theme.DeepCharcoal
import com.gikoo.app.ui.theme.DeepForestGreen
import com.gikoo.app.ui.theme.MonoTagStyle
import com.gikoo.app.ui.theme.MutedSlate
import com.gikoo.app.ui.theme.PureWhite
import com.gikoo.app.ui.theme.SageBorder
import com.gikoo.app.ui.theme.SoftSageTint
import com.gikoo.app.ui.theme.TabularPriceStyle
import com.gikoo.app.ui.theme.WarmAlabaster
import com.gikoo.app.ui.theme.WarmStone
import com.gikoo.app.ui.theme.WarmTerracotta

@Composable
fun EditorialShoeImage(
    imageUrl: String,
    @DrawableRes fallbackDrawable: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    targetSizePx: Int? = null
) {
    val context = LocalContext.current
    val request = remember(imageUrl, fallbackDrawable, targetSizePx, context) {
        ImageRequest.Builder(context)
            .data(imageUrl)
            .error(fallbackDrawable)
            .fallback(fallbackDrawable)
            .apply {
                if (targetSizePx != null) {
                    size(targetSizePx, targetSizePx)
                }
            }
            .build()
    }
    AsyncImage(
        model = request,
        contentDescription = contentDescription,
        contentScale = contentScale,
        modifier = modifier.background(WarmStone)
    )
}

@Composable
fun QaVerifiedBadge(
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Surface(
        modifier = modifier,
        color = SoftSageTint.copy(alpha = 0.96f),
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, SageBorder)
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = if (compact) 7.dp else 9.dp,
                vertical = if (compact) 3.dp else 4.dp
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Verified,
                contentDescription = "QA Verified at Stall",
                tint = DeepForestGreen,
                modifier = Modifier.size(if (compact) 12.dp else 14.dp)
            )
            Text(
                text = "QA Verified",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontSize = if (compact) 10.sp else 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = DeepForestGreen
                )
            )
        }
    }
}

@Composable
fun GikooBottomNavBar(
    activeTab: GikooTab,
    bagCount: Int,
    onSelectTab: (GikooTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = PureWhite.copy(alpha = 0.94f),
        shadowElevation = 0.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            HorizontalDivider(thickness = 1.dp, color = BorderSand)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 6.dp, vertical = 7.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                GikooTab.entries.forEach { tab ->
                    val selected = tab == activeTab
                    val icon = when (tab) {
                        GikooTab.DISCOVER -> if (selected) Icons.Rounded.Explore else Icons.Outlined.Explore
                        GikooTab.LIVE -> if (selected) Icons.Rounded.LiveTv else Icons.Outlined.LiveTv
                        GikooTab.BAG -> if (selected) Icons.Rounded.ShoppingBag else Icons.Outlined.ShoppingBag
                        GikooTab.GUARANTEE -> if (selected) Icons.Rounded.VerifiedUser else Icons.Outlined.VerifiedUser
                        GikooTab.PROFILE -> if (selected) Icons.Rounded.Person else Icons.Outlined.Person
                    }
                    val tint = when {
                        selected && tab == GikooTab.LIVE -> WarmTerracotta
                        selected -> DeepCharcoal
                        else -> MutedSlate
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                when {
                                    selected && tab == GikooTab.LIVE -> WarmTerracotta.copy(alpha = 0.10f)
                                    selected -> WarmStone
                                    else -> Color.Transparent
                                }
                            )
                            .clickable { onSelectTab(tab) }
                            .testTag("nav_tab_${tab.route}")
                            .padding(horizontal = 2.dp, vertical = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Box(contentAlignment = Alignment.TopEnd) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = tab.label,
                                    tint = tint,
                                    modifier = Modifier.size(22.dp)
                                )
                                if (tab == GikooTab.LIVE) {
                                    Box(
                                        modifier = Modifier
                                            .size(7.dp)
                                            .clip(CircleShape)
                                            .background(WarmTerracotta)
                                            .border(1.dp, PureWhite, CircleShape)
                                    )
                                }
                                if (tab == GikooTab.BAG && bagCount > 0) {
                                    Box(
                                        modifier = Modifier
                                            .size(16.dp)
                                            .clip(CircleShape)
                                            .background(DeepForestGreen),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = bagCount.toString(),
                                            style = MonoTagStyle.copy(
                                                fontSize = 9.sp,
                                                color = PureWhite,
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    }
                                }
                            }
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontSize = 10.sp,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    color = tint
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GikooToastOverlay(
    message: String?,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = message != null,
        enter = fadeIn() + slideInVertically(initialOffsetY = { -it }),
        exit = fadeOut() + slideOutVertically(targetOffsetY = { -it }),
        modifier = modifier
    ) {
        if (message != null) {
            Surface(
                color = DeepCharcoal,
                shape = RoundedCornerShape(14.dp),
                shadowElevation = 6.dp,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = SoftSageTint,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = PureWhite,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeliveryZonePickerSheet(
    zones: List<DeliveryZone>,
    selectedZone: DeliveryZone,
    onSelect: (DeliveryZone) -> Unit,
    onDismiss: () -> Unit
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
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Nairobi Delivery Location",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = "Same-day Gikoo rider dispatch after stall QA and cleaning.",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            zones.forEach { zone ->
                val isSelected = zone.name == selectedZone.name
                Surface(
                    onClick = { onSelect(zone) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (isSelected) SoftSageTint else PureWhite,
                    border = BorderStroke(1.dp, if (isSelected) DeepForestGreen else BorderSand),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("zone_${zone.name.lowercase().replace(" ", "_")}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 13.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = if (isSelected) DeepForestGreen else MutedSlate,
                                modifier = Modifier.size(18.dp)
                            )
                            Column {
                                Text(
                                    text = zone.name,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        color = if (isSelected) DeepForestGreen else DeepCharcoal
                                    )
                                )
                                Text(
                                    text = "Est. dispatch ${zone.etaLabel}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                        Text(
                            text = formatKes(zone.riderFeeKes),
                            style = TabularPriceStyle.copy(
                                fontSize = 13.sp,
                                color = if (isSelected) DeepForestGreen else DeepCharcoal
                            )
                        )
                    }
                }
            }
        }
    }
}

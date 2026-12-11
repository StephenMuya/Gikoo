package com.gikoo.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gikoo.app.model.DeliveryZone
import com.gikoo.app.model.ShoeCategory
import com.gikoo.app.model.ShoeItem
import com.gikoo.app.model.formatKes
import com.gikoo.app.ui.components.EditorialShoeImage
import com.gikoo.app.ui.components.QaVerifiedBadge
import com.gikoo.app.ui.theme.BorderSand
import com.gikoo.app.ui.theme.DeepCharcoal
import com.gikoo.app.ui.theme.DeepForestGreen
import com.gikoo.app.ui.theme.MonoTagStyle
import com.gikoo.app.ui.theme.MutedSlate
import com.gikoo.app.ui.theme.PureWhite
import com.gikoo.app.ui.theme.SageBorder
import com.gikoo.app.ui.theme.SoftSageTint
import com.gikoo.app.ui.theme.SubtleInk
import com.gikoo.app.ui.theme.TabularPriceStyle
import com.gikoo.app.ui.theme.WarmAlabaster
import com.gikoo.app.ui.theme.WarmStone
import com.gikoo.app.ui.theme.WarmTerracotta

@Composable
fun DiscoverScreen(
    selectedZone: DeliveryZone,
    searchQuery: String,
    selectedCategory: ShoeCategory,
    shoes: List<ShoeItem>,
    liveSessionCount: Int,
    onLocationClick: () -> Unit,
    onSearchChange: (String) -> Unit,
    onCategorySelect: (ShoeCategory) -> Unit,
    onShoeClick: (String) -> Unit,
    onJumpToLive: () -> Unit,
    modifier: Modifier = Modifier,
    gridState: LazyGridState = rememberLazyGridState()
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        state = gridState,
        modifier = modifier
            .fillMaxSize()
            .background(WarmAlabaster)
            .statusBarsPadding(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Editorial Top Header
        item(span = { GridItemSpan(2) }, contentType = "discover_header") {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Text(
                            text = "gikoo",
                            style = MaterialTheme.typography.displaySmall.copy(
                                fontSize = 27.sp,
                                letterSpacing = (-1.2).sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(DeepForestGreen)
                        )
                    }

                    // Live shortcut pill
                    Surface(
                        onClick = onJumpToLive,
                        shape = RoundedCornerShape(999.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, BorderSand),
                        modifier = Modifier.testTag("discover_live_shortcut")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(WarmTerracotta)
                            )
                            Text(
                                text = "$liveSessionCount Stalls Live",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = DeepCharcoal,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                        }
                    }
                }

                // Location selector pill
                Surface(
                    onClick = onLocationClick,
                    shape = RoundedCornerShape(12.dp),
                    color = PureWhite,
                    border = BorderStroke(1.dp, BorderSand),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("location_selector_pill")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = "Delivery location",
                                tint = DeepForestGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Delivering to: ",
                                style = MaterialTheme.typography.bodySmall.copy(color = MutedSlate)
                            )
                            Text(
                                text = selectedZone.name,
                                style = MaterialTheme.typography.titleSmall.copy(color = DeepCharcoal),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = "Change delivery location",
                            tint = MutedSlate,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Search bar
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = PureWhite,
                    border = BorderStroke(1.dp, BorderSand),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 13.dp, vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "Search footwear",
                            tint = SubtleInk,
                            modifier = Modifier.size(19.dp)
                        )
                        Box(modifier = Modifier.weight(1f)) {
                            if (searchQuery.isEmpty()) {
                                Text(
                                    text = "Search sneakers, boots, stalls…",
                                    style = MaterialTheme.typography.bodyMedium.copy(color = SubtleInk)
                                )
                            }
                            BasicTextField(
                                value = searchQuery,
                                onValueChange = onSearchChange,
                                singleLine = true,
                                textStyle = MaterialTheme.typography.bodyMedium.copy(
                                    color = DeepCharcoal,
                                    fontWeight = FontWeight.Medium
                                ),
                                cursorBrush = SolidColor(DeepForestGreen),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("discover_search_input")
                            )
                        }
                        if (searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { onSearchChange("") },
                                modifier = Modifier.size(22.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Clear search",
                                    tint = MutedSlate,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                // Category filter chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ShoeCategory.entries.forEach { category ->
                        val selected = category == selectedCategory
                        Surface(
                            onClick = { onCategorySelect(category) },
                            shape = RoundedCornerShape(999.dp),
                            color = if (selected) DeepCharcoal else PureWhite,
                            border = BorderStroke(
                                1.dp,
                                if (selected) DeepCharcoal else BorderSand
                            ),
                            modifier = Modifier.testTag("filter_chip_${category.name.lowercase()}")
                        ) {
                            Text(
                                text = category.label,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = if (selected) PureWhite else DeepCharcoal,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                                ),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                            )
                        }
                    }
                }

                // Trust Strip Banner
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SoftSageTint,
                    border = BorderStroke(1.dp, SageBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 13.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shield,
                            contentDescription = "Gikoo buyer guarantee",
                            tint = DeepForestGreen,
                            modifier = Modifier.size(17.dp)
                        )
                        Text(
                            text = "Inspected at Stall  •  Cleaned & Packed  •  Fault Refund Guarantee",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontSize = 11.5.sp,
                                color = DeepForestGreen,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                }

                // Section caption
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Text(
                            text = "Today's Gikomba Curated Drop",
                            style = MaterialTheme.typography.headlineSmall.copy(fontSize = 17.sp)
                        )
                        Text(
                            text = "Every pair verified by a Nairobi field agent before listing",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Text(
                        text = "${shoes.size} pairs",
                        style = MonoTagStyle.copy(color = MutedSlate)
                    )
                }
            }
        }

        if (shoes.isEmpty()) {
            item(span = { GridItemSpan(2) }, contentType = "empty_state") {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = PureWhite,
                    border = BorderStroke(1.dp, BorderSand),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Storefront,
                            contentDescription = null,
                            tint = SubtleInk,
                            modifier = Modifier.size(34.dp)
                        )
                        Text(
                            text = "No matching stalls found",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Try clearing your search or switching to All Shoes.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        } else {
            items(
                items = shoes,
                key = { it.id },
                contentType = { "shoe_card" }
            ) { shoe ->
                CuratedShoeCard(
                    shoe = shoe,
                    onClick = { onShoeClick(shoe.id) }
                )
            }
        }
    }
}

@Composable
private fun CuratedShoeCard(
    shoe: ShoeItem,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, BorderSand),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("shoe_card_${shoe.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Studio shoe photo frame
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.04f)
                    .background(WarmStone)
            ) {
                EditorialShoeImage(
                    imageUrl = shoe.thumbnailUrl,
                    fallbackDrawable = shoe.fallbackDrawable,
                    contentDescription = "${shoe.brand} ${shoe.title}",
                    targetSizePx = 540,
                    modifier = Modifier.fillMaxSize()
                )
                QaVerifiedBadge(
                    compact = true,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                )
                Surface(
                    color = DeepCharcoal.copy(alpha = 0.84f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                ) {
                    Text(
                        text = "EU ${shoe.euSize}",
                        style = MonoTagStyle.copy(
                            color = PureWhite,
                            fontSize = 10.sp
                        ),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 11.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = shoe.brand.uppercase(),
                    style = MonoTagStyle.copy(
                        fontSize = 9.5.sp,
                        color = MutedSlate,
                        letterSpacing = 0.6.sp
                    )
                )
                Text(
                    text = shoe.title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 13.5.sp,
                        lineHeight = 17.sp
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                // Grade pill
                Text(
                    text = "${shoe.conditionGrade} • ${shoe.conditionScore} • ${shoe.ukSize}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 11.sp,
                        color = DeepForestGreen,
                        fontWeight = FontWeight.Medium
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Vendor stall line
                Text(
                    text = "${shoe.vendorName} • ${shoe.stallLocation}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 11.sp,
                        color = MutedSlate
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                // Tabular KES vendor price
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Text(
                            text = formatKes(shoe.vendorPriceKes),
                            style = TabularPriceStyle.copy(
                                fontSize = 15.sp,
                                color = DeepCharcoal
                            )
                        )
                        Text(
                            text = "Retail ${formatKes(shoe.estimatedRetailKes)}",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 10.sp,
                                color = SubtleInk,
                                textDecoration = TextDecoration.LineThrough
                            )
                        )
                    }
                    Surface(
                        color = WarmStone,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = shoe.stallCode,
                            style = MonoTagStyle.copy(
                                fontSize = 9.5.sp,
                                color = MutedSlate
                            ),
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

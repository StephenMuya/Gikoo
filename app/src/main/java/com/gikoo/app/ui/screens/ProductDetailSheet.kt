package com.gikoo.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Handshake
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gikoo.app.model.BargainStatus
import com.gikoo.app.model.ShoeItem
import com.gikoo.app.model.formatKes
import com.gikoo.app.ui.components.EditorialShoeImage
import com.gikoo.app.ui.components.QaVerifiedBadge
import com.gikoo.app.ui.theme.AmberWarm
import com.gikoo.app.ui.theme.BorderSand
import com.gikoo.app.ui.theme.DeepCharcoal
import com.gikoo.app.ui.theme.DeepForestGreen
import com.gikoo.app.ui.theme.MonoTagStyle
import com.gikoo.app.ui.theme.MutedSlate
import com.gikoo.app.ui.theme.PureWhite
import com.gikoo.app.ui.theme.SageBorder
import com.gikoo.app.ui.theme.SoftAmberTint
import com.gikoo.app.ui.theme.SoftSageTint
import com.gikoo.app.ui.theme.SoftTerracottaTint
import com.gikoo.app.ui.theme.TabularPriceStyle
import com.gikoo.app.ui.theme.TerracottaBorder
import com.gikoo.app.ui.theme.WarmAlabaster
import com.gikoo.app.ui.theme.WarmStone
import com.gikoo.app.ui.theme.WarmTerracotta
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailSheet(
    shoe: ShoeItem,
    showOfferPanel: Boolean,
    bargainStatus: BargainStatus,
    onDismiss: () -> Unit,
    onToggleOfferPanel: (Boolean) -> Unit,
    onSubmitOffer: (Int) -> Unit,
    onAddToBag: (agreedKes: Int, wasBargained: Boolean) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val pagerState = rememberPagerState(pageCount = { shoe.imageUrls.size })
    var customOfferText by remember(shoe.id) {
        val initialOffer = ((shoe.vendorPriceKes * 0.92) / 50.0).roundToInt() * 50
        mutableStateOf(initialOffer.toString())
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = WarmAlabaster,
        dragHandle = null,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .weight(1f, fill = false)
                    .verticalScroll(rememberScrollState())
            ) {
                // Full-bleed swipeable gallery
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.12f)
                        .background(WarmStone)
                ) {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize()
                    ) { page ->
                        EditorialShoeImage(
                            imageUrl = shoe.imageUrls[page],
                            fallbackDrawable = shoe.fallbackDrawable,
                            contentDescription = "${shoe.brand} ${shoe.title} view ${page + 1}",
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    // Close button
                    Surface(
                        color = PureWhite.copy(alpha = 0.92f),
                        shape = CircleShape,
                        border = BorderStroke(1.dp, BorderSand),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(14.dp)
                            .size(38.dp)
                    ) {
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("close_product_detail")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Close details",
                                tint = DeepCharcoal,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }

                    QaVerifiedBadge(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(14.dp)
                    )

                    // Inspection ID & pager dots
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = DeepCharcoal.copy(alpha = 0.85f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = shoe.inspectionId,
                                style = MonoTagStyle.copy(color = PureWhite),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                            repeat(shoe.imageUrls.size) { idx ->
                                Box(
                                    modifier = Modifier
                                        .size(
                                            width = if (pagerState.currentPage == idx) 18.dp else 6.dp,
                                            height = 6.dp
                                        )
                                        .clip(CircleShape)
                                        .background(
                                            if (pagerState.currentPage == idx) PureWhite else PureWhite.copy(alpha = 0.5f)
                                        )
                                )
                            }
                        }
                    }
                }

                // Editorial Product Body
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Brand + Title + Price
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${shoe.brand.uppercase()}  •  EU ${shoe.euSize} (${shoe.ukSize})",
                                style = MonoTagStyle.copy(color = MutedSlate)
                            )
                            Surface(
                                color = SoftSageTint,
                                shape = RoundedCornerShape(999.dp),
                                border = BorderStroke(1.dp, SageBorder)
                            ) {
                                Text(
                                    text = "${shoe.conditionGrade} • ${shoe.conditionScore}",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = DeepForestGreen,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                )
                            }
                        }

                        Text(
                            text = shoe.title,
                            style = MaterialTheme.typography.headlineMedium
                        )

                        Row(
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = formatKes(shoe.vendorPriceKes),
                                style = TabularPriceStyle.copy(
                                    fontSize = 23.sp,
                                    color = DeepCharcoal
                                )
                            )
                            Text(
                                text = "Vendor Price (100% to seller)",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = DeepForestGreen,
                                    fontWeight = FontWeight.Medium
                                ),
                                modifier = Modifier.padding(bottom = 3.dp)
                            )
                        }

                        Text(
                            text = shoe.description,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    // Vendor Stall Card
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, BorderSand),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(13.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    color = WarmStone,
                                    shape = CircleShape,
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.Storefront,
                                            contentDescription = null,
                                            tint = DeepCharcoal,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                                Column {
                                    Text(
                                        text = shoe.vendorName,
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    Text(
                                        text = "${shoe.stallLocation} • Gikomba Market",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                            Surface(
                                color = WarmStone,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = shoe.stallCode,
                                    style = MonoTagStyle.copy(color = DeepCharcoal),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    // Interactive Make an Offer Bargaining Panel
                    AnimatedVisibility(
                        visible = showOfferPanel,
                        enter = expandVertically() + fadeIn(),
                        exit = shrinkVertically() + fadeOut()
                    ) {
                        BargainOfferCard(
                            shoe = shoe,
                            customOfferText = customOfferText,
                            onCustomOfferChange = { customOfferText = it.filter { c -> c.isDigit() } },
                            bargainStatus = bargainStatus,
                            onSubmitOffer = onSubmitOffer,
                            onAcceptPrice = { agreed -> onAddToBag(agreed, true) }
                        )
                    }

                    // 5-Point Stall Inspection Checklist
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, BorderSand),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(15.dp),
                            verticalArrangement = Arrangement.spacedBy(11.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.VerifiedUser,
                                        contentDescription = null,
                                        tint = DeepForestGreen,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = "5-Point Stall Inspection",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                }
                                Text(
                                    text = "5/5 PASSED",
                                    style = MonoTagStyle.copy(
                                        color = DeepForestGreen,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                            }

                            Text(
                                text = "Inspected by Field Agent ${shoe.inspectorName} • ${shoe.inspectedAt}",
                                style = MonoTagStyle.copy(
                                    fontSize = 10.5.sp,
                                    color = MutedSlate
                                )
                            )

                            HorizontalDivider(thickness = 1.dp, color = BorderSand)

                            shoe.checklist.forEach { point ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "${point.title} passed",
                                        tint = DeepForestGreen,
                                        modifier = Modifier
                                            .padding(top = 1.dp)
                                            .size(17.dp)
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = point.title,
                                            style = MaterialTheme.typography.titleSmall
                                        )
                                        Text(
                                            text = point.detail,
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                }
            }

            // Sticky Action Footer
            Surface(
                color = PureWhite,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    HorizontalDivider(thickness = 1.dp, color = BorderSand)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { onToggleOfferPanel(!showOfferPanel) },
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, DeepCharcoal),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = DeepCharcoal
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("make_offer_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Handshake,
                                contentDescription = null,
                                modifier = Modifier.size(17.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (showOfferPanel) "Hide Offer" else "Make Offer",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        val agreedPrice = when (bargainStatus) {
                            is BargainStatus.Accepted -> bargainStatus.agreedKes
                            else -> shoe.vendorPriceKes
                        }

                        Button(
                            onClick = {
                                onAddToBag(agreedPrice, bargainStatus is BargainStatus.Accepted)
                            },
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DeepCharcoal,
                                contentColor = PureWhite
                            ),
                            modifier = Modifier
                                .weight(1.35f)
                                .height(50.dp)
                                .testTag("add_to_bag_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ShoppingBag,
                                contentDescription = null,
                                modifier = Modifier.size(17.dp)
                            )
                            Spacer(modifier = Modifier.width(7.dp))
                            Text(
                                text = "Add • ${formatKes(agreedPrice)}",
                                style = TabularPriceStyle.copy(
                                    fontSize = 14.sp,
                                    color = PureWhite
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BargainOfferCard(
    shoe: ShoeItem,
    customOfferText: String,
    onCustomOfferChange: (String) -> Unit,
    bargainStatus: BargainStatus,
    onSubmitOffer: (Int) -> Unit,
    onAcceptPrice: (Int) -> Unit
) {
    val minus5 = ((shoe.vendorPriceKes * 0.95) / 50.0).roundToInt() * 50
    val minus10 = ((shoe.vendorPriceKes * 0.90) / 50.0).roundToInt() * 50
    val minus15 = ((shoe.vendorPriceKes * 0.85) / 50.0).roundToInt() * 50

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, DeepCharcoal),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("bargain_offer_panel")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Bargain with ${shoe.vendorName}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Direct to stall",
                    style = MonoTagStyle.copy(color = DeepForestGreen)
                )
            }

            Text(
                text = "Propose a fair Gikomba stall price. Gikoo service fees stay separate and transparent at checkout.",
                style = MaterialTheme.typography.bodySmall
            )

            // Quick-select discount pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    "-5%" to minus5,
                    "-10%" to minus10,
                    "-15%" to minus15
                ).forEach { (label, amount) ->
                    val active = customOfferText == amount.toString()
                    Surface(
                        onClick = { onCustomOfferChange(amount.toString()) },
                        shape = RoundedCornerShape(10.dp),
                        color = if (active) DeepCharcoal else WarmStone,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("offer_pill_${label.replace("-", "").replace("%", "")}")
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = if (active) PureWhite else DeepCharcoal,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = formatKes(amount),
                                style = MonoTagStyle.copy(
                                    fontSize = 10.sp,
                                    color = if (active) WarmStone else MutedSlate
                                )
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = customOfferText,
                    onValueChange = onCustomOfferChange,
                    prefix = {
                        Text("KES ", style = MonoTagStyle.copy(color = MutedSlate))
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DeepCharcoal,
                        unfocusedBorderColor = BorderSand,
                        focusedContainerColor = WarmAlabaster,
                        unfocusedContainerColor = WarmAlabaster
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("custom_offer_input")
                )

                Button(
                    onClick = {
                        val parsed = customOfferText.toIntOrNull() ?: minus5
                        onSubmitOffer(parsed)
                    },
                    enabled = bargainStatus !is BargainStatus.CheckingWithStall,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeepForestGreen,
                        contentColor = PureWhite
                    ),
                    modifier = Modifier
                        .height(54.dp)
                        .testTag("submit_offer_button")
                ) {
                    if (bargainStatus is BargainStatus.CheckingWithStall) {
                        CircularProgressIndicator(
                            color = PureWhite,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(18.dp)
                        )
                    } else {
                        Text("Send Offer", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            // Live Vendor Response Feedback
            when (bargainStatus) {
                BargainStatus.Idle -> Unit
                BargainStatus.CheckingWithStall -> {
                    Text(
                        text = "Relaying offer to ${shoe.vendorName} at ${shoe.stallLocation}…",
                        style = MaterialTheme.typography.bodySmall.copy(color = DeepForestGreen)
                    )
                }
                is BargainStatus.Accepted -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SoftSageTint,
                        border = BorderStroke(1.dp, SageBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = bargainStatus.vendorNote,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = DeepForestGreen,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                            Button(
                                onClick = { onAcceptPrice(bargainStatus.agreedKes) },
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DeepForestGreen,
                                    contentColor = PureWhite
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("accept_agreed_offer_button")
                            ) {
                                Text("Add to Bag at ${formatKes(bargainStatus.agreedKes)}")
                            }
                        }
                    }
                }
                is BargainStatus.Countered -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SoftAmberTint,
                        border = BorderStroke(1.dp, AmberWarm.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = bargainStatus.vendorNote,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = DeepCharcoal,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                            Button(
                                onClick = { onAcceptPrice(bargainStatus.counterKes) },
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DeepCharcoal,
                                    contentColor = PureWhite
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("accept_counter_offer_button")
                            ) {
                                Text("Accept Counter (${formatKes(bargainStatus.counterKes)}) & Add to Bag")
                            }
                        }
                    }
                }
                is BargainStatus.Declined -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SoftTerracottaTint,
                        border = BorderStroke(1.dp, TerracottaBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = bargainStatus.vendorNote,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = WarmTerracotta,
                                    fontWeight = FontWeight.Medium
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                onClick = {
                                    onCustomOfferChange(bargainStatus.floorHintKes.toString())
                                    onSubmitOffer(bargainStatus.floorHintKes)
                                },
                                shape = RoundedCornerShape(8.dp),
                                color = WarmTerracotta
                            ) {
                                Text(
                                    text = "Try ${formatKes(bargainStatus.floorHintKes)}",
                                    style = MonoTagStyle.copy(color = PureWhite, fontSize = 10.sp),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
